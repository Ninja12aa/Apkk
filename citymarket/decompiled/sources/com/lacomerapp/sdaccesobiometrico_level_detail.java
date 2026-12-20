package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdaccesobiometrico_level_detail extends y implements b2.g {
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
    private SdtSDAccesoBiometrico_Level_DetailSdt[] O;
    private b2.b P;
    private h2.p Q;
    private SdtSDAccesoBiometrico_Level_DetailSdt R;

    /* renamed from: i, reason: collision with root package name */
    private int f20367i;

    /* renamed from: j, reason: collision with root package name */
    private int f20368j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f20369k;

    /* renamed from: l, reason: collision with root package name */
    private String f20370l;

    /* renamed from: m, reason: collision with root package name */
    private String f20371m;

    /* renamed from: n, reason: collision with root package name */
    private String f20372n;

    /* renamed from: o, reason: collision with root package name */
    private String f20373o;

    /* renamed from: p, reason: collision with root package name */
    private String f20374p;

    /* renamed from: q, reason: collision with root package name */
    private String f20375q;

    /* renamed from: r, reason: collision with root package name */
    private String f20376r;

    /* renamed from: s, reason: collision with root package name */
    private String f20377s;

    /* renamed from: t, reason: collision with root package name */
    private String f20378t;

    /* renamed from: u, reason: collision with root package name */
    private String f20379u;

    /* renamed from: v, reason: collision with root package name */
    private String f20380v;

    /* renamed from: w, reason: collision with root package name */
    private String f20381w;

    /* renamed from: x, reason: collision with root package name */
    private String f20382x;

    /* renamed from: y, reason: collision with root package name */
    private String f20383y;

    /* renamed from: z, reason: collision with root package name */
    private String f20384z;

    public sdaccesobiometrico_level_detail(int i10) {
        super(i10, new u0(sdaccesobiometrico_level_detail.class), "");
    }

    private void k(int i10, SdtSDAccesoBiometrico_Level_DetailSdt[] sdtSDAccesoBiometrico_Level_DetailSdtArr) {
        this.f20367i = i10;
        this.O = sdtSDAccesoBiometrico_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAccesoBiometrico_Level_DetailSdt[] sdtSDAccesoBiometrico_Level_DetailSdtArr = {new SdtSDAccesoBiometrico_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtSDAccesoBiometrico_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAccesoBiometrico_Level_Detail", null);
        SdtSDAccesoBiometrico_Level_DetailSdt sdtSDAccesoBiometrico_Level_DetailSdt = sdtSDAccesoBiometrico_Level_DetailSdtArr[0];
        if (sdtSDAccesoBiometrico_Level_DetailSdt != null) {
            sdtSDAccesoBiometrico_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.O[0] = this.R;
        h();
        g();
    }

    public void j(int i10, SdtSDAccesoBiometrico_Level_DetailSdt[] sdtSDAccesoBiometrico_Level_DetailSdtArr) {
        k(i10, sdtSDAccesoBiometrico_Level_DetailSdtArr);
    }

    public void l() {
        this.R = new SdtSDAccesoBiometrico_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20370l = "";
        this.P = b2.a.f5233a.k();
        this.f20373o = "";
        this.Q = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20374p = "";
        this.G = "";
        this.f20375q = "";
        this.f20369k = h2.k.f28513a;
        this.f20376r = "";
        this.H = "";
        this.f20377s = "";
        this.I = "";
        this.f20378t = "";
        this.J = "";
        this.f20379u = "";
        this.K = "";
        this.f20380v = "";
        this.L = "";
        this.f20381w = "";
        this.f20382x = "";
        this.f20383y = "";
        this.f20384z = "";
        this.A = "";
        this.M = "";
        this.B = "";
        this.C = "";
        this.N = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f20371m = "";
        this.f20372n = "SDAccesoBiometrico";
        this.f20371m = d0.time();
        this.f20372n = "SDAccesoBiometrico";
        this.f20371m = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20367i, 8, 0);
        this.f20370l = str;
        if (d0.strcmp(this.P.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20373o);
            sb2.append(d0.strcmp(this.f20373o, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20373o = sb2.toString();
            this.P.c(this.f20370l, "true");
        }
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Sdtsugerenciabusqueda(this.Q);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Totalarticulos(this.f20368j);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Sucursalnombre(this.f20374p);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Flechaseleccion(this.G);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Flechaseleccion_gxi(this.f20375q);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Importetotal(this.f20369k);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Titulo(this.f20376r);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Icon_bio(this.H);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Icon_bio_gxi(this.f20377s);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonsi(this.I);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonsi_gxi(this.f20378t);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonno(this.J);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonno_gxi(this.f20379u);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonsi1(this.K);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonsi1_gxi(this.f20380v);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonno1(this.L);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Botonno1_gxi(this.f20381w);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Campobusqueda(this.f20382x);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Usuario(this.f20383y);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Clave(this.f20384z);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Descripcionmensaje(this.A);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Logo(this.M);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Logo_gxi(this.B);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Codigovermn(this.C);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Alwayson(this.N);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Alwayson_gxi(this.D);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Menuseccion(this.E);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Formatoseleccionado(this.F);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Time(this.f20371m);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Pgmname(this.f20372n);
        this.R.setgxTv_SdtSDAccesoBiometrico_Level_DetailSdt_Gxdynprop("[ " + this.f20373o + " ]");
        this.f20373o = "";
        i();
    }
}
