package ia;

/* loaded from: classes3.dex */
final class v0 extends j {

    /* renamed from: a, reason: collision with root package name */
    private final u0 f29443a;

    public v0(u0 u0Var) {
        this.f29443a = u0Var;
    }

    @Override // ia.k
    public void a(Throwable th) {
        this.f29443a.a();
    }

    @Override // z9.l
    public /* bridge */ /* synthetic */ Object j(Object obj) {
        a((Throwable) obj);
        return n9.u.f31761a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f29443a + ']';
    }
}
