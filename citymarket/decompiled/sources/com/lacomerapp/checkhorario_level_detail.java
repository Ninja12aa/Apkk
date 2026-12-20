package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.common.SdtLog;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public final class checkhorario_level_detail extends y implements b2.g {
    private long A;
    private String A0;
    private h2.p A1;
    private BigDecimal B;
    private String B0;
    private h2.p B1;
    private BigDecimal C;
    private String C0;
    private SdtCheckHorario_Level_DetailSdt[] C1;
    private BigDecimal D;
    private String D0;
    private b2.b D1;
    private BigDecimal E;
    private String E0;
    private b0 E1;
    private String F;
    private String F0;
    private b0 F1;
    private String[] G;
    private String G0;
    private b0 G1;
    private String H;
    private String H0;
    private b0 H1;
    private String I;
    private String I0;
    private h2.p I1;
    private String J;
    private String J0;
    private h2.p[] J1;
    private Date K;
    private String K0;
    private h2.p K1;
    private boolean L;
    private String L0;
    private h2.p[] L1;
    private boolean M;
    private String M0;
    private SdtCheckHorario_Level_DetailSdt M1;
    private boolean N;
    private String N0;
    private boolean O;
    private String O0;
    private boolean P;
    private String P0;
    private boolean Q;
    private String Q0;
    private boolean R;
    private String R0;
    private boolean S;
    private String S0;
    private boolean T;
    private String T0;
    private boolean U;
    private String U0;
    private boolean V;
    private String V0;
    private boolean W;
    private String W0;
    private boolean X;
    private String X0;
    private String Y;
    private String Y0;
    private String Z;
    private String Z0;

    /* renamed from: a0, reason: collision with root package name */
    private String f17381a0;

    /* renamed from: a1, reason: collision with root package name */
    private String f17382a1;

    /* renamed from: b0, reason: collision with root package name */
    private String f17383b0;

    /* renamed from: b1, reason: collision with root package name */
    private String f17384b1;

    /* renamed from: c0, reason: collision with root package name */
    private String f17385c0;

    /* renamed from: c1, reason: collision with root package name */
    private String f17386c1;

    /* renamed from: d0, reason: collision with root package name */
    private String f17387d0;

    /* renamed from: d1, reason: collision with root package name */
    private String f17388d1;

    /* renamed from: e0, reason: collision with root package name */
    private String f17389e0;

    /* renamed from: e1, reason: collision with root package name */
    private String f17390e1;

    /* renamed from: f0, reason: collision with root package name */
    private String f17391f0;

    /* renamed from: f1, reason: collision with root package name */
    private String f17392f1;

    /* renamed from: g0, reason: collision with root package name */
    private String f17393g0;

    /* renamed from: g1, reason: collision with root package name */
    private String f17394g1;

    /* renamed from: h0, reason: collision with root package name */
    private String f17395h0;

    /* renamed from: h1, reason: collision with root package name */
    private String f17396h1;

    /* renamed from: i, reason: collision with root package name */
    private byte f17397i;

    /* renamed from: i0, reason: collision with root package name */
    private String f17398i0;

    /* renamed from: i1, reason: collision with root package name */
    private String f17399i1;

    /* renamed from: j, reason: collision with root package name */
    private byte f17400j;

    /* renamed from: j0, reason: collision with root package name */
    private String f17401j0;

    /* renamed from: j1, reason: collision with root package name */
    private String f17402j1;

    /* renamed from: k, reason: collision with root package name */
    private byte f17403k;

    /* renamed from: k0, reason: collision with root package name */
    private String f17404k0;

    /* renamed from: k1, reason: collision with root package name */
    private String f17405k1;

    /* renamed from: l, reason: collision with root package name */
    private short f17406l;

    /* renamed from: l0, reason: collision with root package name */
    private String f17407l0;

    /* renamed from: l1, reason: collision with root package name */
    private String f17408l1;

    /* renamed from: m, reason: collision with root package name */
    private short[] f17409m;

    /* renamed from: m0, reason: collision with root package name */
    private String f17410m0;

    /* renamed from: m1, reason: collision with root package name */
    private String f17411m1;

    /* renamed from: n, reason: collision with root package name */
    private short f17412n;

    /* renamed from: n0, reason: collision with root package name */
    private String f17413n0;

    /* renamed from: n1, reason: collision with root package name */
    private String f17414n1;

    /* renamed from: o, reason: collision with root package name */
    private short f17415o;

    /* renamed from: o0, reason: collision with root package name */
    private String f17416o0;

    /* renamed from: o1, reason: collision with root package name */
    private String f17417o1;

    /* renamed from: p, reason: collision with root package name */
    private short f17418p;

    /* renamed from: p0, reason: collision with root package name */
    private String f17419p0;

    /* renamed from: p1, reason: collision with root package name */
    private String f17420p1;

    /* renamed from: q, reason: collision with root package name */
    private short f17421q;

    /* renamed from: q0, reason: collision with root package name */
    private String f17422q0;

    /* renamed from: q1, reason: collision with root package name */
    private String f17423q1;

    /* renamed from: r, reason: collision with root package name */
    private short f17424r;

    /* renamed from: r0, reason: collision with root package name */
    private String f17425r0;

    /* renamed from: r1, reason: collision with root package name */
    private String f17426r1;

    /* renamed from: s, reason: collision with root package name */
    private int f17427s;

    /* renamed from: s0, reason: collision with root package name */
    private String f17428s0;

    /* renamed from: s1, reason: collision with root package name */
    private String f17429s1;

    /* renamed from: t, reason: collision with root package name */
    private int f17430t;

    /* renamed from: t0, reason: collision with root package name */
    private String f17431t0;

    /* renamed from: t1, reason: collision with root package name */
    private String f17432t1;

    /* renamed from: u, reason: collision with root package name */
    private int f17433u;

    /* renamed from: u0, reason: collision with root package name */
    private String f17434u0;

    /* renamed from: u1, reason: collision with root package name */
    private String f17435u1;

    /* renamed from: v, reason: collision with root package name */
    private int f17436v;

    /* renamed from: v0, reason: collision with root package name */
    private String f17437v0;

    /* renamed from: v1, reason: collision with root package name */
    private String f17438v1;

    /* renamed from: w, reason: collision with root package name */
    private int f17439w;

    /* renamed from: w0, reason: collision with root package name */
    private String f17440w0;

    /* renamed from: w1, reason: collision with root package name */
    private b2.h f17441w1;

    /* renamed from: x, reason: collision with root package name */
    private int f17442x;

    /* renamed from: x0, reason: collision with root package name */
    private String f17443x0;

    /* renamed from: x1, reason: collision with root package name */
    private b2.h f17444x1;

    /* renamed from: y, reason: collision with root package name */
    private long f17445y;

    /* renamed from: y0, reason: collision with root package name */
    private String f17446y0;

    /* renamed from: y1, reason: collision with root package name */
    private List f17447y1;

    /* renamed from: z, reason: collision with root package name */
    private long f17448z;

    /* renamed from: z0, reason: collision with root package name */
    private String f17449z0;

    /* renamed from: z1, reason: collision with root package name */
    private List f17450z1;

    public checkhorario_level_detail(int i10) {
        super(i10, new u0(checkhorario_level_detail.class), "");
    }

    private void l(String str, long j10, String str2, int i10, String str3, String str4, int i11, SdtCheckHorario_Level_DetailSdt[] sdtCheckHorario_Level_DetailSdtArr) {
        this.Z = str;
        this.f17445y = j10;
        this.f17381a0 = str2;
        this.f17427s = i10;
        this.f17383b0 = str3;
        this.f17385c0 = str4;
        this.f17430t = i11;
        this.C1 = sdtCheckHorario_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtCheckHorario_Level_DetailSdt[] sdtCheckHorario_Level_DetailSdtArr = {new SdtCheckHorario_Level_DetailSdt()};
        k(hVar.k("AutBinW"), d0.lval(hVar.k("ClienteId")), hVar.k("TokenRestric"), (int) d0.lval(hVar.k("idSucursal")), hVar.k("FormatoSeleccionado"), hVar.k("CostoClase"), (int) d0.lval(hVar.k("gxid")), sdtCheckHorario_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "CheckHorario_Level_Detail", null);
        SdtCheckHorario_Level_DetailSdt sdtCheckHorario_Level_DetailSdt = sdtCheckHorario_Level_DetailSdtArr[0];
        if (sdtCheckHorario_Level_DetailSdt != null) {
            sdtCheckHorario_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.Q = false;
        this.I = "TableHorarioTiendaOff";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f17398i0);
        sb2.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb2.append("[\"Tbotonentregatienda\",\"Class\",\"");
        sb2.append(d0.encodeJSON(this.I));
        sb2.append("\"]");
        this.f17398i0 = sb2.toString();
        this.J = "TableHorarioDomicilioOff";
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f17398i0);
        sb3.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb3.append("[\"Tbotonentregadomicilio\",\"Class\",\"");
        sb3.append(d0.encodeJSON(this.J));
        sb3.append("\"]");
        this.f17398i0 = sb3.toString();
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f17398i0);
        sb4.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb4.append("[\"Tseccionsucursal\",\"Visible\",\"False\"]");
        this.f17398i0 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f17398i0);
        sb5.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb5.append("[\"Tsecciondireccion\",\"Visible\",\"False\"]");
        this.f17398i0 = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f17398i0);
        sb6.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb6.append("[\"Tsecciontipoentrega\",\"Visible\",\"False\"]");
        this.f17398i0 = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f17398i0);
        sb7.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb7.append("[\"Tsecciontipoenvio\",\"Visible\",\"False\"]");
        this.f17398i0 = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.f17398i0);
        sb8.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb8.append("[\"Tseccionhorario\",\"Visible\",\"False\"]");
        this.f17398i0 = sb8.toString();
        StringBuilder sb9 = new StringBuilder();
        sb9.append(this.f17398i0);
        sb9.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb9.append("[\"Tseccionhorario1\",\"Visible\",\"False\"]");
        this.f17398i0 = sb9.toString();
        StringBuilder sb10 = new StringBuilder();
        sb10.append(this.f17398i0);
        sb10.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb10.append("[\"Tseccioncomentario\",\"Visible\",\"False\"]");
        this.f17398i0 = sb10.toString();
        StringBuilder sb11 = new StringBuilder();
        sb11.append(this.f17398i0);
        sb11.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb11.append("[\"Tseccionllamada\",\"Visible\",\"False\"]");
        this.f17398i0 = sb11.toString();
        if (this.T && d0.strcmp(this.V0, "D") == 0) {
            this.A = 0L;
            StringBuilder sb12 = new StringBuilder();
            sb12.append(this.f17398i0);
            sb12.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb12.append("[\"Txtcosto\",\"Caption\",\"");
            sb12.append(d0.encodeJSON(""));
            sb12.append("\"]");
            this.f17398i0 = sb12.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(this.f17398i0);
            sb13.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb13.append("[\"Txtcosto1\",\"Caption\",\"");
            sb13.append(d0.encodeJSON(""));
            sb13.append("\"]");
            this.f17398i0 = sb13.toString();
            this.f17393g0 = "";
            StringBuilder sb14 = new StringBuilder();
            sb14.append(this.f17398i0);
            sb14.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb14.append("[\"Tseccionhorario\",\"Visible\",\"False\"]");
            this.f17398i0 = sb14.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(this.f17398i0);
            sb15.append(d0.strcmp(this.f17398i0, "") != 0 ? ", " : "");
            sb15.append("[\"Tseccionhorario1\",\"Visible\",\"False\"]");
            this.f17398i0 = sb15.toString();
        }
    }

    protected void j() {
        this.C1[0] = this.M1;
        h();
        g();
    }

    public void k(String str, long j10, String str2, int i10, String str3, String str4, int i11, SdtCheckHorario_Level_DetailSdt[] sdtCheckHorario_Level_DetailSdtArr) {
        l(str, j10, str2, i10, str3, str4, i11, sdtCheckHorario_Level_DetailSdtArr);
    }

    public void m() {
        this.M1 = new SdtCheckHorario_Level_DetailSdt(this.f28598a, this.f28599b);
        this.F = "";
        this.D1 = b2.a.f5233a.k();
        this.W0 = "";
        this.f17387d0 = "";
        this.X0 = "";
        this.f17389e0 = "";
        this.Y0 = "";
        this.f17391f0 = "";
        this.I1 = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.f28598a);
        this.K1 = new h2.p(SdtSDTHorariosEnv_SDTHorariosEnvItem.class, "SDTHorariosEnvItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17393g0 = "";
        this.f17395h0 = "";
        this.G = new String[1];
        this.f17409m = new short[1];
        this.f17398i0 = "";
        this.f17401j0 = "";
        this.J1 = new h2.p[1];
        this.L1 = new h2.p[1];
        this.B1 = new h2.p(SdtSDTDirCli_SDTDirCliItem.class, "SDTDirCliItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17404k0 = "";
        this.f17407l0 = "";
        this.E1 = new b0(String.class, "internal", "");
        this.A1 = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.F1 = new b0(String.class, "internal", "");
        this.G1 = new b0(String.class, "internal", "");
        this.f17410m0 = "";
        this.H1 = new b0(String.class, "internal", "");
        this.f17413n0 = "";
        this.Z0 = "";
        this.f17416o0 = "";
        this.f17382a1 = "";
        this.f17419p0 = "";
        this.f17384b1 = "";
        this.f17422q0 = "";
        this.f17386c1 = "";
        this.f17425r0 = "";
        this.f17388d1 = "";
        this.f17428s0 = "";
        this.f17390e1 = "";
        this.f17431t0 = "";
        this.f17434u0 = "";
        this.f17437v0 = "";
        this.f17440w0 = "";
        this.f17443x0 = "";
        this.f17392f1 = "";
        this.f17446y0 = "";
        this.f17394g1 = "";
        this.f17449z0 = "";
        this.A0 = "";
        this.f17396h1 = "";
        this.B0 = "";
        this.f17399i1 = "";
        this.C0 = "";
        this.f17402j1 = "";
        this.D0 = "";
        this.f17405k1 = "";
        this.E0 = "";
        this.F0 = "";
        this.G0 = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.B = bigDecimal;
        this.C = bigDecimal;
        this.H0 = "";
        this.D = bigDecimal;
        this.E = bigDecimal;
        this.f17408l1 = "";
        this.I0 = "";
        this.f17411m1 = "";
        this.J0 = "";
        this.f17414n1 = "";
        this.K0 = "";
        this.f17417o1 = "";
        this.L0 = "";
        this.f17420p1 = "";
        this.M0 = "";
        this.f17423q1 = "";
        this.N0 = "";
        this.Y = "";
        this.O0 = "";
        this.f17426r1 = "";
        this.P0 = "";
        this.f17429s1 = "";
        this.Q0 = "";
        this.f17432t1 = "";
        this.R0 = "";
        this.f17435u1 = "";
        this.S0 = "";
        this.f17438v1 = "";
        this.T0 = "";
        this.U0 = "";
        this.H = "";
        this.K = d0.nullDate();
        this.V0 = "";
        this.I = "";
        this.J = "";
        this.K = d0.today();
        this.H = "CheckHorario";
        this.K = d0.today();
        this.H = "CheckHorario";
    }

    protected void n() {
        String str = "gxid_" + d0.str(this.f17430t, 8, 0);
        this.F = str;
        if (d0.strcmp(this.D1.b(str), "") == 0) {
            this.W0 = this.f28599b.j().c("1dab46f8-d82f-4b05-a514-f6590d1c5c62", "", this.f28599b.j().g());
            this.f17387d0 = h2.r.d(this.f28599b.j().c("1dab46f8-d82f-4b05-a514-f6590d1c5c62", "", this.f28599b.j().g()), this.f28599b.j());
            this.X0 = this.f28599b.j().c("60b605a0-0381-4a0b-b13a-92493acc2284", "", this.f28599b.j().g());
            this.f17389e0 = h2.r.d(this.f28599b.j().c("60b605a0-0381-4a0b-b13a-92493acc2284", "", this.f28599b.j().g()), this.f28599b.j());
            this.Y0 = this.f28599b.j().c("a0fef98b-c2c0-4b96-a319-7c54472c5e2a", "", this.f28599b.j().g());
            this.f17391f0 = h2.r.d(this.f28599b.j().c("a0fef98b-c2c0-4b96-a319-7c54472c5e2a", "", this.f28599b.j().g()), this.f28599b.j());
            this.L = true;
            this.M = true;
            this.N = false;
            this.O = true;
            this.f17397i = (byte) 0;
            this.D1.setObject(this.F + "gxvar_Sdtfechasenv", this.I1);
            this.D1.setObject(this.F + "gxvar_Sdthorariosenv", this.K1);
            this.D1.c(this.F + "gxvar_Imgcarrito", this.f17387d0);
            this.D1.c(this.F + "gxvar_Imghorario", this.f17389e0);
            this.D1.c(this.F + "gxvar_Hornorhorario", this.f17393g0);
            this.D1.c(this.F + "gxvar_Imgpago", this.f17391f0);
            this.D1.c(this.F + "gxvar_Recibirllamada", d0.booltostr(this.L));
            this.D1.c(this.F + "gxvar_Enviarsimilar", d0.booltostr(this.M));
            this.D1.c(this.F + "gxvar_Sinsustituto", d0.booltostr(this.N));
            this.D1.c(this.F + "gxvar_Isadicionales", d0.booltostr(this.O));
            this.D1.c(this.F + "gxvar_Clietipdir", d0.str(this.f17397i, 1, 0));
            this.D1.c(this.F, "true");
        } else {
            this.O = d0.boolval(this.D1.b(this.F + "gxvar_Isadicionales"));
            this.K1 = (h2.p) this.D1.getObject(this.F + "gxvar_Sdthorariosenv");
            this.I1 = (h2.p) this.D1.getObject(this.F + "gxvar_Sdtfechasenv");
            this.f17393g0 = this.D1.b(this.F + "gxvar_Hornorhorario");
            this.f17387d0 = this.D1.b(this.F + "gxvar_Imgcarrito");
            this.W0 = "";
            this.f17389e0 = this.D1.b(this.F + "gxvar_Imghorario");
            this.X0 = "";
            this.f17391f0 = this.D1.b(this.F + "gxvar_Imgpago");
            this.Y0 = "";
            this.L = d0.boolval(this.D1.b(this.F + "gxvar_Recibirllamada"));
            this.M = d0.boolval(this.D1.b(this.F + "gxvar_Enviarsimilar"));
            this.N = d0.boolval(this.D1.b(this.F + "gxvar_Sinsustituto"));
            b2.b bVar = this.D1;
            this.f17397i = (byte) d0.lval(bVar.b(this.F + "gxvar_Clietipdir"));
        }
        if (this.O) {
            this.O = false;
            b2.h m10 = b2.a.f5233a.m();
            this.f17441w1 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.Z));
            this.f17441w1.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17381a0));
            this.f17441w1.b("2", d0.trim(d0.str(this.f17445y, 12, 0)));
            this.f17441w1.b("3", d0.trim(d0.str((short) this.f17427s, 4, 0)));
            this.G[0] = this.f17395h0;
            this.f17409m[0] = this.f17406l;
            b2.h c10 = b2.a.f5233a.c("prc_ctrl_horario", this.f17441w1);
            this.f17444x1 = c10;
            if (c10 != null) {
                this.f17395h0 = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f17406l = (short) d0.lval(this.f17444x1.k("2"));
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f17398i0);
            sb2.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb2.append("[\"Componentadicional\",\"Object\",\"sd:sdhorarioadicional?");
            sb2.append(d0.URLEncode(d0.rtrim(this.f17395h0)));
            sb2.append(",");
            sb2.append(d0.URLEncode(d0.ltrim(d0.str(this.f17406l, 4, 0))));
            sb2.append(",");
            sb2.append(d0.URLEncode(d0.rtrim(this.f17383b0)));
            sb2.append("\"]");
            this.f17398i0 = sb2.toString();
            this.P = false;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f17398i0);
        sb3.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
        sb3.append("[\"Tblimgdirentrega\",\"Class\",\"");
        sb3.append(d0.encodeJSON(this.f17401j0));
        sb3.append("\"]");
        this.f17398i0 = sb3.toString();
        b2.h m11 = b2.a.f5233a.m();
        this.f17441w1 = m11;
        this.J1[0] = this.I1;
        this.L1[0] = this.K1;
        b2.h c11 = b2.a.f5233a.c("prc_loadfechahora", m11);
        this.f17444x1 = c11;
        if (c11 != null) {
            this.I1 = new h2.p();
            List<b2.d> list = (List) this.f17444x1.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f17447y1 = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDTFechasEnv_SDTFechasEnvItem sdtSDTFechasEnv_SDTFechasEnvItem = new SdtSDTFechasEnv_SDTFechasEnvItem();
                    sdtSDTFechasEnv_SDTFechasEnvItem.entitytosdt(dVar);
                    this.I1.add(sdtSDTFechasEnv_SDTFechasEnvItem);
                }
            }
            this.K1 = new h2.p();
            List<b2.d> list2 = (List) this.f17444x1.a("2");
            this.f17450z1 = list2;
            if (list2 != null) {
                for (b2.d dVar2 : list2) {
                    SdtSDTHorariosEnv_SDTHorariosEnvItem sdtSDTHorariosEnv_SDTHorariosEnvItem = new SdtSDTHorariosEnv_SDTHorariosEnvItem();
                    sdtSDTHorariosEnv_SDTHorariosEnvItem.entitytosdt(dVar2);
                    this.K1.add(sdtSDTHorariosEnv_SDTHorariosEnvItem);
                }
            }
        }
        if (this.I1.size() == 0 && this.K1.size() == 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f17398i0);
            sb4.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb4.append("[\"Pantallaseleccionahorario\",\"Visible\",\"False\"]");
            this.f17398i0 = sb4.toString();
            i();
            if (this.Q) {
                this.Q = true;
                j();
            }
        }
        if (this.f17400j == 1) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f17398i0);
            sb5.append(d0.strcmp(this.f17398i0, "") == 0 ? "" : ", ");
            sb5.append("[\"Tbanimation\",\"Visible\",\"False\"]");
            this.f17398i0 = sb5.toString();
        }
        this.f17433u = 1;
        while (this.f17433u <= this.B1.size()) {
            h2.p pVar = this.B1;
            pVar.D((SdtSDTDirCli_SDTDirCliItem) pVar.elementAt(this.f17433u - 1));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f17404k0);
            sb6.append(d0.strcmp(this.f17404k0, "") == 0 ? "" : ", ");
            sb6.append("[\"Tblimgdirentrega\",\"Class\",\"");
            sb6.append(d0.encodeJSON(this.f17401j0));
            sb6.append("\"]");
            this.f17404k0 = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f17404k0);
            sb7.append(d0.strcmp(this.f17404k0, "") == 0 ? "" : ", ");
            sb7.append("[\"Ctlsuccdes\",\"Class\",\"");
            sb7.append(d0.encodeJSON(this.f17407l0));
            sb7.append("\"]");
            this.f17404k0 = sb7.toString();
            String str2 = "[" + this.f17404k0 + "]";
            this.f17404k0 = str2;
            this.E1.l(str2, 0);
            this.f17404k0 = "";
            this.f17433u++;
        }
        this.f17436v = 1;
        while (this.f17436v <= this.A1.size()) {
            h2.p pVar2 = this.A1;
            pVar2.D((SdtSDTSucursales_SDTSucursalesItem) pVar2.elementAt(this.f17436v - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Horario", "BITACORA");
            String str3 = "[" + this.f17404k0 + "]";
            this.f17404k0 = str3;
            this.F1.l(str3, 0);
            this.f17404k0 = "";
            this.f17436v++;
        }
        this.f17439w = 1;
        while (this.f17439w <= this.I1.size()) {
            h2.p pVar3 = this.I1;
            pVar3.D((SdtSDTFechasEnv_SDTFechasEnvItem) pVar3.elementAt(this.f17439w - 1));
            new SdtLog(this.f28598a, this.f28599b).m("load Horario", "BITACORA");
            String str4 = "[" + this.f17404k0 + "]";
            this.f17404k0 = str4;
            this.G1.l(str4, 0);
            this.f17404k0 = "";
            this.f17439w++;
        }
        this.f17442x = 1;
        while (this.f17442x <= this.K1.size()) {
            h2.p pVar4 = this.K1;
            pVar4.D((SdtSDTHorariosEnv_SDTHorariosEnvItem) pVar4.elementAt(this.f17442x - 1));
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.f17404k0);
            sb8.append(d0.strcmp(this.f17404k0, "") == 0 ? "" : ", ");
            sb8.append("[\"Ctlcostoenvio\",\"Class\",\"");
            sb8.append(d0.encodeJSON(this.f17385c0));
            sb8.append("\"]");
            this.f17404k0 = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.f17404k0);
            sb9.append(d0.strcmp(this.f17404k0, "") == 0 ? "" : ", ");
            sb9.append("[\"&Strcosto\",\"Gxvalue\",\"");
            sb9.append(d0.encodeJSON(this.f17410m0));
            sb9.append("\"]");
            this.f17404k0 = sb9.toString();
            String str5 = "[" + this.f17404k0 + "]";
            this.f17404k0 = str5;
            this.H1.l(str5, 0);
            this.f17404k0 = "";
            this.f17442x++;
        }
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Gxprops_sdtdircli(this.E1.Z(false));
        this.E1.clear();
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Gxprops_listasucursales(this.F1.Z(false));
        this.F1.clear();
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Gxprops_sdtfechasenv(this.G1.Z(false));
        this.G1.clear();
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Gxprops_sdthorariosenv(this.H1.Z(false));
        this.H1.clear();
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sdtdircli(this.B1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Listasucursales(this.A1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sdtfechasenv(this.I1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sdthorariosenv(this.K1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sucursalnombre(this.f17413n0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgcarrito(this.W0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgcarrito_gxi(this.f17387d0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imghorario(this.X0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imghorario_gxi(this.f17389e0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Entiendaimage(this.Z0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Entiendaimage_gxi(this.f17416o0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Endomicilioimage(this.f17382a1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Endomicilioimage_gxi(this.f17419p0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgatenclie(this.f17384b1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgatenclie_gxi(this.f17422q0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgpickup(this.f17386c1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgpickup_gxi(this.f17425r0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Expresshrimage(this.f17388d1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Expresshrimage_gxi(this.f17428s0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Normalhrimage(this.f17390e1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Normalhrimage_gxi(this.f17431t0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dirdesc(this.f17434u0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Direccionsel(this.f17437v0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dialetra(this.f17440w0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dia(this.f17403k);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Hornorhorario(this.f17393g0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sucursalid1(this.f17448z);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sucursaldesc1(this.f17443x0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Comentariosi(this.f17392f1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Comentariosi_gxi(this.f17446y0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Comentariono(this.f17394g1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Comentariono_gxi(this.f17449z0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Observacionespedido(this.A0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Llamadasi(this.f17396h1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Llamadasi_gxi(this.B0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Llamadano(this.f17399i1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Llamadano_gxi(this.C0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Productosimilar(this.f17402j1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Productosimilar_gxi(this.D0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Nosustituir(this.f17405k1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Nosustituir_gxi(this.E0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgpago(this.Y0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Imgpago_gxi(this.f17391f0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Timbrestexto(this.F0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Monedero(this.G0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Totalarticulos(this.f17412n);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Costoenvio(this.B);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Subtotal(this.C);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Ahorro(this.H0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Timbresabonados(this.f17415o);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Pesosabonados(this.D);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Totalpedido(this.E);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dirselimage(this.f17408l1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dirselimage_gxi(this.I0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Lcimage(this.f17411m1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Lcimage_gxi(this.J0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Fkimage(this.f17414n1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Fkimage_gxi(this.K0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Cmimage(this.f17417o1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Cmimage_gxi(this.L0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sumimage(this.f17420p1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sumimage_gxi(this.M0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Logo(this.f17423q1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Logo_gxi(this.N0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Msgtexto(this.Y);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Descripcionmensaje(this.O0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Plusimage(this.f17426r1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Plusimage_gxi(this.P0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Infoimage(this.f17429s1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Infoimage_gxi(this.Q0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Alwayson(this.f17432t1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Alwayson_gxi(this.R0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Dummy(this.f17418p);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Idsucursal(this.f17427s);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Ischeckinfo(this.R);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Primeracarga(this.f17421q);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Vartemp(this.f17424r);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iscarghorarios(this.S);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iconocierraaviso(this.f17435u1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iconocierraaviso_gxi(this.S0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iconocancelacion(this.f17438v1);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iconocancelacion_gxi(this.T0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Msgtexto1(this.U0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Smartdevicetype(this.f17400j);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Formatoseleccionado(this.f17383b0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Clase(this.f17401j0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Clienteid(this.f17445y);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Iscomentario(this.P);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Autbinw(this.Z);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Pgmname(this.H);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Today(this.K);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Tokenrestric(this.f17381a0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Recibirllamada(this.L);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Enviarsimilar(this.M);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Sinsustituto(this.N);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Horcid(this.A);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Opcion(this.V0);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Existehorarioexpres(this.T);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Clietipdir(this.f17397i);
        this.M1.setgxTv_SdtCheckHorario_Level_DetailSdt_Gxdynprop("[ " + this.f17398i0 + " ]");
        this.f17398i0 = "";
        this.D1.c(this.F + "gxvar_Isadicionales", d0.booltostr(this.O));
        this.D1.setObject(this.F + "gxvar_Sdthorariosenv", this.K1);
        this.D1.setObject(this.F + "gxvar_Sdtfechasenv", this.I1);
        this.D1.c(this.F + "gxvar_Hornorhorario", this.f17393g0);
        j();
    }
}
