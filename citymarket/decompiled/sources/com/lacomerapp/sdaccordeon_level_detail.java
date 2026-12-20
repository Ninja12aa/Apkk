package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdaccordeon_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f20385i;

    /* renamed from: j, reason: collision with root package name */
    private short f20386j;

    /* renamed from: k, reason: collision with root package name */
    private int f20387k;

    /* renamed from: l, reason: collision with root package name */
    private String f20388l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f20389m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f20390n;

    /* renamed from: o, reason: collision with root package name */
    private String f20391o;

    /* renamed from: p, reason: collision with root package name */
    private String f20392p;

    /* renamed from: q, reason: collision with root package name */
    private String f20393q;

    /* renamed from: r, reason: collision with root package name */
    private String f20394r;

    /* renamed from: s, reason: collision with root package name */
    private String f20395s;

    /* renamed from: t, reason: collision with root package name */
    private String f20396t;

    /* renamed from: u, reason: collision with root package name */
    private String f20397u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDAccordeon_Level_DetailSdt[] f20398v;

    /* renamed from: w, reason: collision with root package name */
    private b2.b f20399w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f20400x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDAccordeon_Level_DetailSdt f20401y;

    public sdaccordeon_level_detail(int i10) {
        super(i10, new u0(sdaccordeon_level_detail.class), "");
    }

    private void l(String str, String str2, short s10, short s11, boolean z10, int i10, SdtSDAccordeon_Level_DetailSdt[] sdtSDAccordeon_Level_DetailSdtArr) {
        this.f20392p = str;
        this.f20391o = str2;
        this.f20385i = s10;
        this.f20386j = s11;
        this.f20389m = z10;
        this.f20387k = i10;
        this.f20398v = sdtSDAccordeon_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDAccordeon_Level_DetailSdt[] sdtSDAccordeon_Level_DetailSdtArr = {new SdtSDAccordeon_Level_DetailSdt()};
        k(hVar.k("Title"), hVar.k("Content"), (short) d0.lval(hVar.k("Type")), (short) d0.lval(hVar.k("IconType")), d0.boolval(hVar.k("Expand")), (int) d0.lval(hVar.k("gxid")), sdtSDAccordeon_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDAccordeon_Level_Detail", null);
        SdtSDAccordeon_Level_DetailSdt sdtSDAccordeon_Level_DetailSdt = sdtSDAccordeon_Level_DetailSdtArr[0];
        if (sdtSDAccordeon_Level_DetailSdt != null) {
            sdtSDAccordeon_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.f20390n = false;
        short s10 = this.f20385i;
        if (s10 == 1) {
            this.f20400x.H(this.f20391o, null);
            sb2 = new StringBuilder();
            sb2.append(this.f20395s);
            sb2.append(d0.strcmp(this.f20395s, "") == 0 ? "" : ", ");
            str = "[\"Gdtable\",\"Visible\",\"True\"]";
        } else if (s10 == 2) {
            this.f20400x.H(this.f20391o, null);
            sb2 = new StringBuilder();
            sb2.append(this.f20395s);
            sb2.append(d0.strcmp(this.f20395s, "") == 0 ? "" : ", ");
            str = "[\"Gdtext\",\"Visible\",\"True\"]";
        } else {
            if (s10 != 4) {
                return;
            }
            this.f20400x.H(this.f20391o, null);
            sb2 = new StringBuilder();
            sb2.append(this.f20395s);
            sb2.append(d0.strcmp(this.f20395s, "") == 0 ? "" : ", ");
            str = "[\"Gdtablecenter\",\"Visible\",\"True\"]";
        }
        sb2.append(str);
        this.f20395s = sb2.toString();
    }

    protected void j() {
        this.f20398v[0] = this.f20401y;
        h();
        g();
    }

    public void k(String str, String str2, short s10, short s11, boolean z10, int i10, SdtSDAccordeon_Level_DetailSdt[] sdtSDAccordeon_Level_DetailSdtArr) {
        l(str, str2, s10, s11, z10, i10, sdtSDAccordeon_Level_DetailSdtArr);
    }

    public void m() {
        this.f20401y = new SdtSDAccordeon_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20388l = "";
        this.f20399w = b2.a.f5233a.k();
        this.f20400x = new h2.p(SdtSDTAtributo_SDTAtributoItem.class, "SDTAtributoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20396t = "";
        this.f20393q = "";
        this.f20397u = "";
        this.f20394r = "";
        this.f20395s = "";
    }

    protected void n() {
        String str = "gxid_" + d0.str(this.f20387k, 8, 0);
        this.f20388l = str;
        if (d0.strcmp(this.f20399w.b(str), "") == 0) {
            i();
            if (this.f20390n) {
                this.f20390n = true;
                j();
            }
            this.f20399w.setObject(this.f20388l + "gxvar_Sdtatributo", this.f20400x);
            this.f20399w.c(this.f20388l, "true");
        } else {
            this.f20400x = (h2.p) this.f20399w.getObject(this.f20388l + "gxvar_Sdtatributo");
        }
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Sdtatributo(this.f20400x);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord(this.f20396t);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Icon_accord_gxi(this.f20393q);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Title(this.f20392p);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord(this.f20397u);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Flecha_accord_gxi(this.f20394r);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Icontype(this.f20386j);
        this.f20401y.setgxTv_SdtSDAccordeon_Level_DetailSdt_Gxdynprop("[ " + this.f20395s + " ]");
        this.f20395s = "";
        j();
    }
}
