package p238p0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f34184d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static e f34187g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f34189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f34183c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashSet f34185e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f34186f = new Object();

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class a {
        private a() {
        }

        public static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        public static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class b {
        private b() {
        }

        public static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        public static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        public static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        public static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        public static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        public static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        public static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        public static String h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static NotificationChannel i(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        public static List<NotificationChannelGroup> j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        public static List<NotificationChannel> k(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f34192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Notification f34193d;

        public c(String str, int i10, String str2, Notification notification) {
            this.f34190a = str;
            this.f34191b = i10;
            this.f34192c = str2;
            this.f34193d = notification;
        }

        @Override // p0.E.f
        public final void a(p047d.a aVar) {
            aVar.C3(this.f34190a, this.f34191b, this.f34192c, this.f34193d);
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
            sb2.append(this.f34190a);
            sb2.append(", id:");
            sb2.append(this.f34191b);
            sb2.append(", tag:");
            return p246p8.a.h(this.f34192c, "]", sb2);
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f34194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IBinder f34195b;

        public d(ComponentName componentName, IBinder iBinder) {
            this.f34194a = componentName;
            this.f34195b = iBinder;
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class e implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f34196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f34197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f34198c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashSet f34199d = new HashSet();

        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f34200a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public p047d.a f34202c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f34201b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final ArrayDeque<f> f34203d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f34204e = 0;

            public a(ComponentName componentName) {
                this.f34200a = componentName;
            }
        }

        public e(Context context) {
            this.f34196a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            handlerThread.start();
            this.f34197b = new Handler(handlerThread.getLooper(), this);
        }

        public final void a(a aVar) {
            boolean z10;
            ArrayDeque<f> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.f34200a;
            if (zIsLoggable) {
                Log.d("NotifManCompat", "Processing component " + componentName + ", " + aVar.f34203d.size() + " queued tasks");
            }
            if (aVar.f34203d.isEmpty()) {
                return;
            }
            if (aVar.f34201b) {
                z10 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f34196a;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.f34201b = zBindService;
                if (zBindService) {
                    aVar.f34204e = 0;
                } else {
                    Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                    context.unbindService(this);
                }
                z10 = aVar.f34201b;
            }
            if (!z10 || aVar.f34202c == null) {
                b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.f34203d;
                f fVarPeek = arrayDeque.peek();
                if (fVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + fVarPeek);
                    }
                    fVarPeek.a(aVar.f34202c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + componentName);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e10);
                }
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            b(aVar);
        }

        public final void b(a aVar) {
            Handler handler = this.f34197b;
            ComponentName componentName = aVar.f34200a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i10 = aVar.f34204e;
            int i11 = i10 + 1;
            aVar.f34204e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i12);
                return;
            }
            StringBuilder sb2 = new StringBuilder("Giving up on delivering ");
            ArrayDeque<f> arrayDeque = aVar.f34203d;
            sb2.append(arrayDeque.size());
            sb2.append(" tasks to ");
            sb2.append(componentName);
            sb2.append(" after ");
            sb2.append(aVar.f34204e);
            sb2.append(" retries");
            Log.w("NotifManCompat", sb2.toString());
            arrayDeque.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i10 = message.what;
            p047d.a c0309a = null;
            if (i10 != 0) {
                if (i10 == 1) {
                    d dVar = (d) message.obj;
                    ComponentName componentName = dVar.f34194a;
                    IBinder iBinder = dVar.f34195b;
                    a aVar = (a) this.f34198c.get(componentName);
                    if (aVar != null) {
                        int i11 = p047d.a.AbstractBinderC0308a.f26373e;
                        if (iBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(p047d.a.f26372c);
                            c0309a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p047d.a)) ? new p047d.a.AbstractBinderC0308a.C0309a(iBinder) : (p047d.a) iInterfaceQueryLocalInterface;
                        }
                        aVar.f34202c = c0309a;
                        aVar.f34204e = 0;
                        a(aVar);
                    }
                    return true;
                }
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    a aVar2 = (a) this.f34198c.get((ComponentName) message.obj);
                    if (aVar2 != null) {
                        a(aVar2);
                    }
                    return true;
                }
                a aVar3 = (a) this.f34198c.get((ComponentName) message.obj);
                if (aVar3 != null) {
                    if (aVar3.f34201b) {
                        this.f34196a.unbindService(this);
                        aVar3.f34201b = false;
                    }
                    aVar3.f34202c = null;
                }
                return true;
            }
            f fVar = (f) message.obj;
            Context context = this.f34196a;
            Object obj = E.f34183c;
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
            synchronized (E.f34183c) {
                if (string != null) {
                    try {
                        if (!string.equals(E.f34184d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            E.f34185e = hashSet2;
                            E.f34184d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = E.f34185e;
            }
            if (!hashSet.equals(this.f34199d)) {
                this.f34199d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f34196a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName2);
                        }
                    }
                }
                for (ComponentName componentName3 : hashSet3) {
                    if (!this.f34198c.containsKey(componentName3)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                        }
                        this.f34198c.put(componentName3, new a(componentName3));
                    }
                }
                Iterator it = this.f34198c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        a aVar4 = (a) entry.getValue();
                        if (aVar4.f34201b) {
                            this.f34196a.unbindService(this);
                            aVar4.f34201b = false;
                        }
                        aVar4.f34202c = null;
                        it.remove();
                    }
                }
            }
            for (a aVar5 : this.f34198c.values()) {
                aVar5.f34203d.add(fVar);
                a(aVar5);
            }
            return true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f34197b.obtainMessage(1, new d(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f34197b.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public interface f {
        void a(p047d.a aVar);
    }

    public E(@NonNull NotificationManager notificationManager, @NonNull Context context) {
        this.f34188a = context;
        this.f34189b = notificationManager;
    }

    private E(Context context) {
        this.f34188a = context;
        this.f34189b = (NotificationManager) context.getSystemService("notification");
    }

    @NonNull
    public static E b(@NonNull Context context) {
        return new E(context);
    }

    public final void a(int i10, String str) {
        this.f34189b.cancel(str, i10);
    }

    public final void c(String str, int i10, @NonNull Notification notification) {
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = this.f34189b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(str, i10, notification);
            return;
        }
        c cVar = new c(this.f34188a.getPackageName(), i10, str, notification);
        synchronized (f34186f) {
            try {
                if (f34187g == null) {
                    f34187g = new e(this.f34188a.getApplicationContext());
                }
                f34187g.f34197b.obtainMessage(0, cVar).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        notificationManager.cancel(str, i10);
    }
}
