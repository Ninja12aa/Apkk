package ld;

/* loaded from: classes3.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    private final w f30644a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30645b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30646c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30647d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30648e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30649f;

    /* renamed from: g, reason: collision with root package name */
    private final nc.n f30650g;

    protected m(nc.n nVar) {
        if (nVar == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f30650g = nVar;
        uc.a a10 = f.a(nVar);
        int h10 = a0.h(a10);
        this.f30645b = h10;
        this.f30646c = 16;
        int ceil = (int) Math.ceil((h10 * 8) / a0.o(16));
        this.f30648e = ceil;
        int floor = ((int) Math.floor(a0.o((16 - 1) * ceil) / a0.o(16))) + 1;
        this.f30649f = floor;
        int i10 = ceil + floor;
        this.f30647d = i10;
        l c10 = l.c(a10.d(), h10, 16, i10);
        this.f30644a = c10;
        if (c10 != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + a10.d());
    }

    protected int a() {
        return this.f30647d;
    }

    public nc.n b() {
        return this.f30650g;
    }

    protected int c() {
        return this.f30645b;
    }

    protected int d() {
        return this.f30646c;
    }
}
