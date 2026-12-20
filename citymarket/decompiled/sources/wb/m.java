package wb;

/* loaded from: classes3.dex */
public class m implements lc.g {

    /* renamed from: a, reason: collision with root package name */
    String f35730a = null;

    /* renamed from: b, reason: collision with root package name */
    String f35731b = null;

    /* renamed from: c, reason: collision with root package name */
    public ic.c f35732c = null;

    /* renamed from: d, reason: collision with root package name */
    short f35733d = 0;

    /* renamed from: e, reason: collision with root package name */
    short f35734e = 0;

    /* renamed from: f, reason: collision with root package name */
    p f35735f = null;

    /* renamed from: g, reason: collision with root package name */
    lc.q f35736g = null;

    /* renamed from: h, reason: collision with root package name */
    org.apache.xerces.impl.dv.h f35737h = null;

    /* renamed from: i, reason: collision with root package name */
    private lc.n f35738i = null;

    @Override // lc.p
    public String getName() {
        return this.f35730a;
    }

    @Override // lc.p
    public String i() {
        return this.f35731b;
    }

    public lc.q j() {
        lc.q qVar = this.f35736g;
        return qVar != null ? qVar : bc.f.f5314c;
    }

    public short k() {
        return this.f35733d;
    }

    public lc.n l() {
        return this.f35738i;
    }

    public lc.s m() {
        return null;
    }

    public org.apache.xerces.impl.dv.h n() {
        return this.f35737h;
    }

    void o(lc.n nVar) {
        this.f35738i = nVar;
    }

    public void p(String str, String str2, org.apache.xerces.impl.dv.k kVar, short s10, short s11, org.apache.xerces.impl.dv.h hVar, p pVar, lc.q qVar) {
        this.f35730a = str;
        this.f35731b = str2;
        this.f35733d = s10;
        this.f35734e = s11;
        this.f35737h = hVar;
        this.f35735f = pVar;
        this.f35736g = qVar;
    }
}
