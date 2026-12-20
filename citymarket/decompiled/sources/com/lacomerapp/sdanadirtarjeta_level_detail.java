package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdanadirtarjeta_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private b2.h C;
    private b2.h D;
    private SdtSDAnadirTarjeta_Level_DetailSdt[] E;
    private b2.b F;
    private h2.p G;
    private SdtSDAnadirTarjeta_Level_DetailSdt H;

    /* renamed from: i, reason: collision with root package name */
    private int f20458i;

    /* renamed from: j, reason: collision with root package name */
    private int f20459j;

    /* renamed from: k, reason: collision with root package name */
    private int f20460k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20461l;

    /* renamed from: m, reason: collision with root package name */
    private String f20462m;

    /* renamed from: n, reason: collision with root package name */
    private String f20463n;

    /* renamed from: o, reason: collision with root package name */
    private String f20464o;

    /* renamed from: p, reason: collision with root package name */
    private String f20465p;

    /* renamed from: q, reason: collision with root package name */
    private String f20466q;

    /* renamed from: r, reason: collision with root package name */
    private String f20467r;

    /* renamed from: s, reason: collision with root package name */
    private String f20468s;

    /* renamed from: t, reason: collision with root package name */
    private String f20469t;

    /* renamed from: u, reason: collision with root package name */
    private String f20470u;

    /* renamed from: v, reason: collision with root package name */
    private String f20471v;

    /* renamed from: w, reason: collision with root package name */
    private String f20472w;

    /* renamed from: x, reason: collision with root package name */
    private String f20473x;

    /* renamed from: y, reason: collision with root package name */
    private String f20474y;

    /* renamed from: z, reason: collision with root package name */
    private String f20475z;

    public sdanadirtarjeta_level_detail(int i10) {
        super(i10, new u0(sdanadirtarjeta_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDAnadirTarjeta_Level_DetailSdt[] sdtSDAnadirTarjeta_Level_DetailSdtArr) {
        this.f20465p = str;
        this.f20466q = str2;
        this.f20458i = i10;
        this.E = sdtSDAnadirTarjeta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAnadirTarjeta_Level_DetailSdt[] sdtSDAnadirTarjeta_Level_DetailSdtArr = {new SdtSDAnadirTarjeta_Level_DetailSdt()};
        j(hVar.k("auxPagina"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDAnadirTarjeta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAnadirTarjeta_Level_Detail", null);
        SdtSDAnadirTarjeta_Level_DetailSdt sdtSDAnadirTarjeta_Level_DetailSdt = sdtSDAnadirTarjeta_Level_DetailSdtArr[0];
        if (sdtSDAnadirTarjeta_Level_DetailSdt != null) {
            sdtSDAnadirTarjeta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.H;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDAnadirTarjeta_Level_DetailSdt[] sdtSDAnadirTarjeta_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDAnadirTarjeta_Level_DetailSdtArr);
    }

    public void l() {
        this.H = new SdtSDAnadirTarjeta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20462m = "";
        this.F = b2.a.f5233a.k();
        this.f20467r = "";
        this.f20475z = "";
        this.f20468s = "";
        this.A = "";
        this.f20469t = "";
        this.f20470u = "";
        this.G = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20471v = "";
        this.B = "";
        this.f20472w = "";
        this.f20461l = h2.k.f28513a;
        this.f20473x = "";
        this.f20474y = "";
        this.f20463n = "";
        this.f20464o = "SDAnadirTarjeta";
        this.f20463n = d0.time();
        this.f20464o = "SDAnadirTarjeta";
        this.f20463n = d0.time();
    }

    protected void m() {
        String c10;
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f20458i, 8, 0);
        this.f20462m = str2;
        if (d0.strcmp(this.F.b(str2), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20467r);
            sb2.append(d0.strcmp(this.f20467r, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20467r = sb2.toString();
            if (d0.strcmp(this.f20466q, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "b16e2822-0ff5-4504-b139-d548c081c7b6";
            } else if (d0.strcmp(this.f20466q, "CM") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a";
            } else {
                if (d0.strcmp(this.f20466q, "F") == 0) {
                    this.f20475z = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.f20468s = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.A = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    c10 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.f20469t = h2.r.d(c10, this.f28599b.j());
                }
                b2.h m10 = b2.a.f5233a.m();
                this.C = m10;
                this.D = b2.a.f5233a.c("cache_borra", m10);
                this.f20470u = this.f20465p;
                this.F.c(this.f20462m + "gxvar_Pagina", this.f20470u);
                this.F.c(this.f20462m, "true");
            }
            this.f20475z = j10.c(str, "", g10);
            this.f20468s = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            this.A = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            c10 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            this.f20469t = h2.r.d(c10, this.f28599b.j());
            b2.h m102 = b2.a.f5233a.m();
            this.C = m102;
            this.D = b2.a.f5233a.c("cache_borra", m102);
            this.f20470u = this.f20465p;
            this.F.c(this.f20462m + "gxvar_Pagina", this.f20470u);
            this.F.c(this.f20462m, "true");
        } else {
            this.f20470u = this.F.b(this.f20462m + "gxvar_Pagina");
        }
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(this.G);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Totalarticulos(this.f20459j);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Sucursalnombre(this.f20471v);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion(this.B);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Flechaseleccion_gxi(this.f20472w);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Importetotal(this.f20461l);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Titulo(this.f20473x);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pagina(this.f20470u);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Campobusqueda(this.f20474y);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Timercarrito(this.f20460k);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Formatoseleccionado(this.f20466q);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Auxpagina(this.f20465p);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Time(this.f20463n);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Pgmname(this.f20464o);
        this.H.setgxTv_SdtSDAnadirTarjeta_Level_DetailSdt_Gxdynprop("[ " + this.f20467r + " ]");
        this.f20467r = "";
        i();
    }
}
