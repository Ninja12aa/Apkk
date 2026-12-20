package r1;

/* loaded from: classes.dex */
public class l implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33263a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.b f33264b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.b f33265c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.l f33266d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f33267e;

    public l(String str, q1.b bVar, q1.b bVar2, q1.l lVar, boolean z10) {
        this.f33263a = str;
        this.f33264b = bVar;
        this.f33265c = bVar2;
        this.f33266d = lVar;
        this.f33267e = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.p(oVar, bVar, this);
    }

    public q1.b b() {
        return this.f33264b;
    }

    public String c() {
        return this.f33263a;
    }

    public q1.b d() {
        return this.f33265c;
    }

    public q1.l e() {
        return this.f33266d;
    }

    public boolean f() {
        return this.f33267e;
    }
}
