package r1;

/* loaded from: classes.dex */
public class q implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33282a;

    /* renamed from: b, reason: collision with root package name */
    private final int f33283b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.h f33284c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f33285d;

    public q(String str, int i10, q1.h hVar, boolean z10) {
        this.f33282a = str;
        this.f33283b = i10;
        this.f33284c = hVar;
        this.f33285d = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.r(oVar, bVar, this);
    }

    public String b() {
        return this.f33282a;
    }

    public q1.h c() {
        return this.f33284c;
    }

    public boolean d() {
        return this.f33285d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f33282a + ", index=" + this.f33283b + '}';
    }
}
