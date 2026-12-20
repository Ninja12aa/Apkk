package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdboniregistro_level_detail extends y implements b2.g {
    private String A;
    private SdtSDBoniRegistro_Level_DetailSdt[] B;
    private b2.b C;
    private h2.p D;
    private SdtSDBoniRegistro_Level_DetailSdt E;

    /* renamed from: i, reason: collision with root package name */
    private int f20602i;

    /* renamed from: j, reason: collision with root package name */
    private int f20603j;

    /* renamed from: k, reason: collision with root package name */
    private int f20604k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20605l;

    /* renamed from: m, reason: collision with root package name */
    private String f20606m;

    /* renamed from: n, reason: collision with root package name */
    private String f20607n;

    /* renamed from: o, reason: collision with root package name */
    private String f20608o;

    /* renamed from: p, reason: collision with root package name */
    private String f20609p;

    /* renamed from: q, reason: collision with root package name */
    private String f20610q;

    /* renamed from: r, reason: collision with root package name */
    private String f20611r;

    /* renamed from: s, reason: collision with root package name */
    private String f20612s;

    /* renamed from: t, reason: collision with root package name */
    private String f20613t;

    /* renamed from: u, reason: collision with root package name */
    private String f20614u;

    /* renamed from: v, reason: collision with root package name */
    private String f20615v;

    /* renamed from: w, reason: collision with root package name */
    private String f20616w;

    /* renamed from: x, reason: collision with root package name */
    private String f20617x;

    /* renamed from: y, reason: collision with root package name */
    private String f20618y;

    /* renamed from: z, reason: collision with root package name */
    private String f20619z;

    public sdboniregistro_level_detail(int i10) {
        super(i10, new u0(sdboniregistro_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDBoniRegistro_Level_DetailSdt[] sdtSDBoniRegistro_Level_DetailSdtArr) {
        this.f20609p = str;
        this.f20610q = str2;
        this.f20602i = i10;
        this.B = sdtSDBoniRegistro_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDBoniRegistro_Level_DetailSdt[] sdtSDBoniRegistro_Level_DetailSdtArr = {new SdtSDBoniRegistro_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDBoniRegistro_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDBoniRegistro_Level_Detail", null);
        SdtSDBoniRegistro_Level_DetailSdt sdtSDBoniRegistro_Level_DetailSdt = sdtSDBoniRegistro_Level_DetailSdtArr[0];
        if (sdtSDBoniRegistro_Level_DetailSdt != null) {
            sdtSDBoniRegistro_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.B[0] = this.E;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDBoniRegistro_Level_DetailSdt[] sdtSDBoniRegistro_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDBoniRegistro_Level_DetailSdtArr);
    }

    public void l() {
        this.E = new SdtSDBoniRegistro_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20606m = "";
        this.C = b2.a.f5233a.k();
        this.f20611r = "";
        this.f20612s = "";
        this.f20613t = "";
        this.D = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20614u = "";
        this.A = "";
        this.f20615v = "";
        this.f20605l = h2.k.f28513a;
        this.f20616w = "";
        this.f20617x = "";
        this.f20618y = "";
        this.f20619z = "";
        this.f20607n = "";
        this.f20608o = "SDBoniRegistro";
        this.f20607n = d0.time();
        this.f20608o = "SDBoniRegistro";
        this.f20607n = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20602i, 8, 0);
        this.f20606m = str;
        if (d0.strcmp(this.C.b(str), "") == 0) {
            this.f20611r = this.f20609p;
            this.f20612s = this.f20610q;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20613t);
            sb2.append(d0.strcmp(this.f20613t, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20613t = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20613t);
            sb3.append(d0.strcmp(this.f20613t, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20613t = sb3.toString();
            this.f20612s = this.f20610q;
            this.C.c(this.f20606m + "gxvar_Menuseccion", this.f20612s);
            this.C.c(this.f20606m + "gxvar_Formatoseleccionado", this.f20611r);
            this.C.c(this.f20606m, "true");
        } else {
            this.f20611r = this.C.b(this.f20606m + "gxvar_Formatoseleccionado");
            this.f20612s = this.C.b(this.f20606m + "gxvar_Menuseccion");
        }
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sdtsugerenciabusqueda(this.D);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Totalarticulos(this.f20603j);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Sucursalnombre(this.f20614u);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion(this.A);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Flechaseleccion_gxi(this.f20615v);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Importetotal(this.f20605l);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Titulo(this.f20616w);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_numero(this.f20617x);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_P_correo(this.f20618y);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Campobusqueda(this.f20619z);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Timercarrito(this.f20604k);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Menuseccion(this.f20612s);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Formatoseleccionado(this.f20611r);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Time(this.f20607n);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Pgmname(this.f20608o);
        this.E.setgxTv_SdtSDBoniRegistro_Level_DetailSdt_Gxdynprop("[ " + this.f20613t + " ]");
        this.f20613t = "";
        i();
    }
}
