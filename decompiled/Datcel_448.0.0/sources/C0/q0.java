package C0;

import android.os.Looper;
import v0.AbstractC1352O;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f988a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f989b;

    /* renamed from: c, reason: collision with root package name */
    public int f990c;

    /* renamed from: d, reason: collision with root package name */
    public Object f991d;

    /* renamed from: e, reason: collision with root package name */
    public final Looper f992e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f993f;

    public q0(o0 o0Var, t0 t0Var, AbstractC1352O abstractC1352O, int i9, Looper looper) {
        this.f989b = o0Var;
        this.f988a = t0Var;
        this.f992e = looper;
    }

    public final synchronized void a(boolean z8) {
        notifyAll();
    }

    public final void b() {
        AbstractC1506a.i(!this.f993f);
        this.f993f = true;
        V v9 = (V) this.f989b;
        if (!v9.f744U && v9.f775w.getThread().isAlive()) {
            v9.f773u.a(14, this).b();
        } else {
            AbstractC1506a.A("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
