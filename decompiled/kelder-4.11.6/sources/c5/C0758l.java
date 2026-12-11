package c5;

/* renamed from: c5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758l extends Y implements InterfaceC0757k {

    /* renamed from: W, reason: collision with root package name */
    public final c0 f6618W;

    public C0758l(c0 c0Var) {
        this.f6618W = c0Var;
    }

    @Override // c5.InterfaceC0757k
    public final boolean b(Throwable th) {
        return i().v(th);
    }

    @Override // c5.Y
    public final boolean j() {
        return true;
    }

    @Override // c5.Y
    public final void k(Throwable th) {
        this.f6618W.o(i());
    }
}
