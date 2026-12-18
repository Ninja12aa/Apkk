package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
