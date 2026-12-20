package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: d, reason: collision with root package name */
    private static String f2706d;

    /* renamed from: g, reason: collision with root package name */
    private static c f2709g;

    /* renamed from: a, reason: collision with root package name */
    private final Context f2710a;

    /* renamed from: b, reason: collision with root package name */
    private final NotificationManager f2711b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2705c = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static Set f2707e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final Object f2708f = new Object();

    private static class a implements d {

        /* renamed from: a, reason: collision with root package name */
        final String f2712a;

        /* renamed from: b, reason: collision with root package name */
        final int f2713b;

        /* renamed from: c, reason: collision with root package name */
        final String f2714c;

        /* renamed from: d, reason: collision with root package name */
        final Notification f2715d;

        a(String str, int i10, String str2, Notification notification) {
            this.f2712a = str;
            this.f2713b = i10;
            this.f2714c = str2;
            this.f2715d = notification;
        }

        @Override // androidx.core.app.u0.d
        public void a(b.a aVar) {
            aVar.l(this.f2712a, this.f2713b, this.f2714c, this.f2715d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f2712a + ", id:" + this.f2713b + ", tag:" + this.f2714c + "]";
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final ComponentName f2716a;

        /* renamed from: b, reason: collision with root package name */
        final IBinder f2717b;

        b(ComponentName componentName, IBinder iBinder) {
            this.f2716a = componentName;
            this.f2717b = iBinder;
        }
    }

    private static class c implements Handler.Callback, ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final Context f2718a;

        /* renamed from: b, reason: collision with root package name */
        private final HandlerThread f2719b;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f2720c;

        /* renamed from: d, reason: collision with root package name */
        private final Map f2721d = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        private Set f2722e = new HashSet();

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            final ComponentName f2723a;

            /* renamed from: c, reason: collision with root package name */
            b.a f2725c;

            /* renamed from: b, reason: collision with root package name */
            boolean f2724b = false;

            /* renamed from: d, reason: collision with root package name */
            ArrayDeque f2726d = new ArrayDeque();

            /* renamed from: e, reason: collision with root package name */
            int f2727e = 0;

            a(ComponentName componentName) {
                this.f2723a = componentName;
            }
        }

        c(Context context) {
            this.f2718a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f2719b = handlerThread;
            handlerThread.start();
            this.f2720c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f2724b) {
                return true;
            }
            boolean bindService = this.f2718a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f2723a), this, 33);
            aVar.f2724b = bindService;
            if (bindService) {
                aVar.f2727e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f2723a);
                this.f2718a.unbindService(this);
            }
            return aVar.f2724b;
        }

        private void b(a aVar) {
            if (aVar.f2724b) {
                this.f2718a.unbindService(this);
                aVar.f2724b = false;
            }
            aVar.f2725c = null;
        }

        private void c(d dVar) {
            j();
            for (a aVar : this.f2721d.values()) {
                aVar.f2726d.add(dVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f2721d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f2721d.get(componentName);
            if (aVar != null) {
                aVar.f2725c = a.AbstractBinderC0091a.p(iBinder);
                aVar.f2727e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f2721d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f2723a + ", " + aVar.f2726d.size() + " queued tasks");
            }
            if (aVar.f2726d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f2725c == null) {
                i(aVar);
                return;
            }
            while (true) {
                d dVar = (d) aVar.f2726d.peek();
                if (dVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + dVar);
                    }
                    dVar.a(aVar.f2725c);
                    aVar.f2726d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f2723a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f2723a, e10);
                }
            }
            if (aVar.f2726d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f2720c.hasMessages(3, aVar.f2723a)) {
                return;
            }
            int i10 = aVar.f2727e;
            int i11 = i10 + 1;
            aVar.f2727e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                this.f2720c.sendMessageDelayed(this.f2720c.obtainMessage(3, aVar.f2723a), i12);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f2726d.size() + " tasks to " + aVar.f2723a + " after " + aVar.f2727e + " retries");
            aVar.f2726d.clear();
        }

        private void j() {
            Set g10 = u0.g(this.f2718a);
            if (g10.equals(this.f2722e)) {
                return;
            }
            this.f2722e = g10;
            List<ResolveInfo> queryIntentServices = this.f2718a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (g10.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f2721d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f2721d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f2721d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    b((a) entry.getValue());
                    it.remove();
                }
            }
        }

        public void h(d dVar) {
            this.f2720c.obtainMessage(0, dVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((d) message.obj);
                return true;
            }
            if (i10 == 1) {
                b bVar = (b) message.obj;
                e(bVar.f2716a, bVar.f2717b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f2720c.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f2720c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface d {
        void a(b.a aVar);
    }

    private u0(Context context) {
        this.f2710a = context;
        this.f2711b = (NotificationManager) context.getSystemService("notification");
    }

    public static u0 f(Context context) {
        return new u0(context);
    }

    public static Set g(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f2705c) {
            if (string != null) {
                try {
                    if (!string.equals(f2706d)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet.add(unflattenFromString.getPackageName());
                            }
                        }
                        f2707e = hashSet;
                        f2706d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f2707e;
        }
        return set;
    }

    private void k(d dVar) {
        synchronized (f2708f) {
            try {
                if (f2709g == null) {
                    f2709g = new c(this.f2710a.getApplicationContext());
                }
                f2709g.h(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean l(Notification notification) {
        Bundle a10 = s.a(notification);
        return a10 != null && a10.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        boolean areNotificationsEnabled;
        if (Build.VERSION.SDK_INT >= 24) {
            areNotificationsEnabled = this.f2711b.areNotificationsEnabled();
            return areNotificationsEnabled;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f2710a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f2710a.getApplicationInfo();
        String packageName = this.f2710a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.f2711b.cancel(str, i10);
    }

    public void d() {
        this.f2711b.cancelAll();
    }

    public void e(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2711b.createNotificationChannel(notificationChannel);
        }
    }

    public NotificationChannel h(String str) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        notificationChannel = this.f2711b.getNotificationChannel(str);
        return notificationChannel;
    }

    public void i(int i10, Notification notification) {
        j(null, i10, notification);
    }

    public void j(String str, int i10, Notification notification) {
        if (!l(notification)) {
            this.f2711b.notify(str, i10, notification);
        } else {
            k(new a(this.f2710a.getPackageName(), i10, str, notification));
            this.f2711b.cancel(str, i10);
        }
    }
}
