package r1;

/* loaded from: classes.dex */
public class j implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33243a;

    /* renamed from: b, reason: collision with root package name */
    private final a f33244b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.b f33245c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.m f33246d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.b f33247e;

    /* renamed from: f, reason: collision with root package name */
    private final q1.b f33248f;

    /* renamed from: g, reason: collision with root package name */
    private final q1.b f33249g;

    /* renamed from: h, reason: collision with root package name */
    private final q1.b f33250h;

    /* renamed from: i, reason: collision with root package name */
    private final q1.b f33251i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f33252j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f33253k;

    public enum a {
        STAR(1),
        POLYGON(2);


        /* renamed from: a, reason: collision with root package name */
        private final int f33257a;

        a(int i10) {
            this.f33257a = i10;
        }

        public static a b(int i10) {
            for (a aVar : values()) {
                if (aVar.f33257a == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public j(String str, a aVar, q1.b bVar, q1.m mVar, q1.b bVar2, q1.b bVar3, q1.b bVar4, q1.b bVar5, q1.b bVar6, boolean z10, boolean z11) {
        this.f33243a = str;
        this.f33244b = aVar;
        this.f33245c = bVar;
        this.f33246d = mVar;
        this.f33247e = bVar2;
        this.f33248f = bVar3;
        this.f33249g = bVar4;
        this.f33250h = bVar5;
        this.f33251i = bVar6;
        this.f33252j = z10;
        this.f33253k = z11;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        return new m1.n(oVar, bVar, this);
    }

    public q1.b b() {
        return this.f33248f;
    }

    public q1.b c() {
        return this.f33250h;
    }

    public String d() {
        return this.f33243a;
    }

    public q1.b e() {
        return this.f33249g;
    }

    public q1.b f() {
        return this.f33251i;
    }

    public q1.b g() {
        return this.f33245c;
    }

    public q1.m h() {
        return this.f33246d;
    }

    public q1.b i() {
        return this.f33247e;
    }

    public a j() {
        return this.f33244b;
    }

    public boolean k() {
        return this.f33252j;
    }

    public boolean l() {
        return this.f33253k;
    }
}
