package r1;

/* loaded from: classes.dex */
public class k implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33258a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.m f33259b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.m f33260c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.b f33261d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f33262e;

    public k(String str, q1.m mVar, q1.m mVar2, q1.b bVar, boolean z10) {
        this.f33258a = str;
        this.f33259b = mVar;
        this.f33260c = mVar2;
        this.f33261d = bVar;
        this.f33262e = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.o(oVar, bVar, this);
    }

    public q1.b b() {
        return this.f33261d;
    }

    public String c() {
        return this.f33258a;
    }

    public q1.m d() {
        return this.f33259b;
    }

    public q1.m e() {
        return this.f33260c;
    }

    public boolean f() {
        return this.f33262e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f33259b + ", size=" + this.f33260c + '}';
    }
}
