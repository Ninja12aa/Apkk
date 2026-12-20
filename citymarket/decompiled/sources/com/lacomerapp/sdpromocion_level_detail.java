package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdpromocion_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private SdtSDPromocion_Level_DetailSdt[] C;
    private b2.b D;
    private h2.p E;
    private SdtSDPromocion_Level_DetailSdt F;

    /* renamed from: i, reason: collision with root package name */
    private int f21786i;

    /* renamed from: j, reason: collision with root package name */
    private int f21787j;

    /* renamed from: k, reason: collision with root package name */
    private long f21788k;

    /* renamed from: l, reason: collision with root package name */
    private String f21789l;

    /* renamed from: m, reason: collision with root package name */
    private String f21790m;

    /* renamed from: n, reason: collision with root package name */
    private String f21791n;

    /* renamed from: o, reason: collision with root package name */
    private String f21792o;

    /* renamed from: p, reason: collision with root package name */
    private String f21793p;

    /* renamed from: q, reason: collision with root package name */
    private String f21794q;

    /* renamed from: r, reason: collision with root package name */
    private String f21795r;

    /* renamed from: s, reason: collision with root package name */
    private String f21796s;

    /* renamed from: t, reason: collision with root package name */
    private String f21797t;

    /* renamed from: u, reason: collision with root package name */
    private String f21798u;

    /* renamed from: v, reason: collision with root package name */
    private String f21799v;

    /* renamed from: w, reason: collision with root package name */
    private String f21800w;

    /* renamed from: x, reason: collision with root package name */
    private String f21801x;

    /* renamed from: y, reason: collision with root package name */
    private String f21802y;

    /* renamed from: z, reason: collision with root package name */
    private String f21803z;

    public sdpromocion_level_detail(int i10) {
        super(i10, new u0(sdpromocion_level_detail.class), "");
    }

    private void k(long j10, String str, String str2, int i10, SdtSDPromocion_Level_DetailSdt[] sdtSDPromocion_Level_DetailSdtArr) {
        this.f21788k = j10;
        this.f21796s = str;
        this.f21797t = str2;
        this.f21786i = i10;
        this.C = sdtSDPromocion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPromocion_Level_DetailSdt[] sdtSDPromocion_Level_DetailSdtArr = {new SdtSDPromocion_Level_DetailSdt()};
        j(d0.lval(hVar.k("PasilloId")), hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDPromocion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPromocion_Level_Detail", null);
        SdtSDPromocion_Level_DetailSdt sdtSDPromocion_Level_DetailSdt = sdtSDPromocion_Level_DetailSdtArr[0];
        if (sdtSDPromocion_Level_DetailSdt != null) {
            sdtSDPromocion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.C[0] = this.F;
        h();
        g();
    }

    public void j(long j10, String str, String str2, int i10, SdtSDPromocion_Level_DetailSdt[] sdtSDPromocion_Level_DetailSdtArr) {
        k(j10, str, str2, i10, sdtSDPromocion_Level_DetailSdtArr);
    }

    public void l() {
        this.F = new SdtSDPromocion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21789l = "";
        this.D = b2.a.f5233a.k();
        this.f21798u = "";
        this.f21799v = "";
        this.f21800w = "";
        this.A = "";
        this.f21801x = "";
        this.B = "";
        this.f21802y = "";
        this.f21790m = "";
        this.f21791n = "";
        this.f21792o = "";
        this.f21793p = "";
        this.E = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21803z = "";
        this.f21794q = "";
        this.f21795r = "SDPromocion";
        this.f21794q = d0.time();
        this.f21795r = "SDPromocion";
        this.f21794q = d0.time();
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f21786i, 8, 0);
        this.f21789l = str2;
        if (d0.strcmp(this.D.b(str2), "") == 0) {
            this.f21798u = this.f21796s;
            this.f21799v = this.f21797t;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f21800w);
            sb3.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
            sb3.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f21800w = sb3.toString();
            if (d0.strcmp(this.f21798u, "LC") == 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f21800w);
                sb4.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb4.append("[\"Encabezado\",\"Class\",\"");
                sb4.append(d0.encodeJSON("TableFondoNaranja"));
                sb4.append("\"]");
                this.f21800w = sb4.toString();
                this.A = this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g());
                this.f21801x = h2.r.d(this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g()), this.f28599b.j());
                this.B = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f21802y = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.f21800w);
                sb5.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb5.append("[\"Tableimgglobo\",\"Class\",\"");
                sb5.append(d0.encodeJSON("TableGloboVerde"));
                sb5.append("\"]");
                this.f21800w = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.f21800w);
                sb6.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb6.append("[\"Tableescaneo\",\"Class\",\"");
                sb6.append(d0.encodeJSON("TableIconoNaranja48"));
                sb6.append("\"]");
                this.f21800w = sb6.toString();
                this.f21790m = "Txt_Logo_Bar_Comer";
                sb2 = new StringBuilder();
                sb2.append(this.f21800w);
                sb2.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_formato\",\"Class\",\"");
                str = this.f21790m;
            } else if (d0.strcmp(this.f21798u, "CM") == 0) {
                this.f21791n = "TableFondoCityMarket";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.f21800w);
                sb7.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb7.append("[\"Tableheader\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f21791n));
                sb7.append("\"]");
                this.f21800w = sb7.toString();
                this.A = this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g());
                this.f21801x = h2.r.d(this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g()), this.f28599b.j());
                this.B = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.f21802y = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.f21800w);
                sb8.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb8.append("[\"Tableimgglobo\",\"Class\",\"");
                sb8.append(d0.encodeJSON("TableGloboRojo"));
                sb8.append("\"]");
                this.f21800w = sb8.toString();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.f21800w);
                sb9.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb9.append("[\"Tableescaneo\",\"Class\",\"");
                sb9.append(d0.encodeJSON("TableIconoVino48"));
                sb9.append("\"]");
                this.f21800w = sb9.toString();
                this.f21792o = "Txt_Logo_Bar_CityMarket";
                sb2 = new StringBuilder();
                sb2.append(this.f21800w);
                sb2.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_formato\",\"Class\",\"");
                str = this.f21792o;
            } else {
                if (d0.strcmp(this.f21798u, "F") == 0) {
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(this.f21800w);
                    sb10.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                    sb10.append("[\"Encabezado\",\"Class\",\"");
                    sb10.append(d0.encodeJSON("TableFondoVerde"));
                    sb10.append("\"]");
                    this.f21800w = sb10.toString();
                    this.A = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.f21801x = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.B = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.f21802y = h2.r.d(this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g()), this.f28599b.j());
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(this.f21800w);
                    sb11.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                    sb11.append("[\"Tableimgglobo\",\"Class\",\"");
                    sb11.append(d0.encodeJSON("TableGloboNaranja"));
                    sb11.append("\"]");
                    this.f21800w = sb11.toString();
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.f21800w);
                    sb12.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                    sb12.append("[\"Tableescaneo\",\"Class\",\"");
                    sb12.append(d0.encodeJSON("TableIconoVerde48"));
                    sb12.append("\"]");
                    this.f21800w = sb12.toString();
                    this.f21793p = "Txt_Logo_Bar_Fresko";
                    sb2 = new StringBuilder();
                    sb2.append(this.f21800w);
                    sb2.append(d0.strcmp(this.f21800w, "") == 0 ? "" : ", ");
                    sb2.append("[\"Txt_formato\",\"Class\",\"");
                    str = this.f21793p;
                }
                this.D.c(this.f21789l + "gxvar_Formatoseleccionado", this.f21798u);
                this.D.c(this.f21789l + "gxvar_Menuseccion", this.f21799v);
                this.D.c(this.f21789l, "true");
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f21800w = sb2.toString();
            this.D.c(this.f21789l + "gxvar_Formatoseleccionado", this.f21798u);
            this.D.c(this.f21789l + "gxvar_Menuseccion", this.f21799v);
            this.D.c(this.f21789l, "true");
        } else {
            this.f21798u = this.D.b(this.f21789l + "gxvar_Formatoseleccionado");
            this.f21799v = this.D.b(this.f21789l + "gxvar_Menuseccion");
        }
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Sdtsugerenciabusqueda(this.E);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Totalarticulos(this.f21787j);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Campobusqueda(this.f21803z);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Formatoseleccionado(this.f21798u);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Pasilloid(this.f21788k);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Menuseccion(this.f21799v);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Time(this.f21794q);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Pgmname(this.f21795r);
        this.F.setgxTv_SdtSDPromocion_Level_DetailSdt_Gxdynprop("[ " + this.f21800w + " ]");
        this.f21800w = "";
        i();
    }
}
