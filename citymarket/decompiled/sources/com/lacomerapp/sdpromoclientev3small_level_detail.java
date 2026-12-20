package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdpromoclientev3small_level_detail extends y implements b2.g {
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
    private SdtsdPromoClientev3Small_Level_DetailSdt[] M;
    private b2.b N;
    private b0 O;
    private h2.p P;
    private SdtsdtPromocionCliente Q;
    private SdtsdPromoClientev3Small_Level_DetailSdt R;

    /* renamed from: i, reason: collision with root package name */
    private byte f21932i;

    /* renamed from: j, reason: collision with root package name */
    private short f21933j;

    /* renamed from: k, reason: collision with root package name */
    private short f21934k;

    /* renamed from: l, reason: collision with root package name */
    private int f21935l;

    /* renamed from: m, reason: collision with root package name */
    private long f21936m;

    /* renamed from: n, reason: collision with root package name */
    private long f21937n;

    /* renamed from: o, reason: collision with root package name */
    private long f21938o;

    /* renamed from: p, reason: collision with root package name */
    private String f21939p;

    /* renamed from: q, reason: collision with root package name */
    private String f21940q;

    /* renamed from: r, reason: collision with root package name */
    private String f21941r;

    /* renamed from: s, reason: collision with root package name */
    private String f21942s;

    /* renamed from: t, reason: collision with root package name */
    private String f21943t;

    /* renamed from: u, reason: collision with root package name */
    private String f21944u;

    /* renamed from: v, reason: collision with root package name */
    private String f21945v;

    /* renamed from: w, reason: collision with root package name */
    private String f21946w;

    /* renamed from: x, reason: collision with root package name */
    private String f21947x;

    /* renamed from: y, reason: collision with root package name */
    private String f21948y;

    /* renamed from: z, reason: collision with root package name */
    private String f21949z;

    public sdpromoclientev3small_level_detail(int i10) {
        super(i10, new u0(sdpromoclientev3small_level_detail.class), "");
    }

    private void k(long j10, String str, String str2, String str3, int i10, SdtsdPromoClientev3Small_Level_DetailSdt[] sdtsdPromoClientev3Small_Level_DetailSdtArr) {
        this.f21936m = j10;
        this.f21949z = str;
        this.f21947x = str2;
        this.A = str3;
        this.f21935l = i10;
        this.M = sdtsdPromoClientev3Small_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdPromoClientev3Small_Level_DetailSdt[] sdtsdPromoClientev3Small_Level_DetailSdtArr = {new SdtsdPromoClientev3Small_Level_DetailSdt()};
        j(d0.lval(hVar.k("ClienteId")), hVar.k("pstrformato"), hVar.k("sPromo"), hVar.k("PANEL_ORIGEN"), (int) d0.lval(hVar.k("gxid")), sdtsdPromoClientev3Small_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sdPromoClientev3Small_Level_Detail", null);
        SdtsdPromoClientev3Small_Level_DetailSdt sdtsdPromoClientev3Small_Level_DetailSdt = sdtsdPromoClientev3Small_Level_DetailSdtArr[0];
        if (sdtsdPromoClientev3Small_Level_DetailSdt != null) {
            sdtsdPromoClientev3Small_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.M[0] = this.R;
        h();
        g();
    }

    public void j(long j10, String str, String str2, String str3, int i10, SdtsdPromoClientev3Small_Level_DetailSdt[] sdtsdPromoClientev3Small_Level_DetailSdtArr) {
        k(j10, str, str2, str3, i10, sdtsdPromoClientev3Small_Level_DetailSdtArr);
    }

    public void l() {
        this.R = new SdtsdPromoClientev3Small_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21939p = "";
        this.N = b2.a.f5233a.k();
        this.L = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.f21948y = "";
        this.Q = new SdtsdtPromocionCliente(this.f28598a, this.f28599b);
        this.f21940q = "";
        this.F = "";
        this.O = new b0(String.class, "internal", "");
        this.P = new h2.p(SdtsdtPromocionCliente_PromoItem.class, "sdtPromocionCliente.PromoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21941r = "";
        this.f21942s = "";
        this.f21943t = "";
        this.f21944u = "";
        this.f21945v = "";
        this.f21946w = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f21935l, 8, 0);
        this.f21939p = str3;
        if (d0.strcmp(this.N.b(str3), "") == 0) {
            this.f21932i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
            this.L = this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g());
            this.B = h2.r.d(this.f28599b.j().c("26bb5683-89f6-4f80-ba13-a01a06975b80", "", this.f28599b.j().g()), this.f28599b.j());
            this.C = d0.strcmp("", this.A) == 0 ? new SdtClientStorage(this.f28598a, this.f28599b).k("@@ORIGEN_PROMO_CLIENTE") : this.A;
            if (d0.strcmp(this.C, "PAGOS") == 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.D);
                sb4.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb4.append("[\"&Imgcerrarpromo\",\"Visible\",\"False\"]");
                this.D = sb4.toString();
            }
            this.E = d0.strcmp("", this.f21949z) == 0 ? new SdtClientStorage(this.f28598a, this.f28599b).k("Formato") : this.f21949z;
            if (d0.strcmp("", this.E) == 0) {
                this.E = "LC";
            }
            String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("@@PROMOCION_CLIENTE");
            this.f21948y = k10;
            this.Q.fromJSonString(k10, null);
            if (d0.strcmp("", this.Q.getgxTv_SdtsdtPromocionCliente_Titulo()) == 0) {
                this.f21940q = "¡Felicidades!";
                sb2 = new StringBuilder();
                sb2.append(this.D);
                sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb2.append("[\"Lbltitulogeneral\",\"Caption\",\"");
                str = this.f21940q;
            } else {
                this.F = this.Q.getgxTv_SdtsdtPromocionCliente_Titulo();
                sb2 = new StringBuilder();
                sb2.append(this.D);
                sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb2.append("[\"Lbltitulogeneral\",\"Caption\",\"");
                str = this.F;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.D = sb2.toString();
            if (this.Q.getgxTv_SdtsdtPromocionCliente_Promoclienteisactive() == 1) {
                this.f21937n = 1L;
                this.f21933j = (short) 1;
                if (0 == this.Q.getgxTv_SdtsdtPromocionCliente_Timechangepromo()) {
                    this.f21934k = (short) 10;
                } else {
                    this.f21934k = (short) this.Q.getgxTv_SdtsdtPromocionCliente_Timechangepromo();
                }
                this.O = new b0(String.class, "internal", "");
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.D);
                sb5.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb5.append("[\"&Timer\",\"start\",");
                sb5.append(this.O.Z(false));
                sb5.append("]");
                this.D = sb5.toString();
                this.P = this.Q.getgxTv_SdtsdtPromocionCliente_Promo();
                if (this.f21932i == 0) {
                    if (d0.strcmp(this.E, "CM") == 0) {
                        this.f21941r = "TxtApp_R_RojoCity_17";
                        sb3 = new StringBuilder();
                        sb3.append(this.D);
                        sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                        str2 = this.f21941r;
                    } else if (d0.strcmp(this.E, "F") == 0) {
                        this.f21942s = "TxtApp_R_Verde_17";
                        sb3 = new StringBuilder();
                        sb3.append(this.D);
                        sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                        str2 = this.f21942s;
                    } else {
                        this.f21943t = "TxtApp_R_Naranja_17";
                        sb3 = new StringBuilder();
                        sb3.append(this.D);
                        sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                        sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                        str2 = this.f21943t;
                    }
                } else if (d0.strcmp(this.E, "CM") == 0) {
                    this.f21944u = "TxtApp_R_RojoCity_18";
                    sb3 = new StringBuilder();
                    sb3.append(this.D);
                    sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                    sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                    str2 = this.f21944u;
                } else if (d0.strcmp(this.E, "F") == 0) {
                    this.f21945v = "TxtApp_R_Verde_18";
                    sb3 = new StringBuilder();
                    sb3.append(this.D);
                    sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                    sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                    str2 = this.f21945v;
                } else {
                    this.f21946w = "TxtApp_R_Naranja_18";
                    sb3 = new StringBuilder();
                    sb3.append(this.D);
                    sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                    sb3.append("[\"Lbltitulogeneral\",\"Class\",\"");
                    str2 = this.f21946w;
                }
                sb3.append(d0.encodeJSON(str2));
                sb3.append("\"]");
                this.D = sb3.toString();
            }
            this.N.setObject(this.f21939p + "gxvar_Promocioncliente", this.Q);
            this.N.setObject(this.f21939p + "gxvar_Promocionclientepromos", this.P);
            this.N.c(this.f21939p + "gxvar_Strformato", this.E);
            this.N.c(this.f21939p + "gxvar_Smartdevicetype", d0.str(this.f21932i, 1, 0));
            this.N.c(this.f21939p + "gxvar_Cpanel_origen", this.C);
            this.N.c(this.f21939p + "gxvar_Promoid", this.G);
            this.N.c(this.f21939p + "gxvar_Promotit", this.H);
            this.N.c(this.f21939p + "gxvar_Promoima", this.I);
            this.N.c(this.f21939p + "gxvar_Imgsucursal", this.J);
            this.N.c(this.f21939p + "gxvar_Imgpromocion", this.K);
            this.N.c(this.f21939p + "gxvar_Imgcerrarpromo", this.B);
            this.N.c(this.f21939p + "gxvar_Timer", d0.str(this.f21938o, 10, 0));
            this.N.c(this.f21939p + "gxvar_Promo", d0.str(this.f21933j, 4, 0));
            this.N.c(this.f21939p + "gxvar_Change_page_grid", d0.str(this.f21934k, 4, 0));
            this.N.c(this.f21939p, "true");
        } else {
            this.B = this.N.b(this.f21939p + "gxvar_Imgcerrarpromo");
            this.L = "";
            this.C = this.N.b(this.f21939p + "gxvar_Cpanel_origen");
            this.Q = (SdtsdtPromocionCliente) this.N.getObject(this.f21939p + "gxvar_Promocioncliente");
            b2.b bVar = this.N;
            this.f21933j = (short) d0.lval(bVar.b(this.f21939p + "gxvar_Promo"));
            b2.b bVar2 = this.N;
            this.f21934k = (short) d0.lval(bVar2.b(this.f21939p + "gxvar_Change_page_grid"));
            this.f21938o = d0.lval(this.N.b(this.f21939p + "gxvar_Timer"));
        }
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Imgcerrarpromo(this.L);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Imgcerrarpromo_gxi(this.B);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Timer(this.f21938o);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Cpanel_origen(this.C);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Change_page_grid(this.f21934k);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Promo(this.f21933j);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Promocioncliente(this.Q);
        this.R.setgxTv_SdtsdPromoClientev3Small_Level_DetailSdt_Gxdynprop("[ " + this.D + " ]");
        this.D = "";
        i();
    }
}
