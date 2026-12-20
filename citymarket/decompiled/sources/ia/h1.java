package ia;

/* loaded from: classes3.dex */
final class h1 extends j {

    /* renamed from: a, reason: collision with root package name */
    private final z9.l f29395a;

    public h1(z9.l lVar) {
        this.f29395a = lVar;
    }

    @Override // ia.k
    public void a(Throwable th) {
        this.f29395a.j(th);
    }

    @Override // z9.l
    public /* bridge */ /* synthetic */ Object j(Object obj) {
        a((Throwable) obj);
        return n9.u.f31761a;
    }

    public String toString() {
        return "InvokeOnCancel[" + l0.a(this.f29395a) + '@' + l0.b(this) + ']';
    }
}
