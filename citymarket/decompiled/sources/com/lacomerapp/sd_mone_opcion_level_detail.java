package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_opcion_level_detail extends y implements b2.g {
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
    private SdtSD_Mone_Opcion_Level_DetailSdt[] W;
    private h2.p X;
    private SdtSD_Mone_Opcion_Level_DetailSdt Y;

    /* renamed from: i, reason: collision with root package name */
    private int f20126i;

    /* renamed from: j, reason: collision with root package name */
    private int f20127j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f20128k;

    /* renamed from: l, reason: collision with root package name */
    private String f20129l;

    /* renamed from: m, reason: collision with root package name */
    private String f20130m;

    /* renamed from: n, reason: collision with root package name */
    private String f20131n;

    /* renamed from: o, reason: collision with root package name */
    private String f20132o;

    /* renamed from: p, reason: collision with root package name */
    private String f20133p;

    /* renamed from: q, reason: collision with root package name */
    private String f20134q;

    /* renamed from: r, reason: collision with root package name */
    private String f20135r;

    /* renamed from: s, reason: collision with root package name */
    private String f20136s;

    /* renamed from: t, reason: collision with root package name */
    private String f20137t;

    /* renamed from: u, reason: collision with root package name */
    private String f20138u;

    /* renamed from: v, reason: collision with root package name */
    private String f20139v;

    /* renamed from: w, reason: collision with root package name */
    private String f20140w;

    /* renamed from: x, reason: collision with root package name */
    private String f20141x;

    /* renamed from: y, reason: collision with root package name */
    private String f20142y;

    /* renamed from: z, reason: collision with root package name */
    private String f20143z;

    public sd_mone_opcion_level_detail(int i10) {
        super(i10, new u0(sd_mone_opcion_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSD_Mone_Opcion_Level_DetailSdt[] sdtSD_Mone_Opcion_Level_DetailSdtArr) {
        this.f20131n = str;
        this.f20132o = str2;
        this.f20126i = i10;
        this.W = sdtSD_Mone_Opcion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Opcion_Level_DetailSdt[] sdtSD_Mone_Opcion_Level_DetailSdtArr = {new SdtSD_Mone_Opcion_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Opcion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Opcion_Level_Detail", null);
        SdtSD_Mone_Opcion_Level_DetailSdt sdtSD_Mone_Opcion_Level_DetailSdt = sdtSD_Mone_Opcion_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Opcion_Level_DetailSdt != null) {
            sdtSD_Mone_Opcion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.W[0] = this.Y;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSD_Mone_Opcion_Level_DetailSdt[] sdtSD_Mone_Opcion_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSD_Mone_Opcion_Level_DetailSdtArr);
    }

    public void l() {
        this.Y = new SdtSD_Mone_Opcion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.X = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20133p = "";
        this.K = "";
        this.f20134q = "";
        this.f20128k = h2.k.f28513a;
        this.f20135r = "";
        this.L = "";
        this.f20136s = "";
        this.M = "";
        this.f20137t = "";
        this.N = "";
        this.f20138u = "";
        this.O = "";
        this.f20139v = "";
        this.P = "";
        this.f20140w = "";
        this.Q = "";
        this.f20141x = "";
        this.R = "";
        this.f20142y = "";
        this.S = "";
        this.f20143z = "";
        this.T = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.U = "";
        this.D = "";
        this.E = "";
        this.V = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f20129l = "";
        this.f20130m = "SD_Mone_Opcion";
        this.f20129l = d0.time();
        this.f20130m = "SD_Mone_Opcion";
        this.f20129l = d0.time();
    }

    protected void m() {
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Sdtsugerenciabusqueda(this.X);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Totalarticulos(this.f20127j);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Sucursalnombre(this.f20133p);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Flechaseleccion(this.K);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Flechaseleccion_gxi(this.f20134q);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Importetotal(this.f20128k);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Titulo(this.f20135r);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Cuentamonedero(this.f20131n);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_tarjetav(this.L);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_tarjetav_gxi(this.f20136s);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_saldomon(this.M);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_saldomon_gxi(this.f20137t);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_abonarticket(this.N);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_abonarticket_gxi(this.f20138u);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_estadocta(this.O);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_estadocta_gxi(this.f20139v);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_puntobbva(this.P);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_puntobbva_gxi(this.f20140w);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_consultardatos(this.Q);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_consultardatos_gxi(this.f20141x);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_abonarsaldo(this.R);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_abonarsaldo_gxi(this.f20142y);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_pagoserv(this.S);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_pagoserv_gxi(this.f20143z);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_transferirtimbres(this.T);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Img_transferirtimbres_gxi(this.A);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Campobusqueda(this.B);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Detallemensaje(this.C);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Logo(this.U);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Logo_gxi(this.D);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Monederocodigo(this.E);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Alwayson(this.V);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Alwayson_gxi(this.F);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Menuseccion(this.G);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Formatoseleccionado(this.H);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Origenotp(this.I);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Tokenorigen(this.J);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Time(this.f20129l);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Pgmname(this.f20130m);
        this.Y.setgxTv_SdtSD_Mone_Opcion_Level_DetailSdt_Cuentaemail(this.f20132o);
        i();
    }
}
