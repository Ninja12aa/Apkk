package fe;

/* loaded from: classes3.dex */
class p implements z {

    /* renamed from: b, reason: collision with root package name */
    private z f28005b;

    /* renamed from: a, reason: collision with root package name */
    private z f28004a = new b0();

    /* renamed from: c, reason: collision with root package name */
    private z f28006c = new a0();

    /* renamed from: d, reason: collision with root package name */
    private z f28007d = new a(this);

    public p(z zVar) {
        this.f28005b = zVar;
    }

    private g0 b(Class cls) {
        return (cls.isArray() ? this.f28007d : cls.isPrimitive() ? this.f28004a : this.f28006c).a(cls);
    }

    @Override // fe.z
    public g0 a(Class cls) {
        g0 a10 = this.f28005b.a(cls);
        return a10 != null ? a10 : b(cls);
    }
}
