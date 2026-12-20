package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class pedidodetalle_level_detail extends y implements b2.g {
    private String[] A;
    private String B;
    private String[] C;
    private String[] D;
    private String[] E;
    private String F;
    private boolean G;
    private boolean[] H;
    private boolean I;
    private boolean[] J;
    private boolean K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f19329a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f19330b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f19331c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f19332d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f19333e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f19334f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f19335g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f19336h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f19337i;

    /* renamed from: i0, reason: collision with root package name */
    private String f19338i0;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f19339j;

    /* renamed from: j0, reason: collision with root package name */
    private String f19340j0;

    /* renamed from: k, reason: collision with root package name */
    private short[] f19341k;

    /* renamed from: k0, reason: collision with root package name */
    private String f19342k0;

    /* renamed from: l, reason: collision with root package name */
    private int f19343l;

    /* renamed from: l0, reason: collision with root package name */
    private String f19344l0;

    /* renamed from: m, reason: collision with root package name */
    private int f19345m;

    /* renamed from: m0, reason: collision with root package name */
    private String f19346m0;

    /* renamed from: n, reason: collision with root package name */
    private int f19347n;

    /* renamed from: n0, reason: collision with root package name */
    private String f19348n0;

    /* renamed from: o, reason: collision with root package name */
    private int[] f19349o;

    /* renamed from: o0, reason: collision with root package name */
    private SdtPedidoDetalle_Level_DetailSdt[] f19350o0;

    /* renamed from: p, reason: collision with root package name */
    private int f19351p;

    /* renamed from: p0, reason: collision with root package name */
    private b2.b f19352p0;

    /* renamed from: q, reason: collision with root package name */
    private int[] f19353q;

    /* renamed from: q0, reason: collision with root package name */
    private b0 f19354q0;

    /* renamed from: r, reason: collision with root package name */
    private int f19355r;

    /* renamed from: r0, reason: collision with root package name */
    private h2.p f19356r0;

    /* renamed from: s, reason: collision with root package name */
    private int f19357s;

    /* renamed from: s0, reason: collision with root package name */
    private h2.p[] f19358s0;

    /* renamed from: t, reason: collision with root package name */
    private long f19359t;

    /* renamed from: t0, reason: collision with root package name */
    private h2.p f19360t0;

    /* renamed from: u, reason: collision with root package name */
    private long f19361u;

    /* renamed from: u0, reason: collision with root package name */
    private SdtPedidoDetalle_Level_DetailSdt f19362u0;

    /* renamed from: v, reason: collision with root package name */
    private BigDecimal f19363v;

    /* renamed from: w, reason: collision with root package name */
    private BigDecimal[] f19364w;

    /* renamed from: x, reason: collision with root package name */
    private BigDecimal f19365x;

    /* renamed from: y, reason: collision with root package name */
    private String f19366y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f19367z;

    public pedidodetalle_level_detail(int i10) {
        super(i10, new u0(pedidodetalle_level_detail.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, String str5, String str6, long j11, int i10, SdtPedidoDetalle_Level_DetailSdt[] sdtPedidoDetalle_Level_DetailSdtArr) {
        this.L = str;
        this.M = str2;
        this.f19359t = j10;
        this.f19336h0 = str3;
        this.f19338i0 = str4;
        this.f19340j0 = str5;
        this.f19342k0 = str6;
        this.f19361u = j11;
        this.f19343l = i10;
        this.f19350o0 = sdtPedidoDetalle_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtPedidoDetalle_Level_DetailSdt[] sdtPedidoDetalle_Level_DetailSdtArr = {new SdtPedidoDetalle_Level_DetailSdt()};
        j(hVar.k("Procedencia"), hVar.k("Formato"), d0.lval(hVar.k("ClienteId")), hVar.k("ImgEstatusUno"), hVar.k("ImgEstatusDos"), hVar.k("ImgEstatusTres"), hVar.k("ImgEstatusCuatro"), d0.lval(hVar.k("PedidoId")), (int) d0.lval(hVar.k("gxid")), sdtPedidoDetalle_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "PedidoDetalle_Level_Detail", null);
        SdtPedidoDetalle_Level_DetailSdt sdtPedidoDetalle_Level_DetailSdt = sdtPedidoDetalle_Level_DetailSdtArr[0];
        if (sdtPedidoDetalle_Level_DetailSdt != null) {
            sdtPedidoDetalle_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19350o0[0] = this.f19362u0;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, String str5, String str6, long j11, int i10, SdtPedidoDetalle_Level_DetailSdt[] sdtPedidoDetalle_Level_DetailSdtArr) {
        k(str, str2, j10, str3, str4, str5, str6, j11, i10, sdtPedidoDetalle_Level_DetailSdtArr);
    }

    public void l() {
        this.f19362u0 = new SdtPedidoDetalle_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19366y = "";
        this.f19352p0 = b2.a.f5233a.k();
        this.f19356r0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.N = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f19363v = bigDecimal;
        this.O = "";
        this.f19344l0 = "";
        this.f19339j = new byte[1];
        this.P = "";
        this.f19367z = new String[1];
        this.A = new String[1];
        this.B = "";
        this.C = new String[1];
        this.f19341k = new short[1];
        this.f19364w = new BigDecimal[1];
        this.Q = "";
        this.D = new String[1];
        this.f19349o = new int[1];
        this.f19353q = new int[1];
        this.H = new boolean[1];
        this.f19358s0 = new h2.p[1];
        this.J = new boolean[1];
        this.R = "";
        this.E = new String[1];
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.f19354q0 = new b0(String.class, "internal", "");
        this.f19360t0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.X = "";
        this.f19346m0 = "";
        this.Y = "";
        this.f19365x = bigDecimal;
        this.Z = "";
        this.f19348n0 = "";
        this.f19329a0 = "";
        this.f19330b0 = "";
        this.f19331c0 = "";
        this.f19332d0 = "";
        this.f19333e0 = "";
        this.f19334f0 = "";
        this.f19335g0 = "";
        this.F = "PedidoDetalle";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x028a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        String str;
        String str2 = "gxid_" + d0.str(this.f19343l, 8, 0);
        this.f19366y = str2;
        if (d0.strcmp(this.f19352p0.b(str2), "") == 0) {
            this.f19352p0.setObject(this.f19366y + "gxvar_Productos", this.f19356r0);
            this.f19352p0.c(this.f19366y + "gxvar_Totalarticulos", d0.str(this.f19345m, 8, 0));
            this.f19352p0.c(this.f19366y + "gxvar_Imgestatus", this.N);
            this.f19352p0.c(this.f19366y + "gxvar_Totalpedido", d0.str(this.f19363v, 10, 2));
            this.f19352p0.c(this.f19366y + "gxvar_Direccion", this.O);
            this.f19352p0.c(this.f19366y, "true");
        } else {
            this.f19356r0 = (h2.p) this.f19352p0.getObject(this.f19366y + "gxvar_Productos");
            this.f19363v = h2.g.a0(this.f19352p0.b(this.f19366y + "gxvar_Totalpedido"), ".");
            this.f19345m = (int) d0.lval(this.f19352p0.b(this.f19366y + "gxvar_Totalarticulos"));
            this.O = this.f19352p0.b(this.f19366y + "gxvar_Direccion");
            this.N = this.f19352p0.b(this.f19366y + "gxvar_Imgestatus");
            this.f19344l0 = "";
        }
        this.f19339j[0] = this.f19337i;
        this.f19367z[0] = this.P;
        this.A[0] = this.O;
        this.C[0] = this.B;
        this.f19341k[0] = (short) this.f19345m;
        this.f19364w[0] = this.f19363v;
        this.D[0] = this.Q;
        this.f19349o[0] = this.f19347n;
        this.f19353q[0] = this.f19351p;
        this.H[0] = this.G;
        this.f19358s0[0] = this.f19356r0;
        this.J[0] = this.I;
        this.E[0] = this.R;
        new servobtenerpedidodetalle(this.f28598a, this.f28599b).j(this.M, this.f19359t, this.f19361u, this.f19339j, this.f19367z, this.A, this.C, this.f19341k, this.f19364w, this.D, this.f19349o, this.f19353q, this.H, this.f19358s0, this.J, this.E);
        this.f19337i = this.f19339j[0];
        this.P = this.f19367z[0];
        this.O = this.A[0];
        this.B = this.C[0];
        this.f19345m = this.f19341k[0];
        this.f19363v = this.f19364w[0];
        String str3 = this.D[0];
        this.Q = str3;
        this.f19347n = this.f19349o[0];
        this.f19351p = this.f19353q[0];
        this.G = this.H[0];
        this.f19356r0 = this.f19358s0[0];
        this.I = this.J[0];
        this.R = this.E[0];
        if (d0.strcmp(str3, "FINC") == 0) {
            this.f19344l0 = this.f19336h0;
            str = this.S;
        } else if (d0.strcmp(this.Q, "RECT") == 0) {
            this.f19344l0 = this.f19338i0;
            str = this.T;
        } else {
            if (d0.strcmp(this.Q, "ASIG") != 0) {
                if (d0.strcmp(this.Q, "IARM") == 0) {
                    this.f19344l0 = this.f19342k0;
                    str = this.V;
                }
                this.f19355r = 1;
                while (this.f19355r <= this.f19356r0.size()) {
                    h2.p pVar = this.f19356r0;
                    pVar.D((SdtSDTProducto) pVar.elementAt(this.f19355r - 1));
                    this.K = (d0.strcmp(((SdtSDTProducto) this.f19356r0.E()).getgxTv_SdtSDTProducto_Departamentodescripcion(), "") == 0 || d0.strcmp("", ((SdtSDTProducto) this.f19356r0.E()).getgxTv_SdtSDTProducto_Departamentodescripcion()) == 0) ? false : true;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.W);
                    sb2.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                    sb2.append("[\"Ctldepartamentodescripcion\",\"Visible\",\"");
                    sb2.append(d0.encodeJSON(d0.booltostr(this.K)));
                    sb2.append("\"]");
                    this.W = sb2.toString();
                    String str4 = "[" + this.W + "]";
                    this.W = str4;
                    this.f19354q0.l(str4, 0);
                    this.W = "";
                    this.f19355r++;
                }
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Gxprops_productos(this.f19354q0.Z(false));
                this.f19354q0.clear();
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos(this.f19356r0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(this.f19360t0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalarticulos(this.f19345m);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursalnombre(this.X);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion(this.f19346m0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion_gxi(this.Y);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Importetotal(this.f19365x);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Titulo(this.Z);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoid(this.f19361u);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus(this.f19344l0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus_gxi(this.N);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus(this.f19348n0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus_gxi(this.f19329a0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalpedido(this.f19363v);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursaldescripcion(this.f19330b0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Tipoentregatexto(this.f19331c0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Fecha(this.f19332d0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Hora(this.f19333e0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Direccion(this.O);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Descripcionmensaje(this.f19334f0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Campobusqueda(this.f19335g0);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Timercarrito(this.f19357s);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Consultaerror(this.I);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalid(this.f19347n);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalvirtualid(this.f19351p);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Errormensaje(this.R);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Clienteid(this.f19359t);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoorigen(this.f19337i);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Formato(this.M);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Observaciones(this.P);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Codigopostal(this.B);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidovirtual(this.G);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pgmname(this.F);
                this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Procedencia(this.L);
                this.f19352p0.setObject(this.f19366y + "gxvar_Productos", this.f19356r0);
                this.f19352p0.c(this.f19366y + "gxvar_Totalpedido", d0.str(this.f19363v, 10, 2));
                this.f19352p0.c(this.f19366y + "gxvar_Totalarticulos", d0.str(this.f19345m, 8, 0));
                this.f19352p0.c(this.f19366y + "gxvar_Direccion", this.O);
                this.f19352p0.c(this.f19366y + "gxvar_Imgestatus", this.N);
                i();
            }
            this.f19344l0 = this.f19340j0;
            str = this.U;
        }
        this.N = str;
        this.f19355r = 1;
        while (this.f19355r <= this.f19356r0.size()) {
        }
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Gxprops_productos(this.f19354q0.Z(false));
        this.f19354q0.clear();
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Productos(this.f19356r0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(this.f19360t0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalarticulos(this.f19345m);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursalnombre(this.X);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion(this.f19346m0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Flechaseleccion_gxi(this.Y);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Importetotal(this.f19365x);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Titulo(this.Z);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoid(this.f19361u);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus(this.f19344l0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Imgestatus_gxi(this.N);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus(this.f19348n0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Icoestatus_gxi(this.f19329a0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Totalpedido(this.f19363v);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Sucursaldescripcion(this.f19330b0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Tipoentregatexto(this.f19331c0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Fecha(this.f19332d0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Hora(this.f19333e0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Direccion(this.O);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Descripcionmensaje(this.f19334f0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Campobusqueda(this.f19335g0);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Timercarrito(this.f19357s);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Consultaerror(this.I);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalid(this.f19347n);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidosucursalvirtualid(this.f19351p);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Errormensaje(this.R);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Clienteid(this.f19359t);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidoorigen(this.f19337i);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Formato(this.M);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Observaciones(this.P);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Codigopostal(this.B);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pedidovirtual(this.G);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Pgmname(this.F);
        this.f19362u0.setgxTv_SdtPedidoDetalle_Level_DetailSdt_Procedencia(this.L);
        this.f19352p0.setObject(this.f19366y + "gxvar_Productos", this.f19356r0);
        this.f19352p0.c(this.f19366y + "gxvar_Totalpedido", d0.str(this.f19363v, 10, 2));
        this.f19352p0.c(this.f19366y + "gxvar_Totalarticulos", d0.str(this.f19345m, 8, 0));
        this.f19352p0.c(this.f19366y + "gxvar_Direccion", this.O);
        this.f19352p0.c(this.f19366y + "gxvar_Imgestatus", this.N);
        i();
    }
}
