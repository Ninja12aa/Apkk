package r1;

/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33192a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.m f33193b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.f f33194c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f33195d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f33196e;

    public b(String str, q1.m mVar, q1.f fVar, boolean z10, boolean z11) {
        this.f33192a = str;
        this.f33193b = mVar;
        this.f33194c = fVar;
        this.f33195d = z10;
        this.f33196e = z11;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.f(oVar, bVar, this);
    }

    public String b() {
        return this.f33192a;
    }

    public q1.m c() {
        return this.f33193b;
    }

    public q1.f d() {
        return this.f33194c;
    }

    public boolean e() {
        return this.f33196e;
    }

    public boolean f() {
        return this.f33195d;
    }
}
