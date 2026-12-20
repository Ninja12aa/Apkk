package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.SdtSDTDepartamento;
import h2.b0;
import h2.d0;
import h2.p;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class cmphomebanner_level_detail extends y implements g {
    private p A;
    private p B;
    private p[] C;
    private SdtcmpHomeBanner_Level_DetailSdt D;

    /* renamed from: i, reason: collision with root package name */
    private short f19036i;

    /* renamed from: j, reason: collision with root package name */
    private int f19037j;

    /* renamed from: k, reason: collision with root package name */
    private int f19038k;

    /* renamed from: l, reason: collision with root package name */
    private int f19039l;

    /* renamed from: m, reason: collision with root package name */
    private long f19040m;

    /* renamed from: n, reason: collision with root package name */
    private String f19041n;

    /* renamed from: o, reason: collision with root package name */
    private String f19042o;

    /* renamed from: p, reason: collision with root package name */
    private String f19043p;

    /* renamed from: q, reason: collision with root package name */
    private String f19044q;

    /* renamed from: r, reason: collision with root package name */
    private String f19045r;

    /* renamed from: s, reason: collision with root package name */
    private String f19046s;

    /* renamed from: t, reason: collision with root package name */
    private String f19047t;

    /* renamed from: u, reason: collision with root package name */
    private h f19048u;

    /* renamed from: v, reason: collision with root package name */
    private h f19049v;

    /* renamed from: w, reason: collision with root package name */
    private List f19050w;

    /* renamed from: x, reason: collision with root package name */
    private SdtcmpHomeBanner_Level_DetailSdt[] f19051x;

    /* renamed from: y, reason: collision with root package name */
    private b2.b f19052y;

    /* renamed from: z, reason: collision with root package name */
    private b0 f19053z;

    public cmphomebanner_level_detail(int i10) {
        super(i10, new u0(cmphomebanner_level_detail.class), "");
    }

    private void k(int i10, short s10, String str, long j10, String str2, int i11, SdtcmpHomeBanner_Level_DetailSdt[] sdtcmpHomeBanner_Level_DetailSdtArr) {
        this.f19037j = i10;
        this.f19036i = s10;
        this.f19045r = str;
        this.f19040m = j10;
        this.f19046s = str2;
        this.f19038k = i11;
        this.f19051x = sdtcmpHomeBanner_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtcmpHomeBanner_Level_DetailSdt[] sdtcmpHomeBanner_Level_DetailSdtArr = {new SdtcmpHomeBanner_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("SucursalId")), (short) d0.lval(hVar.k("SucFmt")), hVar.k("AutBinW"), d0.lval(hVar.k("ClienteId")), hVar.k("cFormato"), (int) d0.lval(hVar.k("gxid")), sdtcmpHomeBanner_Level_DetailSdtArr);
        d j10 = b2.a.f5233a.j("mobile", "cmpHomeBanner_Level_Detail", null);
        SdtcmpHomeBanner_Level_DetailSdt sdtcmpHomeBanner_Level_DetailSdt = sdtcmpHomeBanner_Level_DetailSdtArr[0];
        if (sdtcmpHomeBanner_Level_DetailSdt != null) {
            sdtcmpHomeBanner_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19051x[0] = this.D;
        h();
        g();
    }

    public void j(int i10, short s10, String str, long j10, String str2, int i11, SdtcmpHomeBanner_Level_DetailSdt[] sdtcmpHomeBanner_Level_DetailSdtArr) {
        k(i10, s10, str, j10, str2, i11, sdtcmpHomeBanner_Level_DetailSdtArr);
    }

    public void l() {
        this.D = new SdtcmpHomeBanner_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19041n = "";
        this.f19052y = b2.a.f5233a.k();
        this.f19042o = "";
        this.f19047t = "";
        this.f19043p = "";
        this.f19044q = "";
        this.A = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.B = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.C = new p[1];
        this.f19053z = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f19038k, 8, 0);
        this.f19041n = str3;
        if (d0.strcmp(this.f19052y.b(str3), "") == 0) {
            if (d0.strcmp(this.f19046s, "CM") == 0) {
                this.f19042o = "TableFondoCityMarketBanner";
                sb2 = new StringBuilder();
                sb2.append(this.f19047t);
                sb2.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tblfondo\",\"Class\",\"");
                str = this.f19042o;
            } else if (d0.strcmp(this.f19046s, "F") == 0) {
                this.f19043p = "TableFondoVerdeObscuroBanner";
                sb2 = new StringBuilder();
                sb2.append(this.f19047t);
                sb2.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tblfondo\",\"Class\",\"");
                str = this.f19043p;
            } else {
                this.f19044q = "TableFondoNaranjaObscuroBanner";
                sb2 = new StringBuilder();
                sb2.append(this.f19047t);
                sb2.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                sb2.append("[\"Tblfondo\",\"Class\",\"");
                str = this.f19044q;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19047t = sb2.toString();
            this.B = this.A;
            h m10 = b2.a.f5233a.m();
            this.f19048u = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19045r));
            this.f19048u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f19040m, 10, 0)));
            this.f19048u.b("2", d0.trim(d0.str(this.f19037j, 10, 0)));
            this.C[0] = this.B;
            h c10 = b2.a.f5233a.c("mobile.servicehomebannerdp", this.f19048u);
            this.f19049v = c10;
            if (c10 != null) {
                this.B = new p();
                List<d> list = (List) this.f19049v.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f19050w = list;
                if (list != null) {
                    for (d dVar : list) {
                        SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                        sdtSDTDepartamento.entitytosdt(dVar);
                        this.B.add(sdtSDTDepartamento);
                    }
                }
            }
            p pVar = this.B;
            this.A = pVar;
            if (pVar.size() >= 1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f19047t);
                sb4.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                sb4.append("[\"Maintable\",\"Visible\",\"True\"]");
                this.f19047t = sb4.toString();
                this.f19053z = new b0(String.class, "internal", "");
                sb3 = new StringBuilder();
                sb3.append(this.f19047t);
                sb3.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                sb3.append("[\"&Ctime\",\"start\",");
                sb3.append(this.f19053z.Z(false));
                str2 = "]";
            } else {
                sb3 = new StringBuilder();
                sb3.append(this.f19047t);
                sb3.append(d0.strcmp(this.f19047t, "") == 0 ? "" : ", ");
                str2 = "[\"Maintable\",\"Visible\",\"False\"]";
            }
            sb3.append(str2);
            this.f19047t = sb3.toString();
            this.f19052y.setObject(this.f19041n + "gxvar_Sdtdepartamento", this.A);
            this.f19052y.c(this.f19041n + "gxvar_Ctime", d0.str(this.f19039l, 8, 0));
            this.f19052y.c(this.f19041n, "true");
        } else {
            this.A = (p) this.f19052y.getObject(this.f19041n + "gxvar_Sdtdepartamento");
            this.f19039l = (int) d0.lval(this.f19052y.b(this.f19041n + "gxvar_Ctime"));
        }
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sdtdepartamento(this.A);
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Ctime(this.f19039l);
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Cformato(this.f19046s);
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sucursalid(this.f19037j);
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Clienteid(this.f19040m);
        this.D.setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Gxdynprop("[ " + this.f19047t + " ]");
        this.f19047t = "";
        i();
    }
}
