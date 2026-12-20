package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdmensajeartbf_level_detail extends y implements b2.g {
    private b2.b A;
    private b0 B;
    private SdtSDMensajeArtBF_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private short f21218i;

    /* renamed from: j, reason: collision with root package name */
    private int f21219j;

    /* renamed from: k, reason: collision with root package name */
    private int f21220k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f21221l;

    /* renamed from: m, reason: collision with root package name */
    private String f21222m;

    /* renamed from: n, reason: collision with root package name */
    private String f21223n;

    /* renamed from: o, reason: collision with root package name */
    private String f21224o;

    /* renamed from: p, reason: collision with root package name */
    private String f21225p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f21226q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f21227r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f21228s;

    /* renamed from: t, reason: collision with root package name */
    private String f21229t;

    /* renamed from: u, reason: collision with root package name */
    private String f21230u;

    /* renamed from: v, reason: collision with root package name */
    private String f21231v;

    /* renamed from: w, reason: collision with root package name */
    private String f21232w;

    /* renamed from: x, reason: collision with root package name */
    private String f21233x;

    /* renamed from: y, reason: collision with root package name */
    private h2.p f21234y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDMensajeArtBF_Level_DetailSdt[] f21235z;

    public sdmensajeartbf_level_detail(int i10) {
        super(i10, new u0(sdmensajeartbf_level_detail.class), "");
    }

    private void l(short s10, String str, String str2, int i10, SdtSDMensajeArtBF_Level_DetailSdt[] sdtSDMensajeArtBF_Level_DetailSdtArr) {
        this.f21218i = s10;
        this.f21229t = str;
        this.f21230u = str2;
        this.f21219j = i10;
        this.f21235z = sdtSDMensajeArtBF_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDMensajeArtBF_Level_DetailSdt[] sdtSDMensajeArtBF_Level_DetailSdtArr = {new SdtSDMensajeArtBF_Level_DetailSdt()};
        k((short) d0.lval(hVar.k("opt")), hVar.k("OptVtaEspecial"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDMensajeArtBF_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDMensajeArtBF_Level_Detail", null);
        SdtSDMensajeArtBF_Level_DetailSdt sdtSDMensajeArtBF_Level_DetailSdt = sdtSDMensajeArtBF_Level_DetailSdtArr[0];
        if (sdtSDMensajeArtBF_Level_DetailSdt != null) {
            sdtSDMensajeArtBF_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.f21226q = false;
        if (d0.strcmp(this.f21230u, "LC") == 0) {
            this.f21223n = "TB_ColorNaranja";
            sb2 = new StringBuilder();
            sb2.append(this.f21233x);
            sb2.append(d0.strcmp(this.f21233x, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltotal\",\"Class\",\"");
            str = this.f21223n;
        } else if (d0.strcmp(this.f21230u, "CM") == 0) {
            this.f21224o = "TB_ColorVino";
            sb2 = new StringBuilder();
            sb2.append(this.f21233x);
            sb2.append(d0.strcmp(this.f21233x, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltotal\",\"Class\",\"");
            str = this.f21224o;
        } else {
            if (d0.strcmp(this.f21230u, "F") != 0) {
                return;
            }
            this.f21225p = "TB_ColorVerde";
            sb2 = new StringBuilder();
            sb2.append(this.f21233x);
            sb2.append(d0.strcmp(this.f21233x, "") == 0 ? "" : ", ");
            sb2.append("[\"Ctltotal\",\"Class\",\"");
            str = this.f21225p;
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.f21233x = sb2.toString();
    }

    protected void j() {
        this.f21235z[0] = this.C;
        h();
        g();
    }

    public void k(short s10, String str, String str2, int i10, SdtSDMensajeArtBF_Level_DetailSdt[] sdtSDMensajeArtBF_Level_DetailSdtArr) {
        l(s10, str, str2, i10, sdtSDMensajeArtBF_Level_DetailSdtArr);
    }

    public void m() {
        this.C = new SdtSDMensajeArtBF_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21222m = "";
        this.A = b2.a.f5233a.k();
        this.f21234y = new h2.p(SdtSdtProdBuenFin_SdtProdBuenFinItem.class, "SdtProdBuenFinItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21231v = "";
        this.B = new b0(String.class, "internal", "");
        this.f21232w = "";
        this.f21221l = h2.k.f28513a;
        this.f21233x = "";
        this.f21223n = "";
        this.f21224o = "";
        this.f21225p = "";
    }

    protected void n() {
        String str = "gxid_" + d0.str(this.f21219j, 8, 0);
        this.f21222m = str;
        if (d0.strcmp(this.A.b(str), "") == 0) {
            this.A.c(this.f21222m, "true");
        }
        i();
        if (!this.f21226q) {
            this.f21220k = 1;
            while (this.f21220k <= this.f21234y.size()) {
                h2.p pVar = this.f21234y;
                pVar.D((SdtSdtProdBuenFin_SdtProdBuenFinItem) pVar.elementAt(this.f21220k - 1));
                this.f21227r = d0.strcmp(this.f21229t, "2") == 0;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f21231v);
                sb2.append(d0.strcmp(this.f21231v, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctltotal\",\"Visible\",\"");
                sb2.append(d0.encodeJSON(d0.booltostr(this.f21227r)));
                sb2.append("\"]");
                this.f21231v = sb2.toString();
                this.f21228s = d0.strcmp(this.f21229t, "2") == 0;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f21231v);
                sb3.append(d0.strcmp(this.f21231v, "") == 0 ? "" : ", ");
                sb3.append("[\"Ctlcantidad\",\"Visible\",\"");
                sb3.append(d0.encodeJSON(d0.booltostr(this.f21228s)));
                sb3.append("\"]");
                this.f21231v = sb3.toString();
                i();
                if (!this.f21226q) {
                    String str2 = "[" + this.f21231v + "]";
                    this.f21231v = str2;
                    this.B.l(str2, 0);
                    this.f21231v = "";
                    this.f21220k++;
                }
            }
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxprops_sdtprodbuenfin(this.B.Z(false));
            this.B.clear();
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Sdtprodbuenfin(this.f21234y);
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Strmensaje(this.f21232w);
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Totalcuenta(this.f21221l);
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Formatoseleccionado(this.f21230u);
            this.C.setgxTv_SdtSDMensajeArtBF_Level_DetailSdt_Gxdynprop("[ " + this.f21233x + " ]");
            this.f21233x = "";
            j();
        }
        this.f21226q = true;
        j();
    }
}
