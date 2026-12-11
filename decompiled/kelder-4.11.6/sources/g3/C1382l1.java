package g3;

import java.util.Objects;

/* renamed from: g3.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1382l1 extends AbstractC1386n {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382l1(C1391o1 c1391o1, C1396q0 c1396q0, int i5) {
        super(c1396q0);
        this.f9637e = i5;
        switch (i5) {
            case 1:
                Objects.requireNonNull(c1391o1);
                this.f9638f = c1391o1;
                super(c1396q0);
                break;
            default:
                Objects.requireNonNull(c1391o1);
                this.f9638f = c1391o1;
                break;
        }
    }

    @Override // g3.AbstractC1386n
    public final void a() {
        switch (this.f9637e) {
            case 0:
                C1391o1 c1391o1 = this.f9638f;
                c1391o1.C();
                if (c1391o1.T()) {
                    X x6 = ((C1396q0) c1391o1.f2277S).f9713X;
                    C1396q0.i(x6);
                    x6.f9403f0.a("Inactivity, disconnecting from the service");
                    c1391o1.K();
                    break;
                }
                break;
            default:
                X x7 = ((C1396q0) this.f9638f.f2277S).f9713X;
                C1396q0.i(x7);
                x7.f9398a0.a("Tasks have been queued for a long time");
                break;
        }
    }
}
