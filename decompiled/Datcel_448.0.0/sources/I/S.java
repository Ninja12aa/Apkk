package I;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import d.AbstractBinderC0644b;
import d.C0643a;
import d.InterfaceC0645c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public final class S implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2906a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2907b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f2908c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public HashSet f2909d = new HashSet();

    public S(Context context) {
        this.f2906a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f2907b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(Q q4) {
        boolean z8;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = q4.f2901a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + q4.f2904d.size() + " queued tasks");
        }
        if (q4.f2904d.isEmpty()) {
            return;
        }
        if (q4.f2902b) {
            z8 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f2906a;
            boolean bindService = context.bindService(component, this, 33);
            q4.f2902b = bindService;
            if (bindService) {
                q4.f2905e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z8 = q4.f2902b;
        }
        if (!z8 || q4.f2903c == null) {
            b(q4);
            return;
        }
        while (true) {
            arrayDeque = q4.f2904d;
            O o8 = (O) arrayDeque.peek();
            if (o8 == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + o8);
                }
                o8.a(q4.f2903c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e9) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e9);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(q4);
    }

    public final void b(Q q4) {
        Handler handler = this.f2907b;
        ComponentName componentName = q4.f2901a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i9 = q4.f2905e;
        int i10 = i9 + 1;
        q4.f2905e = i10;
        if (i10 <= 6) {
            int i11 = (1 << i9) * PipesIterator.DEFAULT_QUEUE_SIZE;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i11);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = q4.f2904d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(q4.f2905e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i9 = message.what;
        InterfaceC0645c interfaceC0645c = null;
        if (i9 == 0) {
            O o8 = (O) message.obj;
            String string = Settings.Secure.getString(this.f2906a.getContentResolver(), "enabled_notification_listeners");
            synchronized (T.f2910c) {
                if (string != null) {
                    try {
                        if (!string.equals(T.f2911d)) {
                            String[] split = string.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            T.f2912e = hashSet2;
                            T.f2911d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = T.f2912e;
            }
            if (!hashSet.equals(this.f2909d)) {
                this.f2909d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f2906a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f2908c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f2908c.put(componentName2, new Q(componentName2));
                    }
                }
                Iterator it2 = this.f2908c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        Q q4 = (Q) entry.getValue();
                        if (q4.f2902b) {
                            this.f2906a.unbindService(this);
                            q4.f2902b = false;
                        }
                        q4.f2903c = null;
                        it2.remove();
                    }
                }
            }
            for (Q q5 : this.f2908c.values()) {
                q5.f2904d.add(o8);
                a(q5);
            }
        } else if (i9 == 1) {
            P p9 = (P) message.obj;
            ComponentName componentName3 = p9.f2899a;
            IBinder iBinder = p9.f2900b;
            Q q9 = (Q) this.f2908c.get(componentName3);
            if (q9 != null) {
                int i10 = AbstractBinderC0644b.f11418a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0645c.f11419i);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0645c)) {
                        C0643a c0643a = new C0643a();
                        c0643a.f11417a = iBinder;
                        interfaceC0645c = c0643a;
                    } else {
                        interfaceC0645c = (InterfaceC0645c) queryLocalInterface;
                    }
                }
                q9.f2903c = interfaceC0645c;
                q9.f2905e = 0;
                a(q9);
                return true;
            }
        } else if (i9 == 2) {
            Q q10 = (Q) this.f2908c.get((ComponentName) message.obj);
            if (q10 != null) {
                if (q10.f2902b) {
                    this.f2906a.unbindService(this);
                    q10.f2902b = false;
                }
                q10.f2903c = null;
                return true;
            }
        } else {
            if (i9 != 3) {
                return false;
            }
            Q q11 = (Q) this.f2908c.get((ComponentName) message.obj);
            if (q11 != null) {
                a(q11);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f2907b.obtainMessage(1, new P(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f2907b.obtainMessage(2, componentName).sendToTarget();
    }
}
