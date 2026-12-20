package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdpuntosdisponibles_level_detail extends y implements b2.g {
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
    private SdtSDPuntosDisponibles_Level_DetailSdt[] R;
    private b2.b S;
    private h2.p T;
    private SdtSDPuntosDisponibles_Level_DetailSdt U;

    /* renamed from: i, reason: collision with root package name */
    private byte f22017i;

    /* renamed from: j, reason: collision with root package name */
    private int f22018j;

    /* renamed from: k, reason: collision with root package name */
    private int f22019k;

    /* renamed from: l, reason: collision with root package name */
    private int f22020l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f22021m;

    /* renamed from: n, reason: collision with root package name */
    private String f22022n;

    /* renamed from: o, reason: collision with root package name */
    private String f22023o;

    /* renamed from: p, reason: collision with root package name */
    private String f22024p;

    /* renamed from: q, reason: collision with root package name */
    private String f22025q;

    /* renamed from: r, reason: collision with root package name */
    private String f22026r;

    /* renamed from: s, reason: collision with root package name */
    private String f22027s;

    /* renamed from: t, reason: collision with root package name */
    private String f22028t;

    /* renamed from: u, reason: collision with root package name */
    private String f22029u;

    /* renamed from: v, reason: collision with root package name */
    private String f22030v;

    /* renamed from: w, reason: collision with root package name */
    private String f22031w;

    /* renamed from: x, reason: collision with root package name */
    private String f22032x;

    /* renamed from: y, reason: collision with root package name */
    private String f22033y;

    /* renamed from: z, reason: collision with root package name */
    private String f22034z;

    public sdpuntosdisponibles_level_detail(int i10) {
        super(i10, new u0(sdpuntosdisponibles_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, byte b10, int i10, SdtSDPuntosDisponibles_Level_DetailSdt[] sdtSDPuntosDisponibles_Level_DetailSdtArr) {
        this.f22024p = str;
        this.f22025q = str2;
        this.f22026r = str3;
        this.f22027s = str4;
        this.f22028t = str5;
        this.f22029u = str6;
        this.f22022n = str7;
        this.f22017i = b10;
        this.f22018j = i10;
        this.R = sdtSDPuntosDisponibles_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPuntosDisponibles_Level_DetailSdt[] sdtSDPuntosDisponibles_Level_DetailSdtArr = {new SdtSDPuntosDisponibles_Level_DetailSdt()};
        j(hVar.k("pCuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("nombre"), hVar.k("Token"), hVar.k("DeviceID"), hVar.k("ResponsePuntosJSON"), hVar.k("pOrigen"), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("gxid")), sdtSDPuntosDisponibles_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPuntosDisponibles_Level_Detail", null);
        SdtSDPuntosDisponibles_Level_DetailSdt sdtSDPuntosDisponibles_Level_DetailSdt = sdtSDPuntosDisponibles_Level_DetailSdtArr[0];
        if (sdtSDPuntosDisponibles_Level_DetailSdt != null) {
            sdtSDPuntosDisponibles_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.R[0] = this.U;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, String str5, String str6, String str7, byte b10, int i10, SdtSDPuntosDisponibles_Level_DetailSdt[] sdtSDPuntosDisponibles_Level_DetailSdtArr) {
        k(str, str2, str3, str4, str5, str6, str7, b10, i10, sdtSDPuntosDisponibles_Level_DetailSdtArr);
    }

    public void l() {
        this.U = new SdtSDPuntosDisponibles_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22023o = "";
        this.S = b2.a.f5233a.k();
        this.f22030v = "";
        this.T = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22031w = "";
        this.M = "";
        this.f22032x = "";
        this.f22021m = h2.k.f28513a;
        this.f22033y = "";
        this.N = "";
        this.f22034z = "";
        this.A = "";
        this.O = "";
        this.B = "";
        this.P = "";
        this.C = "";
        this.D = "";
        this.Q = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f22018j, 8, 0);
        this.f22023o = str;
        if (d0.strcmp(this.S.b(str), "") == 0) {
            if (this.f22017i == 1) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f22030v);
                sb2.append(d0.strcmp(this.f22030v, "") == 0 ? "" : ", ");
                sb2.append("[\"Componentecronometro\",\"Object\",\"sd:ccronometromone?");
                sb2.append(d0.URLEncode(d0.rtrim("N")));
                sb2.append(",");
                sb2.append(d0.URLEncode(d0.rtrim("S")));
                sb2.append("\"]");
                this.f22030v = sb2.toString();
            }
            this.S.c(this.f22023o, "true");
        }
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Sdtsugerenciabusqueda(this.T);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Totalarticulos(this.f22019k);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Sucursalnombre(this.f22031w);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Flechaseleccion(this.M);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Flechaseleccion_gxi(this.f22032x);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Importetotal(this.f22021m);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Titulo(this.f22033y);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Imagentarjeta(this.N);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Imagentarjeta_gxi(this.f22034z);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Cuentamonedero(this.A);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Puntos(this.f22020l);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Img_logo_openpay(this.O);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Img_logo_openpay_gxi(this.B);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Img_escudo(this.P);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Img_escudo_gxi(this.C);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Descripcionmensaje(this.D);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Logo(this.Q);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Logo_gxi(this.E);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Mensajetitulo(this.F);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Mensajedescripcion(this.G);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Nip(this.H);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Monederocodigo(this.I);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Campobusqueda(this.J);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Menuseccion(this.K);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Formatoseleccionado(this.L);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Cuentaemail(this.f22025q);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Porigen(this.f22022n);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Deviceid(this.f22028t);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Token(this.f22027s);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Nombre(this.f22026r);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Pcuentamonedero(this.f22024p);
        this.U.setgxTv_SdtSDPuntosDisponibles_Level_DetailSdt_Gxdynprop("[ " + this.f22030v + " ]");
        this.f22030v = "";
        i();
    }
}
