package r1;

import android.graphics.Path;

/* loaded from: classes.dex */
public class o implements c {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f33273a;

    /* renamed from: b, reason: collision with root package name */
    private final Path.FillType f33274b;

    /* renamed from: c, reason: collision with root package name */
    private final String f33275c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.a f33276d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.d f33277e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f33278f;

    public o(String str, boolean z10, Path.FillType fillType, q1.a aVar, q1.d dVar, boolean z11) {
        this.f33275c = str;
        this.f33273a = z10;
        this.f33274b = fillType;
        this.f33276d = aVar;
        this.f33277e = dVar;
        this.f33278f = z11;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.g(oVar, bVar, this);
    }

    public q1.a b() {
        return this.f33276d;
    }

    public Path.FillType c() {
        return this.f33274b;
    }

    public String d() {
        return this.f33275c;
    }

    public q1.d e() {
        return this.f33277e;
    }

    public boolean f() {
        return this.f33278f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f33273a + '}';
    }
}
