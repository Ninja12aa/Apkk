package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdcuerpodetalle_level_detail extends y implements b2.g {
    private String A;
    private h2.p A0;
    private String B;
    private h2.p[] B0;
    private String[] C;
    private SdtSDCuerpoDetalle_Level_DetailSdt C0;
    private boolean D;
    private boolean E;
    private boolean[] F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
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
    private String f20701a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f20702b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f20703c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f20704d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f20705e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f20706f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f20707g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f20708h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f20709i;

    /* renamed from: i0, reason: collision with root package name */
    private String f20710i0;

    /* renamed from: j, reason: collision with root package name */
    private short f20711j;

    /* renamed from: j0, reason: collision with root package name */
    private String f20712j0;

    /* renamed from: k, reason: collision with root package name */
    private short f20713k;

    /* renamed from: k0, reason: collision with root package name */
    private String f20714k0;

    /* renamed from: l, reason: collision with root package name */
    private int f20715l;

    /* renamed from: l0, reason: collision with root package name */
    private String f20716l0;

    /* renamed from: m, reason: collision with root package name */
    private int f20717m;

    /* renamed from: m0, reason: collision with root package name */
    private String f20718m0;

    /* renamed from: n, reason: collision with root package name */
    private int f20719n;

    /* renamed from: n0, reason: collision with root package name */
    private String f20720n0;

    /* renamed from: o, reason: collision with root package name */
    private int f20721o;

    /* renamed from: o0, reason: collision with root package name */
    private String f20722o0;

    /* renamed from: p, reason: collision with root package name */
    private long f20723p;

    /* renamed from: p0, reason: collision with root package name */
    private String f20724p0;

    /* renamed from: q, reason: collision with root package name */
    private long f20725q;

    /* renamed from: q0, reason: collision with root package name */
    private String f20726q0;

    /* renamed from: r, reason: collision with root package name */
    private long f20727r;

    /* renamed from: r0, reason: collision with root package name */
    private String f20728r0;

    /* renamed from: s, reason: collision with root package name */
    private BigDecimal f20729s;

    /* renamed from: s0, reason: collision with root package name */
    private SdtSDCuerpoDetalle_Level_DetailSdt[] f20730s0;

    /* renamed from: t, reason: collision with root package name */
    private BigDecimal f20731t;

    /* renamed from: t0, reason: collision with root package name */
    private b2.b f20732t0;

    /* renamed from: u, reason: collision with root package name */
    private BigDecimal f20733u;

    /* renamed from: u0, reason: collision with root package name */
    private b0 f20734u0;

    /* renamed from: v, reason: collision with root package name */
    private BigDecimal f20735v;

    /* renamed from: v0, reason: collision with root package name */
    private b0 f20736v0;

    /* renamed from: w, reason: collision with root package name */
    private BigDecimal f20737w;

    /* renamed from: w0, reason: collision with root package name */
    private h2.p f20738w0;

    /* renamed from: x, reason: collision with root package name */
    private BigDecimal f20739x;

    /* renamed from: x0, reason: collision with root package name */
    private h2.p f20740x0;

    /* renamed from: y, reason: collision with root package name */
    private BigDecimal f20741y;

    /* renamed from: y0, reason: collision with root package name */
    private h2.p[] f20742y0;

    /* renamed from: z, reason: collision with root package name */
    private BigDecimal f20743z;

    /* renamed from: z0, reason: collision with root package name */
    private h2.p f20744z0;

    public sdcuerpodetalle_level_detail(int i10) {
        super(i10, new u0(sdcuerpodetalle_level_detail.class), "");
    }

    private void l(String str, long j10, String str2, long j11, int i10, long j12, String str3, String str4, String str5, String str6, String str7, String str8, String str9, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str10, String str11, String str12, int i11, SdtSDCuerpoDetalle_Level_DetailSdt[] sdtSDCuerpoDetalle_Level_DetailSdtArr) {
        this.H = str;
        this.f20723p = j10;
        this.I = str2;
        this.f20725q = j11;
        this.f20715l = i10;
        this.f20727r = j12;
        this.J = str3;
        this.K = str4;
        this.L = str5;
        this.M = str6;
        this.N = str7;
        this.O = str8;
        this.G = str9;
        this.f20729s = bigDecimal;
        this.f20731t = bigDecimal2;
        this.P = str10;
        this.Q = str11;
        this.R = str12;
        this.f20717m = i11;
        this.f20730s0 = sdtSDCuerpoDetalle_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal bigDecimal = h2.k.f28513a;
        SdtSDCuerpoDetalle_Level_DetailSdt[] sdtSDCuerpoDetalle_Level_DetailSdtArr = {new SdtSDCuerpoDetalle_Level_DetailSdt()};
        k(hVar.k("AutBinW"), d0.lval(hVar.k("ClienteId")), hVar.k("strPedido"), d0.lval(hVar.k("PedidoId")), (int) d0.lval(hVar.k("SucursalId")), d0.lval(hVar.k("SucursalIdVirtual")), hVar.k("FormatoSeleccionado"), hVar.k("ClasePromoEnvioTitulo"), hVar.k("ClasePromoEnvioIcono"), hVar.k("TokenRestric"), hVar.k("TipoEnvio"), hVar.k("ExpressPedidoId"), hVar.k("JSONCupones"), h2.k.f(hVar.k("TotalEnvio")), h2.k.f(hVar.k("TotalCarrito")), hVar.k("PromocionesAplicadasJson"), hVar.k("ListaPromocionesJson"), hVar.k("ListaCodigosJson"), (int) d0.lval(hVar.k("gxid")), sdtSDCuerpoDetalle_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDCuerpoDetalle_Level_Detail", null);
        SdtSDCuerpoDetalle_Level_DetailSdt sdtSDCuerpoDetalle_Level_DetailSdt = sdtSDCuerpoDetalle_Level_DetailSdtArr[0];
        if (sdtSDCuerpoDetalle_Level_DetailSdt != null) {
            sdtSDCuerpoDetalle_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.D = false;
        String str = this.M;
        this.B = str;
        this.C[0] = str;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.C);
        String str2 = this.C[0];
        this.B = str2;
        this.M = str2;
        this.B0[0] = this.A0;
        this.F[0] = this.E;
        new servobtenerpromocionesbitacora(this.f28598a, this.f28599b).j(this.H, this.M, this.f20723p, this.f20715l, this.f20727r, this.f20725q, this.f20729s, this.f20731t, this.P, this.Q, this.R, this.B0, this.F);
        this.A0 = this.B0[0];
        this.E = this.F[0];
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.S);
        sb2.append(d0.strcmp(this.S, "") != 0 ? ", " : "");
        sb2.append("[\"Tablapromociones\",\"Visible\",\"");
        sb2.append(d0.encodeJSON(d0.booltostr(this.E)));
        sb2.append("\"]");
        this.S = sb2.toString();
    }

    protected void j() {
        this.f20730s0[0] = this.C0;
        h();
        g();
    }

    public void k(String str, long j10, String str2, long j11, int i10, long j12, String str3, String str4, String str5, String str6, String str7, String str8, String str9, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str10, String str11, String str12, int i11, SdtSDCuerpoDetalle_Level_DetailSdt[] sdtSDCuerpoDetalle_Level_DetailSdtArr) {
        l(str, j10, str2, j11, i10, j12, str3, str4, str5, str6, str7, str8, str9, bigDecimal, bigDecimal2, str10, str11, str12, i11, sdtSDCuerpoDetalle_Level_DetailSdtArr);
    }

    public void m() {
        this.C0 = new SdtSDCuerpoDetalle_Level_DetailSdt(this.f28598a, this.f28599b);
        this.A = "";
        this.f20732t0 = b2.a.f5233a.k();
        this.S = "";
        this.f20716l0 = "";
        this.T = "";
        this.f20738w0 = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.A0 = new h2.p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.f20740x0 = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f20742y0 = new h2.p[1];
        this.f20718m0 = "";
        this.U = "";
        this.V = "";
        this.f20734u0 = new b0(String.class, "internal", "");
        this.f20736v0 = new b0(String.class, "internal", "");
        this.f20744z0 = new h2.p(SdtSDTImagenesArticulo_SDTImagenesArticuloItem.class, "SDTImagenesArticuloItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20720n0 = "";
        this.W = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f20733u = bigDecimal;
        this.f20735v = bigDecimal;
        this.f20737w = bigDecimal;
        this.f20722o0 = "";
        this.X = "";
        this.f20739x = bigDecimal;
        this.f20741y = bigDecimal;
        this.f20724p0 = "";
        this.Y = "";
        this.Z = "";
        this.f20701a0 = "";
        this.f20702b0 = "";
        this.f20703c0 = "";
        this.f20726q0 = "";
        this.f20704d0 = "";
        this.f20705e0 = "";
        this.f20728r0 = "";
        this.f20706f0 = "";
        this.f20707g0 = "";
        this.f20708h0 = "";
        this.f20743z = bigDecimal;
        this.f20710i0 = "";
        this.f20712j0 = "";
        this.f20714k0 = "";
        this.B = "";
        this.C = new String[1];
        this.B0 = new h2.p[1];
        this.F = new boolean[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        StringBuilder sb2;
        String str;
        p0 j10;
        String g10;
        String str2;
        p0 j11;
        String g11;
        String str3;
        String str4 = "gxid_" + d0.str(this.f20717m, 8, 0);
        this.A = str4;
        if (d0.strcmp(this.f20732t0.b(str4), "") == 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.S);
            sb3.append(d0.strcmp(this.S, "") == 0 ? "" : ", ");
            sb3.append("[\"Txtreserva\",\"Caption\",\"");
            sb3.append(d0.encodeJSON("Se realizará una reserva en automático del 10%  sobre monto total de tu compra. El cargo final será el  del ticket de compra generado en la tienda."));
            sb3.append("\"]");
            this.S = sb3.toString();
            if (d0.strcmp(this.N, "E") == 0 && d0.strcmp(d0.trim(this.I), d0.trim(this.O)) == 0) {
                if (d0.strcmp(this.J, "CM") == 0) {
                    j11 = this.f28599b.j();
                    g11 = this.f28599b.j().g();
                    str3 = "1a8a3cd7-e85e-4123-8678-566486e0ded0";
                } else {
                    j11 = this.f28599b.j();
                    g11 = this.f28599b.j().g();
                    str3 = "a5913132-c8d1-41de-901b-1128de38ce86";
                }
                this.f20716l0 = j11.c(str3, "", g11);
                this.T = h2.r.d(this.f28599b.j().c(str3, "", this.f28599b.j().g()), this.f28599b.j());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.S);
                sb4.append(d0.strcmp(this.S, "") == 0 ? "" : ", ");
                sb4.append("[\"Tableenvioexpress\",\"Visible\",\"True\"]");
                this.S = sb4.toString();
            }
            this.f20732t0.setObject(this.A + "gxvar_Sdtcuponrequest", this.f20738w0);
            this.f20732t0.setObject(this.A + "gxvar_Sdtpromocionenviogratis", this.A0);
            this.f20732t0.c(this.A + "gxvar_Imgenvioexpres", this.T);
            this.f20732t0.c(this.A, "true");
        } else {
            this.f20738w0 = (h2.p) this.f20732t0.getObject(this.A + "gxvar_Sdtcuponrequest");
            this.A0 = (h2.p) this.f20732t0.getObject(this.A + "gxvar_Sdtpromocionenviogratis");
            this.T = this.f20732t0.b(this.A + "gxvar_Imgenvioexpres");
            this.f20716l0 = "";
        }
        h2.p pVar = this.f20738w0;
        this.f20740x0 = pVar;
        this.f20742y0[0] = pVar;
        new cuponesselectfromjson(this.f28598a, this.f28599b).j(this.G, this.f20742y0);
        h2.p pVar2 = this.f20742y0[0];
        this.f20740x0 = pVar2;
        this.f20738w0 = pVar2;
        if (pVar2.size() > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.S);
            sb2.append(d0.strcmp(this.S, "") == 0 ? "" : ", ");
            str = "[\"Tablecupones\",\"Visible\",\"True\"]";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.S);
            sb2.append(d0.strcmp(this.S, "") == 0 ? "" : ", ");
            str = "[\"Tablecupones\",\"Visible\",\"False\"]";
        }
        sb2.append(str);
        this.S = sb2.toString();
        i();
        if (this.D) {
            this.D = true;
        } else {
            this.f20719n = 1;
            while (this.f20719n <= this.f20738w0.size()) {
                h2.p pVar3 = this.f20738w0;
                pVar3.D((SdtSDTCuponRequest_Cupon) pVar3.elementAt(this.f20719n - 1));
                if (d0.strcmp(this.J, "LC") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "65cb2c69-e9a4-4ceb-bc17-d99a55f00867";
                } else if (d0.strcmp(this.J, "CM") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "69ddba90-bcd8-41e2-b04b-19fc5af436bd";
                } else {
                    if (d0.strcmp(this.J, "F") == 0) {
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str2 = "b077e3ee-3f46-434b-8072-651b52817d0c";
                    }
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.V);
                    sb5.append(d0.strcmp(this.V, "") != 0 ? "" : ", ");
                    sb5.append("[\"&Auximage\",\"Gxvalue\",\"");
                    sb5.append(d0.encodeJSON(this.U));
                    sb5.append("\"]");
                    this.V = sb5.toString();
                    String str5 = "[" + this.V + "]";
                    this.V = str5;
                    this.f20734u0.l(str5, 0);
                    this.V = "";
                    this.f20719n++;
                }
                this.f20718m0 = j10.c(str2, "", g10);
                this.U = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
                StringBuilder sb52 = new StringBuilder();
                sb52.append(this.V);
                sb52.append(d0.strcmp(this.V, "") != 0 ? "" : ", ");
                sb52.append("[\"&Auximage\",\"Gxvalue\",\"");
                sb52.append(d0.encodeJSON(this.U));
                sb52.append("\"]");
                this.V = sb52.toString();
                String str52 = "[" + this.V + "]";
                this.V = str52;
                this.f20734u0.l(str52, 0);
                this.V = "";
                this.f20719n++;
            }
            this.f20721o = 1;
            while (this.f20721o <= this.A0.size()) {
                h2.p pVar4 = this.A0;
                pVar4.D((SdtsdtPromocionEnvioGratis_Promocion) pVar4.elementAt(this.f20721o - 1));
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.V);
                sb6.append(d0.strcmp(this.V, "") == 0 ? "" : ", ");
                sb6.append("[\"Ctltitulo\",\"Class\",\"");
                sb6.append(d0.encodeJSON(this.K));
                sb6.append("\"]");
                this.V = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.V);
                sb7.append(d0.strcmp(this.V, "") == 0 ? "" : ", ");
                sb7.append("[\"Tablaicono\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.L));
                sb7.append("\"]");
                this.V = sb7.toString();
                String str6 = "[" + this.V + "]";
                this.V = str6;
                this.f20736v0.l(str6, 0);
                this.V = "";
                this.f20721o++;
            }
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Gxprops_sdtcuponrequest(this.f20734u0.Z(false));
            this.f20734u0.clear();
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Gxprops_sdtpromocionenviogratis(this.f20736v0.Z(false));
            this.f20736v0.clear();
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Sdtimagenesarticulos(this.f20744z0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Sdtcuponrequest(this.f20738w0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Sdtpromocionenviogratis(this.A0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Pedidoid(this.f20725q);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imalogo(this.f20720n0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imalogo_gxi(this.W);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Total(this.f20733u);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Costoenvio(this.f20735v);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Subtotal(this.f20737w);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgreserva(this.f20722o0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgreserva_gxi(this.X);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Reserva(this.f20739x);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Ahorraste(this.f20741y);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Totalarticulos(this.f20711j);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgenvioexpres(this.f20716l0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgenvioexpres_gxi(this.T);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgentrega(this.f20724p0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imgentrega_gxi(this.Y);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Tipoentrega(this.Z);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Horaini(this.f20701a0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Horafin(this.f20702b0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Metodopago(this.f20703c0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imacalenda(this.f20726q0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Imacalenda_gxi(this.f20704d0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Dialetra(this.f20705e0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Dia(this.f20709i);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Icopromoflecha(this.f20728r0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Icopromoflecha_gxi(this.f20706f0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Timbrestitulo(this.f20707g0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Timbrestexto(this.f20708h0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Pesos(this.f20743z);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Timbres(this.f20713k);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Timbresnota(this.f20710i0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Detallemensaje(this.f20712j0);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Sucursalid(this.f20715l);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Formatoseleccionado(this.J);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Autbinw(this.H);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Clienteid(this.f20723p);
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Gxdynprop("[ " + this.S + " ]");
            this.S = "";
            this.C0.setgxTv_SdtSDCuerpoDetalle_Level_DetailSdt_Gxdyncall("[ " + this.f20714k0 + " ]");
            this.f20714k0 = "";
            this.f20732t0.setObject(this.A + "gxvar_Sdtcuponrequest", this.f20738w0);
            this.f20732t0.setObject(this.A + "gxvar_Sdtpromocionenviogratis", this.A0);
        }
        j();
    }
}
