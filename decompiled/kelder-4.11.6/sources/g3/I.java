package g3;

/* loaded from: classes.dex */
public abstract class I extends E {

    /* renamed from: T, reason: collision with root package name */
    public boolean f9183T;

    public I(C1396q0 c1396q0) {
        super(c1396q0);
        ((C1396q0) this.f2277S).f9731s0++;
    }

    public final void D() {
        if (!this.f9183T) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void E() {
        if (this.f9183T) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (F()) {
            return;
        }
        ((C1396q0) this.f2277S).f9733u0.incrementAndGet();
        this.f9183T = true;
    }

    public abstract boolean F();
}
