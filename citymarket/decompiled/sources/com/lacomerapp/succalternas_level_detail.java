package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class succalternas_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22664i;

    /* renamed from: j, reason: collision with root package name */
    private int f22665j;

    /* renamed from: k, reason: collision with root package name */
    private int f22666k;

    /* renamed from: l, reason: collision with root package name */
    private String f22667l;

    /* renamed from: m, reason: collision with root package name */
    private String f22668m;

    /* renamed from: n, reason: collision with root package name */
    private String f22669n;

    /* renamed from: o, reason: collision with root package name */
    private String f22670o;

    /* renamed from: p, reason: collision with root package name */
    private String f22671p;

    /* renamed from: q, reason: collision with root package name */
    private String f22672q;

    /* renamed from: r, reason: collision with root package name */
    private String f22673r;

    /* renamed from: s, reason: collision with root package name */
    private String f22674s;

    /* renamed from: t, reason: collision with root package name */
    private String f22675t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSuccAlternas_Level_DetailSdt[] f22676u;

    /* renamed from: v, reason: collision with root package name */
    private b2.b f22677v;

    /* renamed from: w, reason: collision with root package name */
    private b0 f22678w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f22679x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSuccAlternas_Level_DetailSdt f22680y;

    public succalternas_level_detail(int i10) {
        super(i10, new u0(succalternas_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, String str4, int i10, int i11, SdtSuccAlternas_Level_DetailSdt[] sdtSuccAlternas_Level_DetailSdtArr) {
        this.f22671p = str;
        this.f22672q = str2;
        this.f22673r = str3;
        this.f22674s = str4;
        this.f22664i = i10;
        this.f22665j = i11;
        this.f22676u = sdtSuccAlternas_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSuccAlternas_Level_DetailSdt[] sdtSuccAlternas_Level_DetailSdtArr = {new SdtSuccAlternas_Level_DetailSdt()};
        j(hVar.k("AlternasJSON"), hVar.k("Formato"), hVar.k("PantallaOrigen"), hVar.k("Token"), (int) d0.lval(hVar.k("TotalArticulos")), (int) d0.lval(hVar.k("gxid")), sdtSuccAlternas_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SuccAlternas_Level_Detail", null);
        SdtSuccAlternas_Level_DetailSdt sdtSuccAlternas_Level_DetailSdt = sdtSuccAlternas_Level_DetailSdtArr[0];
        if (sdtSuccAlternas_Level_DetailSdt != null) {
            sdtSuccAlternas_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22676u[0] = this.f22680y;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, int i10, int i11, SdtSuccAlternas_Level_DetailSdt[] sdtSuccAlternas_Level_DetailSdtArr) {
        k(str, str2, str3, str4, i10, i11, sdtSuccAlternas_Level_DetailSdtArr);
    }

    public void l() {
        this.f22680y = new SdtSuccAlternas_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22667l = "";
        this.f22677v = b2.a.f5233a.k();
        this.f22679x = new h2.p(SdtSuccSelectAlternas_succAlternasVO.class, "succAlternasVO", "LaComerApp_PerfHorario", this.f28598a);
        this.f22668m = "";
        this.f22675t = "";
        this.f22669n = "";
        this.f22670o = "";
        this.f22678w = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f22665j, 8, 0);
        this.f22667l = str2;
        if (d0.strcmp(this.f22677v.b(str2), "") == 0) {
            this.f22677v.setObject(this.f22667l + "gxvar_Succselectalternas", this.f22679x);
            this.f22677v.c(this.f22667l, "true");
        } else {
            this.f22679x = (h2.p) this.f22677v.getObject(this.f22667l + "gxvar_Succselectalternas");
        }
        this.f22679x = new h2.p(SdtSuccSelectAlternas_succAlternasVO.class, "succAlternasVO", "LaComerApp_PerfHorario", this.f28598a);
        if (d0.strcmp("", this.f22671p) != 0) {
            this.f22679x.H(this.f22671p, null);
        }
        this.f22666k = 1;
        while (this.f22666k <= this.f22679x.size()) {
            h2.p pVar = this.f22679x;
            pVar.D((SdtSuccSelectAlternas_succAlternasVO) pVar.elementAt(this.f22666k - 1));
            if (d0.strcmp(this.f22672q, "LC") == 0) {
                this.f22668m = "Tbl_Boton_Naranja_40";
                sb2 = new StringBuilder();
                sb2.append(this.f22675t);
                sb2.append(d0.strcmp(this.f22675t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tablebtnalternas\",\"Class\",\"");
                str = this.f22668m;
            } else if (d0.strcmp(this.f22672q, "F") == 0) {
                this.f22669n = "Tbl_Boton_Verde_40";
                sb2 = new StringBuilder();
                sb2.append(this.f22675t);
                sb2.append(d0.strcmp(this.f22675t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tablebtnalternas\",\"Class\",\"");
                str = this.f22669n;
            } else if (d0.strcmp(this.f22672q, "CM") == 0) {
                this.f22670o = "Tbl_Boton_Vino_40";
                sb2 = new StringBuilder();
                sb2.append(this.f22675t);
                sb2.append(d0.strcmp(this.f22675t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tablebtnalternas\",\"Class\",\"");
                str = this.f22670o;
            } else {
                String str3 = "[" + this.f22675t + "]";
                this.f22675t = str3;
                this.f22678w.l(str3, 0);
                this.f22675t = "";
                this.f22666k++;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f22675t = sb2.toString();
            String str32 = "[" + this.f22675t + "]";
            this.f22675t = str32;
            this.f22678w.l(str32, 0);
            this.f22675t = "";
            this.f22666k++;
        }
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Gxprops_succselectalternas(this.f22678w.Z(false));
        this.f22678w.clear();
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Succselectalternas(this.f22679x);
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Pantallaorigen(this.f22673r);
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Totalarticulos(this.f22664i);
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Formato(this.f22672q);
        this.f22680y.setgxTv_SdtSuccAlternas_Level_DetailSdt_Token(this.f22674s);
        this.f22677v.setObject(this.f22667l + "gxvar_Succselectalternas", this.f22679x);
        i();
    }
}
