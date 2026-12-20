package x2;

/* loaded from: classes.dex */
class t0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final e3.b f36016h;

    /* renamed from: i, reason: collision with root package name */
    private final String f36017i;

    /* renamed from: j, reason: collision with root package name */
    private final String f36018j;

    public t0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f36016h = f.a(aVar);
        this.f36017i = aVar.k("@assignControl");
        this.f36018j = aVar.k("@assignProperty");
    }

    public static boolean L(e3.a aVar) {
        return f.d(aVar, "@assignVariable", "@assignControl", "@assignProperty");
    }

    @Override // x2.b
    public boolean d() {
        com.genexus.android.core.controls.b1 i10;
        if (!x3.v.d(this.f36017i) || !x3.v.d(this.f36018j) || this.f36016h == null || (i10 = i(this.f36017i)) == null) {
            return true;
        }
        E(this.f36016h, com.genexus.android.layout.c.e(y3.a0.d(this), i10, this.f36018j));
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
