package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.SdtsdtPromocionEnvioGratis_Promocion;
import h2.d0;
import h2.p;
import h2.r;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class cmphomeenviogratis_level_detail extends y implements g {
    private SdtcmpHomeEnvioGratis_Level_DetailSdt[] A;
    private b2.b B;
    private p C;
    private p D;
    private p[] E;
    private SdtcmpHomeEnvioGratis_Level_DetailSdt F;

    /* renamed from: i, reason: collision with root package name */
    private short f19104i;

    /* renamed from: j, reason: collision with root package name */
    private int f19105j;

    /* renamed from: k, reason: collision with root package name */
    private int f19106k;

    /* renamed from: l, reason: collision with root package name */
    private int f19107l;

    /* renamed from: m, reason: collision with root package name */
    private String f19108m;

    /* renamed from: n, reason: collision with root package name */
    private String f19109n;

    /* renamed from: o, reason: collision with root package name */
    private String f19110o;

    /* renamed from: p, reason: collision with root package name */
    private String f19111p;

    /* renamed from: q, reason: collision with root package name */
    private String f19112q;

    /* renamed from: r, reason: collision with root package name */
    private String f19113r;

    /* renamed from: s, reason: collision with root package name */
    private String f19114s;

    /* renamed from: t, reason: collision with root package name */
    private String f19115t;

    /* renamed from: u, reason: collision with root package name */
    private String f19116u;

    /* renamed from: v, reason: collision with root package name */
    private String f19117v;

    /* renamed from: w, reason: collision with root package name */
    private String f19118w;

    /* renamed from: x, reason: collision with root package name */
    private h f19119x;

    /* renamed from: y, reason: collision with root package name */
    private h f19120y;

    /* renamed from: z, reason: collision with root package name */
    private List f19121z;

    public cmphomeenviogratis_level_detail(int i10) {
        super(i10, new u0(cmphomeenviogratis_level_detail.class), "");
    }

    private void k(int i10, short s10, String str, String str2, int i11, SdtcmpHomeEnvioGratis_Level_DetailSdt[] sdtcmpHomeEnvioGratis_Level_DetailSdtArr) {
        this.f19105j = i10;
        this.f19104i = s10;
        this.f19114s = str;
        this.f19115t = str2;
        this.f19106k = i11;
        this.A = sdtcmpHomeEnvioGratis_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtcmpHomeEnvioGratis_Level_DetailSdt[] sdtcmpHomeEnvioGratis_Level_DetailSdtArr = {new SdtcmpHomeEnvioGratis_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("SucursalId")), (short) d0.lval(hVar.k("Sistema")), hVar.k("cFormato"), hVar.k("Json"), (int) d0.lval(hVar.k("gxid")), sdtcmpHomeEnvioGratis_Level_DetailSdtArr);
        d j10 = b2.a.f5233a.j("mobile", "cmpHomeEnvioGratis_Level_Detail", null);
        SdtcmpHomeEnvioGratis_Level_DetailSdt sdtcmpHomeEnvioGratis_Level_DetailSdt = sdtcmpHomeEnvioGratis_Level_DetailSdtArr[0];
        if (sdtcmpHomeEnvioGratis_Level_DetailSdt != null) {
            sdtcmpHomeEnvioGratis_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.F;
        h();
        g();
    }

    public void j(int i10, short s10, String str, String str2, int i11, SdtcmpHomeEnvioGratis_Level_DetailSdt[] sdtcmpHomeEnvioGratis_Level_DetailSdtArr) {
        k(i10, s10, str, str2, i11, sdtcmpHomeEnvioGratis_Level_DetailSdtArr);
    }

    public void l() {
        this.F = new SdtcmpHomeEnvioGratis_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19108m = "";
        this.B = b2.a.f5233a.k();
        this.f19109n = "";
        this.f19116u = "";
        this.f19118w = "";
        this.f19117v = "";
        this.f19110o = "";
        this.f19111p = "";
        this.f19112q = "";
        this.f19113r = "";
        this.C = new p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.D = new p(SdtsdtPromocionEnvioGratis_Promocion.class, "Promocion", "LaComerApp_PerfHorario", this.f28598a);
        this.E = new p[1];
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f19106k, 8, 0);
        this.f19108m = str3;
        if (d0.strcmp(this.B.b(str3), "") == 0) {
            this.f19109n = "Txt_B_16_Negro";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f19116u);
            sb4.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
            sb4.append("[\"Txtenviogratis\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f19109n));
            sb4.append("\"]");
            this.f19116u = sb4.toString();
            if (d0.strcmp(this.f19114s, "F") == 0) {
                this.f19118w = this.f28599b.j().c("dbe529b1-564b-4407-8023-f2a4f143b21b", "", this.f28599b.j().g());
                this.f19117v = r.d(this.f28599b.j().c("dbe529b1-564b-4407-8023-f2a4f143b21b", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19110o = "TblLineaNaranja";
                sb2 = new StringBuilder();
                sb2.append(this.f19116u);
                sb2.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbllinea\",\"Class\",\"");
                str = this.f19110o;
            } else if (d0.strcmp(this.f19114s, "CM") == 0) {
                this.f19118w = this.f28599b.j().c("e2e41316-01ce-448f-9e5f-0c9b192e64d5", "", this.f28599b.j().g());
                this.f19117v = r.d(this.f28599b.j().c("e2e41316-01ce-448f-9e5f-0c9b192e64d5", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19111p = "TblLineaVino";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.f19116u);
                sb5.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                sb5.append("[\"Tbllinea\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f19111p));
                sb5.append("\"]");
                this.f19116u = sb5.toString();
                this.f19112q = "Txt_B_16_Blanco";
                sb2 = new StringBuilder();
                sb2.append(this.f19116u);
                sb2.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtenviogratis\",\"Class\",\"");
                str = this.f19112q;
            } else {
                this.f19118w = this.f28599b.j().c("c6684df1-29bb-4f72-83cb-743aaa7f33fd", "", this.f28599b.j().g());
                this.f19117v = r.d(this.f28599b.j().c("c6684df1-29bb-4f72-83cb-743aaa7f33fd", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19113r = "TblLineaVerde";
                sb2 = new StringBuilder();
                sb2.append(this.f19116u);
                sb2.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbllinea\",\"Class\",\"");
                str = this.f19113r;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19116u = sb2.toString();
            if (this.f19104i == 1) {
                this.D = this.C;
                h m10 = b2.a.f5233a.m();
                this.f19119x = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f19105j, 10, 0)));
                this.E[0] = this.D;
                h c10 = b2.a.f5233a.c("mobile.servicehomeenviogratisdp", this.f19119x);
                this.f19120y = c10;
                if (c10 != null) {
                    this.D = new p();
                    List<d> list = (List) this.f19120y.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.f19121z = list;
                    if (list != null) {
                        for (d dVar : list) {
                            SdtsdtPromocionEnvioGratis_Promocion sdtsdtPromocionEnvioGratis_Promocion = new SdtsdtPromocionEnvioGratis_Promocion();
                            sdtsdtPromocionEnvioGratis_Promocion.entitytosdt(dVar);
                            this.D.add(sdtsdtPromocionEnvioGratis_Promocion);
                        }
                    }
                }
                p pVar = this.D;
                this.C = pVar;
                if (pVar.size() > 0) {
                    sb3 = new StringBuilder();
                    sb3.append(this.f19116u);
                    sb3.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                    str2 = "[\"Maintable\",\"Visible\",\"True\"]";
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(this.f19116u);
                    sb3.append(d0.strcmp(this.f19116u, "") == 0 ? "" : ", ");
                    str2 = "[\"Maintable\",\"Visible\",\"False\"]";
                }
                sb3.append(str2);
                this.f19116u = sb3.toString();
            } else {
                this.C.H(this.f19115t, null);
            }
            this.B.setObject(this.f19108m + "gxvar_Sdtpromocionenviogratis", this.C);
            this.B.c(this.f19108m + "gxvar_Imgenvioex", this.f19117v);
            this.B.c(this.f19108m, "true");
        } else {
            this.f19117v = this.B.b(this.f19108m + "gxvar_Imgenvioex");
            this.f19118w = "";
            this.C = (p) this.B.getObject(this.f19108m + "gxvar_Sdtpromocionenviogratis");
        }
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sdtpromocionenviogratis(this.C);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex(this.f19118w);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Imgenvioex_gxi(this.f19117v);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Ctime(this.f19107l);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Cformato(this.f19114s);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Sucursalid(this.f19105j);
        this.F.setgxTv_SdtcmpHomeEnvioGratis_Level_DetailSdt_Gxdynprop("[ " + this.f19116u + " ]");
        this.f19116u = "";
        i();
    }
}
