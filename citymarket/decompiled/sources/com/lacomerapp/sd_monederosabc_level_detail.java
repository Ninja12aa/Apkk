package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_monederosabc_level_detail extends y implements b2.g {
    private String A;
    private Sdtsd_MonederosABC_Level_DetailSdt A0;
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
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f20233a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f20234b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f20235c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f20236d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f20237e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f20238f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f20239g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f20240h0;

    /* renamed from: i, reason: collision with root package name */
    private short f20241i;

    /* renamed from: i0, reason: collision with root package name */
    private String f20242i0;

    /* renamed from: j, reason: collision with root package name */
    private short f20243j;

    /* renamed from: j0, reason: collision with root package name */
    private String f20244j0;

    /* renamed from: k, reason: collision with root package name */
    private short f20245k;

    /* renamed from: k0, reason: collision with root package name */
    private String f20246k0;

    /* renamed from: l, reason: collision with root package name */
    private short f20247l;

    /* renamed from: l0, reason: collision with root package name */
    private String f20248l0;

    /* renamed from: m, reason: collision with root package name */
    private short f20249m;

    /* renamed from: m0, reason: collision with root package name */
    private String f20250m0;

    /* renamed from: n, reason: collision with root package name */
    private int f20251n;

    /* renamed from: n0, reason: collision with root package name */
    private String f20252n0;

    /* renamed from: o, reason: collision with root package name */
    private int f20253o;

    /* renamed from: o0, reason: collision with root package name */
    private String f20254o0;

    /* renamed from: p, reason: collision with root package name */
    private int f20255p;

    /* renamed from: p0, reason: collision with root package name */
    private String f20256p0;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal f20257q;

    /* renamed from: q0, reason: collision with root package name */
    private String f20258q0;

    /* renamed from: r, reason: collision with root package name */
    private String f20259r;

    /* renamed from: r0, reason: collision with root package name */
    private String f20260r0;

    /* renamed from: s, reason: collision with root package name */
    private String f20261s;

    /* renamed from: s0, reason: collision with root package name */
    private String f20262s0;

    /* renamed from: t, reason: collision with root package name */
    private String f20263t;

    /* renamed from: t0, reason: collision with root package name */
    private String f20264t0;

    /* renamed from: u, reason: collision with root package name */
    private String f20265u;

    /* renamed from: u0, reason: collision with root package name */
    private String f20266u0;

    /* renamed from: v, reason: collision with root package name */
    private boolean f20267v;

    /* renamed from: v0, reason: collision with root package name */
    private String f20268v0;

    /* renamed from: w, reason: collision with root package name */
    private boolean f20269w;

    /* renamed from: w0, reason: collision with root package name */
    private Sdtsd_MonederosABC_Level_DetailSdt[] f20270w0;

    /* renamed from: x, reason: collision with root package name */
    private String f20271x;

    /* renamed from: x0, reason: collision with root package name */
    private b2.b f20272x0;

    /* renamed from: y, reason: collision with root package name */
    private String f20273y;

    /* renamed from: y0, reason: collision with root package name */
    private h2.p f20274y0;

    /* renamed from: z, reason: collision with root package name */
    private String f20275z;

    /* renamed from: z0, reason: collision with root package name */
    private h2.p f20276z0;

    public sd_monederosabc_level_detail(int i10) {
        super(i10, new u0(sd_monederosabc_level_detail.class), "");
    }

    private void l(String str, String str2, String str3, String str4, String str5, String str6, String str7, short s10, short s11, int i10, Sdtsd_MonederosABC_Level_DetailSdt[] sdtsd_MonederosABC_Level_DetailSdtArr) {
        this.f20273y = str;
        this.f20275z = str2;
        this.f20237e0 = str3;
        this.f20238f0 = str4;
        this.f20239g0 = str5;
        this.f20240h0 = str6;
        this.f20242i0 = str7;
        this.f20241i = s10;
        this.f20243j = s11;
        this.f20251n = i10;
        this.f20270w0 = sdtsd_MonederosABC_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_MonederosABC_Level_DetailSdt[] sdtsd_MonederosABC_Level_DetailSdtArr = {new Sdtsd_MonederosABC_Level_DetailSdt()};
        k(hVar.k("FormatoSeleccionado"), hVar.k("ClaseSwith"), hVar.k("ImageActivo"), hVar.k("ImageInactivo"), hVar.k("ImageFavorito"), hVar.k("auxImageFavorito"), hVar.k("imageNoFavorito"), (short) d0.lval(hVar.k("TotalMonederos")), (short) d0.lval(hVar.k("wIndex")), (int) d0.lval(hVar.k("gxid")), sdtsd_MonederosABC_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_MonederosABC_Level_Detail", null);
        Sdtsd_MonederosABC_Level_DetailSdt sdtsd_MonederosABC_Level_DetailSdt = sdtsd_MonederosABC_Level_DetailSdtArr[0];
        if (sdtsd_MonederosABC_Level_DetailSdt != null) {
            sdtsd_MonederosABC_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        this.f20269w = false;
        if (this.f20245k == 1) {
            this.f20239g0 = this.f20240h0;
            this.A = this.f20235c0;
            sb2 = new StringBuilder();
            sb2.append(this.F);
            sb2.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb2.append("[\"Txt_favorito\",\"Caption\",\"");
            str = "Monedero Favorito";
        } else {
            this.f20239g0 = this.f20242i0;
            this.A = this.f20236d0;
            sb2 = new StringBuilder();
            sb2.append(this.F);
            sb2.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb2.append("[\"Txt_favorito\",\"Caption\",\"");
            str = "Hacer Favorito";
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.F = sb2.toString();
        if (d0.strcmp(this.E, "BLOQ") == 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.F);
            sb4.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb4.append("[\"Tableswitchbloqueo\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f20275z));
            sb4.append("\"]");
            this.F = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.F);
            sb5.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb5.append("[\"&Imageactivo\",\"Visible\",\"True\"]");
            this.F = sb5.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.F);
            sb6.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb6.append("[\"&Imageinactivo\",\"Visible\",\"False\"]");
            this.F = sb6.toString();
            sb3 = new StringBuilder();
            sb3.append(this.F);
            sb3.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb3.append("[\"Txt_bloquear\",\"Caption\",\"");
            str2 = "Desbloquear Monedero";
        } else {
            this.f20265u = "TableSwitchControlInactivo";
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.F);
            sb7.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb7.append("[\"Tableswitchbloqueo\",\"Class\",\"");
            sb7.append(d0.encodeJSON(this.f20265u));
            sb7.append("\"]");
            this.F = sb7.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(this.F);
            sb8.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb8.append("[\"&Imageactivo\",\"Visible\",\"False\"]");
            this.F = sb8.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(this.F);
            sb9.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb9.append("[\"&Imageinactivo\",\"Visible\",\"True\"]");
            this.F = sb9.toString();
            sb3 = new StringBuilder();
            sb3.append(this.F);
            sb3.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb3.append("[\"Txt_bloquear\",\"Caption\",\"");
            str2 = "Bloquear Monedero";
        }
        sb3.append(d0.encodeJSON(str2));
        sb3.append("\"]");
        this.F = sb3.toString();
    }

    protected void j() {
        this.f20270w0[0] = this.A0;
        h();
        g();
    }

    public void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, short s10, short s11, int i10, Sdtsd_MonederosABC_Level_DetailSdt[] sdtsd_MonederosABC_Level_DetailSdtArr) {
        l(str, str2, str3, str4, str5, str6, str7, s10, s11, i10, sdtsd_MonederosABC_Level_DetailSdtArr);
    }

    public void m() {
        this.A0 = new Sdtsd_MonederosABC_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20259r = "";
        this.f20272x0 = b2.a.f5233a.k();
        this.f20276z0 = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.f20271x = "";
        this.F = "";
        this.G = "";
        this.f20274y0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.H = "";
        this.f20244j0 = "";
        this.I = "";
        this.f20257q = h2.k.f28513a;
        this.J = "";
        this.f20246k0 = "";
        this.K = "";
        this.f20248l0 = "";
        this.L = "";
        this.f20250m0 = "";
        this.M = "";
        this.f20252n0 = "";
        this.N = "";
        this.f20254o0 = "";
        this.O = "";
        this.f20256p0 = "";
        this.P = "";
        this.f20258q0 = "";
        this.Q = "";
        this.f20260r0 = "";
        this.R = "";
        this.f20262s0 = "";
        this.S = "";
        this.f20264t0 = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.f20266u0 = "";
        this.W = "";
        this.X = "";
        this.f20268v0 = "";
        this.Y = "";
        this.Z = "";
        this.f20233a0 = "";
        this.f20234b0 = "";
        this.f20235c0 = "";
        this.f20236d0 = "";
        this.f20261s = "";
        this.f20263t = "";
        this.f20265u = "";
        this.f20263t = d0.time();
        this.f20261s = "sd_MonederosABC";
        this.f20263t = d0.time();
        this.f20261s = "sd_MonederosABC";
    }

    protected void n() {
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f20251n, 8, 0);
        this.f20259r = str2;
        if (d0.strcmp(this.f20272x0.b(str2), "") == 0) {
            this.f20272x0.setObject(this.f20259r + "gxvar_Sdtwallets", this.f20276z0);
            this.f20272x0.c(this.f20259r + "gxvar_Imagefavorito", this.A);
            this.f20272x0.c(this.f20259r + "gxvar_Imageinactivo", this.B);
            this.f20272x0.c(this.f20259r + "gxvar_Imageactivo", this.C);
            this.f20272x0.c(this.f20259r + "gxvar_Nombre", this.D);
            this.f20272x0.c(this.f20259r + "gxvar_Favorito", d0.str(this.f20245k, 4, 0));
            this.f20272x0.c(this.f20259r + "gxvar_Estado", this.E);
            this.f20272x0.c(this.f20259r, "true");
        } else {
            this.f20276z0 = (h2.p) this.f20272x0.getObject(this.f20259r + "gxvar_Sdtwallets");
            b2.b bVar = this.f20272x0;
            this.f20245k = (short) d0.lval(bVar.b(this.f20259r + "gxvar_Favorito"));
            this.E = this.f20272x0.b(this.f20259r + "gxvar_Estado");
            this.D = this.f20272x0.b(this.f20259r + "gxvar_Nombre");
            this.C = this.f20272x0.b(this.f20259r + "gxvar_Imageactivo");
            this.f20237e0 = "";
            this.B = this.f20272x0.b(this.f20259r + "gxvar_Imageinactivo");
            this.f20238f0 = "";
            this.A = this.f20272x0.b(this.f20259r + "gxvar_Imagefavorito");
            this.f20239g0 = "";
        }
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("WalletJSON");
        this.f20271x = k10;
        if (d0.strcmp("", k10) != 0) {
            this.f20276z0.H(this.f20271x, null);
        }
        if (this.f20276z0.size() > 0) {
            short s10 = this.f20243j;
            if (s10 > 1) {
                this.f20247l = s10;
                if (this.f20276z0.size() == this.f20247l) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.F);
                    sb2.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                    sb2.append("[\"Tablelast\",\"Visible\",\"True\"]");
                    this.F = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.F);
                    sb3.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                    sb3.append("[\"Tablenext\",\"Visible\",\"False\"]");
                    this.F = sb3.toString();
                }
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.F);
                sb4.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                sb4.append("[\"Tablelast\",\"Visible\",\"False\"]");
                this.F = sb4.toString();
                this.f20267v = this.f20241i > 1;
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.F);
                sb5.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
                sb5.append("[\"Tablenext\",\"Visible\",\"");
                sb5.append(d0.encodeJSON(d0.booltostr(this.f20267v)));
                sb5.append("\"]");
                this.F = sb5.toString();
                this.f20247l = (short) 1;
            }
            this.D = d0.trim(((SdtsdtWallets_sdtWalletsItem) this.f20276z0.elementAt(this.f20247l - 1)).getgxTv_SdtsdtWallets_sdtWalletsItem_Name());
            this.G = d0.trim(((SdtsdtWallets_sdtWalletsItem) this.f20276z0.elementAt(this.f20247l - 1)).getgxTv_SdtsdtWallets_sdtWalletsItem_Number());
            this.f20245k = ((SdtsdtWallets_sdtWalletsItem) this.f20276z0.elementAt(this.f20247l - 1)).getgxTv_SdtsdtWallets_sdtWalletsItem_Favorite();
            this.E = d0.trim(((SdtsdtWallets_sdtWalletsItem) this.f20276z0.elementAt(this.f20247l - 1)).getgxTv_SdtsdtWallets_sdtWalletsItem_State());
            this.f20249m = ((SdtsdtWallets_sdtWalletsItem) this.f20276z0.elementAt(this.f20247l - 1)).getgxTv_SdtsdtWallets_sdtWalletsItem_Type();
            i();
            if (this.f20269w) {
                this.f20269w = true;
                j();
            }
            if (d0.strcmp(this.f20273y, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "19b94050-9b83-415a-a943-d08ec5e62e33";
            } else if (d0.strcmp(this.f20273y, "F") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "6ac5b0c8-bcb6-401b-81c2-80da0772026c";
            } else if (d0.strcmp(this.f20273y, "CM") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "c2ed7daf-a771-4f43-a8a2-ce3d49c0a316";
            }
            this.f20237e0 = j10.c(str, "", g10);
            this.C = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            this.f20238f0 = this.f28599b.j().c("d068c0d8-4c0a-4965-947d-1e6e5f9261bd", "", this.f28599b.j().g());
            this.B = h2.r.d(this.f28599b.j().c("d068c0d8-4c0a-4965-947d-1e6e5f9261bd", "", this.f28599b.j().g()), this.f28599b.j());
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.F);
            sb6.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb6.append("[\"Tablelast\",\"Visible\",\"False\"]");
            this.F = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.F);
            sb7.append(d0.strcmp(this.F, "") == 0 ? "" : ", ");
            sb7.append("[\"Tablenext\",\"Visible\",\"False\"]");
            this.F = sb7.toString();
        }
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Sdtwallets(this.f20276z0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20274y0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Totalarticulos(this.f20253o);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Sucursalnombre(this.H);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Flechaseleccion(this.f20244j0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Flechaseleccion_gxi(this.I);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Importetotal(this.f20257q);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Titulo(this.J);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imagefavorito(this.f20239g0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imagefavorito_gxi(this.A);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageinactivo(this.f20238f0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageinactivo_gxi(this.B);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageactivo(this.f20237e0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageactivo_gxi(this.C);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageagregar(this.f20246k0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imageagregar_gxi(this.K);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Nombre(this.D);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_tarjetav(this.f20248l0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_tarjetav_gxi(this.L);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonotarvirtual(this.f20250m0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonotarvirtual_gxi(this.M);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_saldomon(this.f20252n0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_saldomon_gxi(this.N);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonarticket(this.f20254o0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonarticket_gxi(this.O);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_estadocta(this.f20256p0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_estadocta_gxi(this.P);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_puntobbva(this.f20258q0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_puntobbva_gxi(this.Q);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonarsaldo(this.f20260r0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_abonarsaldo_gxi(this.R);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_pagoserv(this.f20262s0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_pagoserv_gxi(this.S);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_transferirtimbres(this.f20264t0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Img_transferirtimbres_gxi(this.T);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Campobusqueda(this.U);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Detallemensaje(this.V);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Logo(this.f20266u0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Logo_gxi(this.W);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Monederocodigo(this.X);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Alwayson(this.f20268v0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Alwayson_gxi(this.Y);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Timercarrito(this.f20255p);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Menuseccion(this.Z);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Formatoseleccionado(this.f20273y);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Origenotp(this.f20233a0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Tokenorigen(this.f20234b0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Favorito(this.f20245k);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Auximagefavorito(this.f20240h0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Auximagefavorito_gxi(this.f20235c0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imagenofavorito(this.f20242i0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Imagenofavorito_gxi(this.f20236d0);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Estado(this.E);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Claseswith(this.f20275z);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Item(this.f20247l);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Tipomonedero(this.f20249m);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Totalmonederos(this.f20241i);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Pgmname(this.f20261s);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Monedero(this.G);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Time(this.f20263t);
        this.A0.setgxTv_Sdtsd_MonederosABC_Level_DetailSdt_Gxdynprop("[ " + this.F + " ]");
        this.F = "";
        this.f20272x0.setObject(this.f20259r + "gxvar_Sdtwallets", this.f20276z0);
        this.f20272x0.c(this.f20259r + "gxvar_Favorito", d0.str(this.f20245k, 4, 0));
        this.f20272x0.c(this.f20259r + "gxvar_Estado", this.E);
        this.f20272x0.c(this.f20259r + "gxvar_Nombre", this.D);
        this.f20272x0.c(this.f20259r + "gxvar_Imageactivo", this.C);
        this.f20272x0.c(this.f20259r + "gxvar_Imageinactivo", this.B);
        this.f20272x0.c(this.f20259r + "gxvar_Imagefavorito", this.A);
        j();
    }
}
