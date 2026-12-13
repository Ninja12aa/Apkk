package Q7;

import x7.C1502k;

/* loaded from: classes.dex */
public final class P extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5532e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f5533f;

    public /* synthetic */ P(Object obj, int i9) {
        this.f5532e = i9;
        this.f5533f = obj;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        switch (this.f5532e) {
            case 0:
                ((O) this.f5533f).a();
                break;
            case 1:
                ((InterfaceC0222e0) this.f5533f).b(th);
                break;
            case 2:
                Object w9 = j().w();
                boolean z8 = w9 instanceof C0242v;
                m0 m0Var = (m0) this.f5533f;
                if (!z8) {
                    m0Var.resumeWith(E.v(w9));
                    break;
                } else {
                    m0Var.resumeWith(p8.a.e(((C0242v) w9).f5616a));
                    break;
                }
            default:
                ((C0234m) this.f5533f).resumeWith(C1502k.f17666a);
                break;
        }
    }
}
