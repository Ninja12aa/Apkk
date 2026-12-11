package g3;

/* loaded from: classes.dex */
public abstract class G1 extends C1 {

    /* renamed from: U, reason: collision with root package name */
    public boolean f9176U;

    public G1(N1 n12) {
        super(n12);
        this.f9019T.f9235j0++;
    }

    public final void D() {
        if (!this.f9176U) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void E() {
        if (this.f9176U) {
            throw new IllegalStateException("Can't initialize twice");
        }
        F();
        this.f9019T.f9236k0++;
        this.f9176U = true;
    }

    public abstract void F();
}
