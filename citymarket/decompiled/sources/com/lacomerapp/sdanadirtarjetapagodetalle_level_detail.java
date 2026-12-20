package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdanadirtarjetapagodetalle_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt[] G;
    private b2.b H;
    private SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt I;

    /* renamed from: i, reason: collision with root package name */
    private int f20494i;

    /* renamed from: j, reason: collision with root package name */
    private int f20495j;

    /* renamed from: k, reason: collision with root package name */
    private String f20496k;

    /* renamed from: l, reason: collision with root package name */
    private String f20497l;

    /* renamed from: m, reason: collision with root package name */
    private String f20498m;

    /* renamed from: n, reason: collision with root package name */
    private String f20499n;

    /* renamed from: o, reason: collision with root package name */
    private String f20500o;

    /* renamed from: p, reason: collision with root package name */
    private String f20501p;

    /* renamed from: q, reason: collision with root package name */
    private String f20502q;

    /* renamed from: r, reason: collision with root package name */
    private String f20503r;

    /* renamed from: s, reason: collision with root package name */
    private String f20504s;

    /* renamed from: t, reason: collision with root package name */
    private String f20505t;

    /* renamed from: u, reason: collision with root package name */
    private String f20506u;

    /* renamed from: v, reason: collision with root package name */
    private String f20507v;

    /* renamed from: w, reason: collision with root package name */
    private String f20508w;

    /* renamed from: x, reason: collision with root package name */
    private String f20509x;

    /* renamed from: y, reason: collision with root package name */
    private String f20510y;

    /* renamed from: z, reason: collision with root package name */
    private String f20511z;

    public sdanadirtarjetapagodetalle_level_detail(int i10) {
        super(i10, new u0(sdanadirtarjetapagodetalle_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt[] sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr) {
        this.f20507v = str;
        this.f20508w = str2;
        this.f20509x = str3;
        this.f20494i = i10;
        this.G = sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt[] sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr = {new SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt()};
        j(hVar.k("Pagina"), hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAnadirTarjetaPagoDetalle_Level_Detail", null);
        SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt = sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr[0];
        if (sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt != null) {
            sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.G[0] = this.I;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt[] sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr) {
        k(str, str2, str3, i10, sdtSDAnadirTarjetaPagoDetalle_Level_DetailSdtArr);
    }

    public void l() {
        this.I = new SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20496k = "";
        this.H = b2.a.f5233a.k();
        this.f20510y = "";
        this.f20511z = "";
        this.A = "";
        this.f20497l = "";
        this.E = "";
        this.B = "";
        this.F = "";
        this.C = "";
        this.f20498m = "";
        this.f20499n = "";
        this.f20500o = "";
        this.f20501p = "";
        this.f20502q = "";
        this.f20503r = "";
        this.f20504s = "";
        this.f20505t = "";
        this.D = "";
        this.f20506u = "SDAnadirTarjetaPagoDetalle";
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f20494i, 8, 0);
        this.f20496k = str2;
        if (d0.strcmp(this.H.b(str2), "") == 0) {
            this.f20510y = this.f20508w;
            this.f20511z = this.f20509x;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.A);
            sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            sb3.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.A = sb3.toString();
            if (d0.strcmp(this.f20510y, "LC") == 0) {
                this.f20497l = "TableFondoNaranja";
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.A);
                sb4.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb4.append("[\"Encabezado\",\"Class\",\"");
                sb4.append(d0.encodeJSON(this.f20497l));
                sb4.append("\"]");
                this.A = sb4.toString();
                this.E = this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g());
                this.B = h2.r.d(this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g()), this.f28599b.j());
                this.F = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.C = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f20498m = "TableGloboVerde";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.A);
                sb5.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb5.append("[\"Tableimgglobo\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f20498m));
                sb5.append("\"]");
                this.A = sb5.toString();
                this.f20499n = "TableIconoNaranja48";
                sb2 = new StringBuilder();
                sb2.append(this.A);
                sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb2.append("[\"Tableescaneo\",\"Class\",\"");
                str = this.f20499n;
            } else if (d0.strcmp(this.f20510y, "CM") == 0) {
                this.f20500o = "TableFondoCityMarket";
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.A);
                sb6.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb6.append("[\"Tableheader\",\"Class\",\"");
                sb6.append(d0.encodeJSON(this.f20500o));
                sb6.append("\"]");
                this.A = sb6.toString();
                this.E = this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g());
                this.B = h2.r.d(this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g()), this.f28599b.j());
                this.F = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.C = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f20501p = "TableGloboRojo";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.A);
                sb7.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb7.append("[\"Tableimgglobo\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f20501p));
                sb7.append("\"]");
                this.A = sb7.toString();
                this.f20502q = "TableIconoVino48";
                sb2 = new StringBuilder();
                sb2.append(this.A);
                sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb2.append("[\"Tableescaneo\",\"Class\",\"");
                str = this.f20502q;
            } else {
                if (d0.strcmp(this.f20510y, "F") == 0) {
                    this.f20503r = "TableFondoVerde";
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.A);
                    sb8.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb8.append("[\"Encabezado\",\"Class\",\"");
                    sb8.append(d0.encodeJSON(this.f20503r));
                    sb8.append("\"]");
                    this.A = sb8.toString();
                    this.E = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.B = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.F = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.C = h2.r.d(this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f20504s = "TableGloboNaranja";
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(this.A);
                    sb9.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb9.append("[\"Tableimgglobo\",\"Class\",\"");
                    sb9.append(d0.encodeJSON(this.f20504s));
                    sb9.append("\"]");
                    this.A = sb9.toString();
                    this.f20505t = "TableIconoVerde48";
                    sb2 = new StringBuilder();
                    sb2.append(this.A);
                    sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb2.append("[\"Tableescaneo\",\"Class\",\"");
                    str = this.f20505t;
                }
                this.H.c(this.f20496k + "gxvar_Formato", this.B);
                this.H.c(this.f20496k + "gxvar_Formatoseleccionado", this.f20510y);
                this.H.c(this.f20496k + "gxvar_Menuseccion", this.f20511z);
                this.H.c(this.f20496k, "true");
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.A = sb2.toString();
            this.H.c(this.f20496k + "gxvar_Formato", this.B);
            this.H.c(this.f20496k + "gxvar_Formatoseleccionado", this.f20510y);
            this.H.c(this.f20496k + "gxvar_Menuseccion", this.f20511z);
            this.H.c(this.f20496k, "true");
        } else {
            this.f20510y = this.H.b(this.f20496k + "gxvar_Formatoseleccionado");
            this.f20511z = this.H.b(this.f20496k + "gxvar_Menuseccion");
            this.B = this.H.b(this.f20496k + "gxvar_Formato");
            this.E = "";
        }
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato(this.E);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formato_gxi(this.B);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Totalarticulos(this.f20495j);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pagina(this.f20507v);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Campobusqueda(this.D);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Formatoseleccionado(this.f20510y);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Menuseccion(this.f20511z);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Pgmname(this.f20506u);
        this.I.setgxTv_SdtSDAnadirTarjetaPagoDetalle_Level_DetailSdt_Gxdynprop("[ " + this.A + " ]");
        this.A = "";
        i();
    }
}
