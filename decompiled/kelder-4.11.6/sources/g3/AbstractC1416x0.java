package g3;

/* renamed from: g3.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1416x0 extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public boolean f9805T;

    public AbstractC1416x0(C1396q0 c1396q0) {
        super(c1396q0);
        ((C1396q0) this.f2277S).f9731s0++;
    }

    public abstract boolean D();

    public final void E() {
        if (!this.f9805T) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void F() {
        if (this.f9805T) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (D()) {
            return;
        }
        ((C1396q0) this.f2277S).f9733u0.incrementAndGet();
        this.f9805T = true;
    }
}
