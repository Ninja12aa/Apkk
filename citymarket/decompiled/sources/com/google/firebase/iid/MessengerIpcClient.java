package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.p002firebaseiid.zza;
import com.google.android.gms.internal.p002firebaseiid.zze;
import com.google.android.gms.internal.p002firebaseiid.zzf;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.iid.MessengerIpcClient;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* loaded from: classes2.dex */
public class MessengerIpcClient {
    public static final String KEY_ACK = "ack";
    public static final String KEY_DATA = "data";
    public static final String KEY_ONE_WAY = "oneWay";
    public static final String KEY_PACKAGE = "pkg";
    public static final String KEY_UNSUPPORTED = "unsupported";
    private static MessengerIpcClient instance;
    private final Context context;
    private final ScheduledExecutorService executor;
    private Connection connection = new Connection();
    private int nextRequestId = 1;

    /* JADX INFO: Access modifiers changed from: private */
    class Connection implements ServiceConnection {
        final Messenger appMessenger;
        MessengerWrapper gmsCoreMessenger;
        final Queue<Request<?>> requestsToBeSent;
        final SparseArray<Request<?>> requestsWaitingForResponse;
        int state;

        private Connection() {
            this.state = 0;
            this.appMessenger = new Messenger(new zze(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$0
                private final MessengerIpcClient.Connection arg$1;

                {
                    this.arg$1 = this;
                }

                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.arg$1.receivedResponse(message);
                }
            }));
            this.requestsToBeSent = new ArrayDeque();
            this.requestsWaitingForResponse = new SparseArray<>();
        }

        synchronized boolean enqueueRequest(Request<?> request) {
            int i10 = this.state;
            if (i10 == 0) {
                this.requestsToBeSent.add(request);
                startConnection();
                return true;
            }
            if (i10 == 1) {
                this.requestsToBeSent.add(request);
                return true;
            }
            if (i10 == 2) {
                this.requestsToBeSent.add(request);
                scheduleSendingRequests();
                return true;
            }
            if (i10 != 3 && i10 != 4) {
                int i11 = this.state;
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown state: ");
                sb2.append(i11);
                throw new IllegalStateException(sb2.toString());
            }
            return false;
        }

        void failAllPendingReqests(RequestFailedException requestFailedException) {
            Iterator<Request<?>> it = this.requestsToBeSent.iterator();
            while (it.hasNext()) {
                it.next().fail(requestFailedException);
            }
            this.requestsToBeSent.clear();
            for (int i10 = 0; i10 < this.requestsWaitingForResponse.size(); i10++) {
                this.requestsWaitingForResponse.valueAt(i10).fail(requestFailedException);
            }
            this.requestsWaitingForResponse.clear();
        }

        synchronized void handleDisconnect(int i10, String str) {
            try {
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    String valueOf = String.valueOf(str);
                    Log.d("MessengerIpcClient", valueOf.length() != 0 ? "Disconnected: ".concat(valueOf) : new String("Disconnected: "));
                }
                int i11 = this.state;
                if (i11 == 0) {
                    throw new IllegalStateException();
                }
                if (i11 == 1 || i11 == 2) {
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Unbinding service");
                    }
                    this.state = 4;
                    ConnectionTracker.getInstance().unbindService(MessengerIpcClient.this.context, this);
                    failAllPendingReqests(new RequestFailedException(i10, str));
                    return;
                }
                if (i11 == 3) {
                    this.state = 4;
                } else {
                    if (i11 == 4) {
                        return;
                    }
                    int i12 = this.state;
                    StringBuilder sb2 = new StringBuilder(26);
                    sb2.append("Unknown state: ");
                    sb2.append(i12);
                    throw new IllegalStateException(sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        final /* synthetic */ void lambda$onServiceConnected$0$MessengerIpcClient$Connection(IBinder iBinder) {
            synchronized (this) {
                if (iBinder == null) {
                    handleDisconnect(0, "Null service connection");
                    return;
                }
                try {
                    this.gmsCoreMessenger = new MessengerWrapper(iBinder);
                    this.state = 2;
                    scheduleSendingRequests();
                } catch (RemoteException e10) {
                    handleDisconnect(0, e10.getMessage());
                }
            }
        }

        final /* synthetic */ void lambda$onServiceDisconnected$3$MessengerIpcClient$Connection() {
            handleDisconnect(2, "Service disconnected");
        }

        final /* synthetic */ void lambda$scheduleSendingRequests$1$MessengerIpcClient$Connection(Request request) {
            timeoutRequest(request.requestId);
        }

        final /* synthetic */ void lambda$scheduleSendingRequests$2$MessengerIpcClient$Connection() {
            final Request<?> poll;
            while (true) {
                synchronized (this) {
                    try {
                        if (this.state != 2) {
                            return;
                        }
                        if (this.requestsToBeSent.isEmpty()) {
                            unbindIfFinished();
                            return;
                        } else {
                            poll = this.requestsToBeSent.poll();
                            this.requestsWaitingForResponse.put(poll.requestId, poll);
                            MessengerIpcClient.this.executor.schedule(new Runnable(this, poll) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$5
                                private final MessengerIpcClient.Connection arg$1;
                                private final MessengerIpcClient.Request arg$2;

                                {
                                    this.arg$1 = this;
                                    this.arg$2 = poll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.arg$1.lambda$scheduleSendingRequests$1$MessengerIpcClient$Connection(this.arg$2);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                sendRequestOverMessenger(poll);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Service connected");
            }
            MessengerIpcClient.this.executor.execute(new Runnable(this, iBinder) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$2
                private final MessengerIpcClient.Connection arg$1;
                private final IBinder arg$2;

                {
                    this.arg$1 = this;
                    this.arg$2 = iBinder;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.arg$1.lambda$onServiceConnected$0$MessengerIpcClient$Connection(this.arg$2);
                }
            });
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Service disconnected");
            }
            MessengerIpcClient.this.executor.execute(new Runnable(this) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$4
                private final MessengerIpcClient.Connection arg$1;

                {
                    this.arg$1 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.arg$1.lambda$onServiceDisconnected$3$MessengerIpcClient$Connection();
                }
            });
        }

        boolean receivedResponse(Message message) {
            int i10 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                StringBuilder sb2 = new StringBuilder(41);
                sb2.append("Received response to request: ");
                sb2.append(i10);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            synchronized (this) {
                try {
                    Request<?> request = this.requestsWaitingForResponse.get(i10);
                    if (request != null) {
                        this.requestsWaitingForResponse.remove(i10);
                        unbindIfFinished();
                        request.handleResponse(message.getData());
                        return true;
                    }
                    StringBuilder sb3 = new StringBuilder(50);
                    sb3.append("Received response for unknown request: ");
                    sb3.append(i10);
                    Log.w("MessengerIpcClient", sb3.toString());
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void scheduleSendingRequests() {
            MessengerIpcClient.this.executor.execute(new Runnable(this) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$3
                private final MessengerIpcClient.Connection arg$1;

                {
                    this.arg$1 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.arg$1.lambda$scheduleSendingRequests$2$MessengerIpcClient$Connection();
                }
            });
        }

        void sendRequestOverMessenger(Request<?> request) {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(request);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 8);
                sb2.append("Sending ");
                sb2.append(valueOf);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            try {
                this.gmsCoreMessenger.send(request.createMessage(MessengerIpcClient.this.context, this.appMessenger));
            } catch (RemoteException e10) {
                handleDisconnect(2, e10.getMessage());
            }
        }

        void startConnection() {
            Preconditions.checkState(this.state == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.state = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.getInstance().bindService(MessengerIpcClient.this.context, intent, this, 1)) {
                MessengerIpcClient.this.executor.schedule(new Runnable(this) { // from class: com.google.firebase.iid.MessengerIpcClient$Connection$$Lambda$1
                    private final MessengerIpcClient.Connection arg$1;

                    {
                        this.arg$1 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.arg$1.timeoutConnection();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                handleDisconnect(0, "Unable to bind to service");
            }
        }

        synchronized void timeoutConnection() {
            if (this.state == 1) {
                handleDisconnect(1, "Timed out while binding");
            }
        }

        synchronized void timeoutRequest(int i10) {
            Request<?> request = this.requestsWaitingForResponse.get(i10);
            if (request != null) {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Timing out request: ");
                sb2.append(i10);
                Log.w("MessengerIpcClient", sb2.toString());
                this.requestsWaitingForResponse.remove(i10);
                request.fail(new RequestFailedException(3, "Timed out waiting for response"));
                unbindIfFinished();
            }
        }

        synchronized void unbindIfFinished() {
            try {
                if (this.state == 2 && this.requestsToBeSent.isEmpty() && this.requestsWaitingForResponse.size() == 0) {
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                    }
                    this.state = 3;
                    ConnectionTracker.getInstance().unbindService(MessengerIpcClient.this.context, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static class MessengerWrapper {
        private final Messenger messenger;
        private final FirebaseIidMessengerCompat messengerCompat;

        MessengerWrapper(IBinder iBinder) {
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if ("android.os.IMessenger".equals(interfaceDescriptor)) {
                this.messenger = new Messenger(iBinder);
                this.messengerCompat = null;
            } else if (com.google.android.gms.cloudmessaging.IMessengerCompat.DESCRIPTOR.equals(interfaceDescriptor)) {
                this.messengerCompat = new FirebaseIidMessengerCompat(iBinder);
                this.messenger = null;
            } else {
                String valueOf = String.valueOf(interfaceDescriptor);
                Log.w("MessengerIpcClient", valueOf.length() != 0 ? "Invalid interface descriptor: ".concat(valueOf) : new String("Invalid interface descriptor: "));
                throw new RemoteException();
            }
        }

        void send(Message message) {
            Messenger messenger = this.messenger;
            if (messenger != null) {
                messenger.send(message);
                return;
            }
            FirebaseIidMessengerCompat firebaseIidMessengerCompat = this.messengerCompat;
            if (firebaseIidMessengerCompat == null) {
                throw new IllegalStateException("Both messengers are null");
            }
            firebaseIidMessengerCompat.send(message);
        }
    }

    private static class OneWayRequest extends Request<Void> {
        OneWayRequest(int i10, int i11, Bundle bundle) {
            super(i10, i11, bundle);
        }

        @Override // com.google.firebase.iid.MessengerIpcClient.Request
        void handleResponseInternal(Bundle bundle) {
            if (bundle.getBoolean(MessengerIpcClient.KEY_ACK, false)) {
                finish(null);
            } else {
                fail(new RequestFailedException(4, "Invalid response to one way request"));
            }
        }

        @Override // com.google.firebase.iid.MessengerIpcClient.Request
        boolean isOneWay() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class Request<T> {
        final Bundle data;
        final int requestId;
        final TaskCompletionSource<T> taskCompletionSource = new TaskCompletionSource<>();
        final int what;

        Request(int i10, int i11, Bundle bundle) {
            this.requestId = i10;
            this.what = i11;
            this.data = bundle;
        }

        Message createMessage(Context context, Messenger messenger) {
            Message obtain = Message.obtain();
            obtain.what = this.what;
            obtain.arg1 = this.requestId;
            obtain.replyTo = messenger;
            Bundle bundle = new Bundle();
            bundle.putBoolean(MessengerIpcClient.KEY_ONE_WAY, isOneWay());
            bundle.putString(MessengerIpcClient.KEY_PACKAGE, context.getPackageName());
            bundle.putBundle("data", this.data);
            obtain.setData(bundle);
            return obtain;
        }

        void fail(RequestFailedException requestFailedException) {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(this);
                String valueOf2 = String.valueOf(requestFailedException);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 14 + valueOf2.length());
                sb2.append("Failing ");
                sb2.append(valueOf);
                sb2.append(" with ");
                sb2.append(valueOf2);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            this.taskCompletionSource.setException(requestFailedException);
        }

        void finish(T t10) {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(this);
                String valueOf2 = String.valueOf(t10);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 16 + valueOf2.length());
                sb2.append("Finishing ");
                sb2.append(valueOf);
                sb2.append(" with ");
                sb2.append(valueOf2);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            this.taskCompletionSource.setResult(t10);
        }

        Task<T> getTask() {
            return this.taskCompletionSource.getTask();
        }

        void handleResponse(Bundle bundle) {
            if (bundle.getBoolean(MessengerIpcClient.KEY_UNSUPPORTED, false)) {
                fail(new RequestFailedException(4, "Not supported by GmsCore"));
            } else {
                handleResponseInternal(bundle);
            }
        }

        abstract void handleResponseInternal(Bundle bundle);

        abstract boolean isOneWay();

        public String toString() {
            int i10 = this.what;
            int i11 = this.requestId;
            boolean isOneWay = isOneWay();
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Request { what=");
            sb2.append(i10);
            sb2.append(" id=");
            sb2.append(i11);
            sb2.append(" oneWay=");
            sb2.append(isOneWay);
            sb2.append("}");
            return sb2.toString();
        }
    }

    public static class RequestFailedException extends Exception {
        private final int errorCode;

        @Retention(RetentionPolicy.SOURCE)
        public @interface ErrorCode {
            public static final int CONNECTION_TIMEOUT = 1;
            public static final int FAILED_TO_CONNECT = 0;
            public static final int REMOTE_ERROR = 2;
            public static final int REQUEST_TIMEOUT = 3;
            public static final int UNSUPPORTED = 4;
        }

        public RequestFailedException(int i10, String str) {
            super(str);
            this.errorCode = i10;
        }

        public int getErrorCode() {
            return this.errorCode;
        }
    }

    private static class TwoWayRequest extends Request<Bundle> {
        TwoWayRequest(int i10, int i11, Bundle bundle) {
            super(i10, i11, bundle);
        }

        @Override // com.google.firebase.iid.MessengerIpcClient.Request
        void handleResponseInternal(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle("data");
            if (bundle2 == null) {
                bundle2 = Bundle.EMPTY;
            }
            finish(bundle2);
        }

        @Override // com.google.firebase.iid.MessengerIpcClient.Request
        boolean isOneWay() {
            return false;
        }
    }

    @KeepForSdk
    @Retention(RetentionPolicy.SOURCE)
    public @interface What {

        @KeepForSdk
        public static final int FCM_ACK = 2;
        public static final int IID_TOKEN_REQUEST = 1;
        public static final int LEGACY_IID_TOKEN_REQUEST = 0;
    }

    MessengerIpcClient(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.executor = scheduledExecutorService;
        this.context = context.getApplicationContext();
    }

    @KeepForSdk
    public static synchronized MessengerIpcClient getInstance(Context context) {
        MessengerIpcClient messengerIpcClient;
        synchronized (MessengerIpcClient.class) {
            try {
                if (instance == null) {
                    instance = new MessengerIpcClient(context, zza.zza().zza(1, new NamedThreadFactory("MessengerIpcClient"), zzf.zza));
                }
                messengerIpcClient = instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return messengerIpcClient;
    }

    private synchronized int getNextRequestId() {
        int i10;
        i10 = this.nextRequestId;
        this.nextRequestId = i10 + 1;
        return i10;
    }

    @KeepForSdk
    public static synchronized void resetForTesting() {
        synchronized (MessengerIpcClient.class) {
            instance = null;
        }
    }

    private synchronized <T> Task<T> sendRequest(Request<T> request) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(request);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 9);
                sb2.append("Queueing ");
                sb2.append(valueOf);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            if (!this.connection.enqueueRequest(request)) {
                Connection connection = new Connection();
                this.connection = connection;
                connection.enqueueRequest(request);
            }
        } catch (Throwable th) {
            throw th;
        }
        return request.getTask();
    }

    @KeepForSdk
    public Task<Void> sendOneWayRequest(int i10, Bundle bundle) {
        return sendRequest(new OneWayRequest(getNextRequestId(), i10, bundle));
    }

    public Task<Bundle> sendRequestForResponse(int i10, Bundle bundle) {
        return sendRequest(new TwoWayRequest(getNextRequestId(), i10, bundle));
    }
}
