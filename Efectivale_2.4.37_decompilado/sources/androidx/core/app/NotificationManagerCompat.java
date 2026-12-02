package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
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
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import com.onesignal.OneSignalDbContract;
import j$.util.Objects;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: d, reason: collision with root package name */
    private static String f2611d;

    /* renamed from: g, reason: collision with root package name */
    private static c f2614g;

    /* renamed from: a, reason: collision with root package name */
    private final Context f2615a;

    /* renamed from: b, reason: collision with root package name */
    private final NotificationManager f2616b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2610c = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static Set f2612e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final Object f2613f = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Task {
        void a(INotificationSideChannel iNotificationSideChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements Task {

        /* renamed from: a, reason: collision with root package name */
        final String f2617a;

        /* renamed from: b, reason: collision with root package name */
        final int f2618b;

        /* renamed from: c, reason: collision with root package name */
        final String f2619c;

        /* renamed from: d, reason: collision with root package name */
        final Notification f2620d;

        a(String str, int i6, String str2, Notification notification) {
            this.f2617a = str;
            this.f2618b = i6;
            this.f2619c = str2;
            this.f2620d = notification;
        }

        @Override // androidx.core.app.NotificationManagerCompat.Task
        public void a(INotificationSideChannel iNotificationSideChannel) {
            iNotificationSideChannel.y0(this.f2617a, this.f2618b, this.f2619c, this.f2620d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f2617a + ", id:" + this.f2618b + ", tag:" + this.f2619c + "]";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final ComponentName f2621a;

        /* renamed from: b, reason: collision with root package name */
        final IBinder f2622b;

        b(ComponentName componentName, IBinder iBinder) {
            this.f2621a = componentName;
            this.f2622b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements Handler.Callback, ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final Context f2623a;

        /* renamed from: b, reason: collision with root package name */
        private final HandlerThread f2624b;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f2625c;

        /* renamed from: d, reason: collision with root package name */
        private final Map f2626d = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        private Set f2627e = new HashSet();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            final ComponentName f2628a;

            /* renamed from: c, reason: collision with root package name */
            INotificationSideChannel f2630c;

            /* renamed from: b, reason: collision with root package name */
            boolean f2629b = false;

            /* renamed from: d, reason: collision with root package name */
            ArrayDeque f2631d = new ArrayDeque();

            /* renamed from: e, reason: collision with root package name */
            int f2632e = 0;

            a(ComponentName componentName) {
                this.f2628a = componentName;
            }
        }

        c(Context context) {
            this.f2623a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f2624b = handlerThread;
            handlerThread.start();
            this.f2625c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f2629b) {
                return true;
            }
            boolean bindService = this.f2623a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f2628a), this, 33);
            aVar.f2629b = bindService;
            if (bindService) {
                aVar.f2632e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f2628a);
                this.f2623a.unbindService(this);
            }
            return aVar.f2629b;
        }

        private void b(a aVar) {
            if (aVar.f2629b) {
                this.f2623a.unbindService(this);
                aVar.f2629b = false;
            }
            aVar.f2630c = null;
        }

        private void c(Task task) {
            j();
            for (a aVar : this.f2626d.values()) {
                aVar.f2631d.add(task);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f2626d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f2626d.get(componentName);
            if (aVar != null) {
                aVar.f2630c = INotificationSideChannel.a.O(iBinder);
                aVar.f2632e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f2626d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(aVar.f2628a);
                aVar.f2631d.size();
            }
            if (!aVar.f2631d.isEmpty()) {
                if (a(aVar) && aVar.f2630c != null) {
                    while (true) {
                        Task task = (Task) aVar.f2631d.peek();
                        if (task == null) {
                            break;
                        }
                        try {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                task.toString();
                            }
                            task.a(aVar.f2630c);
                            aVar.f2631d.remove();
                        } catch (DeadObjectException unused) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(aVar.f2628a);
                            }
                        } catch (RemoteException e6) {
                            Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f2628a, e6);
                        }
                    }
                    if (!aVar.f2631d.isEmpty()) {
                        i(aVar);
                        return;
                    }
                    return;
                }
                i(aVar);
            }
        }

        private void i(a aVar) {
            if (this.f2625c.hasMessages(3, aVar.f2628a)) {
                return;
            }
            int i6 = aVar.f2632e + 1;
            aVar.f2632e = i6;
            if (i6 > 6) {
                Log.w("NotifManCompat", "Giving up on delivering " + aVar.f2631d.size() + " tasks to " + aVar.f2628a + " after " + aVar.f2632e + " retries");
                aVar.f2631d.clear();
                return;
            }
            this.f2625c.sendMessageDelayed(this.f2625c.obtainMessage(3, aVar.f2628a), (1 << r0) * 1000);
        }

        private void j() {
            Set e6 = NotificationManagerCompat.e(this.f2623a);
            if (!e6.equals(this.f2627e)) {
                this.f2627e = e6;
                List<ResolveInfo> queryIntentServices = this.f2623a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (e6.contains(resolveInfo.serviceInfo.packageName)) {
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
                    if (!this.f2626d.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.f2626d.put(componentName2, new a(componentName2));
                    }
                }
                Iterator it = this.f2626d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        b((a) entry.getValue());
                        it.remove();
                    }
                }
            }
        }

        public void h(Task task) {
            this.f2625c.obtainMessage(0, task).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            return false;
                        }
                        d((ComponentName) message.obj);
                        return true;
                    }
                    f((ComponentName) message.obj);
                    return true;
                }
                b bVar = (b) message.obj;
                e(bVar.f2621a, bVar.f2622b);
                return true;
            }
            c((Task) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2625c.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2625c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private NotificationManagerCompat(Context context) {
        this.f2615a = context;
        this.f2616b = (NotificationManager) context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
    }

    public static NotificationManagerCompat d(Context context) {
        return new NotificationManagerCompat(context);
    }

    public static Set e(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f2610c) {
            if (string != null) {
                try {
                    if (!string.equals(f2611d)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet.add(unflattenFromString.getPackageName());
                            }
                        }
                        f2612e = hashSet;
                        f2611d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f2612e;
        }
        return set;
    }

    private void h(Task task) {
        synchronized (f2613f) {
            try {
                if (f2614g == null) {
                    f2614g = new c(this.f2615a.getApplicationContext());
                }
                f2614g.h(task);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean i(Notification notification) {
        Bundle a7 = NotificationCompat.a(notification);
        if (a7 != null && a7.getBoolean("android.support.useSideChannel")) {
            return true;
        }
        return false;
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f2616b.areNotificationsEnabled();
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f2615a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f2615a.getApplicationInfo();
        String packageName = this.f2615a.getApplicationContext().getPackageName();
        int i6 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            if (((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i6), packageName)).intValue() == 0) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i6) {
        c(null, i6);
    }

    public void c(String str, int i6) {
        this.f2616b.cancel(str, i6);
    }

    public void f(int i6, Notification notification) {
        g(null, i6, notification);
    }

    public void g(String str, int i6, Notification notification) {
        if (i(notification)) {
            h(new a(this.f2615a.getPackageName(), i6, str, notification));
            this.f2616b.cancel(str, i6);
        } else {
            this.f2616b.notify(str, i6, notification);
        }
    }
}
