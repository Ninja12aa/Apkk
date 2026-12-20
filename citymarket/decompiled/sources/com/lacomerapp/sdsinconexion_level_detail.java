package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdsinconexion_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f22225i;

    /* renamed from: j, reason: collision with root package name */
    private int f22226j;

    /* renamed from: k, reason: collision with root package name */
    private String f22227k;

    /* renamed from: l, reason: collision with root package name */
    private String f22228l;

    /* renamed from: m, reason: collision with root package name */
    private String f22229m;

    /* renamed from: n, reason: collision with root package name */
    private String f22230n;

    /* renamed from: o, reason: collision with root package name */
    private String f22231o;

    /* renamed from: p, reason: collision with root package name */
    private String f22232p;

    /* renamed from: q, reason: collision with root package name */
    private String f22233q;

    /* renamed from: r, reason: collision with root package name */
    private String f22234r;

    /* renamed from: s, reason: collision with root package name */
    private String f22235s;

    /* renamed from: t, reason: collision with root package name */
    private String f22236t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDSinconexion_Level_DetailSdt[] f22237u;

    /* renamed from: v, reason: collision with root package name */
    private b2.b f22238v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDSinconexion_Level_DetailSdt f22239w;

    public sdsinconexion_level_detail(int i10) {
        super(i10, new u0(sdsinconexion_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, SdtSDSinconexion_Level_DetailSdt[] sdtSDSinconexion_Level_DetailSdtArr) {
        this.f22230n = str;
        this.f22231o = str2;
        this.f22232p = str3;
        this.f22225i = i10;
        this.f22237u = sdtSDSinconexion_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSinconexion_Level_DetailSdt[] sdtSDSinconexion_Level_DetailSdtArr = {new SdtSDSinconexion_Level_DetailSdt()};
        j(hVar.k("Cloud"), hVar.k("Ray_Id"), hVar.k("Valor"), (int) d0.lval(hVar.k("gxid")), sdtSDSinconexion_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSinconexion_Level_Detail", null);
        SdtSDSinconexion_Level_DetailSdt sdtSDSinconexion_Level_DetailSdt = sdtSDSinconexion_Level_DetailSdtArr[0];
        if (sdtSDSinconexion_Level_DetailSdt != null) {
            sdtSDSinconexion_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22237u[0] = this.f22239w;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, SdtSDSinconexion_Level_DetailSdt[] sdtSDSinconexion_Level_DetailSdtArr) {
        k(str, str2, str3, i10, sdtSDSinconexion_Level_DetailSdtArr);
    }

    public void l() {
        this.f22239w = new SdtSDSinconexion_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22227k = "";
        this.f22238v = b2.a.f5233a.k();
        this.f22236t = "";
        this.f22233q = "";
        this.f22228l = "";
        this.f22234r = "";
        this.f22235s = "";
        this.f22229m = "SDSinconexion";
    }

    protected void m() {
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f22225i, 8, 0);
        this.f22227k = str2;
        if (d0.strcmp(this.f22238v.b(str2), "") == 0) {
            this.f22236t = this.f28599b.j().c("9df6aa5e-ca3b-4e1f-9069-cfd0b5ff1827", "", this.f28599b.j().g());
            this.f22233q = h2.r.d(this.f28599b.j().c("9df6aa5e-ca3b-4e1f-9069-cfd0b5ff1827", "", this.f28599b.j().g()), this.f28599b.j());
            if (d0.strcmp(this.f22230n, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                if (d0.strcmp(d0.trim(this.f22232p), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "e10d9cd9-b69b-4dc1-aa3f-0a38ec7e5f31";
                } else {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "a345f937-ae4c-4346-902a-3c108de87336";
                }
                this.f22236t = j10.c(str, "", g10);
                this.f22233q = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
                if (d0.strcmp("", this.f22231o) != 0) {
                    this.f22228l = "Cloudflare Ray ID: " + this.f22231o;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f22234r);
                    sb2.append(d0.strcmp(this.f22234r, "") == 0 ? "" : ", ");
                    sb2.append("[\"Txtray\",\"Caption\",\"");
                    sb2.append(d0.encodeJSON(this.f22228l));
                    sb2.append("\"]");
                    this.f22234r = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.f22234r);
                    sb3.append(d0.strcmp(this.f22234r, "") == 0 ? "" : ", ");
                    sb3.append("[\"Txtray\",\"Visible\",\"True\"]");
                    this.f22234r = sb3.toString();
                }
            }
            this.f22238v.c(this.f22227k + "gxvar_Imgconexion", this.f22233q);
            this.f22238v.c(this.f22227k, "true");
        } else {
            this.f22233q = this.f22238v.b(this.f22227k + "gxvar_Imgconexion");
            this.f22236t = "";
        }
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Totalarticulos(this.f22226j);
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Sucursalnombre(this.f22235s);
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion(this.f22236t);
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion_gxi(this.f22233q);
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Pgmname(this.f22229m);
        this.f22239w.setgxTv_SdtSDSinconexion_Level_DetailSdt_Gxdynprop("[ " + this.f22234r + " ]");
        this.f22234r = "";
        i();
    }
}
