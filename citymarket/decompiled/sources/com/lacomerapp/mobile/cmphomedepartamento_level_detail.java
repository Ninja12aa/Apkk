package com.lacomerapp.mobile;

import b2.d;
import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.SdtSDTDepartamento;
import h2.d0;
import h2.p;
import h2.r;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class cmphomedepartamento_level_detail extends y implements g {
    private SdtcmpHomeDepartamento_Level_DetailSdt[] A;
    private b2.b B;
    private p C;
    private p D;
    private p[] E;
    private SdtcmpHomeDepartamento_Level_DetailSdt F;

    /* renamed from: i, reason: collision with root package name */
    private short f19068i;

    /* renamed from: j, reason: collision with root package name */
    private int f19069j;

    /* renamed from: k, reason: collision with root package name */
    private int f19070k;

    /* renamed from: l, reason: collision with root package name */
    private String f19071l;

    /* renamed from: m, reason: collision with root package name */
    private String f19072m;

    /* renamed from: n, reason: collision with root package name */
    private String f19073n;

    /* renamed from: o, reason: collision with root package name */
    private String f19074o;

    /* renamed from: p, reason: collision with root package name */
    private String f19075p;

    /* renamed from: q, reason: collision with root package name */
    private String f19076q;

    /* renamed from: r, reason: collision with root package name */
    private String f19077r;

    /* renamed from: s, reason: collision with root package name */
    private String f19078s;

    /* renamed from: t, reason: collision with root package name */
    private String f19079t;

    /* renamed from: u, reason: collision with root package name */
    private String f19080u;

    /* renamed from: v, reason: collision with root package name */
    private String f19081v;

    /* renamed from: w, reason: collision with root package name */
    private String f19082w;

    /* renamed from: x, reason: collision with root package name */
    private h f19083x;

    /* renamed from: y, reason: collision with root package name */
    private h f19084y;

    /* renamed from: z, reason: collision with root package name */
    private List f19085z;

    public cmphomedepartamento_level_detail(int i10) {
        super(i10, new u0(cmphomedepartamento_level_detail.class), "");
    }

    private void k(int i10, String str, int i11, SdtcmpHomeDepartamento_Level_DetailSdt[] sdtcmpHomeDepartamento_Level_DetailSdtArr) {
        this.f19069j = i10;
        this.f19077r = str;
        this.f19070k = i11;
        this.A = sdtcmpHomeDepartamento_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtcmpHomeDepartamento_Level_DetailSdt[] sdtcmpHomeDepartamento_Level_DetailSdtArr = {new SdtcmpHomeDepartamento_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("SucursalId")), hVar.k("cFormato"), (int) d0.lval(hVar.k("gxid")), sdtcmpHomeDepartamento_Level_DetailSdtArr);
        d j10 = b2.a.f5233a.j("mobile", "cmpHomeDepartamento_Level_Detail", null);
        SdtcmpHomeDepartamento_Level_DetailSdt sdtcmpHomeDepartamento_Level_DetailSdt = sdtcmpHomeDepartamento_Level_DetailSdtArr[0];
        if (sdtcmpHomeDepartamento_Level_DetailSdt != null) {
            sdtcmpHomeDepartamento_Level_DetailSdt.sdttoentity(j10);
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

    public void j(int i10, String str, int i11, SdtcmpHomeDepartamento_Level_DetailSdt[] sdtcmpHomeDepartamento_Level_DetailSdtArr) {
        k(i10, str, i11, sdtcmpHomeDepartamento_Level_DetailSdtArr);
    }

    public void l() {
        this.F = new SdtcmpHomeDepartamento_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19071l = "";
        this.B = b2.a.f5233a.k();
        this.f19072m = "";
        this.f19078s = "";
        this.f19081v = "";
        this.f19079t = "";
        this.f19082w = "";
        this.f19080u = "";
        this.f19073n = "";
        this.f19074o = "";
        this.f19075p = "";
        this.f19076q = "";
        this.C = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.D = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.E = new p[1];
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f19070k, 8, 0);
        this.f19071l = str3;
        if (d0.strcmp(this.B.b(str3), "") == 0) {
            this.f19072m = "Txt_B_16_Negro";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f19078s);
            sb4.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
            sb4.append("[\"Txtdepartamentos\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f19072m));
            sb4.append("\"]");
            this.f19078s = sb4.toString();
            if (d0.strcmp(this.f19077r, "F") == 0) {
                this.f19081v = this.f28599b.j().c("45fe467c-bef9-446b-a48d-49200f7f5dc6", "", this.f28599b.j().g());
                this.f19079t = r.d(this.f28599b.j().c("45fe467c-bef9-446b-a48d-49200f7f5dc6", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19082w = this.f28599b.j().c("5bc6a12a-7c54-49de-bc7b-89c62abd941a", "", this.f28599b.j().g());
                this.f19080u = r.d(this.f28599b.j().c("5bc6a12a-7c54-49de-bc7b-89c62abd941a", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19073n = "TblBotonVerde";
                sb2 = new StringBuilder();
                sb2.append(this.f19078s);
                sb2.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                sb2.append("[\"Tblicomasdep\",\"Class\",\"");
                str = this.f19073n;
            } else if (d0.strcmp(this.f19077r, "CM") == 0) {
                this.f19081v = this.f28599b.j().c("bab75080-8260-47c1-98e4-193af306a979", "", this.f28599b.j().g());
                this.f19079t = r.d(this.f28599b.j().c("bab75080-8260-47c1-98e4-193af306a979", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19082w = this.f28599b.j().c("30a65b04-8628-4d25-af2c-50f04a863f3b", "", this.f28599b.j().g());
                this.f19080u = r.d(this.f28599b.j().c("30a65b04-8628-4d25-af2c-50f04a863f3b", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19074o = "TblBotonVino";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.f19078s);
                sb5.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                sb5.append("[\"Tblicomasdep\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f19074o));
                sb5.append("\"]");
                this.f19078s = sb5.toString();
                this.f19075p = "Txt_B_16_Blanco";
                sb2 = new StringBuilder();
                sb2.append(this.f19078s);
                sb2.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtdepartamentos\",\"Class\",\"");
                str = this.f19075p;
            } else {
                this.f19081v = this.f28599b.j().c("32ca16e0-a37d-4a01-b64f-ee21bf3c6f0b", "", this.f28599b.j().g());
                this.f19079t = r.d(this.f28599b.j().c("32ca16e0-a37d-4a01-b64f-ee21bf3c6f0b", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19082w = this.f28599b.j().c("ffa52b6c-ab0f-4ef0-9fdd-0239f18b2456", "", this.f28599b.j().g());
                this.f19080u = r.d(this.f28599b.j().c("ffa52b6c-ab0f-4ef0-9fdd-0239f18b2456", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19076q = "TblBotonNaranja";
                sb2 = new StringBuilder();
                sb2.append(this.f19078s);
                sb2.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                sb2.append("[\"Tblicomasdep\",\"Class\",\"");
                str = this.f19076q;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19078s = sb2.toString();
            this.D = this.C;
            h m10 = b2.a.f5233a.m();
            this.f19083x = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f19069j, 10, 0)));
            this.f19083x.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f19068i, 4, 0)));
            this.E[0] = this.D;
            h c10 = b2.a.f5233a.c("mobile.servicehomedepartamentodp", this.f19083x);
            this.f19084y = c10;
            if (c10 != null) {
                this.D = new p();
                List<d> list = (List) this.f19084y.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f19085z = list;
                if (list != null) {
                    for (d dVar : list) {
                        SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                        sdtSDTDepartamento.entitytosdt(dVar);
                        this.D.add(sdtSDTDepartamento);
                    }
                }
            }
            p pVar = this.D;
            this.C = pVar;
            if (pVar.size() > 0) {
                sb3 = new StringBuilder();
                sb3.append(this.f19078s);
                sb3.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                str2 = "[\"Maintable\",\"Visible\",\"True\"]";
            } else {
                sb3 = new StringBuilder();
                sb3.append(this.f19078s);
                sb3.append(d0.strcmp(this.f19078s, "") == 0 ? "" : ", ");
                str2 = "[\"Maintable\",\"Visible\",\"False\"]";
            }
            sb3.append(str2);
            this.f19078s = sb3.toString();
            this.B.setObject(this.f19071l + "gxvar_Dsdtdepartamento", this.C);
            this.B.c(this.f19071l + "gxvar_Imgdeptos", this.f19080u);
            this.B.c(this.f19071l + "gxvar_Icodepartamento", this.f19079t);
            this.B.c(this.f19071l, "true");
        } else {
            this.f19079t = this.B.b(this.f19071l + "gxvar_Icodepartamento");
            this.f19081v = "";
            this.f19080u = this.B.b(this.f19071l + "gxvar_Imgdeptos");
            this.f19082w = "";
            this.C = (p) this.B.getObject(this.f19071l + "gxvar_Dsdtdepartamento");
        }
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Dsdtdepartamento(this.C);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos(this.f19082w);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos_gxi(this.f19080u);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento(this.f19081v);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento_gxi(this.f19079t);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Cformato(this.f19077r);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Sucursalid(this.f19069j);
        this.F.setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Gxdynprop("[ " + this.f19078s + " ]");
        this.f19078s = "";
        i();
    }
}
