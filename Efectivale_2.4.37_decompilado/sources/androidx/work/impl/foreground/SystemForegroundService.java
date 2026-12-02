package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.i;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import com.onesignal.OneSignalDbContract;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class SystemForegroundService extends i implements SystemForegroundDispatcher.Callback {

    /* renamed from: i, reason: collision with root package name */
    private static final String f5118i = androidx.work.i.f("SystemFgService");

    /* renamed from: j, reason: collision with root package name */
    private static SystemForegroundService f5119j = null;

    /* renamed from: e, reason: collision with root package name */
    private Handler f5120e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5121f;

    /* renamed from: g, reason: collision with root package name */
    SystemForegroundDispatcher f5122g;

    /* renamed from: h, reason: collision with root package name */
    NotificationManager f5123h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5124b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Notification f5125e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f5126f;

        a(int i6, Notification notification, int i7) {
            this.f5124b = i6;
            this.f5125e = notification;
            this.f5126f = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.f5124b, this.f5125e, this.f5126f);
            } else {
                SystemForegroundService.this.startForeground(this.f5124b, this.f5125e);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5128b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Notification f5129e;

        b(int i6, Notification notification) {
            this.f5128b = i6;
            this.f5129e = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5123h.notify(this.f5128b, this.f5129e);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5131b;

        c(int i6) {
            this.f5131b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5123h.cancel(this.f5131b);
        }
    }

    private void e() {
        this.f5120e = new Handler(Looper.getMainLooper());
        this.f5123h = (NotificationManager) getApplicationContext().getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        SystemForegroundDispatcher systemForegroundDispatcher = new SystemForegroundDispatcher(getApplicationContext());
        this.f5122g = systemForegroundDispatcher;
        systemForegroundDispatcher.m(this);
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public void b(int i6, int i7, Notification notification) {
        this.f5120e.post(new a(i6, notification, i7));
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public void c(int i6, Notification notification) {
        this.f5120e.post(new b(i6, notification));
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public void d(int i6) {
        this.f5120e.post(new c(i6));
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public void onCreate() {
        super.onCreate();
        f5119j = this;
        e();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5122g.k();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f5121f) {
            androidx.work.i.c().d(f5118i, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f5122g.k();
            e();
            this.f5121f = false;
        }
        if (intent != null) {
            this.f5122g.l(intent);
            return 3;
        }
        return 3;
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public void stop() {
        this.f5121f = true;
        androidx.work.i.c().a(f5118i, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f5119j = null;
        stopSelf();
    }
}
