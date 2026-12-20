package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdpuntosbbva_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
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
    private b2.h W;
    private b2.h X;
    private b2.d Y;
    private SdtSDPuntosBBVA_Level_DetailSdt[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private b2.b f21992a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p f21993b0;

    /* renamed from: c0, reason: collision with root package name */
    private h2.p f21994c0;

    /* renamed from: d0, reason: collision with root package name */
    private SdtPagoBanderasOn f21995d0;

    /* renamed from: e0, reason: collision with root package name */
    private SdtPagoBanderasOn f21996e0;

    /* renamed from: f0, reason: collision with root package name */
    private SdtPagoBanderasOn[] f21997f0;

    /* renamed from: g0, reason: collision with root package name */
    private SdtSDPuntosBBVA_Level_DetailSdt f21998g0;

    /* renamed from: i, reason: collision with root package name */
    private byte f21999i;

    /* renamed from: j, reason: collision with root package name */
    private int f22000j;

    /* renamed from: k, reason: collision with root package name */
    private int f22001k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f22002l;

    /* renamed from: m, reason: collision with root package name */
    private String f22003m;

    /* renamed from: n, reason: collision with root package name */
    private String f22004n;

    /* renamed from: o, reason: collision with root package name */
    private String f22005o;

    /* renamed from: p, reason: collision with root package name */
    private String f22006p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22007q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f22008r;

    /* renamed from: s, reason: collision with root package name */
    private String f22009s;

    /* renamed from: t, reason: collision with root package name */
    private String f22010t;

    /* renamed from: u, reason: collision with root package name */
    private String f22011u;

    /* renamed from: v, reason: collision with root package name */
    private String f22012v;

    /* renamed from: w, reason: collision with root package name */
    private String f22013w;

    /* renamed from: x, reason: collision with root package name */
    private String f22014x;

    /* renamed from: y, reason: collision with root package name */
    private String f22015y;

    /* renamed from: z, reason: collision with root package name */
    private String f22016z;

    public sdpuntosbbva_level_detail(int i10) {
        super(i10, new u0(sdpuntosbbva_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, boolean z10, byte b10, int i10, SdtSDPuntosBBVA_Level_DetailSdt[] sdtSDPuntosBBVA_Level_DetailSdtArr) {
        this.f22009s = str;
        this.f22010t = str2;
        this.f22003m = str3;
        this.f22007q = z10;
        this.f21999i = b10;
        this.f22000j = i10;
        this.Z = sdtSDPuntosBBVA_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPuntosBBVA_Level_DetailSdt[] sdtSDPuntosBBVA_Level_DetailSdtArr = {new SdtSDPuntosBBVA_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("pOrigen"), d0.boolval(hVar.k("PedidoEditado")), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("gxid")), sdtSDPuntosBBVA_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPuntosBBVA_Level_Detail", null);
        SdtSDPuntosBBVA_Level_DetailSdt sdtSDPuntosBBVA_Level_DetailSdt = sdtSDPuntosBBVA_Level_DetailSdtArr[0];
        if (sdtSDPuntosBBVA_Level_DetailSdt != null) {
            sdtSDPuntosBBVA_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.Z[0] = this.f21998g0;
        h();
        g();
    }

    public void j(String str, String str2, String str3, boolean z10, byte b10, int i10, SdtSDPuntosBBVA_Level_DetailSdt[] sdtSDPuntosBBVA_Level_DetailSdtArr) {
        k(str, str2, str3, z10, b10, i10, sdtSDPuntosBBVA_Level_DetailSdtArr);
    }

    public void l() {
        this.f21998g0 = new SdtSDPuntosBBVA_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22004n = "";
        this.f21992a0 = b2.a.f5233a.k();
        this.f22011u = "";
        this.f21995d0 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
        this.f21996e0 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
        this.f21997f0 = new SdtPagoBanderasOn[1];
        this.f21993b0 = new h2.p(Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.class, "sdt_OpcionesPagoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21994c0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22012v = "";
        this.O = "";
        this.f22013w = "";
        this.f22002l = h2.k.f28513a;
        this.f22014x = "";
        this.f22015y = "";
        this.f22016z = "";
        this.P = "";
        this.A = "";
        this.f22005o = "";
        this.f22006p = "";
        this.B = "";
        this.Q = "";
        this.C = "";
        this.R = "";
        this.D = "";
        this.S = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.T = "";
        this.J = "";
        this.U = "";
        this.K = "";
        this.V = "";
        this.L = "";
        this.M = "";
        this.N = "";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f22000j, 8, 0);
        this.f22004n = str;
        if (d0.strcmp(this.f21992a0.b(str), "") == 0) {
            if (this.f22007q) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f22011u);
                sb2.append(d0.strcmp(this.f22011u, "") == 0 ? "" : ", ");
                sb2.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                this.f22011u = sb2.toString();
            }
            this.f21996e0 = this.f21995d0;
            b2.h m10 = b2.a.f5233a.m();
            this.W = m10;
            this.f21997f0[0] = this.f21996e0;
            b2.h c10 = b2.a.f5233a.c("dppagobanderason", m10);
            this.X = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.Y = dVar;
                if (dVar != null) {
                    if (this.f21996e0 == null) {
                        this.f21996e0 = new SdtPagoBanderasOn(this.f28598a, this.f28599b);
                    }
                    this.f21996e0.entitytosdt(this.Y);
                }
            }
            SdtPagoBanderasOn sdtPagoBanderasOn = this.f21996e0;
            this.f21995d0 = sdtPagoBanderasOn;
            this.f22008r = sdtPagoBanderasOn.getgxTv_SdtPagoBanderasOn_Isorderonline();
            if (this.f21999i == 1) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f22011u);
                sb3.append(d0.strcmp(this.f22011u, "") == 0 ? "" : ", ");
                sb3.append("[\"C1cronometroconfirma\",\"Object\",\"sd:ccronometromone?");
                sb3.append(d0.URLEncode(d0.rtrim("N")));
                sb3.append(",");
                sb3.append(d0.URLEncode(d0.rtrim("S")));
                sb3.append("\"]");
                this.f22011u = sb3.toString();
            }
            this.f21992a0.c(this.f22004n + "gxvar_Isorderonline", d0.booltostr(this.f22008r));
            this.f21992a0.c(this.f22004n, "true");
        } else {
            this.f22008r = d0.boolval(this.f21992a0.b(this.f22004n + "gxvar_Isorderonline"));
        }
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Sdt_opcionespago(this.f21993b0);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21994c0);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Totalarticulos(this.f22001k);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Sucursalnombre(this.f22012v);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Flechaseleccion(this.O);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Flechaseleccion_gxi(this.f22013w);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Importetotal(this.f22002l);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Titulo(this.f22014x);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Nombre(this.f22015y);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Numerotarjeta(this.f22016z);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Imagentarjeta(this.P);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Imagentarjeta_gxi(this.A);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Mes(this.f22005o);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Anio(this.f22006p);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Cvv(this.B);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_td_reverso(this.Q);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_td_reverso_gxi(this.C);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_logo_openpay(this.R);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_logo_openpay_gxi(this.D);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_escudo(this.S);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Img_escudo_gxi(this.E);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Descripcionmensaje(this.F);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Mensajedescripciont1(this.G);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Mensajedescripciont2(this.H);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Campobusqueda(this.I);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Titulologo(this.T);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Titulologo_gxi(this.J);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Iconocierraaviso(this.U);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Iconocierraaviso_gxi(this.K);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Iconocancelacion(this.V);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Iconocancelacion_gxi(this.L);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Menuseccion(this.M);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Formatoseleccionado(this.N);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Porigen(this.f22003m);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Cuentamonedero(this.f22009s);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Smartdevicetype(this.f21999i);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Pedidoeditado(this.f22007q);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Cuentaemail(this.f22010t);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Isorderonline(this.f22008r);
        this.f21998g0.setgxTv_SdtSDPuntosBBVA_Level_DetailSdt_Gxdynprop("[ " + this.f22011u + " ]");
        this.f22011u = "";
        i();
    }
}
