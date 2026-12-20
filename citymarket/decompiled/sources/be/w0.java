package be;

/* loaded from: classes3.dex */
class w0 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5649a = new ge.c();

    /* renamed from: b, reason: collision with root package name */
    private final ee.i f5650b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f5651c;

    public w0(d0 d0Var, l3 l3Var) {
        this.f5650b = l3Var.f();
        this.f5651c = d0Var.getType();
    }

    private v0 b(String str) {
        j2 j2Var = new j2(str, new l(this.f5651c), this.f5650b);
        ge.a aVar = this.f5649a;
        if (aVar != null) {
            aVar.b(str, j2Var);
        }
        return j2Var;
    }

    public v0 a(String str) {
        v0 v0Var = (v0) this.f5649a.a(str);
        return v0Var == null ? b(str) : v0Var;
    }
}
