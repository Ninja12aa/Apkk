package c5;

/* loaded from: classes.dex */
public abstract class L extends r {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f6573X = 0;

    /* renamed from: U, reason: collision with root package name */
    public long f6574U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f6575V;

    /* renamed from: W, reason: collision with root package name */
    public G4.i f6576W;

    public abstract Thread A();

    public final void B(boolean z2) {
        this.f6574U = (z2 ? 4294967296L : 1L) + this.f6574U;
        if (z2) {
            return;
        }
        this.f6575V = true;
    }

    public abstract long C();

    public final boolean D() {
        G4.i iVar = this.f6576W;
        if (iVar == null) {
            return false;
        }
        C c6 = (C) (iVar.isEmpty() ? null : iVar.removeFirst());
        if (c6 == null) {
            return false;
        }
        c6.run();
        return true;
    }

    public void E(long j, I i5) {
        RunnableC0768w.f6649b0.J(j, i5);
    }

    public abstract void shutdown();

    public final void z(boolean z2) {
        long j = this.f6574U - (z2 ? 4294967296L : 1L);
        this.f6574U = j;
        if (j <= 0 && this.f6575V) {
            shutdown();
        }
    }
}
