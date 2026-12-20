package ia;

/* loaded from: classes3.dex */
final class s1 extends z1 {

    /* renamed from: c, reason: collision with root package name */
    private final r9.d f29438c;

    public s1(r9.g gVar, z9.p pVar) {
        super(gVar, false);
        r9.d a10;
        a10 = s9.c.a(pVar, this, this);
        this.f29438c = a10;
    }

    @Override // ia.q1
    protected void o0() {
        la.a.b(this.f29438c, this);
    }
}
