package V;

import c0.C0736y;

/* renamed from: V.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0204u implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3402S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ E f3403T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0193i f3404U;

    public /* synthetic */ RunnableC0204u(E e6, C0193i c0193i, int i5) {
        this.f3402S = i5;
        this.f3403T = e6;
        this.f3404U = c0193i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3402S) {
            case 0:
                this.f3403T.s(this.f3404U);
                break;
            default:
                E e6 = this.f3403T;
                if (e6.f3264o == this.f3404U && !e6.f3265p) {
                    if (e6.n()) {
                        e6.f3226F.k();
                    }
                    C0736y c0736y = e6.f3224D;
                    if (c0736y == null) {
                        e6.f3248a0 = true;
                        break;
                    } else {
                        c0736y.k();
                        C0193i c0193i = e6.f3264o;
                        c0193i.i(new V(c0193i.f3362Z, e6.k()));
                        break;
                    }
                }
                break;
        }
    }
}
