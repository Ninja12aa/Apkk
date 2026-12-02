package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591k extends W implements InterfaceC0590j {

    /* renamed from: e, reason: collision with root package name */
    public final a0 f3799e;

    public C0591k(a0 a0Var) {
        this.f3799e = a0Var;
    }

    @Override // P5.InterfaceC0590j
    public final boolean c(Throwable th) {
        return j().r(th);
    }

    @Override // P5.W
    public final boolean k() {
        return true;
    }

    @Override // P5.W
    public final void l(Throwable th) {
        this.f3799e.l(j());
    }
}
