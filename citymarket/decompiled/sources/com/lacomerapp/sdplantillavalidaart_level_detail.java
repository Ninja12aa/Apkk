package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillavalidaart_level_detail extends y implements b2.g {
    private b2.b A;
    private h2.p B;
    private SdtSDPlantillaValidaArt_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private int f21737i;

    /* renamed from: j, reason: collision with root package name */
    private int f21738j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f21739k;

    /* renamed from: l, reason: collision with root package name */
    private String f21740l;

    /* renamed from: m, reason: collision with root package name */
    private String f21741m;

    /* renamed from: n, reason: collision with root package name */
    private String f21742n;

    /* renamed from: o, reason: collision with root package name */
    private String f21743o;

    /* renamed from: p, reason: collision with root package name */
    private String f21744p;

    /* renamed from: q, reason: collision with root package name */
    private String f21745q;

    /* renamed from: r, reason: collision with root package name */
    private String f21746r;

    /* renamed from: s, reason: collision with root package name */
    private String f21747s;

    /* renamed from: t, reason: collision with root package name */
    private String f21748t;

    /* renamed from: u, reason: collision with root package name */
    private String f21749u;

    /* renamed from: v, reason: collision with root package name */
    private String f21750v;

    /* renamed from: w, reason: collision with root package name */
    private String f21751w;

    /* renamed from: x, reason: collision with root package name */
    private String f21752x;

    /* renamed from: y, reason: collision with root package name */
    private String f21753y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDPlantillaValidaArt_Level_DetailSdt[] f21754z;

    public sdplantillavalidaart_level_detail(int i10) {
        super(i10, new u0(sdplantillavalidaart_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDPlantillaValidaArt_Level_DetailSdt[] sdtSDPlantillaValidaArt_Level_DetailSdtArr) {
        this.f21743o = str;
        this.f21744p = str2;
        this.f21737i = i10;
        this.f21754z = sdtSDPlantillaValidaArt_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaValidaArt_Level_DetailSdt[] sdtSDPlantillaValidaArt_Level_DetailSdtArr = {new SdtSDPlantillaValidaArt_Level_DetailSdt()};
        j(hVar.k("Origen"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaValidaArt_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaValidaArt_Level_Detail", null);
        SdtSDPlantillaValidaArt_Level_DetailSdt sdtSDPlantillaValidaArt_Level_DetailSdt = sdtSDPlantillaValidaArt_Level_DetailSdtArr[0];
        if (sdtSDPlantillaValidaArt_Level_DetailSdt != null) {
            sdtSDPlantillaValidaArt_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21754z[0] = this.C;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDPlantillaValidaArt_Level_DetailSdt[] sdtSDPlantillaValidaArt_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDPlantillaValidaArt_Level_DetailSdtArr);
    }

    public void l() {
        this.C = new SdtSDPlantillaValidaArt_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21740l = "";
        this.A = b2.a.f5233a.k();
        this.f21745q = "";
        this.f21752x = "";
        this.f21746r = "";
        this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21747s = "";
        this.f21753y = "";
        this.f21748t = "";
        this.f21739k = h2.k.f28513a;
        this.f21749u = "";
        this.f21750v = "";
        this.f21751w = "";
        this.f21741m = "";
        this.f21742n = "";
        this.f21742n = d0.time();
        this.f21741m = "SDPlantillaValidaArt";
        this.f21742n = d0.time();
        this.f21741m = "SDPlantillaValidaArt";
    }

    protected void m() {
        String c10;
        String str = "gxid_" + d0.str(this.f21737i, 8, 0);
        this.f21740l = str;
        if (d0.strcmp(this.A.b(str), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f21745q);
            sb2.append(d0.strcmp(this.f21745q, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f21745q = sb2.toString();
            if (d0.strcmp(this.f21744p, "LC") == 0 || d0.strcmp(this.f21744p, "CM") == 0) {
                this.f21752x = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                c10 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            } else {
                if (d0.strcmp(this.f21744p, "F") == 0) {
                    this.f21752x = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    c10 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                }
                this.A.c(this.f21740l, "true");
            }
            this.f21746r = h2.r.d(c10, this.f28599b.j());
            this.A.c(this.f21740l, "true");
        }
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sdtsugerenciabusqueda(this.B);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Totalarticulos(this.f21738j);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Sucursalnombre(this.f21747s);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion(this.f21753y);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Flechaseleccion_gxi(this.f21748t);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Importetotal(this.f21739k);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Titulo(this.f21749u);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Campobusqueda(this.f21750v);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Origen(this.f21743o);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Menuseccion(this.f21751w);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Formatoseleccionado(this.f21744p);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Pgmname(this.f21741m);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Time(this.f21742n);
        this.C.setgxTv_SdtSDPlantillaValidaArt_Level_DetailSdt_Gxdynprop("[ " + this.f21745q + " ]");
        this.f21745q = "";
        i();
    }
}
