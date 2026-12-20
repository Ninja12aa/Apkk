package c2;

import com.artech.base.synchronization.bc.SdtGxPendingEvent;
import h2.g;
import h2.o0;
import h2.u0;
import java.util.Date;
import java.util.UUID;
import m6.f;
import m6.n;
import s6.e;
import s6.l;

/* loaded from: classes.dex */
public final class b extends r6.a implements o0 {
    private SdtGxPendingEvent A;
    private n B;
    private UUID[] C;
    private Date[] D;
    private String[] E;
    private short[] F;
    private String[] G;
    private short[] H;
    private String[] I;
    private String[] J;
    private String[] K;
    private UUID[] L;
    private UUID[] M;
    private Date[] N;
    private String[] O;
    private short[] P;
    private String[] Q;
    private short[] R;
    private String[] S;
    private String[] T;
    private String[] U;
    private UUID[] V;
    private Date[] W;
    private String[] X;
    private short[] Y;
    private String[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private short[] f5708a0;

    /* renamed from: b0, reason: collision with root package name */
    private String[] f5709b0;

    /* renamed from: c0, reason: collision with root package name */
    private String[] f5710c0;

    /* renamed from: d0, reason: collision with root package name */
    private String[] f5711d0;

    /* renamed from: e0, reason: collision with root package name */
    private UUID[] f5712e0;

    /* renamed from: f, reason: collision with root package name */
    private short f5713f;

    /* renamed from: f0, reason: collision with root package name */
    private Date[] f5714f0;

    /* renamed from: g, reason: collision with root package name */
    private short f5715g;

    /* renamed from: g0, reason: collision with root package name */
    private String[] f5716g0;

    /* renamed from: h, reason: collision with root package name */
    private short f5717h;

    /* renamed from: h0, reason: collision with root package name */
    private short[] f5718h0;

    /* renamed from: i, reason: collision with root package name */
    private short f5719i;

    /* renamed from: i0, reason: collision with root package name */
    private String[] f5720i0;

    /* renamed from: j, reason: collision with root package name */
    private short f5721j;

    /* renamed from: j0, reason: collision with root package name */
    private short[] f5722j0;

    /* renamed from: k, reason: collision with root package name */
    private short f5723k;

    /* renamed from: k0, reason: collision with root package name */
    private String[] f5724k0;

    /* renamed from: l, reason: collision with root package name */
    private int f5725l;

    /* renamed from: l0, reason: collision with root package name */
    private String[] f5726l0;

    /* renamed from: m, reason: collision with root package name */
    private String f5727m;

    /* renamed from: m0, reason: collision with root package name */
    private String[] f5728m0;

    /* renamed from: n, reason: collision with root package name */
    private String f5729n;

    /* renamed from: n0, reason: collision with root package name */
    private UUID[] f5730n0;

    /* renamed from: o, reason: collision with root package name */
    private Date f5731o;

    /* renamed from: o0, reason: collision with root package name */
    private Date[] f5732o0;

    /* renamed from: p, reason: collision with root package name */
    private Date f5733p;

    /* renamed from: p0, reason: collision with root package name */
    private String[] f5734p0;

    /* renamed from: q, reason: collision with root package name */
    private String f5735q;

    /* renamed from: q0, reason: collision with root package name */
    private short[] f5736q0;

    /* renamed from: r, reason: collision with root package name */
    private String f5737r;

    /* renamed from: r0, reason: collision with root package name */
    private String[] f5738r0;

    /* renamed from: s, reason: collision with root package name */
    private String f5739s;

    /* renamed from: s0, reason: collision with root package name */
    private short[] f5740s0;

    /* renamed from: t, reason: collision with root package name */
    private String f5741t;

    /* renamed from: t0, reason: collision with root package name */
    private String[] f5742t0;

    /* renamed from: u, reason: collision with root package name */
    private String f5743u;

    /* renamed from: u0, reason: collision with root package name */
    private String[] f5744u0;

    /* renamed from: v, reason: collision with root package name */
    private String f5745v;

    /* renamed from: v0, reason: collision with root package name */
    private String[] f5746v0;

    /* renamed from: w, reason: collision with root package name */
    private UUID f5747w;

    /* renamed from: x, reason: collision with root package name */
    private UUID f5748x;

    /* renamed from: y, reason: collision with root package name */
    private l f5749y;

    /* renamed from: z, reason: collision with root package name */
    private l f5750z;

    public b(int i10, u0 u0Var) {
        super(i10, u0Var);
    }

    public void A() {
    }

    public void B() {
        this.f5727m = "DLT";
        w();
        if (this.f5713f == 0) {
            y();
        }
        if (this.f5713f == 0) {
            J();
            q();
            t();
            this.B.f(7, new Object[]{this.f5748x});
            this.f33441b.f33927q.o(this.f33442c.getMessages().b("GXM_sucdeleted"), 0, "", true);
        }
        this.f5729n = this.f5727m;
        this.f5727m = "DLT";
        C();
        this.f5727m = this.f5729n;
    }

    public void C() {
        if (g.t2(this.f5727m, "INS") != 0) {
            this.B.c(4);
        }
        if (this.f5713f == 0) {
            s();
        }
        if (this.f5713f == 0) {
            this.f5725l = 1;
        }
    }

    public void D() {
        this.B.f(3, new Object[]{this.f5748x});
        if (this.B.a(3) == 103) {
            this.f33441b.f33927q.q(this.f33442c.getMessages().c("GXM_lock", new Object[]{""}), "RecordIsLocked", 1, "");
            this.f5713f = (short) 1;
            return;
        }
        if (this.B.a(3) != 101) {
            R(5);
            this.f5723k = (short) 1;
            UUID uuid = this.M[0];
            this.f5748x = uuid;
            this.f5733p = this.N[0];
            this.f5745v = this.O[0];
            this.f5717h = this.P[0];
            this.f5735q = this.Q[0];
            this.f5721j = this.R[0];
            this.f5737r = this.S[0];
            this.f5739s = this.T[0];
            this.f5741t = this.U[0];
            this.f5747w = uuid;
            this.f5729n = this.f5727m;
            this.f5727m = "DSP";
            O();
            I();
            if (this.f5713f == 1) {
                this.f5723k = (short) 0;
                G();
            }
        } else {
            this.f5723k = (short) 0;
            G();
            this.f5729n = this.f5727m;
            this.f5727m = "DSP";
            O();
        }
        this.f5727m = this.f5729n;
        this.B.c(3);
    }

    public void E() {
        this.B.f(2, new Object[]{this.f5748x});
        if (this.B.a(2) != 101) {
            this.f5723k = (short) 1;
        } else {
            this.f5723k = (short) 0;
        }
        this.B.c(2);
    }

    public void F() {
        this.f5727m = "";
        this.f5747w = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f5748x = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f5731o = g.V1(g.D1());
        this.f5733p = g.V1(g.D1());
        this.f5743u = "";
        this.f5745v = "";
        this.f5735q = "";
        this.f5737r = "";
        this.f5739s = "";
        this.f5741t = "";
        this.C = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.D = new Date[]{g.D1()};
        this.E = new String[]{""};
        this.F = new short[1];
        this.G = new String[]{""};
        this.H = new short[1];
        this.I = new String[]{""};
        this.J = new String[]{""};
        this.K = new String[]{""};
        this.L = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.M = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.N = new Date[]{g.D1()};
        this.O = new String[]{""};
        this.P = new short[1];
        this.Q = new String[]{""};
        this.R = new short[1];
        this.S = new String[]{""};
        this.T = new String[]{""};
        this.U = new String[]{""};
        this.f5729n = "";
        this.V = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.W = new Date[]{g.D1()};
        this.X = new String[]{""};
        this.Y = new short[1];
        this.Z = new String[]{""};
        this.f5708a0 = new short[1];
        this.f5709b0 = new String[]{""};
        this.f5710c0 = new String[]{""};
        this.f5711d0 = new String[]{""};
        this.f5712e0 = new UUID[]{UUID.fromString("00000000-0000-0000-0000-000000000000")};
        this.f5714f0 = new Date[]{g.D1()};
        this.f5716g0 = new String[]{""};
        this.f5718h0 = new short[1];
        this.f5720i0 = new String[]{""};
        this.f5722j0 = new short[1];
        this.f5724k0 = new String[]{""};
        this.f5726l0 = new String[]{""};
        this.f5728m0 = new String[]{""};
        this.f5749y = new l();
        this.f5750z = new l();
        this.B = new f(this.f33440a, this.f33443d, new c(), new Object[]{new Object[]{this.f5730n0, this.f5732o0, this.f5734p0, this.f5736q0, this.f5738r0, this.f5740s0, this.f5742t0, this.f5744u0, this.f5746v0}, new Object[]{this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K}, new Object[]{this.L}, new Object[]{this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U}, new Object[]{this.V, this.W, this.X, this.Y, this.Z, this.f5708a0, this.f5709b0, this.f5710c0, this.f5711d0}, new Object[0], new Object[0], new Object[0], new Object[]{this.f5712e0, this.f5714f0, this.f5716g0, this.f5718h0, this.f5720i0, this.f5722j0, this.f5724k0, this.f5726l0, this.f5728m0}});
        this.f5747w = UUID.randomUUID();
        P();
    }

    public void G() {
        this.f5733p = g.V1(g.D1());
        this.f5745v = "";
        this.f5717h = (short) 0;
        this.f5735q = "";
        this.f5721j = (short) 0;
        this.f5737r = "";
        this.f5739s = "";
        this.f5741t = "";
    }

    public void H() {
        w();
        if (this.f5713f == 0) {
            x();
        }
        if (this.f5713f == 0) {
            R(0);
            y();
            if (this.f5713f == 0) {
                q();
                u();
                this.B.f(5, new Object[]{this.f5748x, this.f5733p, this.f5745v, Short.valueOf(this.f5717h), this.f5735q, Short.valueOf(this.f5721j), this.f5737r, this.f5739s, this.f5741t});
                if (this.B.a(5) == 1) {
                    this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_noupdate"), "DuplicatePrimaryKey", 1, "");
                    this.f5713f = (short) 1;
                }
                this.f33441b.f33927q.o(this.f33442c.getMessages().b("GXM_sucadded"), 0, "", true);
            } else {
                I();
            }
            C();
        }
        z();
    }

    public void I() {
        this.B.f(1, new Object[]{this.f5748x});
        if (this.B.a(1) != 101) {
            this.f5723k = (short) 1;
            this.f5733p = this.D[0];
            this.f5745v = this.E[0];
            this.f5717h = this.F[0];
            this.f5735q = this.G[0];
            this.f5721j = this.H[0];
            this.f5737r = this.I[0];
            this.f5739s = this.J[0];
            this.f5741t = this.K[0];
            R(-5);
        }
        this.B.c(1);
        K();
    }

    public void J() {
        O();
    }

    public void K() {
    }

    public void L() {
        m(this.A, 1);
    }

    public void M() {
        this.B.c(8);
    }

    public void N() {
        this.B.f(8, new Object[]{this.f5748x});
        this.f5723k = (short) 0;
        if (this.B.a(8) != 101) {
            this.f5723k = (short) 1;
            this.f5748x = this.f5712e0[0];
            this.f5733p = this.f5714f0[0];
            this.f5745v = this.f5716g0[0];
            this.f5717h = this.f5718h0[0];
            this.f5735q = this.f5720i0[0];
            this.f5721j = this.f5722j0[0];
            this.f5737r = this.f5724k0[0];
            this.f5739s = this.f5726l0[0];
            this.f5741t = this.f5728m0[0];
        }
    }

    public void O() {
        if (g.t2(this.f5727m, "INS") == 0 && UUID.fromString("00000000-0000-0000-0000-000000000000").equals(this.f5748x)) {
            this.f5748x = UUID.randomUUID();
        }
        g.t2(this.f5727m, "INS");
    }

    public void P() {
    }

    public void Q() {
        w();
        if (this.f5713f == 0) {
            x();
            y();
            q();
            v();
            this.B.f(6, new Object[]{this.f5733p, this.f5745v, Short.valueOf(this.f5717h), this.f5735q, Short.valueOf(this.f5721j), this.f5737r, this.f5739s, this.f5741t, this.f5748x});
            if (this.B.a(6) == 103) {
                this.f33441b.f33927q.q(this.f33442c.getMessages().c("GXM_lock", new Object[]{"GxPendingEvent"}), "RecordIsLocked", 1, "");
                this.f5713f = (short) 1;
            }
            A();
            if (this.f5713f == 0) {
                D();
                this.f33441b.f33927q.o(this.f33442c.getMessages().b("GXM_sucupdated"), 0, "", true);
            }
            C();
        }
        z();
    }

    public void R(int i10) {
        if (i10 == 5 || i10 == 0) {
            this.f5731o = this.f5733p;
            this.f5743u = this.f5745v;
            this.f5715g = this.f5717h;
            this.f5719i = this.f5721j;
        }
        if (i10 == -5) {
            this.f5747w = this.f5748x;
            this.f5731o = this.f5733p;
            this.f5743u = this.f5745v;
            this.f5715g = this.f5717h;
            this.f5719i = this.f5721j;
        }
    }

    @Override // h2.o0
    public l a() {
        return this.f5750z;
    }

    @Override // h2.o0
    public void c(Object[] objArr) {
        e eVar = this.f33441b;
        this.f5749y = eVar.f33927q;
        eVar.f33927q = this.f5750z;
        this.f5748x = (UUID) k(objArr, 0);
        this.f5713f = (short) 0;
        this.f33441b.f33927q.z();
        G();
        N();
        if (this.f5723k == 0) {
            this.f5727m = "INS";
        } else {
            this.f5727m = "UPD";
            this.f5747w = this.f5748x;
        }
        R(-5);
        K();
        p();
        M();
        if (this.f5723k == 0) {
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_keynfound"), "PrimaryKeyNotFound", 1, "");
            this.f5713f = (short) 1;
        }
        this.f33441b.f33927q = this.f5749y;
    }

    @Override // h2.o0
    public void d() {
        L();
        P();
        G();
        O();
        p();
        this.f5727m = "INS";
    }

    @Override // h2.o0
    public String e() {
        String str = this.A.getgxTv_SdtGxPendingEvent_Mode();
        this.f5727m = str;
        return str;
    }

    @Override // h2.o0
    public boolean f() {
        e eVar = this.f33441b;
        this.f5749y = eVar.f33927q;
        l lVar = this.f5750z;
        eVar.f33927q = lVar;
        this.f5713f = (short) 0;
        lVar.z();
        m(this.A, 0);
        H();
        o(this.A);
        this.f33441b.f33927q = this.f5749y;
        return this.f5713f == 0;
    }

    @Override // h2.o0
    public void g() {
        l lVar;
        String b10;
        e eVar = this.f33441b;
        this.f5749y = eVar.f33927q;
        l lVar2 = this.f5750z;
        eVar.f33927q = lVar2;
        this.f5713f = (short) 0;
        lVar2.z();
        m(this.A, 0);
        E();
        if (this.f5723k != 1) {
            if (g.t2(this.f5727m, "DLT") != 0) {
                if (this.f5748x.equals(this.f5747w)) {
                    if (g.t2(this.f5727m, "UPD") == 0) {
                        this.f33441b.f33927q.m(this.f33442c.getMessages().b("GXM_recdeleted"), 1, "");
                    }
                } else if (g.t2(this.f5727m, "UPD") == 0) {
                    lVar = this.f33441b.f33927q;
                    b10 = this.f33442c.getMessages().b("GXM_getbeforeupd");
                    lVar.q(b10, "DuplicatePrimaryKey", 1, "");
                }
                this.f5727m = "INS";
                H();
                r();
                o(this.A);
                this.f33441b.f33927q = this.f5749y;
            }
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_getbeforeupd"), "CandidateKeyNotFound", 1, "");
        } else if (g.t2(this.f5727m, "INS") == 0) {
            lVar = this.f33441b.f33927q;
            b10 = this.f33442c.getMessages().b("GXM_noupdate");
            lVar.q(b10, "DuplicatePrimaryKey", 1, "");
        } else {
            if (this.f5748x.equals(this.f5747w)) {
                if (g.t2(this.f5727m, "DLT") == 0) {
                    B();
                    r();
                } else {
                    this.f5727m = "UPD";
                    Q();
                }
                r();
                o(this.A);
                this.f33441b.f33927q = this.f5749y;
            }
            this.f5748x = this.f5747w;
            this.f33441b.f33927q.q(this.f33442c.getMessages().b("GXM_getbeforeupd"), "CandidateKeyNotFound", 1, "");
        }
        this.f5713f = (short) 1;
        r();
        o(this.A);
        this.f33441b.f33927q = this.f5749y;
    }

    @Override // h2.o0
    public void h() {
        m(this.A, 1);
    }

    @Override // h2.o0
    public int i() {
        return this.f5713f == 0 ? 0 : 1;
    }

    @Override // h2.o0
    public void j(String str) {
        this.f5727m = str;
        this.A.setgxTv_SdtGxPendingEvent_Mode(str);
    }

    public void m(SdtGxPendingEvent sdtGxPendingEvent, int i10) {
        this.f5727m = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Mode();
        this.f5733p = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventtimestamp();
        this.f5745v = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventbc();
        this.f5717h = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventaction();
        this.f5735q = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventdata();
        this.f5721j = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventstatus();
        this.f5737r = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventerrors();
        this.f5739s = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventextras();
        this.f5741t = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventfiles();
        this.f5748x = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventid();
        this.f5747w = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventid_Z();
        this.f5731o = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z();
        this.f5743u = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventbc_Z();
        this.f5715g = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventaction_Z();
        this.f5719i = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Pendingeventstatus_Z();
        this.f5727m = sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Mode();
    }

    public void n(SdtGxPendingEvent sdtGxPendingEvent, byte b10) {
        SdtGxPendingEvent sdtGxPendingEvent2 = this.A;
        if (sdtGxPendingEvent == sdtGxPendingEvent2) {
            if (g.t2(sdtGxPendingEvent2.getgxTv_SdtGxPendingEvent_Mode(), "") == 0) {
                this.A.setgxTv_SdtGxPendingEvent_Mode("INS");
                return;
            }
            return;
        }
        this.A = sdtGxPendingEvent;
        if (g.t2(sdtGxPendingEvent.getgxTv_SdtGxPendingEvent_Mode(), "") == 0) {
            this.A.setgxTv_SdtGxPendingEvent_Mode("INS");
        }
        if (b10 == 1) {
            o(this.A);
        } else {
            m(this.A, 1);
        }
    }

    public void o(SdtGxPendingEvent sdtGxPendingEvent) {
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Mode(this.f5727m);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(this.f5733p);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventbc(this.f5745v);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventaction(this.f5717h);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventdata(this.f5735q);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus(this.f5721j);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventerrors(this.f5737r);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventextras(this.f5739s);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventfiles(this.f5741t);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventid(this.f5748x);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventid_Z(this.f5747w);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z(this.f5731o);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventbc_Z(this.f5743u);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventaction_Z(this.f5715g);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus_Z(this.f5719i);
        sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Mode(this.f5727m);
    }

    public void p() {
        o(this.A);
    }

    public void q() {
    }

    public void r() {
        if (this.f5725l == 1) {
            this.f5725l = 0;
            P();
            O();
            if (g.t2(this.f5727m, "INS") == 0) {
                this.f5747w = this.f5748x;
                j("UPD");
            }
        }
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
        O();
        short s10 = this.f5717h;
        if (s10 != 1 && s10 != 2 && s10 != 3) {
            this.f33441b.f33927q.q("Field Pending Event Action is out of range", "OutOfRange", 1, "");
            this.f5713f = (short) 1;
        }
        short s11 = this.f5721j;
        if (s11 == 1 || s11 == 2 || s11 == 3 || s11 == 4 || s11 == 5 || s11 == 6 || s11 == 7 || s11 == 51) {
            return;
        }
        this.f33441b.f33927q.q("Field Pending Event Status is out of range", "OutOfRange", 1, "");
        this.f5713f = (short) 1;
    }

    public void y() {
        l lVar;
        String c10;
        String str;
        if (g.t2(this.f5727m, "INS") != 0) {
            this.B.f(4, new Object[]{this.f5748x});
            if (this.B.a(4) == 103) {
                lVar = this.f33441b.f33927q;
                c10 = this.f33442c.getMessages().c("GXM_lock", new Object[]{"GxPendingEvent"});
                str = "RecordIsLocked";
            } else {
                if (this.B.a(4) != 101 && this.f5731o.equals(this.W[0]) && g.t2(this.f5743u, this.X[0]) == 0 && this.f5715g == this.Y[0] && this.f5719i == this.f5708a0[0]) {
                    return;
                }
                lVar = this.f33441b.f33927q;
                c10 = this.f33442c.getMessages().c("GXM_waschg", new Object[]{"GxPendingEvent"});
                str = "RecordWasChanged";
            }
            lVar.q(c10, str, 1, "");
            this.f5713f = (short) 1;
        }
    }

    public void z() {
    }
}
