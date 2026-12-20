package ob;

import com.fasterxml.jackson.core.JsonFactory;
import hc.s;
import hc.u;
import hc.x;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class d extends i {
    private final ic.j A0 = new ic.j();
    private final x B0 = new x();
    private final x C0 = new x();
    private final x D0 = new x();

    /* JADX WARN: Removed duplicated region for block: B:31:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0220 A[ADDED_TO_REGION, SYNTHETIC] */
    @Override // ob.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean C(ic.j jVar, ic.j jVar2, String str, boolean z10, String str2) {
        int i10;
        char c10;
        x xVar;
        int k10 = this.f32369h.k();
        if (k10 != 39 && k10 != 34) {
            A("OpenQuoteExpected", new Object[]{str2, str});
        }
        this.f32369h.n();
        int i11 = this.f32370i;
        int q10 = this.f32369h.q(k10, jVar);
        if (q10 == k10) {
            i10 = t(jVar);
            if (i10 == -1) {
                jVar2.d(jVar);
                if (this.f32369h.n() != k10) {
                    A("CloseQuoteExpected", new Object[]{str2, str});
                }
                return true;
            }
        } else {
            i10 = 0;
        }
        this.C0.a();
        this.C0.g(jVar);
        z(jVar, i10);
        if (q10 != k10) {
            this.f32372k = true;
            this.B0.a();
            while (true) {
                this.B0.g(jVar);
                if (q10 == 38) {
                    this.f32369h.z(38);
                    if (i11 == this.f32370i) {
                        this.C0.f('&');
                    }
                    if (this.f32369h.z(35)) {
                        if (i11 == this.f32370i) {
                            this.C0.f('#');
                        }
                        D(this.B0, this.C0);
                    } else {
                        String s10 = this.f32369h.s();
                        if (s10 == null) {
                            A("NameRequiredInReference", null);
                        } else if (i11 == this.f32370i) {
                            this.C0.h(s10);
                        }
                        if (!this.f32369h.z(59)) {
                            A("SemicolonRequiredInReference", new Object[]{s10});
                        } else if (i11 == this.f32370i) {
                            this.C0.f(';');
                        }
                        if (s10 == q.f32357u) {
                            this.B0.f('&');
                        } else if (s10 == q.f32361y) {
                            this.B0.f('\'');
                        } else if (s10 == q.f32358v) {
                            this.B0.f('<');
                        } else if (s10 == q.f32359w) {
                            this.B0.f('>');
                        } else if (s10 == q.f32360x) {
                            this.B0.f(JsonFactory.DEFAULT_QUOTE_CHAR);
                        } else if (this.f32368g.J(s10)) {
                            A("ReferenceToExternalEntity", new Object[]{s10});
                        } else {
                            if (!this.f32368g.H(s10)) {
                                if (!z10) {
                                    A("EntityNotDeclared", new Object[]{s10});
                                } else if (this.f32362a) {
                                    this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EntityNotDeclared", new Object[]{s10}, (short) 1);
                                }
                            }
                            this.f32368g.X(s10, true);
                        }
                    }
                } else if (q10 == 60) {
                    A("LessthanInAttValue", new Object[]{str2, str});
                    this.f32369h.n();
                    if (i11 == this.f32370i) {
                        this.C0.f((char) q10);
                    }
                } else if (q10 == 37 || q10 == 93) {
                    this.f32369h.n();
                    c10 = (char) q10;
                    this.B0.f(c10);
                    if (i11 == this.f32370i) {
                        xVar = this.C0;
                        xVar.f(c10);
                    }
                    q10 = this.f32369h.q(k10, jVar);
                    if (i11 == this.f32370i) {
                        this.C0.g(jVar);
                    }
                    y(jVar);
                    if (q10 == k10 && i11 == this.f32370i) {
                        break;
                    }
                } else {
                    if (q10 == 10 || q10 == 13 || q10 == 133 || q10 == 8232) {
                        this.f32369h.n();
                        this.B0.f(PolyshapeWriter.KEY_SEPERATOR);
                        if (i11 == this.f32370i) {
                            this.C0.f('\n');
                        }
                    } else {
                        int i12 = -1;
                        if (q10 != -1) {
                            if (u.c(q10)) {
                                this.D0.a();
                                if (O(this.D0)) {
                                    this.B0.g(this.D0);
                                    if (i11 == this.f32370i) {
                                        this.C0.g(this.D0);
                                    }
                                }
                            } else {
                                i12 = -1;
                            }
                        }
                        if (q10 != i12 && s(q10)) {
                            A("InvalidCharInAttValue", new Object[]{str2, str, Integer.toString(q10, 16)});
                            this.f32369h.n();
                            if (i11 == this.f32370i) {
                                xVar = this.C0;
                                c10 = (char) q10;
                                xVar.f(c10);
                            }
                        }
                    }
                    q10 = this.f32369h.q(k10, jVar);
                    if (i11 == this.f32370i) {
                    }
                    y(jVar);
                    if (q10 == k10) {
                    }
                }
                q10 = this.f32369h.q(k10, jVar);
                if (i11 == this.f32370i) {
                }
                y(jVar);
                if (q10 == k10) {
                }
            }
            this.B0.g(jVar);
            jVar.d(this.B0);
            this.f32372k = false;
        }
        jVar2.d(this.C0);
        if (this.f32369h.n() != k10) {
            A("CloseQuoteExpected", new Object[]{str2, str});
        }
        return jVar2.c(jVar.f29472a, jVar.f29473b, jVar.f29474c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r9.B0.f(org.locationtech.spatial4j.io.PolyshapeWriter.KEY_SEPERATOR);
        r4 = true;
     */
    @Override // ob.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean L(ic.j jVar) {
        String str;
        int n10 = this.f32369h.n();
        if (n10 == 39 || n10 == 34) {
            this.B0.a();
            boolean z10 = true;
            boolean z11 = true;
            while (true) {
                int n11 = this.f32369h.n();
                if (n11 != 32 && n11 != 10 && n11 != 13 && n11 != 133 && n11 != 8232) {
                    if (n11 == n10) {
                        if (z10) {
                            this.B0.f29474c--;
                        }
                        jVar.d(this.B0);
                        return z11;
                    }
                    if (u.k(n11)) {
                        this.B0.f((char) n11);
                        z10 = false;
                    } else {
                        if (n11 == -1) {
                            str = "PublicIDUnterminated";
                            break;
                        }
                        A("InvalidCharInPublicID", new Object[]{Integer.toHexString(n11)});
                        z11 = false;
                    }
                }
            }
        } else {
            str = "QuoteRequiredInPublicID";
        }
        A(str, null);
        return false;
    }

    @Override // ob.q
    protected boolean Q(String str) {
        return str.equals("1.1") || str.equals("1.0");
    }

    @Override // ob.h
    protected int Z() {
        ic.j jVar = this.A0;
        int o10 = this.f32369h.o(jVar);
        if (o10 == 13 || o10 == 133 || o10 == 8232) {
            this.f32369h.n();
            this.B0.a();
            this.B0.g(this.A0);
            this.B0.f((char) o10);
            jVar = this.B0;
            o10 = -1;
        }
        ic.g gVar = this.f32206z;
        if (gVar != null && jVar.f29474c > 0) {
            gVar.Q(jVar, null);
        }
        if (o10 != 93 || this.A0.f29474c != 0) {
            return o10;
        }
        this.B0.a();
        this.B0.f((char) this.f32369h.n());
        this.D = true;
        if (this.f32369h.z(93)) {
            do {
                this.B0.f(']');
            } while (this.f32369h.z(93));
            if (this.f32369h.z(62)) {
                A("CDEndInContent", null);
            }
        }
        ic.g gVar2 = this.f32206z;
        if (gVar2 != null) {
            x xVar = this.B0;
            if (xVar.f29474c != 0) {
                gVar2.Q(xVar, null);
            }
        }
        this.D = false;
        return -1;
    }

    @Override // ob.q
    protected String g() {
        return "VersionNotSupported11";
    }

    @Override // ob.q
    protected boolean o(int i10) {
        return s.c(i10);
    }

    @Override // ob.q
    protected boolean s(int i10) {
        return !s.k(i10);
    }

    @Override // ob.q
    protected int t(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            if (u.l(jVar.f29472a[i10])) {
                return i10 - jVar.f29473b;
            }
            i10++;
        }
        return -1;
    }

    @Override // ob.q
    protected boolean u(int i10) {
        return s.d(i10);
    }

    @Override // ob.q
    protected boolean v(int i10) {
        return s.f(i10);
    }

    @Override // ob.q
    protected boolean w(int i10) {
        return s.h(i10);
    }

    @Override // ob.q
    protected boolean x(int i10) {
        return s.g(i10);
    }

    @Override // ob.q
    protected void y(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            if (u.l(jVar.f29472a[i10])) {
                jVar.f29472a[i10] = PolyshapeWriter.KEY_SEPERATOR;
            }
            i10++;
        }
    }

    @Override // ob.q
    protected void z(ic.j jVar, int i10) {
        int i11 = jVar.f29473b;
        int i12 = jVar.f29474c + i11;
        for (int i13 = i11 + i10; i13 < i12; i13++) {
            if (u.l(jVar.f29472a[i13])) {
                jVar.f29472a[i13] = PolyshapeWriter.KEY_SEPERATOR;
            }
        }
    }
}
