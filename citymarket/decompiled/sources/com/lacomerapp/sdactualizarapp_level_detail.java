package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdactualizarapp_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f20443i;

    /* renamed from: j, reason: collision with root package name */
    private String f20444j;

    /* renamed from: k, reason: collision with root package name */
    private String f20445k;

    /* renamed from: l, reason: collision with root package name */
    private String f20446l;

    /* renamed from: m, reason: collision with root package name */
    private String f20447m;

    /* renamed from: n, reason: collision with root package name */
    private String f20448n;

    /* renamed from: o, reason: collision with root package name */
    private String f20449o;

    /* renamed from: p, reason: collision with root package name */
    private SdtSDActualizarApp_Level_DetailSdt[] f20450p;

    /* renamed from: q, reason: collision with root package name */
    private b2.b f20451q;

    /* renamed from: r, reason: collision with root package name */
    private SdtSDActualizarApp_Level_DetailSdt f20452r;

    public sdactualizarapp_level_detail(int i10) {
        super(i10, new u0(sdactualizarapp_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, SdtSDActualizarApp_Level_DetailSdt[] sdtSDActualizarApp_Level_DetailSdtArr) {
        this.f20445k = str;
        this.f20446l = str2;
        this.f20447m = str3;
        this.f20443i = i10;
        this.f20450p = sdtSDActualizarApp_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDActualizarApp_Level_DetailSdt[] sdtSDActualizarApp_Level_DetailSdtArr = {new SdtSDActualizarApp_Level_DetailSdt()};
        j(hVar.k("VALOR"), hVar.k("Origen"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDActualizarApp_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDActualizarApp_Level_Detail", null);
        SdtSDActualizarApp_Level_DetailSdt sdtSDActualizarApp_Level_DetailSdt = sdtSDActualizarApp_Level_DetailSdtArr[0];
        if (sdtSDActualizarApp_Level_DetailSdt != null) {
            sdtSDActualizarApp_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20450p[0] = this.f20452r;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, SdtSDActualizarApp_Level_DetailSdt[] sdtSDActualizarApp_Level_DetailSdtArr) {
        k(str, str2, str3, i10, sdtSDActualizarApp_Level_DetailSdtArr);
    }

    public void l() {
        this.f20452r = new SdtSDActualizarApp_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20444j = "";
        this.f20451q = b2.a.f5233a.k();
        this.f20449o = "";
        this.f20448n = "";
    }

    protected void m() {
        String c10;
        String str = "gxid_" + d0.str(this.f20443i, 8, 0);
        this.f20444j = str;
        if (d0.strcmp(this.f20451q.b(str), "") == 0) {
            if (d0.strcmp(this.f20447m, "F") != 0 && d0.strcmp(this.f20447m, "CM") == 0) {
                this.f20449o = this.f28599b.j().c("dd932706-33b8-4cb0-a161-38e4bf9a9c13", "", this.f28599b.j().g());
                c10 = this.f28599b.j().c("dd932706-33b8-4cb0-a161-38e4bf9a9c13", "", this.f28599b.j().g());
            } else {
                this.f20449o = this.f28599b.j().c("ec80f4ea-82ca-462f-9f00-358591a7c9fa", "", this.f28599b.j().g());
                c10 = this.f28599b.j().c("ec80f4ea-82ca-462f-9f00-358591a7c9fa", "", this.f28599b.j().g());
            }
            this.f20448n = h2.r.d(c10, this.f28599b.j());
            this.f20451q.c(this.f20444j + "gxvar_Imglogo", this.f20448n);
            this.f20451q.c(this.f20444j, "true");
        } else {
            this.f20448n = this.f20451q.b(this.f20444j + "gxvar_Imglogo");
            this.f20449o = "";
        }
        this.f20452r.setgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo(this.f20449o);
        this.f20452r.setgxTv_SdtSDActualizarApp_Level_DetailSdt_Imglogo_gxi(this.f20448n);
        this.f20452r.setgxTv_SdtSDActualizarApp_Level_DetailSdt_Origen(this.f20446l);
        this.f20452r.setgxTv_SdtSDActualizarApp_Level_DetailSdt_Formatoseleccionado(this.f20447m);
        i();
    }
}
