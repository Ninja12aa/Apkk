package d4;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private final s3.a f26154a;

    /* renamed from: b, reason: collision with root package name */
    private final String f26155b;

    /* renamed from: c, reason: collision with root package name */
    private final int f26156c;

    /* renamed from: d, reason: collision with root package name */
    private r3.f f26157d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f26158e;

    /* renamed from: f, reason: collision with root package name */
    private final int f26159f;

    /* renamed from: g, reason: collision with root package name */
    private final String f26160g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f26161h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f26162i = false;

    o(s3.a aVar, String str, int i10, r3.f fVar, boolean z10, int i11, String str2, boolean z11) {
        this.f26154a = aVar;
        this.f26155b = str;
        this.f26156c = i10;
        this.f26157d = fVar;
        this.f26158e = z10;
        this.f26159f = i11;
        this.f26160g = str2;
        this.f26161h = z11;
    }

    public static o a(r3.b bVar, int i10) {
        r3.f fVar = new r3.f(bVar.getDefinition());
        fVar.add(bVar);
        return b(fVar, i10);
    }

    public static o b(r3.f fVar, int i10) {
        return new o(null, "", i10, fVar, false, 0, "", false);
    }

    public static o c(boolean z10) {
        return new o(null, "", 3, new r3.f(), z10, 0, "", false);
    }

    public static o p(o oVar, r3.f fVar) {
        return new o(null, oVar.h(), oVar.i(), fVar, false, 0, "", false);
    }

    public int d() {
        return this.f26157d.size();
    }

    public boolean e() {
        return this.f26161h;
    }

    public r3.f f() {
        return this.f26157d;
    }

    public boolean g() {
        return this.f26162i;
    }

    public String h() {
        return this.f26155b;
    }

    public int i() {
        return this.f26156c;
    }

    public r3.b j() {
        if (this.f26157d.size() != 0) {
            return (r3.b) this.f26157d.get(0);
        }
        return null;
    }

    public int k() {
        return this.f26159f;
    }

    public String l() {
        return this.f26160g;
    }

    public s3.a m() {
        return this.f26154a;
    }

    public boolean n() {
        return this.f26159f != 0;
    }

    public boolean o() {
        return this.f26158e;
    }

    public void q(r3.g gVar) {
        this.f26157d = new r3.f(this.f26157d, gVar);
    }

    public void r(boolean z10) {
        this.f26162i = z10;
    }

    public String toString() {
        return String.format("<DATA Records: %s, Source: %s, More: %s, Status: %s>", Integer.valueOf(this.f26157d.size()), Integer.valueOf(this.f26156c), Boolean.valueOf(this.f26158e), this.f26160g);
    }
}
