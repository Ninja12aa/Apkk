package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdbonimenu_level_detail extends y implements b2.g {
    private b2.b A;
    private h2.p B;
    private SdtSDBoniMenu_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private int f20584i;

    /* renamed from: j, reason: collision with root package name */
    private int f20585j;

    /* renamed from: k, reason: collision with root package name */
    private int f20586k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20587l;

    /* renamed from: m, reason: collision with root package name */
    private String f20588m;

    /* renamed from: n, reason: collision with root package name */
    private String f20589n;

    /* renamed from: o, reason: collision with root package name */
    private String f20590o;

    /* renamed from: p, reason: collision with root package name */
    private String f20591p;

    /* renamed from: q, reason: collision with root package name */
    private String f20592q;

    /* renamed from: r, reason: collision with root package name */
    private String f20593r;

    /* renamed from: s, reason: collision with root package name */
    private String f20594s;

    /* renamed from: t, reason: collision with root package name */
    private String f20595t;

    /* renamed from: u, reason: collision with root package name */
    private String f20596u;

    /* renamed from: v, reason: collision with root package name */
    private String f20597v;

    /* renamed from: w, reason: collision with root package name */
    private String f20598w;

    /* renamed from: x, reason: collision with root package name */
    private String f20599x;

    /* renamed from: y, reason: collision with root package name */
    private String f20600y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDBoniMenu_Level_DetailSdt[] f20601z;

    public sdbonimenu_level_detail(int i10) {
        super(i10, new u0(sdbonimenu_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDBoniMenu_Level_DetailSdt[] sdtSDBoniMenu_Level_DetailSdtArr) {
        this.f20591p = str;
        this.f20592q = str2;
        this.f20584i = i10;
        this.f20601z = sdtSDBoniMenu_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDBoniMenu_Level_DetailSdt[] sdtSDBoniMenu_Level_DetailSdtArr = {new SdtSDBoniMenu_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDBoniMenu_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDBoniMenu_Level_Detail", null);
        SdtSDBoniMenu_Level_DetailSdt sdtSDBoniMenu_Level_DetailSdt = sdtSDBoniMenu_Level_DetailSdtArr[0];
        if (sdtSDBoniMenu_Level_DetailSdt != null) {
            sdtSDBoniMenu_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20601z[0] = this.C;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDBoniMenu_Level_DetailSdt[] sdtSDBoniMenu_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDBoniMenu_Level_DetailSdtArr);
    }

    public void l() {
        this.C = new SdtSDBoniMenu_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20588m = "";
        this.A = b2.a.f5233a.k();
        this.f20593r = "";
        this.f20594s = "";
        this.f20595t = "";
        this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20596u = "";
        this.f20600y = "";
        this.f20597v = "";
        this.f20587l = h2.k.f28513a;
        this.f20598w = "";
        this.f20599x = "";
        this.f20589n = "";
        this.f20590o = "SDBoniMenu";
        this.f20589n = d0.time();
        this.f20590o = "SDBoniMenu";
        this.f20589n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20584i, 8, 0);
        this.f20588m = str;
        if (d0.strcmp(this.A.b(str), "") == 0) {
            this.f20593r = this.f20591p;
            this.f20594s = this.f20592q;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20595t);
            sb2.append(d0.strcmp(this.f20595t, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20595t = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20595t);
            sb3.append(d0.strcmp(this.f20595t, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20595t = sb3.toString();
            this.f20594s = this.f20592q;
            this.A.c(this.f20588m + "gxvar_Menuseccion", this.f20594s);
            this.A.c(this.f20588m + "gxvar_Formatoseleccionado", this.f20593r);
            this.A.c(this.f20588m, "true");
        } else {
            this.f20593r = this.A.b(this.f20588m + "gxvar_Formatoseleccionado");
            this.f20594s = this.A.b(this.f20588m + "gxvar_Menuseccion");
        }
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Sdtsugerenciabusqueda(this.B);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Totalarticulos(this.f20585j);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Sucursalnombre(this.f20596u);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion(this.f20600y);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Flechaseleccion_gxi(this.f20597v);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Importetotal(this.f20587l);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Titulo(this.f20598w);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Campobusqueda(this.f20599x);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Timercarrito(this.f20586k);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Menuseccion(this.f20594s);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Formatoseleccionado(this.f20593r);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Time(this.f20589n);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Pgmname(this.f20590o);
        this.C.setgxTv_SdtSDBoniMenu_Level_DetailSdt_Gxdynprop("[ " + this.f20595t + " ]");
        this.f20595t = "";
        i();
    }
}
