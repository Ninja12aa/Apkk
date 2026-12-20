package r1;

import android.graphics.Path;

/* loaded from: classes.dex */
public class e implements c {

    /* renamed from: a, reason: collision with root package name */
    private final g f33199a;

    /* renamed from: b, reason: collision with root package name */
    private final Path.FillType f33200b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.c f33201c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.d f33202d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.f f33203e;

    /* renamed from: f, reason: collision with root package name */
    private final q1.f f33204f;

    /* renamed from: g, reason: collision with root package name */
    private final String f33205g;

    /* renamed from: h, reason: collision with root package name */
    private final q1.b f33206h;

    /* renamed from: i, reason: collision with root package name */
    private final q1.b f33207i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f33208j;

    public e(String str, g gVar, Path.FillType fillType, q1.c cVar, q1.d dVar, q1.f fVar, q1.f fVar2, q1.b bVar, q1.b bVar2, boolean z10) {
        this.f33199a = gVar;
        this.f33200b = fillType;
        this.f33201c = cVar;
        this.f33202d = dVar;
        this.f33203e = fVar;
        this.f33204f = fVar2;
        this.f33205g = str;
        this.f33206h = bVar;
        this.f33207i = bVar2;
        this.f33208j = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.h(oVar, iVar, bVar, this);
    }

    public q1.f b() {
        return this.f33204f;
    }

    public Path.FillType c() {
        return this.f33200b;
    }

    public q1.c d() {
        return this.f33201c;
    }

    public g e() {
        return this.f33199a;
    }

    public String f() {
        return this.f33205g;
    }

    public q1.d g() {
        return this.f33202d;
    }

    public q1.f h() {
        return this.f33203e;
    }

    public boolean i() {
        return this.f33208j;
    }
}
