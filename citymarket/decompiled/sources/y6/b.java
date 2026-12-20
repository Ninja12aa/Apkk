package y6;

import com.lacomerapp.SdtBACK_TC_PROPIEDAD;
import h2.d0;
import h2.o0;
import h2.u0;
import m6.n;
import s6.l;

/* loaded from: classes3.dex */
public final class b extends r6.a implements o0 {
    private String[] A;
    private String[] B;
    private String[] C;
    private n D;
    private String[] E;
    private String[] F;

    /* renamed from: f, reason: collision with root package name */
    private short f36437f;

    /* renamed from: g, reason: collision with root package name */
    private short f36438g;

    /* renamed from: h, reason: collision with root package name */
    private int f36439h;

    /* renamed from: i, reason: collision with root package name */
    private String f36440i;

    /* renamed from: j, reason: collision with root package name */
    private String f36441j;

    /* renamed from: k, reason: collision with root package name */
    private String f36442k;

    /* renamed from: l, reason: collision with root package name */
    private String f36443l;

    /* renamed from: m, reason: collision with root package name */
    private String f36444m;

    /* renamed from: n, reason: collision with root package name */
    private String f36445n;

    /* renamed from: o, reason: collision with root package name */
    private String f36446o;

    /* renamed from: p, reason: collision with root package name */
    private String f36447p;

    /* renamed from: q, reason: collision with root package name */
    private l f36448q;

    /* renamed from: r, reason: collision with root package name */
    private l f36449r;

    /* renamed from: s, reason: collision with root package name */
    private SdtBACK_TC_PROPIEDAD f36450s;

    /* renamed from: t, reason: collision with root package name */
    private n f36451t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f36452u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f36453v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f36454w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f36455x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f36456y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f36457z;

    public b(int i10, u0 u0Var) {
        super(i10, u0Var);
    }

    public void A() {
    }

    public void B() {
        this.f36440i = "DLT";
        w();
        if (this.f36437f == 0) {
            y();
        }
        if (this.f36437f == 0) {
            M();
            q();
            if (this.f36437f == 0) {
                t();
                if (this.f36437f == 0) {
                    this.f36451t.f(7, new Object[]{this.f36445n});
                    short s10 = this.f36437f;
                    if (s10 != 0) {
                        this.f33441b.f33927q.m(this.f33442c.getMessages().b("GXM_unexp"), 1, "");
                        this.f36437f = (short) 1;
                    } else if (s10 == 0) {
                        this.f36441j = this.f33442c.getMessages().b("GXM_sucdeleted");
                        this.f36442k = "SuccessfullyDeleted";
                    }
                }
            }
        }
        this.f36443l = this.f36440i;
        this.f36440i = "DLT";
        C();
        this.f36440i = this.f36443l;
    }

    public void C() {
        if (!J()) {
            this.f36451t.c(4);
        }
        if (this.f36437f == 0) {
            s();
        }
        if (this.f36437f == 0) {
            this.f36439h = 1;
        }
    }

    public void D() {
        this.f36451t.f(3, new Object[]{this.f36445n});
        if (this.f36451t.a(3) == 103) {
            this.f33441b.f33927q.q(this.f33442c.getMessages().c("GXM_lock", new Object[]{""}), "RecordIsLocked", 1, "");
            this.f36437f = (short) 1;
            return;
        }
        if (this.f36451t.a(3) != 101) {
            V(1);
            this.f36438g = (short) 1;
            String str = this.f36455x[0];
            this.f36445n = str;
            this.f36447p = this.f36456y[0];
            this.f36444m = str;
            this.f36443l = this.f36440i;
            this.f36440i = "DSP";
            S();
            L();
            if (this.f36437f == 1) {
                this.f36438g = (short) 0;
                G();
            }
        } else {
            this.f36438g = (short) 0;
            G();
            this.f36443l = this.f36440i;
            this.f36440i = "DSP";
            S();
        }
        this.f36440i = this.f36443l;
        this.f36451t.c(3);
    }

    public void E() {
        this.f36451t.f(2, new Object[]{this.f36445n});
        if (this.f36451t.a(2) != 101) {
            this.f36438g = (short) 1;
        } else {
            this.f36438g = (short) 0;
        }
        this.f36451t.c(2);
    }

    public void F() {
        this.f36440i = "";
        this.f36441j = "";
        this.f36442k = "";
        this.f36444m = "";
        this.f36445n = "";
        this.f36446o = "";
        this.f36447p = "";
        this.f36452u = new String[]{""};
        this.f36453v = new String[]{""};
        this.f36454w = new String[]{""};
        this.f36455x = new String[]{""};
        this.f36456y = new String[]{""};
        this.f36443l = "";
        this.f36457z = new String[]{""};
        this.A = new String[]{""};
        this.B = new String[]{""};
        this.C = new String[]{""};
        this.f36448q = new l();
        this.f36449r = new l();
        this.D = new m6.f(this.f33440a, this.f33443d, new d(), new Object[0]);
        this.f36451t = new m6.f(this.f33440a, this.f33443d, new c(), new Object[]{new Object[]{this.E, this.F}, new Object[]{this.f36452u, this.f36453v}, new Object[]{this.f36454w}, new Object[]{this.f36455x, this.f36456y}, new Object[]{this.f36457z, this.A}, new Object[0], new Object[0], new Object[0], new Object[]{this.B, this.C}});
        T();
    }

    public void G() {
        this.f36447p = "";
        this.f36446o = "";
    }

    public void H() {
        w();
        if (this.f36437f == 0) {
            x();
        }
        if (this.f36437f == 0) {
            V(0);
            y();
            if (this.f36437f == 0) {
                q();
                if (this.f36437f == 0) {
                    u();
                    if (this.f36437f == 0) {
                        this.f36451t.f(5, new Object[]{this.f36445n, this.f36447p});
                        if (this.f36451t.a(5) == 1) {
                            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_noupdate"), "DuplicatePrimaryKey", 1, "");
                            this.f36437f = (short) 1;
                        }
                        short s10 = this.f36437f;
                        if (s10 == 0 && s10 == 0) {
                            this.f36441j = this.f33442c.getMessages().b("GXM_sucadded");
                            this.f36442k = "SuccessfullyAdded";
                        }
                    } else {
                        this.f33441b.f33927q.m(this.f33442c.getMessages().b("GXM_unexp"), 1, "");
                        this.f36437f = (short) 1;
                    }
                }
            } else {
                L();
            }
            C();
        }
        z();
    }

    public boolean I() {
        return d0.strcmp(this.f36440i, "DLT") == 0;
    }

    public boolean J() {
        return d0.strcmp(this.f36440i, "INS") == 0;
    }

    public boolean K() {
        return d0.strcmp(this.f36440i, "UPD") == 0;
    }

    public void L() {
        this.f36451t.f(1, new Object[]{this.f36445n});
        if (this.f36451t.a(1) != 101) {
            this.f36438g = (short) 1;
            this.f36447p = this.f36453v[0];
            V(-1);
        }
        this.f36451t.c(1);
        N();
    }

    public void M() {
        S();
    }

    public void N() {
    }

    public void O() {
        m(this.f36450s, 1);
    }

    public void P() {
        l lVar;
        String b10;
        E();
        if (this.f36438g != 1) {
            if (!I()) {
                if (d0.strcmp(this.f36445n, this.f36444m) != 0) {
                    if (K()) {
                        lVar = this.f33441b.f33927q;
                        b10 = this.f33442c.getMessages().b("GXM_getbeforeupd");
                        lVar.q(b10, "DuplicatePrimaryKey", 1, "");
                    }
                } else if (d0.strcmp(this.f36440i, "UPD") == 0) {
                    this.f33441b.f33927q.m(this.f33442c.getMessages().b("GXM_recdeleted"), 1, "");
                }
                this.f36440i = "INS";
                H();
                r();
            }
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_getbeforeupd"), "CandidateKeyNotFound", 1, "");
        } else if (J()) {
            lVar = this.f33441b.f33927q;
            b10 = this.f33442c.getMessages().b("GXM_noupdate");
            lVar.q(b10, "DuplicatePrimaryKey", 1, "");
        } else {
            if (d0.strcmp(this.f36445n, this.f36444m) == 0) {
                if (I()) {
                    B();
                    r();
                } else {
                    this.f36440i = "UPD";
                    U();
                }
                r();
            }
            this.f36445n = this.f36444m;
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_getbeforeupd"), "CandidateKeyNotFound", 1, "");
        }
        this.f36437f = (short) 1;
        r();
    }

    public void Q() {
        this.f36451t.c(8);
    }

    public void R() {
        this.f36451t.f(8, new Object[]{this.f36445n});
        this.f36438g = (short) 0;
        if (this.f36451t.a(8) != 101) {
            this.f36438g = (short) 1;
            this.f36445n = this.B[0];
            this.f36447p = this.C[0];
        }
    }

    public void S() {
    }

    public void T() {
    }

    public void U() {
        w();
        if (this.f36437f == 0) {
            x();
        }
        if (this.f36437f == 0) {
            y();
            if (this.f36437f == 0) {
                q();
                if (this.f36437f == 0) {
                    v();
                    if (this.f36437f == 0) {
                        this.f36451t.f(6, new Object[]{this.f36447p, this.f36445n});
                        if (this.f36451t.a(6) == 103) {
                            this.f33441b.f33927q.q(this.f33442c.getMessages().c("GXM_lock", new Object[]{"BACK_TC_PROPIEDAD"}), "RecordIsLocked", 1, "");
                            this.f36437f = (short) 1;
                        }
                        A();
                        short s10 = this.f36437f;
                        if (s10 != 0) {
                            this.f33441b.f33927q.m(this.f33442c.getMessages().b("GXM_unexp"), 1, "");
                            this.f36437f = (short) 1;
                        } else if (s10 == 0) {
                            D();
                            this.f36441j = this.f33442c.getMessages().b("GXM_sucupdated");
                            this.f36442k = "SuccessfullyUpdated";
                        }
                    }
                }
            }
            C();
        }
        z();
    }

    public void V(int i10) {
        if (i10 == 1 || i10 == 0) {
            this.f36446o = this.f36447p;
        }
        if (i10 == -1) {
            this.f36444m = this.f36445n;
            this.f36446o = this.f36447p;
        }
    }

    @Override // h2.o0
    public l a() {
        return this.f36449r;
    }

    @Override // h2.o0
    public void c(Object[] objArr) {
        s6.e eVar = this.f33441b;
        this.f36448q = eVar.f33927q;
        eVar.f33927q = this.f36449r;
        this.f36445n = (String) k(objArr, 0);
        this.f36437f = (short) 0;
        this.f33441b.f33927q.z();
        G();
        R();
        if (this.f36438g == 0) {
            this.f36440i = "INS";
        } else {
            this.f36440i = "UPD";
            this.f36444m = this.f36445n;
        }
        V(-1);
        N();
        p();
        Q();
        if (this.f36438g == 0) {
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_keynfound"), "PrimaryKeyNotFound", 1, "");
            this.f36437f = (short) 1;
        }
        this.f33441b.f33927q = this.f36448q;
    }

    @Override // h2.o0
    public void d() {
        O();
        T();
        G();
        S();
        p();
        this.f36440i = "INS";
    }

    @Override // h2.o0
    public String e() {
        String str = this.f36450s.getgxTv_SdtBACK_TC_PROPIEDAD_Mode();
        this.f36440i = str;
        return str;
    }

    @Override // h2.o0
    public boolean f() {
        s6.e eVar = this.f33441b;
        this.f36448q = eVar.f33927q;
        l lVar = this.f36449r;
        eVar.f33927q = lVar;
        this.f36437f = (short) 0;
        lVar.z();
        m(this.f36450s, 1);
        this.f36440i = "INS";
        H();
        r();
        o(this.f36450s);
        this.f33441b.f33927q = this.f36448q;
        return this.f36437f == 0;
    }

    @Override // h2.o0
    public void g() {
        s6.e eVar = this.f33441b;
        this.f36448q = eVar.f33927q;
        l lVar = this.f36449r;
        eVar.f33927q = lVar;
        this.f36437f = (short) 0;
        lVar.z();
        m(this.f36450s, 1);
        P();
        o(this.f36450s);
        this.f33441b.f33927q = this.f36448q;
    }

    @Override // h2.o0
    public void h() {
        m(this.f36450s, 1);
    }

    @Override // h2.o0
    public int i() {
        return this.f36437f == 0 ? 0 : 1;
    }

    @Override // h2.o0
    public void j(String str) {
        this.f36440i = str;
        this.f36450s.setgxTv_SdtBACK_TC_PROPIEDAD_Mode(str);
    }

    public void m(SdtBACK_TC_PROPIEDAD sdtBACK_TC_PROPIEDAD, int i10) {
        this.f36440i = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Mode();
        this.f36447p = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Valor();
        this.f36445n = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad();
        this.f36444m = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z();
        this.f36446o = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z();
        this.f36440i = sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Mode();
    }

    public void n(SdtBACK_TC_PROPIEDAD sdtBACK_TC_PROPIEDAD, byte b10) {
        SdtBACK_TC_PROPIEDAD sdtBACK_TC_PROPIEDAD2 = this.f36450s;
        if (sdtBACK_TC_PROPIEDAD == sdtBACK_TC_PROPIEDAD2) {
            if (d0.strcmp(sdtBACK_TC_PROPIEDAD2.getgxTv_SdtBACK_TC_PROPIEDAD_Mode(), "") == 0) {
                this.f36450s.setgxTv_SdtBACK_TC_PROPIEDAD_Mode("INS");
                return;
            }
            return;
        }
        this.f36450s = sdtBACK_TC_PROPIEDAD;
        if (d0.strcmp(sdtBACK_TC_PROPIEDAD.getgxTv_SdtBACK_TC_PROPIEDAD_Mode(), "") == 0) {
            this.f36450s.setgxTv_SdtBACK_TC_PROPIEDAD_Mode("INS");
        }
        if (b10 == 1) {
            o(this.f36450s);
        } else {
            m(this.f36450s, 1);
        }
    }

    public void o(SdtBACK_TC_PROPIEDAD sdtBACK_TC_PROPIEDAD) {
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Mode(this.f36440i);
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Valor(this.f36447p);
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad(this.f36445n);
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z(this.f36444m);
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z(this.f36446o);
        sdtBACK_TC_PROPIEDAD.setgxTv_SdtBACK_TC_PROPIEDAD_Mode(this.f36440i);
    }

    public void p() {
        o(this.f36450s);
    }

    public void q() {
    }

    public void r() {
        if (this.f36439h == 1) {
            if (d0.strcmp("", this.f36441j) != 0) {
                this.f33441b.f33927q.s(this.f36441j, this.f36442k, 0, "", true);
            }
            this.f36439h = 0;
            T();
            S();
            if (J()) {
                this.f36444m = this.f36445n;
                j("UPD");
            }
        }
        this.f36441j = "";
    }

    public void s() {
    }

    public void t() {
    }

    public String toString() {
        return "";
    }

    public void u() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
        S();
    }

    public void y() {
        l lVar;
        String c10;
        String str;
        if (J()) {
            return;
        }
        this.f36451t.f(4, new Object[]{this.f36445n});
        if (this.f36451t.a(4) == 103) {
            lVar = this.f33441b.f33927q;
            c10 = this.f33442c.getMessages().c("GXM_lock", new Object[]{"BACK_TC_PROPIEDAD"});
            str = "RecordIsLocked";
        } else {
            if (this.f36451t.a(4) != 101 && d0.strcmp(this.f36446o, this.A[0]) == 0) {
                return;
            }
            lVar = this.f33441b.f33927q;
            c10 = this.f33442c.getMessages().c("GXM_waschg", new Object[]{"BACK_TC_PROPIEDAD"});
            str = "RecordWasChanged";
        }
        lVar.q(c10, str, 1, "");
        this.f36437f = (short) 1;
    }

    public void z() {
    }
}
