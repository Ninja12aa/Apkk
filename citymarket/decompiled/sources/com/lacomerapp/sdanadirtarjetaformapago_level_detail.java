package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdanadirtarjetaformapago_level_detail extends y implements b2.g {
    private String A;
    private b2.h B;
    private b2.h C;
    private SdtSDAnadirTarjetaFormaPago_Level_DetailSdt[] D;
    private b2.b E;
    private h2.p F;
    private SdtSDAnadirTarjetaFormaPago_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private int f20476i;

    /* renamed from: j, reason: collision with root package name */
    private int f20477j;

    /* renamed from: k, reason: collision with root package name */
    private BigDecimal f20478k;

    /* renamed from: l, reason: collision with root package name */
    private String f20479l;

    /* renamed from: m, reason: collision with root package name */
    private String f20480m;

    /* renamed from: n, reason: collision with root package name */
    private String f20481n;

    /* renamed from: o, reason: collision with root package name */
    private String f20482o;

    /* renamed from: p, reason: collision with root package name */
    private String f20483p;

    /* renamed from: q, reason: collision with root package name */
    private String f20484q;

    /* renamed from: r, reason: collision with root package name */
    private String f20485r;

    /* renamed from: s, reason: collision with root package name */
    private String f20486s;

    /* renamed from: t, reason: collision with root package name */
    private String f20487t;

    /* renamed from: u, reason: collision with root package name */
    private String f20488u;

    /* renamed from: v, reason: collision with root package name */
    private String f20489v;

    /* renamed from: w, reason: collision with root package name */
    private String f20490w;

    /* renamed from: x, reason: collision with root package name */
    private String f20491x;

    /* renamed from: y, reason: collision with root package name */
    private String f20492y;

    /* renamed from: z, reason: collision with root package name */
    private String f20493z;

    public sdanadirtarjetaformapago_level_detail(int i10) {
        super(i10, new u0(sdanadirtarjetaformapago_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, SdtSDAnadirTarjetaFormaPago_Level_DetailSdt[] sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr) {
        this.f20482o = str;
        this.f20483p = str2;
        this.f20476i = i10;
        this.D = sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAnadirTarjetaFormaPago_Level_DetailSdt[] sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr = {new SdtSDAnadirTarjetaFormaPago_Level_DetailSdt()};
        j(hVar.k("AuxPagina"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAnadirTarjetaFormaPago_Level_Detail", null);
        SdtSDAnadirTarjetaFormaPago_Level_DetailSdt sdtSDAnadirTarjetaFormaPago_Level_DetailSdt = sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr[0];
        if (sdtSDAnadirTarjetaFormaPago_Level_DetailSdt != null) {
            sdtSDAnadirTarjetaFormaPago_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.G;
        h();
        g();
    }

    public void j(String str, String str2, int i10, SdtSDAnadirTarjetaFormaPago_Level_DetailSdt[] sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr) {
        k(str, str2, i10, sdtSDAnadirTarjetaFormaPago_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtSDAnadirTarjetaFormaPago_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20479l = "";
        this.E = b2.a.f5233a.k();
        this.f20484q = "";
        this.f20492y = "";
        this.f20485r = "";
        this.f20493z = "";
        this.f20486s = "";
        this.f20487t = "";
        this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20488u = "";
        this.A = "";
        this.f20489v = "";
        this.f20478k = h2.k.f28513a;
        this.f20490w = "";
        this.f20491x = "";
        this.f20480m = "";
        this.f20481n = "SDAnadirTarjetaFormaPago";
        this.f20480m = d0.time();
        this.f20481n = "SDAnadirTarjetaFormaPago";
        this.f20480m = d0.time();
    }

    protected void m() {
        String c10;
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f20476i, 8, 0);
        this.f20479l = str2;
        if (d0.strcmp(this.E.b(str2), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20484q);
            sb2.append(d0.strcmp(this.f20484q, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20484q = sb2.toString();
            if (d0.strcmp(this.f20483p, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "b16e2822-0ff5-4504-b139-d548c081c7b6";
            } else if (d0.strcmp(this.f20483p, "CM") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a";
            } else {
                if (d0.strcmp(this.f20483p, "F") == 0) {
                    this.f20492y = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.f20485r = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f20493z = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    c10 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.f20486s = h2.r.d(c10, this.f28599b.j());
                }
                b2.h m10 = b2.a.f5233a.m();
                this.B = m10;
                this.C = b2.a.f5233a.c("cache_borra", m10);
                this.f20487t = this.f20482o;
                this.E.c(this.f20479l + "gxvar_Pagina", this.f20487t);
                this.E.c(this.f20479l, "true");
            }
            this.f20492y = j10.c(str, "", g10);
            this.f20485r = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            this.f20493z = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            c10 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            this.f20486s = h2.r.d(c10, this.f28599b.j());
            b2.h m102 = b2.a.f5233a.m();
            this.B = m102;
            this.C = b2.a.f5233a.c("cache_borra", m102);
            this.f20487t = this.f20482o;
            this.E.c(this.f20479l + "gxvar_Pagina", this.f20487t);
            this.E.c(this.f20479l, "true");
        } else {
            this.f20487t = this.E.b(this.f20479l + "gxvar_Pagina");
        }
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sdtsugerenciabusqueda(this.F);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Totalarticulos(this.f20477j);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Sucursalnombre(this.f20488u);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion(this.A);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Flechaseleccion_gxi(this.f20489v);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Importetotal(this.f20478k);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Titulo(this.f20490w);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pagina(this.f20487t);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Campobusqueda(this.f20491x);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Formatoseleccionado(this.f20483p);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Auxpagina(this.f20482o);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Time(this.f20480m);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Pgmname(this.f20481n);
        this.G.setgxTv_SdtSDAnadirTarjetaFormaPago_Level_DetailSdt_Gxdynprop("[ " + this.f20484q + " ]");
        this.f20484q = "";
        i();
    }
}
