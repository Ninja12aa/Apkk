package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.q;
import androidx.work.impl.foreground.a;
import androidx.work.l;

/* loaded from: classes.dex */
public class SystemForegroundService extends q implements a.b {

    /* renamed from: f, reason: collision with root package name */
    private static final String f5109f = l.f("SystemFgService");

    /* renamed from: g, reason: collision with root package name */
    private static SystemForegroundService f5110g = null;

    /* renamed from: b, reason: collision with root package name */
    private Handler f5111b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5112c;

    /* renamed from: d, reason: collision with root package name */
    androidx.work.impl.foreground.a f5113d;

    /* renamed from: e, reason: collision with root package name */
    NotificationManager f5114e;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5115a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f5116b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f5117c;

        a(int i10, Notification notification, int i11) {
            this.f5115a = i10;
            this.f5116b = notification;
            this.f5117c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.f5115a, this.f5116b, this.f5117c);
            } else {
                SystemForegroundService.this.startForeground(this.f5115a, this.f5116b);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5119a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f5120b;

        b(int i10, Notification notification) {
            this.f5119a = i10;
            this.f5120b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5114e.notify(this.f5119a, this.f5120b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5122a;

        c(int i10) {
            this.f5122a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5114e.cancel(this.f5122a);
        }
    }

    private void e() {
        this.f5111b = new Handler(Looper.getMainLooper());
        this.f5114e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f5113d = aVar;
        aVar.m(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void b(int i10, int i11, Notification notification) {
        this.f5111b.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i10, Notification notification) {
        this.f5111b.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i10) {
        this.f5111b.post(new c(i10));
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public void onCreate() {
        super.onCreate();
        f5110g = this;
        e();
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5113d.k();
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f5112c) {
            l.c().d(f5109f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f5113d.k();
            e();
            this.f5112c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f5113d.l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f5112c = true;
        l.c().a(f5109f, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f5110g = null;
        stopSelf();
    }
}
