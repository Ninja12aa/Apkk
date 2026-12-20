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
public final class cmphomedestacado_level_detail extends y implements g {
    private List A;
    private SdtcmpHomeDestacado_Level_DetailSdt[] B;
    private b2.b C;
    private p D;
    private p E;
    private p[] F;
    private SdtcmpHomeDestacado_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private short f19086i;

    /* renamed from: j, reason: collision with root package name */
    private short f19087j;

    /* renamed from: k, reason: collision with root package name */
    private short f19088k;

    /* renamed from: l, reason: collision with root package name */
    private int f19089l;

    /* renamed from: m, reason: collision with root package name */
    private int f19090m;

    /* renamed from: n, reason: collision with root package name */
    private String f19091n;

    /* renamed from: o, reason: collision with root package name */
    private String f19092o;

    /* renamed from: p, reason: collision with root package name */
    private String f19093p;

    /* renamed from: q, reason: collision with root package name */
    private String f19094q;

    /* renamed from: r, reason: collision with root package name */
    private String f19095r;

    /* renamed from: s, reason: collision with root package name */
    private String f19096s;

    /* renamed from: t, reason: collision with root package name */
    private String f19097t;

    /* renamed from: u, reason: collision with root package name */
    private String f19098u;

    /* renamed from: v, reason: collision with root package name */
    private String f19099v;

    /* renamed from: w, reason: collision with root package name */
    private String f19100w;

    /* renamed from: x, reason: collision with root package name */
    private String f19101x;

    /* renamed from: y, reason: collision with root package name */
    private h f19102y;

    /* renamed from: z, reason: collision with root package name */
    private h f19103z;

    public cmphomedestacado_level_detail(int i10) {
        super(i10, new u0(cmphomedestacado_level_detail.class), "");
    }

    private void k(int i10, short s10, String str, short s11, String str2, int i11, SdtcmpHomeDestacado_Level_DetailSdt[] sdtcmpHomeDestacado_Level_DetailSdtArr) {
        this.f19089l = i10;
        this.f19086i = s10;
        this.f19097t = str;
        this.f19087j = s11;
        this.f19098u = str2;
        this.f19090m = i11;
        this.B = sdtcmpHomeDestacado_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtcmpHomeDestacado_Level_DetailSdt[] sdtcmpHomeDestacado_Level_DetailSdtArr = {new SdtcmpHomeDestacado_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("SucursalId")), (short) d0.lval(hVar.k("Sistema")), hVar.k("cFormato"), (short) d0.lval(hVar.k("SucFmt")), hVar.k("Json"), (int) d0.lval(hVar.k("gxid")), sdtcmpHomeDestacado_Level_DetailSdtArr);
        d j10 = b2.a.f5233a.j("mobile", "cmpHomeDestacado_Level_Detail", null);
        SdtcmpHomeDestacado_Level_DetailSdt sdtcmpHomeDestacado_Level_DetailSdt = sdtcmpHomeDestacado_Level_DetailSdtArr[0];
        if (sdtcmpHomeDestacado_Level_DetailSdt != null) {
            sdtcmpHomeDestacado_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.B[0] = this.G;
        h();
        g();
    }

    public void j(int i10, short s10, String str, short s11, String str2, int i11, SdtcmpHomeDestacado_Level_DetailSdt[] sdtcmpHomeDestacado_Level_DetailSdtArr) {
        k(i10, s10, str, s11, str2, i11, sdtcmpHomeDestacado_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtcmpHomeDestacado_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19091n = "";
        this.C = b2.a.f5233a.k();
        this.f19092o = "";
        this.f19099v = "";
        this.f19101x = "";
        this.f19100w = "";
        this.f19093p = "";
        this.f19094q = "";
        this.f19095r = "";
        this.f19096s = "";
        this.D = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.E = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.F = new p[1];
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f19090m, 8, 0);
        this.f19091n = str3;
        if (d0.strcmp(this.C.b(str3), "") == 0) {
            this.f19092o = "Txt_B_16_Negro";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f19099v);
            sb4.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
            sb4.append("[\"Txtdestacados\",\"Class\",\"");
            sb4.append(d0.encodeJSON(this.f19092o));
            sb4.append("\"]");
            this.f19099v = sb4.toString();
            if (d0.strcmp(this.f19097t, "F") == 0) {
                this.f19101x = this.f28599b.j().c("a744add7-ac7f-4e84-b38b-d52412d8f291", "", this.f28599b.j().g());
                this.f19100w = r.d(this.f28599b.j().c("a744add7-ac7f-4e84-b38b-d52412d8f291", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19093p = "TblLineaNaranja";
                sb2 = new StringBuilder();
                sb2.append(this.f19099v);
                sb2.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbllinea\",\"Class\",\"");
                str = this.f19093p;
            } else if (d0.strcmp(this.f19097t, "CM") == 0) {
                this.f19101x = this.f28599b.j().c("e8a89688-fd1a-418e-a6a9-7702762255a2", "", this.f28599b.j().g());
                this.f19100w = r.d(this.f28599b.j().c("e8a89688-fd1a-418e-a6a9-7702762255a2", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19094q = "TblLineaVino";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.f19099v);
                sb5.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                sb5.append("[\"Tbllinea\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f19094q));
                sb5.append("\"]");
                this.f19099v = sb5.toString();
                this.f19095r = "Txt_B_16_Blanco";
                sb2 = new StringBuilder();
                sb2.append(this.f19099v);
                sb2.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtdestacados\",\"Class\",\"");
                str = this.f19095r;
            } else {
                this.f19101x = this.f28599b.j().c("6fedabe7-3054-4b4b-b200-dae07b9a994f", "", this.f28599b.j().g());
                this.f19100w = r.d(this.f28599b.j().c("6fedabe7-3054-4b4b-b200-dae07b9a994f", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19096s = "TblLineaVerde";
                sb2 = new StringBuilder();
                sb2.append(this.f19099v);
                sb2.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                sb2.append("[\"Tbllinea\",\"Class\",\"");
                str = this.f19096s;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f19099v = sb2.toString();
            if (this.f19086i == 1) {
                this.E = this.D;
                h m10 = b2.a.f5233a.m();
                this.f19102y = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f19089l, 10, 0)));
                this.f19102y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f19087j, 4, 0)));
                this.F[0] = this.E;
                h c10 = b2.a.f5233a.c("mobile.servicehomedestacadodp", this.f19102y);
                this.f19103z = c10;
                if (c10 != null) {
                    this.E = new p();
                    List<d> list = (List) this.f19103z.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.A = list;
                    if (list != null) {
                        for (d dVar : list) {
                            SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                            sdtSDTDepartamento.entitytosdt(dVar);
                            this.E.add(sdtSDTDepartamento);
                        }
                    }
                }
                p pVar = this.E;
                this.D = pVar;
                if (pVar.size() > 0) {
                    sb3 = new StringBuilder();
                    sb3.append(this.f19099v);
                    sb3.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                    str2 = "[\"Maintable\",\"Visible\",\"True\"]";
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(this.f19099v);
                    sb3.append(d0.strcmp(this.f19099v, "") == 0 ? "" : ", ");
                    str2 = "[\"Maintable\",\"Visible\",\"False\"]";
                }
                sb3.append(str2);
                this.f19099v = sb3.toString();
            } else {
                this.D.H(this.f19098u, null);
            }
            this.C.setObject(this.f19091n + "gxvar_Sdtdestacados", this.D);
            this.C.c(this.f19091n + "gxvar_Imgdestacados", this.f19100w);
            this.C.c(this.f19091n, "true");
        } else {
            this.f19100w = this.C.b(this.f19091n + "gxvar_Imgdestacados");
            this.f19101x = "";
            this.D = (p) this.C.getObject(this.f19091n + "gxvar_Sdtdestacados");
        }
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sdtdestacados(this.D);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados(this.f19101x);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados_gxi(this.f19100w);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Ctime(this.f19088k);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Cformato(this.f19097t);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sucursalid(this.f19089l);
        this.G.setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Gxdynprop("[ " + this.f19099v + " ]");
        this.f19099v = "";
        i();
    }
}
