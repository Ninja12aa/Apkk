package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class q extends Service implements o {

    /* renamed from: a, reason: collision with root package name */
    private final h0 f3940a = new h0(this);

    @Override // androidx.lifecycle.o
    public i getLifecycle() {
        return this.f3940a.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        aa.k.f(intent, "intent");
        this.f3940a.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f3940a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f3940a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i10) {
        this.f3940a.e();
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
