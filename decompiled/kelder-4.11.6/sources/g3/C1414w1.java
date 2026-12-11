package g3;

import U2.C0184d;
import android.os.Looper;

/* renamed from: g3.w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1414w1 extends I {

    /* renamed from: U, reason: collision with root package name */
    public R2.f f9797U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f9798V;

    /* renamed from: W, reason: collision with root package name */
    public final C0184d f9799W;

    /* renamed from: X, reason: collision with root package name */
    public final C1411v1 f9800X;

    /* renamed from: Y, reason: collision with root package name */
    public final U.g f9801Y;

    public C1414w1(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9798V = true;
        this.f9799W = new C0184d(this);
        this.f9800X = new C1411v1(this);
        this.f9801Y = new U.g(this);
    }

    @Override // g3.I
    public final boolean F() {
        return false;
    }

    public final void G() {
        C();
        if (this.f9797U == null) {
            this.f9797U = new R2.f(Looper.getMainLooper(), 5);
        }
    }
}
