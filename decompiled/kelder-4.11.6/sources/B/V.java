package B;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class V implements H {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f165S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f166T;

    public /* synthetic */ V(int i5, Object obj) {
        this.f165S = i5;
        this.f166T = obj;
    }

    @Override // B.H
    public final void a(I i5) {
        H h6;
        switch (this.f165S) {
            case 0:
                X x6 = (X) ((WeakReference) ((W) this.f166T).f168W).get();
                if (x6 != null) {
                    x6.f169l0.execute(new A.b(1, x6));
                    return;
                }
                return;
            default:
                u0 u0Var = (u0) this.f166T;
                synchronized (u0Var.f279S) {
                    try {
                        int i6 = u0Var.f280T - 1;
                        u0Var.f280T = i6;
                        if (u0Var.f281U && i6 == 0) {
                            u0Var.close();
                        }
                        h6 = u0Var.f284X;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (h6 != null) {
                    h6.a(i5);
                    return;
                }
                return;
        }
    }
}
