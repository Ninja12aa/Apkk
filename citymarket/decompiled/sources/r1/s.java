package r1;

import m1.u;

/* loaded from: classes.dex */
public class s implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33306a;

    /* renamed from: b, reason: collision with root package name */
    private final a f33307b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.b f33308c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.b f33309d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.b f33310e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f33311f;

    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a b(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public s(String str, a aVar, q1.b bVar, q1.b bVar2, q1.b bVar3, boolean z10) {
        this.f33306a = str;
        this.f33307b = aVar;
        this.f33308c = bVar;
        this.f33309d = bVar2;
        this.f33310e = bVar3;
        this.f33311f = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new u(bVar, this);
    }

    public q1.b b() {
        return this.f33309d;
    }

    public String c() {
        return this.f33306a;
    }

    public q1.b d() {
        return this.f33310e;
    }

    public q1.b e() {
        return this.f33308c;
    }

    public a f() {
        return this.f33307b;
    }

    public boolean g() {
        return this.f33311f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f33308c + ", end: " + this.f33309d + ", offset: " + this.f33310e + "}";
    }
}
