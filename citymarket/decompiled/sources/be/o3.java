package be;

/* loaded from: classes3.dex */
class o3 implements ce.b {

    /* renamed from: a, reason: collision with root package name */
    private w f5598a;

    /* renamed from: b, reason: collision with root package name */
    private ce.b f5599b;

    public o3(w wVar, ce.b bVar) {
        this.f5598a = wVar;
        this.f5599b = bVar;
    }

    @Override // ce.b
    public String a(String str) {
        Object i10 = this.f5598a.i(str);
        return i10 != null ? i10.toString() : this.f5599b.a(str);
    }
}
