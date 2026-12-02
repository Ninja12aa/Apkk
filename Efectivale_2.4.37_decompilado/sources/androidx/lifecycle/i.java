package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i extends Service implements LifecycleOwner {

    /* renamed from: b, reason: collision with root package name */
    private final v f3799b = new v(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public e getLifecycle() {
        return this.f3799b.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        s5.h.f(intent, "intent");
        this.f3799b.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f3799b.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f3799b.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i6) {
        this.f3799b.e();
        super.onStart(intent, i6);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        return super.onStartCommand(intent, i6, i7);
    }
}
