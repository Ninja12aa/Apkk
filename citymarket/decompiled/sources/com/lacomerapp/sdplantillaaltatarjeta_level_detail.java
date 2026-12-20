package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdplantillaaltatarjeta_level_detail extends y implements b2.g {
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
    private boolean R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f21384a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21385b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f21386c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f21387d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f21388e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f21389f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f21390g0;

    /* renamed from: h0, reason: collision with root package name */
    private SdtSDPlantillaAltaTarjeta_Level_DetailSdt[] f21391h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f21392i;

    /* renamed from: i0, reason: collision with root package name */
    private b2.b f21393i0;

    /* renamed from: j, reason: collision with root package name */
    private int f21394j;

    /* renamed from: j0, reason: collision with root package name */
    private h2.p f21395j0;

    /* renamed from: k, reason: collision with root package name */
    private int f21396k;

    /* renamed from: k0, reason: collision with root package name */
    private SdtSDPlantillaAltaTarjeta_Level_DetailSdt f21397k0;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f21398l;

    /* renamed from: m, reason: collision with root package name */
    private String f21399m;

    /* renamed from: n, reason: collision with root package name */
    private String f21400n;

    /* renamed from: o, reason: collision with root package name */
    private String f21401o;

    /* renamed from: p, reason: collision with root package name */
    private String f21402p;

    /* renamed from: q, reason: collision with root package name */
    private String f21403q;

    /* renamed from: r, reason: collision with root package name */
    private String f21404r;

    /* renamed from: s, reason: collision with root package name */
    private String f21405s;

    /* renamed from: t, reason: collision with root package name */
    private String f21406t;

    /* renamed from: u, reason: collision with root package name */
    private String f21407u;

    /* renamed from: v, reason: collision with root package name */
    private String f21408v;

    /* renamed from: w, reason: collision with root package name */
    private String f21409w;

    /* renamed from: x, reason: collision with root package name */
    private String f21410x;

    /* renamed from: y, reason: collision with root package name */
    private String f21411y;

    /* renamed from: z, reason: collision with root package name */
    private String f21412z;

    public sdplantillaaltatarjeta_level_detail(int i10) {
        super(i10, new u0(sdplantillaaltatarjeta_level_detail.class), "");
    }

    private void k(byte b10, boolean z10, String str, String str2, int i10, SdtSDPlantillaAltaTarjeta_Level_DetailSdt[] sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr) {
        this.f21392i = b10;
        this.R = z10;
        this.S = str;
        this.T = str2;
        this.f21394j = i10;
        this.f21391h0 = sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaAltaTarjeta_Level_DetailSdt[] sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr = {new SdtSDPlantillaAltaTarjeta_Level_DetailSdt()};
        j((byte) d0.lval(hVar.k("TipoTarjeta")), d0.boolval(hVar.k("isExito")), hVar.k("FormatoSel"), hVar.k("MenuSeccionSel"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaAltaTarjeta_Level_Detail", null);
        SdtSDPlantillaAltaTarjeta_Level_DetailSdt sdtSDPlantillaAltaTarjeta_Level_DetailSdt = sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr[0];
        if (sdtSDPlantillaAltaTarjeta_Level_DetailSdt != null) {
            sdtSDPlantillaAltaTarjeta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21391h0[0] = this.f21397k0;
        h();
        g();
    }

    public void j(byte b10, boolean z10, String str, String str2, int i10, SdtSDPlantillaAltaTarjeta_Level_DetailSdt[] sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr) {
        k(b10, z10, str, str2, i10, sdtSDPlantillaAltaTarjeta_Level_DetailSdtArr);
    }

    public void l() {
        this.f21397k0 = new SdtSDPlantillaAltaTarjeta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21399m = "";
        this.f21393i0 = b2.a.f5233a.k();
        this.U = "";
        this.V = "";
        this.W = "";
        this.f21400n = "";
        this.f21401o = "";
        this.f21402p = "";
        this.f21403q = "";
        this.f21404r = "";
        this.f21388e0 = "";
        this.X = "";
        this.f21389f0 = "";
        this.Y = "";
        this.f21405s = "";
        this.f21406t = "";
        this.f21407u = "";
        this.f21390g0 = "";
        this.Z = "";
        this.f21408v = "";
        this.f21409w = "";
        this.f21410x = "";
        this.f21411y = "";
        this.f21412z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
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
        this.f21384a0 = "";
        this.f21395j0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21385b0 = "";
        this.f21398l = h2.k.f28513a;
        this.f21386c0 = "";
        this.f21387d0 = "";
        this.Q = "SDPlantillaAltaTarjeta";
    }

    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        String str3 = "gxid_" + d0.str(this.f21394j, 8, 0);
        this.f21399m = str3;
        if (d0.strcmp(this.f21393i0.b(str3), "") == 0) {
            this.U = this.S;
            this.V = this.T;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.W);
            sb3.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
            sb3.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.W = sb3.toString();
            this.f21400n = "TxtFlechaAtras";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.W);
            sb4.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
            sb4.append("[\"Header_txt_regresar_menu\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f21400n));
            sb4.append("\"]");
            this.W = sb4.toString();
            this.f21401o = "BtnGris";
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.W);
            sb5.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
            sb5.append("[\"Mensajesalerta_opcancelar\",\"Class\",\"");
            sb5.append(d0.encodeJSON(this.f21401o));
            sb5.append("\"]");
            this.W = sb5.toString();
            this.f21402p = "Att_R_13_Blanco";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.W);
            sb6.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
            sb6.append("[\"&Descripcionmensaje\",\"Class\",\"");
            sb6.append(d0.encodeJSON(this.f21402p));
            sb6.append("\"]");
            this.W = sb6.toString();
            if (d0.strcmp(this.U, "LC") == 0) {
                this.f21403q = "TableFondoNaranjaObscuro";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.W);
                sb7.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb7.append("[\"Header_tbl_sucursal\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f21403q));
                sb7.append("\"]");
                this.W = sb7.toString();
                this.f21404r = "TableFondoNaranja";
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.W);
                sb8.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb8.append("[\"Header_encabezado\",\"Class\",\"");
                sb8.append(d0.encodeJSON(this.f21404r));
                sb8.append("\"]");
                this.W = sb8.toString();
                this.f21388e0 = this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g());
                this.X = h2.r.d(this.f28599b.j().c("b16e2822-0ff5-4504-b139-d548c081c7b6", "", this.f28599b.j().g()), this.f28599b.j());
                this.f21389f0 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                this.Y = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                this.f21405s = "TableGloboVerde";
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.W);
                sb9.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb9.append("[\"Header_tableimgglobo\",\"Class\",\"");
                sb9.append(d0.encodeJSON(this.f21405s));
                sb9.append("\"]");
                this.W = sb9.toString();
                this.f21406t = "TableIconoNaranja48";
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.W);
                sb10.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb10.append("[\"Tableescaneo\",\"Class\",\"");
                sb10.append(d0.encodeJSON(this.f21406t));
                sb10.append("\"]");
                this.W = sb10.toString();
                this.f21407u = "Txt_Logo_Bar_Comer";
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.W);
                sb11.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb11.append("[\"Header_txt_formato\",\"Class\",\"");
                sb11.append(d0.encodeJSON(this.f21407u));
                sb11.append("\"]");
                this.W = sb11.toString();
                this.f21390g0 = this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g());
                this.Z = h2.r.d(this.f28599b.j().c("4bcc8f3e-dd93-4aa5-b7d0-ccd91ebd2bb4", "", this.f28599b.j().g()), this.f28599b.j());
                this.f21408v = "Tbl_FondoColor_Verde_Radio5";
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.W);
                sb12.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb12.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                sb12.append(d0.encodeJSON(this.f21408v));
                sb12.append("\"]");
                this.W = sb12.toString();
                this.f21409w = "BtnFondoVerde";
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.W);
                sb13.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb13.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                sb13.append(d0.encodeJSON(this.f21409w));
                sb13.append("\"]");
                this.W = sb13.toString();
                this.f21410x = "BtnFondoVerde";
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.W);
                sb14.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb14.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                sb14.append(d0.encodeJSON(this.f21410x));
                sb14.append("\"]");
                this.W = sb14.toString();
                this.f21411y = "TableFondoMensajeLaComer";
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.W);
                sb15.append(d0.strcmp(this.W, "") == 0 ? "" : ", ");
                sb15.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                sb15.append(d0.encodeJSON(this.f21411y));
                sb15.append("\"]");
                this.W = sb15.toString();
                str = ", ";
            } else {
                str = ", ";
                if (d0.strcmp(this.U, "CM") == 0) {
                    this.f21412z = "TableFondoCityMarket";
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(this.W);
                    sb16.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb16.append("[\"Header\",\"Class\",\"");
                    sb16.append(d0.encodeJSON(this.f21412z));
                    sb16.append("\"]");
                    this.W = sb16.toString();
                    this.f21388e0 = this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g());
                    this.X = h2.r.d(this.f28599b.j().c("22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f21389f0 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
                    this.Y = h2.r.d(this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g()), this.f28599b.j());
                    this.A = "TableGloboRojo";
                    StringBuilder sb17 = new StringBuilder();
                    sb17.append(this.W);
                    sb17.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb17.append("[\"Header_tableimgglobo\",\"Class\",\"");
                    sb17.append(d0.encodeJSON(this.A));
                    sb17.append("\"]");
                    this.W = sb17.toString();
                    this.B = "TableIconoVino48";
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append(this.W);
                    sb18.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb18.append("[\"Tableescaneo\",\"Class\",\"");
                    sb18.append(d0.encodeJSON(this.B));
                    sb18.append("\"]");
                    this.W = sb18.toString();
                    this.C = "Txt_Logo_Bar_CityMarket";
                    StringBuilder sb19 = new StringBuilder();
                    sb19.append(this.W);
                    sb19.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb19.append("[\"Header_txt_formato\",\"Class\",\"");
                    sb19.append(d0.encodeJSON(this.C));
                    sb19.append("\"]");
                    this.W = sb19.toString();
                    this.f21390g0 = this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g());
                    this.Z = h2.r.d(this.f28599b.j().c("af6f61fe-8717-4755-b0bf-6b3855b70dc9", "", this.f28599b.j().g()), this.f28599b.j());
                    this.D = "Tbl_FondoColor_Vino_Radio5";
                    StringBuilder sb20 = new StringBuilder();
                    sb20.append(this.W);
                    sb20.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb20.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                    sb20.append(d0.encodeJSON(this.D));
                    sb20.append("\"]");
                    this.W = sb20.toString();
                    this.E = "BtnFondoRojo";
                    StringBuilder sb21 = new StringBuilder();
                    sb21.append(this.W);
                    sb21.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb21.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                    sb21.append(d0.encodeJSON(this.E));
                    sb21.append("\"]");
                    this.W = sb21.toString();
                    this.F = "BtnFondoRojo";
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(this.W);
                    sb22.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb22.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                    sb22.append(d0.encodeJSON(this.F));
                    sb22.append("\"]");
                    this.W = sb22.toString();
                    this.G = "TableFondoMensajeCityMarket";
                    StringBuilder sb23 = new StringBuilder();
                    sb23.append(this.W);
                    sb23.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb23.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                    sb23.append(d0.encodeJSON(this.G));
                    sb23.append("\"]");
                    this.W = sb23.toString();
                    this.H = "Att_R_13_Negro";
                    sb2 = new StringBuilder();
                    sb2.append(this.W);
                    sb2.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb2.append("[\"&Descripcionmensaje\",\"Class\",\"");
                    str2 = this.H;
                } else if (d0.strcmp(this.U, "F") == 0) {
                    this.I = "TableFondoVerdeObscuro";
                    StringBuilder sb24 = new StringBuilder();
                    sb24.append(this.W);
                    sb24.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb24.append("[\"Header_tbl_sucursal\",\"Class\",\"");
                    sb24.append(d0.encodeJSON(this.I));
                    sb24.append("\"]");
                    this.W = sb24.toString();
                    this.J = "TableFondoVerde";
                    StringBuilder sb25 = new StringBuilder();
                    sb25.append(this.W);
                    sb25.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb25.append("[\"Header_encabezado\",\"Class\",\"");
                    sb25.append(d0.encodeJSON(this.J));
                    sb25.append("\"]");
                    this.W = sb25.toString();
                    this.f21388e0 = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.X = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f21389f0 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.Y = h2.r.d(this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g()), this.f28599b.j());
                    this.K = "TableGloboNaranja";
                    StringBuilder sb26 = new StringBuilder();
                    sb26.append(this.W);
                    sb26.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb26.append("[\"Header_tableimgglobo\",\"Class\",\"");
                    sb26.append(d0.encodeJSON(this.K));
                    sb26.append("\"]");
                    this.W = sb26.toString();
                    StringBuilder sb27 = new StringBuilder();
                    sb27.append(this.W);
                    sb27.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb27.append("[\"Tableescaneo\",\"Class\",\"");
                    sb27.append(d0.encodeJSON("TableIconoVerde48"));
                    sb27.append("\"]");
                    this.W = sb27.toString();
                    this.L = "Txt_Logo_Bar_Fresko";
                    StringBuilder sb28 = new StringBuilder();
                    sb28.append(this.W);
                    sb28.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb28.append("[\"Header_txt_formato\",\"Class\",\"");
                    sb28.append(d0.encodeJSON(this.L));
                    sb28.append("\"]");
                    this.W = sb28.toString();
                    this.f21390g0 = this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g());
                    this.Z = h2.r.d(this.f28599b.j().c("e6230317-012e-46b7-b159-1667580417ce", "", this.f28599b.j().g()), this.f28599b.j());
                    this.M = "Tbl_FondoColor_Naranja_Radio5";
                    StringBuilder sb29 = new StringBuilder();
                    sb29.append(this.W);
                    sb29.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb29.append("[\"Header_tabladetalleimporte\",\"Class\",\"");
                    sb29.append(d0.encodeJSON(this.M));
                    sb29.append("\"]");
                    this.W = sb29.toString();
                    this.N = "BtnFondoNaranja";
                    StringBuilder sb30 = new StringBuilder();
                    sb30.append(this.W);
                    sb30.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb30.append("[\"Mensajesalerta_continuar\",\"Class\",\"");
                    sb30.append(d0.encodeJSON(this.N));
                    sb30.append("\"]");
                    this.W = sb30.toString();
                    this.O = "BtnFondoNaranja";
                    StringBuilder sb31 = new StringBuilder();
                    sb31.append(this.W);
                    sb31.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb31.append("[\"Mensajesalerta_opconfirmar\",\"Class\",\"");
                    sb31.append(d0.encodeJSON(this.O));
                    sb31.append("\"]");
                    this.W = sb31.toString();
                    this.P = "TableFondoMensajeFresko";
                    sb2 = new StringBuilder();
                    sb2.append(this.W);
                    sb2.append(d0.strcmp(this.W, "") == 0 ? "" : str);
                    sb2.append("[\"Mensajesalerta_tableimagenfondo\",\"Class\",\"");
                    str2 = this.P;
                }
                sb2.append(d0.encodeJSON(str2));
                sb2.append("\"]");
                this.W = sb2.toString();
            }
            StringBuilder sb32 = new StringBuilder();
            sb32.append(this.W);
            sb32.append(d0.strcmp(this.W, "") == 0 ? "" : str);
            sb32.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.W = sb32.toString();
            this.f21393i0.c(this.f21399m + "gxvar_Flechaseleccion", this.Z);
            this.f21393i0.c(this.f21399m + "gxvar_Descripcionmensaje", this.f21384a0);
            this.f21393i0.c(this.f21399m + "gxvar_Menuseccion", this.V);
            this.f21393i0.c(this.f21399m + "gxvar_Formatoseleccionado", this.U);
            this.f21393i0.c(this.f21399m, "true");
        } else {
            this.U = this.f21393i0.b(this.f21399m + "gxvar_Formatoseleccionado");
            this.V = this.f21393i0.b(this.f21399m + "gxvar_Menuseccion");
            this.f21384a0 = this.f21393i0.b(this.f21399m + "gxvar_Descripcionmensaje");
            this.Z = this.f21393i0.b(this.f21399m + "gxvar_Flechaseleccion");
            this.f21390g0 = "";
        }
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(this.f21395j0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Totalarticulos(this.f21396k);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Sucursalnombre(this.f21385b0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion(this.f21390g0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Flechaseleccion_gxi(this.Z);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Importetotal(this.f21398l);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Titulo(this.f21386c0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Campobusqueda(this.f21387d0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Descripcionmensaje(this.f21384a0);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Tipotarjeta(this.f21392i);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Menuseccion(this.V);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Formatoseleccionado(this.U);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Pgmname(this.Q);
        this.f21397k0.setgxTv_SdtSDPlantillaAltaTarjeta_Level_DetailSdt_Gxdynprop("[ " + this.W + " ]");
        this.W = "";
        i();
    }
}
