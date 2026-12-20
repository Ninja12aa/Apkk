package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cmptpagossucripcion_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private SdtcmptPagosSucripcion_Level_DetailSdt[] F;
    private b2.b G;
    private b0 H;
    private h2.p I;
    private h2.p J;
    private h2.p[] K;
    private SdtcmptPagosSucripcion_Level_DetailSdt L;

    /* renamed from: i, reason: collision with root package name */
    private short f17784i;

    /* renamed from: j, reason: collision with root package name */
    private int f17785j;

    /* renamed from: k, reason: collision with root package name */
    private int f17786k;

    /* renamed from: l, reason: collision with root package name */
    private String f17787l;

    /* renamed from: m, reason: collision with root package name */
    private String f17788m;

    /* renamed from: n, reason: collision with root package name */
    private String f17789n;

    /* renamed from: o, reason: collision with root package name */
    private String f17790o;

    /* renamed from: p, reason: collision with root package name */
    private String f17791p;

    /* renamed from: q, reason: collision with root package name */
    private String f17792q;

    /* renamed from: r, reason: collision with root package name */
    private String f17793r;

    /* renamed from: s, reason: collision with root package name */
    private String f17794s;

    /* renamed from: t, reason: collision with root package name */
    private String f17795t;

    /* renamed from: u, reason: collision with root package name */
    private String f17796u;

    /* renamed from: v, reason: collision with root package name */
    private String f17797v;

    /* renamed from: w, reason: collision with root package name */
    private String f17798w;

    /* renamed from: x, reason: collision with root package name */
    private String f17799x;

    /* renamed from: y, reason: collision with root package name */
    private String f17800y;

    /* renamed from: z, reason: collision with root package name */
    private String f17801z;

    public cmptpagossucripcion_level_detail(int i10) {
        super(i10, new u0(cmptpagossucripcion_level_detail.class), "");
    }

    private void k(short s10, String str, String str2, int i10, SdtcmptPagosSucripcion_Level_DetailSdt[] sdtcmptPagosSucripcion_Level_DetailSdtArr) {
        this.f17784i = s10;
        this.B = str;
        this.C = str2;
        this.f17785j = i10;
        this.F = sdtcmptPagosSucripcion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcmptPagosSucripcion_Level_DetailSdt[] sdtcmptPagosSucripcion_Level_DetailSdtArr = {new SdtcmptPagosSucripcion_Level_DetailSdt()};
        j((short) d0.lval(hVar.k("Layout")), hVar.k("GridPagosJSON"), hVar.k("FormatoSel"), (int) d0.lval(hVar.k("gxid")), sdtcmptPagosSucripcion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "cmptPagosSucripcion_Level_Detail", null);
        SdtcmptPagosSucripcion_Level_DetailSdt sdtcmptPagosSucripcion_Level_DetailSdt = sdtcmptPagosSucripcion_Level_DetailSdtArr[0];
        if (sdtcmptPagosSucripcion_Level_DetailSdt != null) {
            sdtcmptPagosSucripcion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.L;
        h();
        g();
    }

    public void j(short s10, String str, String str2, int i10, SdtcmptPagosSucripcion_Level_DetailSdt[] sdtcmptPagosSucripcion_Level_DetailSdtArr) {
        k(s10, str, str2, i10, sdtcmptPagosSucripcion_Level_DetailSdtArr);
    }

    public void l() {
        this.L = new SdtcmptPagosSucripcion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17787l = "";
        this.G = b2.a.f5233a.k();
        this.D = "";
        this.I = new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.J = new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.K = new h2.p[1];
        this.f17788m = "";
        this.E = "";
        this.f17789n = "";
        this.f17790o = "";
        this.f17791p = "";
        this.f17792q = "";
        this.f17793r = "";
        this.f17794s = "";
        this.f17795t = "";
        this.f17796u = "";
        this.f17797v = "";
        this.f17798w = "";
        this.f17799x = "";
        this.f17800y = "";
        this.f17801z = "";
        this.A = "";
        this.H = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f17785j, 8, 0);
        this.f17787l = str3;
        if (d0.strcmp(this.G.b(str3), "") == 0) {
            this.G.c(this.f17787l + "gxvar_Formatoseleccionado", this.D);
            this.G.setObject(this.f17787l + "gxvar_Sdt_gridpagosrecurrentes", this.I);
            this.G.c(this.f17787l, "true");
        } else {
            this.I = (h2.p) this.G.getObject(this.f17787l + "gxvar_Sdt_gridpagosrecurrentes");
            this.D = this.G.b(this.f17787l + "gxvar_Formatoseleccionado");
        }
        this.I.clear();
        h2.p pVar = this.I;
        this.J = pVar;
        this.K[0] = pVar;
        new prc_puentepagos(this.f28598a, this.f28599b).j(this.B, this.K);
        h2.p pVar2 = this.K[0];
        this.J = pVar2;
        this.I = pVar2;
        this.D = this.C;
        this.f17786k = 1;
        while (this.f17786k <= this.I.size()) {
            h2.p pVar3 = this.I;
            pVar3.D((Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem) pVar3.elementAt(this.f17786k - 1));
            short s10 = this.f17784i;
            if (s10 == 1) {
                this.f17788m = "VisaMaster";
                sb2 = new StringBuilder();
                sb2.append(this.E);
                sb2.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb2.append("[\"Gridpagos\",\"Itemlayout\",\"");
                str = this.f17788m;
            } else if (s10 == 2) {
                this.f17789n = "Paypal";
                sb2 = new StringBuilder();
                sb2.append(this.E);
                sb2.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb2.append("[\"Gridpagos\",\"Itemlayout\",\"");
                str = this.f17789n;
            } else {
                this.f17790o = "Amex";
                sb2 = new StringBuilder();
                sb2.append(this.E);
                sb2.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb2.append("[\"Gridpagos\",\"Itemlayout\",\"");
                str = this.f17790o;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.E = sb2.toString();
            if (d0.strcmp(this.D, "LC") == 0) {
                this.f17791p = "BtnNaranja_PS";
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.E);
                sb4.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb4.append("[\"Pagarvisamaster\",\"Class\",\"");
                sb4.append(d0.encodeJSON(this.f17791p));
                sb4.append("\"]");
                this.E = sb4.toString();
                this.f17792q = "BtnNaranja_PS";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.E);
                sb5.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb5.append("[\"Pagarpaypal\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f17792q));
                sb5.append("\"]");
                this.E = sb5.toString();
                this.f17793r = "BtnNaranja_PS";
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.E);
                sb6.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb6.append("[\"Pagaramex\",\"Class\",\"");
                sb6.append(d0.encodeJSON(this.f17793r));
                sb6.append("\"]");
                this.E = sb6.toString();
                this.f17794s = "Att_R_18_Naranja";
                sb3 = new StringBuilder();
                sb3.append(this.E);
                sb3.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb3.append("[\"Ctltotal\",\"Class\",\"");
                str2 = this.f17794s;
            } else if (d0.strcmp(this.D, "CM") == 0) {
                this.f17795t = "BtnVino_PS";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.E);
                sb7.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb7.append("[\"Pagarvisamaster\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f17795t));
                sb7.append("\"]");
                this.E = sb7.toString();
                this.f17796u = "BtnVino_PS";
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.E);
                sb8.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb8.append("[\"Pagarpaypal\",\"Class\",\"");
                sb8.append(d0.encodeJSON(this.f17796u));
                sb8.append("\"]");
                this.E = sb8.toString();
                this.f17797v = "BtnVino_PS";
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.E);
                sb9.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb9.append("[\"Pagaramex\",\"Class\",\"");
                sb9.append(d0.encodeJSON(this.f17797v));
                sb9.append("\"]");
                this.E = sb9.toString();
                this.f17798w = "Att_R_18_Vino";
                sb3 = new StringBuilder();
                sb3.append(this.E);
                sb3.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb3.append("[\"Ctltotal\",\"Class\",\"");
                str2 = this.f17798w;
            } else if (d0.strcmp(this.D, "F") == 0) {
                this.f17799x = "BtnVerde_PS";
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.E);
                sb10.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb10.append("[\"Pagarvisamaster\",\"Class\",\"");
                sb10.append(d0.encodeJSON(this.f17799x));
                sb10.append("\"]");
                this.E = sb10.toString();
                this.f17800y = "BtnVerde_PS";
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.E);
                sb11.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb11.append("[\"Pagarpaypal\",\"Class\",\"");
                sb11.append(d0.encodeJSON(this.f17800y));
                sb11.append("\"]");
                this.E = sb11.toString();
                this.f17801z = "BtnVerde_PS";
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.E);
                sb12.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb12.append("[\"Pagaramex\",\"Class\",\"");
                sb12.append(d0.encodeJSON(this.f17801z));
                sb12.append("\"]");
                this.E = sb12.toString();
                this.A = "Att_R_18_Naranja";
                sb3 = new StringBuilder();
                sb3.append(this.E);
                sb3.append(d0.strcmp(this.E, "") == 0 ? "" : ", ");
                sb3.append("[\"Ctltotal\",\"Class\",\"");
                str2 = this.A;
            } else {
                String str4 = "[" + this.E + "]";
                this.E = str4;
                this.H.l(str4, 0);
                this.E = "";
                this.f17786k++;
            }
            sb3.append(d0.encodeJSON(str2));
            sb3.append("\"]");
            this.E = sb3.toString();
            String str42 = "[" + this.E + "]";
            this.E = str42;
            this.H.l(str42, 0);
            this.E = "";
            this.f17786k++;
        }
        this.L.setgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Gxprops_sdt_gridpagosrecurrentes(this.H.Z(false));
        this.H.clear();
        this.L.setgxTv_SdtcmptPagosSucripcion_Level_DetailSdt_Sdt_gridpagosrecurrentes(this.I);
        this.G.setObject(this.f17787l + "gxvar_Sdt_gridpagosrecurrentes", this.I);
        this.G.c(this.f17787l + "gxvar_Formatoseleccionado", this.D);
        i();
    }
}
