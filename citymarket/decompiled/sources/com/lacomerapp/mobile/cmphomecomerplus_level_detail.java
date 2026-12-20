package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.SdtsdtHomeComerPlus;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cmphomecomerplus_level_detail extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private int f19054i;

    /* renamed from: j, reason: collision with root package name */
    private String f19055j;

    /* renamed from: k, reason: collision with root package name */
    private String f19056k;

    /* renamed from: l, reason: collision with root package name */
    private String f19057l;

    /* renamed from: m, reason: collision with root package name */
    private String f19058m;

    /* renamed from: n, reason: collision with root package name */
    private h f19059n;

    /* renamed from: o, reason: collision with root package name */
    private h f19060o;

    /* renamed from: p, reason: collision with root package name */
    private d f19061p;

    /* renamed from: q, reason: collision with root package name */
    private SdtcmpHomeComerPlus_Level_DetailSdt[] f19062q;

    /* renamed from: r, reason: collision with root package name */
    private b2.b f19063r;

    /* renamed from: s, reason: collision with root package name */
    private SdtsdtHomeComerPlus f19064s;

    /* renamed from: t, reason: collision with root package name */
    private SdtsdtHomeComerPlus f19065t;

    /* renamed from: u, reason: collision with root package name */
    private SdtsdtHomeComerPlus[] f19066u;

    /* renamed from: v, reason: collision with root package name */
    private SdtcmpHomeComerPlus_Level_DetailSdt f19067v;

    public cmphomecomerplus_level_detail(int i10) {
        super(i10, new u0(cmphomecomerplus_level_detail.class), "");
    }

    private void k(String str, int i10, SdtcmpHomeComerPlus_Level_DetailSdt[] sdtcmpHomeComerPlus_Level_DetailSdtArr) {
        this.f19056k = str;
        this.f19054i = i10;
        this.f19062q = sdtcmpHomeComerPlus_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtcmpHomeComerPlus_Level_DetailSdt[] sdtcmpHomeComerPlus_Level_DetailSdtArr = {new SdtcmpHomeComerPlus_Level_DetailSdt()};
        j(hVar.k("Formato"), (int) d0.lval(hVar.k("gxid")), sdtcmpHomeComerPlus_Level_DetailSdtArr);
        d j10 = b2.a.f5233a.j("mobile", "cmpHomeComerPlus_Level_Detail", null);
        SdtcmpHomeComerPlus_Level_DetailSdt sdtcmpHomeComerPlus_Level_DetailSdt = sdtcmpHomeComerPlus_Level_DetailSdtArr[0];
        if (sdtcmpHomeComerPlus_Level_DetailSdt != null) {
            sdtcmpHomeComerPlus_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19062q[0] = this.f19067v;
        h();
        g();
    }

    public void j(String str, int i10, SdtcmpHomeComerPlus_Level_DetailSdt[] sdtcmpHomeComerPlus_Level_DetailSdtArr) {
        k(str, i10, sdtcmpHomeComerPlus_Level_DetailSdtArr);
    }

    public void l() {
        this.f19067v = new SdtcmpHomeComerPlus_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19055j = "";
        this.f19063r = b2.a.f5233a.k();
        this.f19057l = "";
        this.f19058m = "";
        this.f19064s = new SdtsdtHomeComerPlus(this.f28598a, this.f28599b);
        this.f19065t = new SdtsdtHomeComerPlus(this.f28598a, this.f28599b);
        this.f19066u = new SdtsdtHomeComerPlus[1];
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f19054i, 8, 0);
        this.f19055j = str;
        if (d0.strcmp(this.f19063r.b(str), "") == 0) {
            this.f19063r.c(this.f19055j + "gxvar_Img_comerplus", this.f19057l);
            this.f19063r.c(this.f19055j, "true");
        } else {
            this.f19057l = this.f19063r.b(this.f19055j + "gxvar_Img_comerplus");
            this.f19058m = "";
        }
        this.f19065t = this.f19064s;
        h m10 = b2.a.f5233a.m();
        this.f19059n = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19056k));
        this.f19066u[0] = this.f19065t;
        h c10 = b2.a.f5233a.c("dphomecomerplus", this.f19059n);
        this.f19060o = c10;
        if (c10 != null) {
            d dVar = (d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f19061p = dVar;
            if (dVar != null) {
                if (this.f19065t == null) {
                    this.f19065t = new SdtsdtHomeComerPlus(this.f28598a, this.f28599b);
                }
                this.f19065t.entitytosdt(this.f19061p);
            }
        }
        SdtsdtHomeComerPlus sdtsdtHomeComerPlus = this.f19065t;
        this.f19064s = sdtsdtHomeComerPlus;
        this.f19058m = sdtsdtHomeComerPlus.getgxTv_SdtsdtHomeComerPlus_Imagen();
        this.f19057l = this.f19064s.getgxTv_SdtsdtHomeComerPlus_Imagen_gxi();
        this.f19067v.setgxTv_SdtcmpHomeComerPlus_Level_DetailSdt_Img_comerplus(this.f19058m);
        this.f19067v.setgxTv_SdtcmpHomeComerPlus_Level_DetailSdt_Img_comerplus_gxi(this.f19057l);
        this.f19063r.c(this.f19055j + "gxvar_Img_comerplus", this.f19057l);
        i();
    }
}
