package wb;

/* loaded from: classes3.dex */
public class r extends hc.w implements jc.e {

    /* renamed from: f, reason: collision with root package name */
    protected short f35769f;

    /* renamed from: g, reason: collision with root package name */
    protected String[] f35770g;

    /* renamed from: h, reason: collision with root package name */
    protected ic.c f35771h;

    /* renamed from: i, reason: collision with root package name */
    protected ic.c f35772i;

    /* renamed from: j, reason: collision with root package name */
    protected ic.d f35773j;

    @Override // jc.c
    public String b() {
        return "http://www.w3.org/2001/XMLSchema";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof jc.e)) {
            return false;
        }
        String str = this.f28835e;
        String f10 = ((jc.e) obj).f();
        return str != null ? str.equals(f10) : f10 == null;
    }

    @Override // jc.e
    public String f() {
        return this.f28835e;
    }

    @Override // hc.w
    public int hashCode() {
        String str = this.f28835e;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public boolean o() {
        short s10 = this.f35769f;
        return s10 == 6 || s10 == 5 || s10 == 4 || s10 == 7;
    }

    public short p() {
        return this.f35769f;
    }

    public String[] q() {
        return this.f35770g;
    }

    public r r() {
        r rVar = new r();
        rVar.f35773j = this.f35773j;
        rVar.f28833c = this.f28833c;
        rVar.f35769f = this.f35769f;
        rVar.f35772i = this.f35772i;
        rVar.f28834d = this.f28834d;
        rVar.f28832b = this.f28832b;
        rVar.f35770g = this.f35770g;
        rVar.f28831a = this.f28831a;
        rVar.f28835e = this.f28835e;
        rVar.f35771h = this.f35771h;
        return rVar;
    }

    public void s() {
        super.j();
        this.f35769f = (short) -1;
        this.f35770g = null;
        this.f35771h = null;
        this.f35772i = null;
        this.f35773j = null;
    }

    public void t(short s10) {
        this.f35769f = s10;
    }

    public void u(String[] strArr) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        this.f35770g = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, length);
    }

    public void w(String str) {
        this.f28835e = str;
    }
}
