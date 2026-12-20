package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillasucursales_level_detail extends y implements b2.g {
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
    private String W;
    private String X;
    private SdtSDPlantillaSucursales_Level_DetailSdt[] Y;
    private b2.b Z;

    /* renamed from: a0, reason: collision with root package name */
    private h2.p f21716a0;

    /* renamed from: b0, reason: collision with root package name */
    private h2.p f21717b0;

    /* renamed from: c0, reason: collision with root package name */
    private SdtSDPlantillaSucursales_Level_DetailSdt f21718c0;

    /* renamed from: i, reason: collision with root package name */
    private short f21719i;

    /* renamed from: j, reason: collision with root package name */
    private int f21720j;

    /* renamed from: k, reason: collision with root package name */
    private int f21721k;

    /* renamed from: l, reason: collision with root package name */
    private int f21722l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f21723m;

    /* renamed from: n, reason: collision with root package name */
    private String f21724n;

    /* renamed from: o, reason: collision with root package name */
    private String f21725o;

    /* renamed from: p, reason: collision with root package name */
    private String f21726p;

    /* renamed from: q, reason: collision with root package name */
    private String f21727q;

    /* renamed from: r, reason: collision with root package name */
    private String f21728r;

    /* renamed from: s, reason: collision with root package name */
    private String f21729s;

    /* renamed from: t, reason: collision with root package name */
    private String f21730t;

    /* renamed from: u, reason: collision with root package name */
    private String f21731u;

    /* renamed from: v, reason: collision with root package name */
    private String f21732v;

    /* renamed from: w, reason: collision with root package name */
    private String f21733w;

    /* renamed from: x, reason: collision with root package name */
    private String f21734x;

    /* renamed from: y, reason: collision with root package name */
    private String f21735y;

    /* renamed from: z, reason: collision with root package name */
    private String f21736z;

    public sdplantillasucursales_level_detail(int i10) {
        super(i10, new u0(sdplantillasucursales_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDPlantillaSucursales_Level_DetailSdt[] sdtSDPlantillaSucursales_Level_DetailSdtArr) {
        this.f21727q = str;
        this.f21720j = i10;
        this.Y = sdtSDPlantillaSucursales_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaSucursales_Level_DetailSdt[] sdtSDPlantillaSucursales_Level_DetailSdtArr = {new SdtSDPlantillaSucursales_Level_DetailSdt()};
        j(hVar.k("ImagenUrl"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaSucursales_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaSucursales_Level_Detail", null);
        SdtSDPlantillaSucursales_Level_DetailSdt sdtSDPlantillaSucursales_Level_DetailSdt = sdtSDPlantillaSucursales_Level_DetailSdtArr[0];
        if (sdtSDPlantillaSucursales_Level_DetailSdt != null) {
            sdtSDPlantillaSucursales_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.Y[0] = this.f21718c0;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDPlantillaSucursales_Level_DetailSdt[] sdtSDPlantillaSucursales_Level_DetailSdtArr) {
        k(str, i10, sdtSDPlantillaSucursales_Level_DetailSdtArr);
    }

    public void l() {
        this.f21718c0 = new SdtSDPlantillaSucursales_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21724n = "";
        this.Z = b2.a.f5233a.k();
        this.f21728r = "";
        this.f21729s = "";
        this.Q = "";
        this.f21730t = "";
        this.f21716a0 = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21717b0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21731u = "";
        this.R = "";
        this.f21732v = "";
        this.f21723m = h2.k.f28513a;
        this.f21733w = "";
        this.f21734x = "";
        this.S = "";
        this.f21735y = "";
        this.f21736z = "";
        this.A = "";
        this.T = "";
        this.B = "";
        this.U = "";
        this.C = "";
        this.V = "";
        this.D = "";
        this.W = "";
        this.E = "";
        this.X = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.f21725o = "";
        this.f21726p = "";
        this.f21726p = d0.time();
        this.f21725o = "SDPlantillaSucursales";
        this.f21726p = d0.time();
        this.f21725o = "SDPlantillaSucursales";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21720j, 8, 0);
        this.f21724n = str;
        if (d0.strcmp(this.Z.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f21728r);
            sb2.append(d0.strcmp(this.f21728r, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f21728r = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f21728r);
            sb3.append(d0.strcmp(this.f21728r, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f21728r = sb3.toString();
            this.f21729s = "";
            String str2 = this.f21727q;
            this.Q = str2;
            this.f21730t = h2.r.d(str2, this.f28599b.j());
            this.Z.c(this.f21724n + "gxvar_Imggps", this.f21730t);
            this.Z.c(this.f21724n, "true");
        } else {
            this.f21730t = this.Z.b(this.f21724n + "gxvar_Imggps");
            this.Q = "";
        }
        this.f21719i = (short) 0;
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Listasucursales(this.f21716a0);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21717b0);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Totalarticulos(this.f21721k);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre(this.f21731u);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion(this.R);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Flechaseleccion_gxi(this.f21732v);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Importetotal(this.f21723m);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Titulo(this.f21733w);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldescripcion(this.f21734x);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin(this.S);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgpin_gxi(this.f21735y);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia(this.f21736z);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Direccion(this.A);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion(this.T);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imgdireccion_gxi(this.B);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps(this.Q);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imggps_gxi(this.f21730t);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer(this.U);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logolacomer_gxi(this.C);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko(this.V);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logofresko_gxi(this.D);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity(this.W);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logocity_gxi(this.E);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa(this.X);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Logosumesa_gxi(this.F);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldesc(this.G);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaldireccion(this.H);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursaltelefono(this.I);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalhorario(this.J);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Campobusqueda(this.K);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Descripcionmensaje(this.L);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Sucursalnombre1(this.M);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Distancia1(this.N);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Timercarrito(this.f21722l);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Formatoseleccionado(this.O);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Menuseccion(this.P);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Pgmname(this.f21725o);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Time(this.f21726p);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Imagenurl(this.f21727q);
        this.f21718c0.setgxTv_SdtSDPlantillaSucursales_Level_DetailSdt_Gxdynprop("[ " + this.f21728r + " ]");
        this.f21728r = "";
        i();
    }
}
