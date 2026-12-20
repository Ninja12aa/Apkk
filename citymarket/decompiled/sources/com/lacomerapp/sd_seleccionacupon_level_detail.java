package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sd_seleccionacupon_level_detail extends y implements b2.g {
    private h2.p A;
    private h2.p[] B;
    private Sdtsd_SeleccionaCupon_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private int f20313i;

    /* renamed from: j, reason: collision with root package name */
    private int f20314j;

    /* renamed from: k, reason: collision with root package name */
    private String f20315k;

    /* renamed from: l, reason: collision with root package name */
    private String f20316l;

    /* renamed from: m, reason: collision with root package name */
    private String f20317m;

    /* renamed from: n, reason: collision with root package name */
    private String f20318n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f20319o;

    /* renamed from: p, reason: collision with root package name */
    private String f20320p;

    /* renamed from: q, reason: collision with root package name */
    private String f20321q;

    /* renamed from: r, reason: collision with root package name */
    private String f20322r;

    /* renamed from: s, reason: collision with root package name */
    private String f20323s;

    /* renamed from: t, reason: collision with root package name */
    private String f20324t;

    /* renamed from: u, reason: collision with root package name */
    private String f20325u;

    /* renamed from: v, reason: collision with root package name */
    private String f20326v;

    /* renamed from: w, reason: collision with root package name */
    private Sdtsd_SeleccionaCupon_Level_DetailSdt[] f20327w;

    /* renamed from: x, reason: collision with root package name */
    private b2.b f20328x;

    /* renamed from: y, reason: collision with root package name */
    private b0 f20329y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p f20330z;

    public sd_seleccionacupon_level_detail(int i10) {
        super(i10, new u0(sd_seleccionacupon_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, String str4, int i10, Sdtsd_SeleccionaCupon_Level_DetailSdt[] sdtsd_SeleccionaCupon_Level_DetailSdtArr) {
        this.f20320p = str;
        this.f20325u = str2;
        this.f20326v = str3;
        this.f20321q = str4;
        this.f20313i = i10;
        this.f20327w = sdtsd_SeleccionaCupon_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_SeleccionaCupon_Level_DetailSdt[] sdtsd_SeleccionaCupon_Level_DetailSdtArr = {new Sdtsd_SeleccionaCupon_Level_DetailSdt()};
        j(hVar.k("jsoncupones"), hVar.k("checkImage"), hVar.k("uncheckImage"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtsd_SeleccionaCupon_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_SeleccionaCupon_Level_Detail", null);
        Sdtsd_SeleccionaCupon_Level_DetailSdt sdtsd_SeleccionaCupon_Level_DetailSdt = sdtsd_SeleccionaCupon_Level_DetailSdtArr[0];
        if (sdtsd_SeleccionaCupon_Level_DetailSdt != null) {
            sdtsd_SeleccionaCupon_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20327w[0] = this.C;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, int i10, Sdtsd_SeleccionaCupon_Level_DetailSdt[] sdtsd_SeleccionaCupon_Level_DetailSdtArr) {
        k(str, str2, str3, str4, i10, sdtsd_SeleccionaCupon_Level_DetailSdtArr);
    }

    public void l() {
        this.C = new Sdtsd_SeleccionaCupon_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20315k = "";
        this.f20328x = b2.a.f5233a.k();
        this.f20330z = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.A = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.B = new h2.p[1];
        this.f20322r = "";
        this.f20323s = "";
        this.f20316l = "";
        this.f20324t = "";
        this.f20317m = "";
        this.f20318n = "";
        this.f20329y = new b0(String.class, "internal", "");
    }

    protected void m() {
        SdtSDTCupon_Cupon sdtSDTCupon_Cupon;
        String str;
        StringBuilder sb2;
        String str2;
        String str3 = "gxid_" + d0.str(this.f20313i, 8, 0);
        this.f20315k = str3;
        if (d0.strcmp(this.f20328x.b(str3), "") == 0) {
            this.f20328x.setObject(this.f20315k + "gxvar_Sdtcupon", this.f20330z);
            this.f20328x.c(this.f20315k, "true");
        } else {
            this.f20330z = (h2.p) this.f20328x.getObject(this.f20315k + "gxvar_Sdtcupon");
        }
        h2.p pVar = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f20330z = pVar;
        this.A = pVar;
        this.B[0] = pVar;
        new cuponesfromjson(this.f28598a, this.f28599b).j(this.f20320p, this.B);
        h2.p pVar2 = this.B[0];
        this.A = pVar2;
        this.f20330z = pVar2;
        this.f20319o = false;
        this.f20314j = 1;
        while (this.f20314j <= this.f20330z.size()) {
            h2.p pVar3 = this.f20330z;
            pVar3.D((SdtSDTCupon_Cupon) pVar3.elementAt(this.f20314j - 1));
            if (((SdtSDTCupon_Cupon) this.f20330z.E()).getgxTv_SdtSDTCupon_Cupon_Isselect()) {
                ((SdtSDTCupon_Cupon) this.f20330z.E()).setgxTv_SdtSDTCupon_Cupon_Selectimg(this.f20325u);
                sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) this.f20330z.E();
                str = this.f20322r;
            } else {
                ((SdtSDTCupon_Cupon) this.f20330z.E()).setgxTv_SdtSDTCupon_Cupon_Selectimg(this.f20326v);
                sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) this.f20330z.E();
                str = this.f20323s;
            }
            sdtSDTCupon_Cupon.setgxTv_SdtSDTCupon_Cupon_Selectimg_gxi(str);
            if (d0.strcmp(this.f20321q, "LC") == 0) {
                this.f20316l = "Att_B_12_Naranja";
                sb2 = new StringBuilder();
                sb2.append(this.f20324t);
                sb2.append(d0.strcmp(this.f20324t, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlleyendacupon\",\"Class\",\"");
                str2 = this.f20316l;
            } else if (d0.strcmp(this.f20321q, "F") == 0) {
                this.f20317m = "Att_B_12_Verde";
                sb2 = new StringBuilder();
                sb2.append(this.f20324t);
                sb2.append(d0.strcmp(this.f20324t, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlleyendacupon\",\"Class\",\"");
                str2 = this.f20317m;
            } else if (d0.strcmp(this.f20321q, "CM") == 0) {
                this.f20318n = "Att_B_12_Vino";
                sb2 = new StringBuilder();
                sb2.append(this.f20324t);
                sb2.append(d0.strcmp(this.f20324t, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlleyendacupon\",\"Class\",\"");
                str2 = this.f20318n;
            } else {
                String str4 = "[" + this.f20324t + "]";
                this.f20324t = str4;
                this.f20329y.l(str4, 0);
                this.f20324t = "";
                this.f20314j++;
            }
            sb2.append(d0.encodeJSON(str2));
            sb2.append("\"]");
            this.f20324t = sb2.toString();
            String str42 = "[" + this.f20324t + "]";
            this.f20324t = str42;
            this.f20329y.l(str42, 0);
            this.f20324t = "";
            this.f20314j++;
        }
        this.C.setgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Gxprops_sdtcupon(this.f20329y.Z(false));
        this.f20329y.clear();
        this.C.setgxTv_Sdtsd_SeleccionaCupon_Level_DetailSdt_Sdtcupon(this.f20330z);
        this.f20328x.setObject(this.f20315k + "gxvar_Sdtcupon", this.f20330z);
        i();
    }
}
