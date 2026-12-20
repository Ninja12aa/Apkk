package e3;

/* loaded from: classes.dex */
public class h extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private String f27129g;

    /* renamed from: h, reason: collision with root package name */
    private String f27130h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f27131i;

    /* renamed from: j, reason: collision with root package name */
    private String f27132j;

    /* renamed from: k, reason: collision with root package name */
    private g0 f27133k;

    /* renamed from: l, reason: collision with root package name */
    private String f27134l = null;

    /* renamed from: m, reason: collision with root package name */
    private int f27135m;

    /* renamed from: n, reason: collision with root package name */
    private Boolean f27136n;

    /* renamed from: o, reason: collision with root package name */
    private String f27137o;

    /* renamed from: p, reason: collision with root package name */
    private r f27138p;

    public h(g0 g0Var) {
        this.f27133k = g0Var;
    }

    public boolean N0() {
        return super.R("AutoNumber");
    }

    public String O0() {
        String str;
        String str2 = this.f27134l;
        if (str2 != null) {
            return str2;
        }
        String b10 = Q0().b();
        this.f27134l = b10;
        if (b10 != null && !b10.equalsIgnoreCase("TextBox")) {
            return this.f27134l;
        }
        if (W()) {
            this.f27134l = "EnumCombo";
            return "EnumCombo";
        }
        String type = getType();
        this.f27134l = "TextBox";
        if (type.equals("int") || type.equals("numeric")) {
            str = "NumericTextBox";
        } else if (type.equals("date") || type.equals("dtime") || type.equals("time") || type.equals("datetime")) {
            str = "DateBox";
        } else {
            if (!type.equalsIgnoreCase("bits") && !type.equalsIgnoreCase("bitmap")) {
                if (type.equalsIgnoreCase("binary") || type.equalsIgnoreCase("binaryfile")) {
                    str = "BinaryBlob";
                }
                return this.f27134l;
            }
            str = "PhotoEditor";
        }
        this.f27134l = str;
        return this.f27134l;
    }

    public h P0() {
        h hVar = new h(e());
        hVar.M0(w0());
        return hVar;
    }

    public r Q0() {
        if (this.f27138p == null) {
            String type = getType();
            g0 e10 = e();
            while (true) {
                if (e10 != null) {
                    if ((e10 instanceof v) && v.O0(e10)) {
                        type = e10.getName();
                        break;
                    }
                    e10 = e10.e();
                } else {
                    break;
                }
            }
            if (type == null) {
                type = "unknown";
            }
            this.f27138p = new r(type);
        }
        return this.f27138p;
    }

    public Object R0() {
        g0 g0Var = this.f27133k;
        if (g0Var != null) {
            return g0Var.v0(d());
        }
        return null;
    }

    public String S0() {
        if (this.f27130h == null) {
            String str = (String) a("JsonName");
            if (!x3.v.d(str)) {
                str = getName();
            }
            this.f27130h = str;
        }
        return this.f27130h;
    }

    public String T0() {
        if (this.f27137o == null) {
            this.f27137o = super.k("InputPicture");
        }
        return this.f27137o;
    }

    public String V0() {
        return this.f27132j;
    }

    public boolean W() {
        if (this.f27136n == null) {
            this.f27136n = Boolean.valueOf(super.R("IsEnumeration"));
        }
        return this.f27136n.booleanValue();
    }

    public int W0() {
        return f3.g.a(super.k("MaximumUploadSize"));
    }

    public boolean X0() {
        return super.R("ReadOnly");
    }

    public boolean Y0() {
        return super.R("Signed");
    }

    public int Z0() {
        return this.f27135m;
    }

    @Override // r3.k, b2.h
    public Object a(String str) {
        g0 g0Var;
        Object a10 = super.a(str);
        return (a10 != null || (g0Var = this.f27133k) == null) ? a10 : g0Var.a(str);
    }

    public g0 a1(Class cls) {
        g0 e10 = e();
        while (e10 != null && !cls.isInstance(e10)) {
            e10 = e10.e();
        }
        if (e10 != null) {
            return (g0) cls.cast(e10);
        }
        return null;
    }

    public boolean b1() {
        return super.R("DescriptionAtt");
    }

    public boolean c1() {
        return super.R("IsKey");
    }

    public boolean d() {
        return this.f27131i;
    }

    public boolean d1() {
        String O0 = O0();
        if (O0 != null) {
            return O0.equals("PhotoEditor") || O0.equals("AudioView") || O0.equals("VideoView") || O0.equals("BinaryBlob");
        }
        return false;
    }

    public g0 e() {
        return this.f27133k;
    }

    public boolean e1() {
        return false;
    }

    public void f1(h hVar) {
        z0().putAll(hVar.z0());
    }

    public void g1(g0 g0Var) {
        this.f27133k = g0Var;
    }

    public String getCaption() {
        return u3.g0.f34463h.d(k("Caption"));
    }

    public int getLength() {
        return super.y("Length");
    }

    public String getName() {
        if (this.f27129g == null) {
            this.f27129g = (String) a("Name");
        }
        return this.f27129g;
    }

    public String getType() {
        g0 g0Var = this.f27133k;
        return g0Var != null ? g0Var.getType() : "";
    }

    public void h1(boolean z10) {
        this.f27131i = z10;
    }

    void i1(String str) {
        this.f27132j = str;
    }

    protected void j1(int i10) {
        this.f27135m = i10;
    }

    public int l() {
        return super.y("Decimals");
    }

    public boolean n(Object obj) {
        g0 g0Var = this.f27133k;
        return g0Var != null ? g0Var.n(obj) : obj == null || obj.toString().length() == 0;
    }

    public void setName(String str) {
        b("Name", str);
        this.f27129g = str;
    }

    public String toString() {
        return getName();
    }
}
