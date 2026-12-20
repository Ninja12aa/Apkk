package pb;

import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class j extends k {
    private static final String[] J = {"http://xml.org/sax/features/validation", "http://apache.org/xml/features/validation/warn-on-duplicate-attdef", "http://apache.org/xml/features/validation/warn-on-undeclared-elemdef", "http://apache.org/xml/features/scanner/notify-char-refs", "http://apache.org/xml/features/standard-uri-conformant", "http://apache.org/xml/features/validation/balance-syntax-trees"};
    private static final String[] K = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/error-handler", "http://apache.org/xml/properties/internal/entity-resolver", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/internal/validator/dtd", "http://apache.org/xml/properties/locale"};
    private boolean D;
    private boolean E;
    protected kc.i F;
    protected ob.g G;
    protected ob.l H;
    protected Locale I;

    public j() {
        this(new hc.q());
    }

    @Override // pb.k, kc.a
    public String[] M() {
        return (String[]) K.clone();
    }

    @Override // pb.k, kc.a
    public String[] N() {
        return (String[]) J.clone();
    }

    @Override // pb.k
    protected void O() {
        super.O();
        this.G.B();
        this.H.P();
        this.f32764f.l(this.H.C());
    }

    protected abstract ob.g P(hc.q qVar, ob.n nVar, ob.l lVar);

    public void Q(Locale locale) {
        this.I = locale;
        this.f32764f.m(locale);
    }

    @Override // pb.k, kc.a
    public void b(String str, Object obj) {
        if (str.equals("http://apache.org/xml/properties/internal/symbol-table")) {
            this.f32763e = (hc.q) obj;
        } else {
            if (!str.equals("http://apache.org/xml/properties/internal/error-reporter")) {
                if (str.equals("http://apache.org/xml/properties/internal/error-handler")) {
                    this.f32764f.b(str, obj);
                    return;
                }
                if (str.equals("http://apache.org/xml/properties/internal/entity-resolver")) {
                    this.F = (kc.i) obj;
                    this.H.b(str, obj);
                } else if (str.equals("http://apache.org/xml/properties/locale")) {
                    Q((Locale) obj);
                    return;
                } else {
                    if (!str.equals("http://apache.org/xml/properties/internal/grammar-pool")) {
                        throw new kc.c((short) 0, str);
                    }
                    this.f32767i = (jc.d) obj;
                    return;
                }
            }
            ob.n nVar = (ob.n) obj;
            this.f32764f = nVar;
            if (nVar.e("http://www.w3.org/TR/1998/REC-xml-19980210") == null) {
                tb.a aVar = new tb.a();
                this.f32764f.g("http://www.w3.org/TR/1998/REC-xml-19980210", aVar);
                this.f32764f.g("http://www.w3.org/TR/1999/REC-xml-names-19990114", aVar);
            }
        }
        this.G.b(str, obj);
        this.H.b(str, obj);
    }

    @Override // pb.k, kc.a
    public void f(String str, boolean z10) {
        if (str.equals("http://xml.org/sax/features/validation")) {
            this.f32759a = z10;
            return;
        }
        if (str.equals("http://apache.org/xml/features/validation/warn-on-duplicate-attdef")) {
            this.f32761c = z10;
            return;
        }
        if (str.equals("http://apache.org/xml/features/validation/warn-on-undeclared-elemdef")) {
            this.f32762d = z10;
            return;
        }
        if (str.equals("http://apache.org/xml/features/scanner/notify-char-refs")) {
            this.G.f(str, z10);
        } else if (str.equals("http://apache.org/xml/features/standard-uri-conformant")) {
            this.D = z10;
        } else {
            if (!str.equals("http://apache.org/xml/features/validation/balance-syntax-trees")) {
                throw new kc.c((short) 0, str);
            }
            this.E = z10;
        }
    }

    public j(hc.q qVar) {
        this(qVar, null);
    }

    public j(hc.q qVar, jc.d dVar) {
        this(qVar, dVar, null, new ob.l());
    }

    j(hc.q qVar, jc.d dVar, ob.n nVar, kc.i iVar) {
        this.D = false;
        this.E = false;
        this.f32763e = qVar;
        this.f32767i = dVar;
        if (nVar == null) {
            nVar = new ob.n();
            nVar.b("http://apache.org/xml/properties/internal/error-handler", new hc.d());
        }
        this.f32764f = nVar;
        if (nVar.e("http://www.w3.org/TR/1998/REC-xml-19980210") == null) {
            tb.a aVar = new tb.a();
            this.f32764f.g("http://www.w3.org/TR/1998/REC-xml-19980210", aVar);
            this.f32764f.g("http://www.w3.org/TR/1999/REC-xml-names-19990114", aVar);
        }
        this.F = iVar;
        if (iVar instanceof ob.l) {
            this.H = (ob.l) iVar;
        } else {
            this.H = new ob.l();
        }
        this.H.b("http://apache.org/xml/properties/internal/error-reporter", nVar);
        ob.g P = P(this.f32763e, this.f32764f, this.H);
        this.G = P;
        P.c(this);
        this.G.d(this);
        O();
    }
}
