package androidx.work.impl.foreground;

import N1.C;
import U1.c;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.ServiceC1497u;
import androidx.work.l;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends ServiceC1497u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f16111f = l.g("SystemFgService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f16112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f16114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NotificationManager f16115e;

    public static class a {
        private a() {
        }

        public static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    public static class b {
        private b() {
        }

        public static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                l.e().i(SystemForegroundService.f16111f, "Unable to start foreground service", e10);
            }
        }
    }

    public final void a() {
        this.f16112b = new Handler(Looper.getMainLooper());
        this.f16115e = (NotificationManager) getApplicationContext().getSystemService("notification");
        c cVar = new c(getApplicationContext());
        this.f16114d = cVar;
        if (cVar.f8275i != null) {
            l.e().c(c.f8266j, "A callback already exists.");
        } else {
            cVar.f8275i = this;
        }
    }

    @Override // androidx.lifecycle.ServiceC1497u, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.ServiceC1497u, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f16114d.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        boolean z10 = this.f16113c;
        String str = f16111f;
        if (z10) {
            l.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f16114d.g();
            a();
            this.f16113c = false;
        }
        if (intent == null) {
            return 3;
        }
        c cVar = this.f16114d;
        cVar.getClass();
        String action = intent.getAction();
        boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = c.f8266j;
        if (zEquals) {
            l.e().f(str2, "Started foreground service " + intent);
            cVar.f8268b.a(new U1.b(cVar, intent.getStringExtra("KEY_WORKSPEC_ID")));
            cVar.f(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            cVar.f(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            l.e().f(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = cVar.f8275i;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f16113c = true;
            l.e().a(str, "All commands completed.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        l.e().f(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        C c10 = cVar.f8267a;
        UUID uuidFromString = UUID.fromString(stringExtra);
        c10.getClass();
        c10.f4884d.a(new W1.b(c10, uuidFromString));
        return 3;
    }
}
