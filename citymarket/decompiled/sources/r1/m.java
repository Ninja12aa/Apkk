package r1;

/* loaded from: classes.dex */
public class m implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33268a;

    /* renamed from: b, reason: collision with root package name */
    private final q1.m f33269b;

    public m(String str, q1.m mVar) {
        this.f33268a = str;
        this.f33269b = mVar;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.q(oVar, bVar, this);
    }

    public q1.m b() {
        return this.f33269b;
    }

    public String c() {
        return this.f33268a;
    }
}
