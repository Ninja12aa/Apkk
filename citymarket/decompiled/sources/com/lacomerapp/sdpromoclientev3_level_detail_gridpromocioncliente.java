package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdpromoclientev3_level_detail_gridpromocioncliente extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f21892a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21893b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f21894c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f21895d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f21896e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f21897f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f21898g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f21899h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f21900i;

    /* renamed from: i0, reason: collision with root package name */
    private String f21901i0;

    /* renamed from: j, reason: collision with root package name */
    private int f21902j;

    /* renamed from: j0, reason: collision with root package name */
    private String f21903j0;

    /* renamed from: k, reason: collision with root package name */
    private int f21904k;

    /* renamed from: k0, reason: collision with root package name */
    private String f21905k0;

    /* renamed from: l, reason: collision with root package name */
    private int f21906l;

    /* renamed from: l0, reason: collision with root package name */
    private String f21907l0;

    /* renamed from: m, reason: collision with root package name */
    private int f21908m;

    /* renamed from: m0, reason: collision with root package name */
    private String f21909m0;

    /* renamed from: n, reason: collision with root package name */
    private long f21910n;

    /* renamed from: n0, reason: collision with root package name */
    private h2.p[] f21911n0;

    /* renamed from: o, reason: collision with root package name */
    private long f21912o;

    /* renamed from: o0, reason: collision with root package name */
    private b2.b f21913o0;

    /* renamed from: p, reason: collision with root package name */
    private long f21914p;

    /* renamed from: p0, reason: collision with root package name */
    private h2.p f21915p0;

    /* renamed from: q, reason: collision with root package name */
    private String f21916q;

    /* renamed from: q0, reason: collision with root package name */
    private h2.p f21917q0;

    /* renamed from: r, reason: collision with root package name */
    private String f21918r;

    /* renamed from: r0, reason: collision with root package name */
    private h2.p f21919r0;

    /* renamed from: s, reason: collision with root package name */
    private String f21920s;

    /* renamed from: s0, reason: collision with root package name */
    private SdtsdtPromocionCliente f21921s0;

    /* renamed from: t, reason: collision with root package name */
    private String f21922t;

    /* renamed from: t0, reason: collision with root package name */
    private SdtsdtPromocionCliente_PromoItem f21923t0;

    /* renamed from: u, reason: collision with root package name */
    private String f21924u;

    /* renamed from: u0, reason: collision with root package name */
    private SdtsdtPromocionCliente_PromoItem_SucItem f21925u0;

    /* renamed from: v, reason: collision with root package name */
    private String f21926v;

    /* renamed from: v0, reason: collision with root package name */
    private SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item f21927v0;

    /* renamed from: w, reason: collision with root package name */
    private String f21928w;

    /* renamed from: x, reason: collision with root package name */
    private String f21929x;

    /* renamed from: y, reason: collision with root package name */
    private String f21930y;

    /* renamed from: z, reason: collision with root package name */
    private String f21931z;

    public sdpromoclientev3_level_detail_gridpromocioncliente(int i10) {
        super(i10, new u0(sdpromoclientev3_level_detail_gridpromocioncliente.class), "");
    }

    private void k(long j10, String str, String str2, String str3, long j11, long j12, int i10, h2.p[] pVarArr) {
        this.f21910n = j10;
        this.f21892a0 = str;
        this.Y = str2;
        this.f21893b0 = str3;
        this.f21912o = j11;
        this.f21914p = j12;
        this.f21902j = i10;
        this.f21911n0 = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item.class, "sdPromoClientev3_Level_Detail_GridPromocionClienteSdt.Item", "http://tempuri.org/", this.f28598a)};
        j(d0.lval(hVar.k("ClienteId")), hVar.k("pstrformato"), hVar.k("sPromo"), hVar.k("PANEL_ORIGEN"), d0.lval(hVar.k("start")), d0.lval(hVar.k("count")), (int) d0.lval(hVar.k("gxid")), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item sdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item = (SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdPromoClientev3_Level_Detail_GridPromocionCliente", null, f10);
                sdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Gx_Output", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21911n0[0] = this.f21919r0;
        h();
        g();
    }

    public void j(long j10, String str, String str2, String str3, long j11, long j12, int i10, h2.p[] pVarArr) {
        k(j10, str, str2, str3, j11, j12, i10, pVarArr);
    }

    public void l() {
        this.f21919r0 = new h2.p(SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item.class, "sdPromoClientev3_Level_Detail_GridPromocionClienteSdt.Item", "http://tempuri.org/", this.f28598a);
        this.f21916q = "";
        this.f21915p0 = new h2.p(SdtsdtPromocionCliente_PromoItem.class, "sdtPromocionCliente.PromoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21913o0 = b2.a.f5233a.k();
        this.f21894c0 = "";
        this.f21921s0 = new SdtsdtPromocionCliente(this.f28598a, this.f28599b);
        this.f21895d0 = "";
        this.f21896e0 = "";
        this.f21897f0 = "";
        this.f21898g0 = "";
        this.f21905k0 = "";
        this.f21899h0 = "";
        this.f21907l0 = "";
        this.f21901i0 = "";
        this.f21909m0 = "";
        this.f21927v0 = new SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
        this.f21923t0 = new SdtsdtPromocionCliente_PromoItem(this.f28598a, this.f28599b);
        this.f21918r = "";
        this.f21903j0 = "";
        this.f21920s = "";
        this.f21922t = "";
        this.f21924u = "";
        this.f21926v = "";
        this.f21928w = "";
        this.f21929x = "";
        this.f21930y = "";
        this.f21931z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.Z = "";
        this.f21917q0 = new h2.p(SdtsdtPromocionCliente_PromoItem_SucItem.class, "sdtPromocionCliente.PromoItem.SucItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21925u0 = new SdtsdtPromocionCliente_PromoItem_SucItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        String str;
        String str2;
        StringBuilder sb2;
        String str3;
        p0 j10;
        String g10;
        String str4;
        StringBuilder sb3;
        String str5;
        StringBuilder sb4;
        String str6;
        h2.p pVar;
        String str7;
        StringBuilder sb5;
        String str8;
        StringBuilder sb6;
        String str9;
        this.f21916q = "gxid_" + d0.str(this.f21902j, 8, 0);
        this.f21915p0 = (h2.p) this.f21913o0.getObject(this.f21916q + "gxvar_Promocionclientepromos");
        this.f21894c0 = this.f21913o0.b(this.f21916q + "gxvar_Strformato");
        b2.b bVar = this.f21913o0;
        this.f21900i = (byte) d0.lval(bVar.b(this.f21916q + "gxvar_Smartdevicetype"));
        b2.b bVar2 = this.f21913o0;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f21916q);
        String str10 = "gxvar_Promocioncliente";
        sb7.append("gxvar_Promocioncliente");
        this.f21921s0 = (SdtsdtPromocionCliente) bVar2.getObject(sb7.toString());
        this.f21895d0 = this.f21913o0.b(this.f21916q + "gxvar_Cpanel_origen");
        this.f21896e0 = this.f21913o0.b(this.f21916q + "gxvar_Promoid");
        this.f21897f0 = this.f21913o0.b(this.f21916q + "gxvar_Promotit");
        this.f21898g0 = this.f21913o0.b(this.f21916q + "gxvar_Promoima");
        this.f21905k0 = "";
        this.f21899h0 = this.f21913o0.b(this.f21916q + "gxvar_Imgsucursal");
        this.f21907l0 = "";
        this.f21901i0 = this.f21913o0.b(this.f21916q + "gxvar_Imgpromocion");
        this.f21909m0 = "";
        int i10 = ((int) (-this.f21912o)) + 1;
        this.f21904k = i10;
        if (i10 > 0) {
            this.f21927v0 = new SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
            this.f21906l = 1;
            while (this.f21906l <= this.f21915p0.size()) {
                this.f21923t0 = (SdtsdtPromocionCliente_PromoItem) this.f21915p0.elementAt(this.f21906l - 1);
                if (d0.strcmp(this.f21894c0, "CM") == 0) {
                    if (this.f21900i == 0) {
                        this.f21918r = "TxtApp_B_RojoCity_10";
                        StringBuilder sb8 = new StringBuilder();
                        str2 = str10;
                        sb8.append(this.f21903j0);
                        sb8.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb8.append("[\"&Promotit\",\"Class\",\"");
                        sb8.append(d0.encodeJSON(this.f21918r));
                        sb8.append("\"]");
                        this.f21903j0 = sb8.toString();
                        this.f21920s = "TxtApp_B_RojoCity_14";
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(this.f21903j0);
                        sb9.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb9.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                        sb9.append(d0.encodeJSON(this.f21920s));
                        sb9.append("\"]");
                        this.f21903j0 = sb9.toString();
                        this.f21922t = "TxtApp_B_RojoCity_14";
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(this.f21903j0);
                        sb10.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb10.append("[\"Lblsucursal\",\"Class\",\"");
                        sb10.append(d0.encodeJSON(this.f21922t));
                        sb10.append("\"]");
                        this.f21903j0 = sb10.toString();
                        this.f21924u = "TxtApp_B_RojoCity_14";
                        sb6 = new StringBuilder();
                        sb6.append(this.f21903j0);
                        sb6.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb6.append("[\"Lblpromocion\",\"Class\",\"");
                        str9 = this.f21924u;
                    } else {
                        str2 = str10;
                        this.f21926v = "TxtApp_B_RojoCity_10";
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append(this.f21903j0);
                        sb11.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb11.append("[\"&Promotit\",\"Class\",\"");
                        sb11.append(d0.encodeJSON(this.f21926v));
                        sb11.append("\"]");
                        this.f21903j0 = sb11.toString();
                        this.f21928w = "TxtApp_B_RojoCity_14";
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append(this.f21903j0);
                        sb12.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb12.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                        sb12.append(d0.encodeJSON(this.f21928w));
                        sb12.append("\"]");
                        this.f21903j0 = sb12.toString();
                        this.f21929x = "TxtApp_B_RojoCity_14";
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append(this.f21903j0);
                        sb13.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb13.append("[\"Lblsucursal\",\"Class\",\"");
                        sb13.append(d0.encodeJSON(this.f21929x));
                        sb13.append("\"]");
                        this.f21903j0 = sb13.toString();
                        this.f21930y = "TxtApp_B_RojoCity_14";
                        sb6 = new StringBuilder();
                        sb6.append(this.f21903j0);
                        sb6.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb6.append("[\"Lblpromocion\",\"Class\",\"");
                        str9 = this.f21930y;
                    }
                    sb6.append(d0.encodeJSON(str9));
                    sb6.append("\"]");
                    this.f21903j0 = sb6.toString();
                    this.f21931z = "TableListPromoCity_V2";
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(this.f21903j0);
                    sb14.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb14.append("[\"Tableitempromodetalle\",\"Class\",\"");
                    sb14.append(d0.encodeJSON(this.f21931z));
                    sb14.append("\"]");
                    this.f21903j0 = sb14.toString();
                    this.A = "ButtonAppCity";
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.f21903j0);
                    sb15.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb15.append("[\"Versucursal\",\"Class\",\"");
                    sb15.append(d0.encodeJSON(this.A));
                    sb15.append("\"]");
                    this.f21903j0 = sb15.toString();
                    this.B = "ButtonAppCity";
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(this.f21903j0);
                    sb16.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb16.append("[\"Verpromo\",\"Class\",\"");
                    sb16.append(d0.encodeJSON(this.B));
                    sb16.append("\"]");
                    this.f21903j0 = sb16.toString();
                    this.f21907l0 = this.f28599b.j().c("1a37d94d-c9e0-46f5-b9b5-f45fcd5380f3", "", this.f28599b.j().g());
                    this.f21899h0 = h2.r.d(this.f28599b.j().c("1a37d94d-c9e0-46f5-b9b5-f45fcd5380f3", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str4 = "9d0a9d1b-61e7-42f5-b3c2-3d8b3b3bb28d";
                } else {
                    str2 = str10;
                    if (d0.strcmp(this.f21894c0, "F") == 0) {
                        if (this.f21900i == 0) {
                            this.C = "TxtApp_B_Verde_10";
                            StringBuilder sb17 = new StringBuilder();
                            sb17.append(this.f21903j0);
                            sb17.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb17.append("[\"&Promotit\",\"Class\",\"");
                            sb17.append(d0.encodeJSON(this.C));
                            sb17.append("\"]");
                            this.f21903j0 = sb17.toString();
                            this.D = "TxtApp_B_Verde_14";
                            StringBuilder sb18 = new StringBuilder();
                            sb18.append(this.f21903j0);
                            sb18.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb18.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb18.append(d0.encodeJSON(this.D));
                            sb18.append("\"]");
                            this.f21903j0 = sb18.toString();
                            this.E = "TxtApp_B_Verde_14";
                            StringBuilder sb19 = new StringBuilder();
                            sb19.append(this.f21903j0);
                            sb19.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb19.append("[\"Lblsucursal\",\"Class\",\"");
                            sb19.append(d0.encodeJSON(this.E));
                            sb19.append("\"]");
                            this.f21903j0 = sb19.toString();
                            this.F = "TxtApp_B_Verde_14";
                            sb3 = new StringBuilder();
                            sb3.append(this.f21903j0);
                            sb3.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb3.append("[\"Lblpromocion\",\"Class\",\"");
                            str5 = this.F;
                        } else {
                            this.G = "TxtApp_B_Verde_10";
                            StringBuilder sb20 = new StringBuilder();
                            sb20.append(this.f21903j0);
                            sb20.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb20.append("[\"&Promotit\",\"Class\",\"");
                            sb20.append(d0.encodeJSON(this.G));
                            sb20.append("\"]");
                            this.f21903j0 = sb20.toString();
                            this.H = "TxtApp_B_Verde_14";
                            StringBuilder sb21 = new StringBuilder();
                            sb21.append(this.f21903j0);
                            sb21.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb21.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb21.append(d0.encodeJSON(this.H));
                            sb21.append("\"]");
                            this.f21903j0 = sb21.toString();
                            this.I = "TxtApp_B_Verde_14";
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append(this.f21903j0);
                            sb22.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb22.append("[\"Lblsucursal\",\"Class\",\"");
                            sb22.append(d0.encodeJSON(this.I));
                            sb22.append("\"]");
                            this.f21903j0 = sb22.toString();
                            this.J = "TxtApp_B_Verde_14";
                            sb3 = new StringBuilder();
                            sb3.append(this.f21903j0);
                            sb3.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb3.append("[\"Lblpromocion\",\"Class\",\"");
                            str5 = this.J;
                        }
                        sb3.append(d0.encodeJSON(str5));
                        sb3.append("\"]");
                        this.f21903j0 = sb3.toString();
                        this.K = "TableListPromoFresko_V2";
                        StringBuilder sb23 = new StringBuilder();
                        sb23.append(this.f21903j0);
                        sb23.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb23.append("[\"Tableitempromodetalle\",\"Class\",\"");
                        sb23.append(d0.encodeJSON(this.K));
                        sb23.append("\"]");
                        this.f21903j0 = sb23.toString();
                        this.L = "ButtonAppFresko";
                        StringBuilder sb24 = new StringBuilder();
                        sb24.append(this.f21903j0);
                        sb24.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb24.append("[\"Versucursal\",\"Class\",\"");
                        sb24.append(d0.encodeJSON(this.L));
                        sb24.append("\"]");
                        this.f21903j0 = sb24.toString();
                        this.M = "ButtonAppFresko";
                        StringBuilder sb25 = new StringBuilder();
                        sb25.append(this.f21903j0);
                        sb25.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb25.append("[\"Verpromo\",\"Class\",\"");
                        sb25.append(d0.encodeJSON(this.M));
                        sb25.append("\"]");
                        this.f21903j0 = sb25.toString();
                        this.f21907l0 = this.f28599b.j().c("25024ac3-585b-42a0-a4a0-badab3f63945", "", this.f28599b.j().g());
                        this.f21899h0 = h2.r.d(this.f28599b.j().c("25024ac3-585b-42a0-a4a0-badab3f63945", "", this.f28599b.j().g()), this.f28599b.j());
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str4 = "c3c0d0e7-8036-490b-ac3a-663158fa4917";
                    } else {
                        if (this.f21900i == 0) {
                            this.N = "TxtApp_B_Naranja_10";
                            StringBuilder sb26 = new StringBuilder();
                            sb26.append(this.f21903j0);
                            sb26.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb26.append("[\"&Promotit\",\"Class\",\"");
                            sb26.append(d0.encodeJSON(this.N));
                            sb26.append("\"]");
                            this.f21903j0 = sb26.toString();
                            this.O = "TxtApp_B_Naranja_14";
                            StringBuilder sb27 = new StringBuilder();
                            sb27.append(this.f21903j0);
                            sb27.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb27.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb27.append(d0.encodeJSON(this.O));
                            sb27.append("\"]");
                            this.f21903j0 = sb27.toString();
                            this.P = "TxtApp_B_Naranja_14";
                            StringBuilder sb28 = new StringBuilder();
                            sb28.append(this.f21903j0);
                            sb28.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb28.append("[\"Lblsucursal\",\"Class\",\"");
                            sb28.append(d0.encodeJSON(this.P));
                            sb28.append("\"]");
                            this.f21903j0 = sb28.toString();
                            this.Q = "TxtApp_B_Naranja_14";
                            sb2 = new StringBuilder();
                            sb2.append(this.f21903j0);
                            sb2.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb2.append("[\"Lblpromocion\",\"Class\",\"");
                            str3 = this.Q;
                        } else {
                            this.R = "TxtApp_B_Naranja_10";
                            StringBuilder sb29 = new StringBuilder();
                            sb29.append(this.f21903j0);
                            sb29.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb29.append("[\"&Promotit\",\"Class\",\"");
                            sb29.append(d0.encodeJSON(this.R));
                            sb29.append("\"]");
                            this.f21903j0 = sb29.toString();
                            this.S = "TxtApp_B_Naranja_14";
                            StringBuilder sb30 = new StringBuilder();
                            sb30.append(this.f21903j0);
                            sb30.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb30.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb30.append(d0.encodeJSON(this.S));
                            sb30.append("\"]");
                            this.f21903j0 = sb30.toString();
                            this.T = "TxtApp_B_Naranja_14";
                            StringBuilder sb31 = new StringBuilder();
                            sb31.append(this.f21903j0);
                            sb31.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb31.append("[\"Lblsucursal\",\"Class\",\"");
                            sb31.append(d0.encodeJSON(this.T));
                            sb31.append("\"]");
                            this.f21903j0 = sb31.toString();
                            this.U = "TxtApp_B_Naranja_14";
                            sb2 = new StringBuilder();
                            sb2.append(this.f21903j0);
                            sb2.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                            sb2.append("[\"Lblpromocion\",\"Class\",\"");
                            str3 = this.U;
                        }
                        sb2.append(d0.encodeJSON(str3));
                        sb2.append("\"]");
                        this.f21903j0 = sb2.toString();
                        this.V = "TableListPromoComer_V2";
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(this.f21903j0);
                        sb32.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb32.append("[\"Tableitempromodetalle\",\"Class\",\"");
                        sb32.append(d0.encodeJSON(this.V));
                        sb32.append("\"]");
                        this.f21903j0 = sb32.toString();
                        this.W = "ButtonAppComer";
                        StringBuilder sb33 = new StringBuilder();
                        sb33.append(this.f21903j0);
                        sb33.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb33.append("[\"Versucursal\",\"Class\",\"");
                        sb33.append(d0.encodeJSON(this.W));
                        sb33.append("\"]");
                        this.f21903j0 = sb33.toString();
                        this.X = "ButtonAppComer";
                        StringBuilder sb34 = new StringBuilder();
                        sb34.append(this.f21903j0);
                        sb34.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                        sb34.append("[\"Verpromo\",\"Class\",\"");
                        sb34.append(d0.encodeJSON(this.X));
                        sb34.append("\"]");
                        this.f21903j0 = sb34.toString();
                        this.f21907l0 = this.f28599b.j().c("7021d8e8-15a9-4c69-9581-7f304169b727", "", this.f28599b.j().g());
                        this.f21899h0 = h2.r.d(this.f28599b.j().c("7021d8e8-15a9-4c69-9581-7f304169b727", "", this.f28599b.j().g()), this.f28599b.j());
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str4 = "bcb3523b-31a6-4c5a-b5ab-26e7e709caf6";
                    }
                }
                this.f21909m0 = j10.c(str4, "", g10);
                this.f21901i0 = h2.r.d(this.f28599b.j().c(str4, "", this.f28599b.j().g()), this.f28599b.j());
                this.f21905k0 = this.f28599b.j().c(str4, "", this.f28599b.j().g());
                this.f21898g0 = h2.r.d(this.f28599b.j().c(str4, "", this.f28599b.j().g()), this.f28599b.j());
                this.f21896e0 = this.f21923t0.getgxTv_SdtsdtPromocionCliente_PromoItem_Id();
                this.f21897f0 = this.f21923t0.getgxTv_SdtsdtPromocionCliente_PromoItem_Titulo();
                if (this.f21923t0.getgxTv_SdtsdtPromocionCliente_PromoItem_Suc().size() == 0) {
                    this.Z = "";
                    StringBuilder sb35 = new StringBuilder();
                    sb35.append(this.f21903j0);
                    sb35.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb35.append("[\"Tableitempromobase\",\"Visible\",\"False\"]");
                    this.f21903j0 = sb35.toString();
                } else {
                    StringBuilder sb36 = new StringBuilder();
                    sb36.append(this.f21903j0);
                    sb36.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb36.append("[\"Tableitempromobase\",\"Visible\",\"True\"]");
                    this.f21903j0 = sb36.toString();
                    this.Z = "<ul>";
                    this.f21917q0 = this.f21923t0.getgxTv_SdtsdtPromocionCliente_PromoItem_Suc();
                    if (this.f21921s0.getgxTv_SdtsdtPromocionCliente_Sucorden()) {
                        if (this.f21921s0.getgxTv_SdtsdtPromocionCliente_Sucordentype()) {
                            pVar = this.f21917q0;
                            str7 = "Ord";
                        } else {
                            pVar = this.f21917q0;
                            str7 = "[Ord]";
                        }
                        pVar.U(str7);
                    }
                    int i11 = 1;
                    while (true) {
                        this.f21908m = i11;
                        if (this.f21908m > this.f21917q0.size()) {
                            break;
                        }
                        SdtsdtPromocionCliente_PromoItem_SucItem sdtsdtPromocionCliente_PromoItem_SucItem = (SdtsdtPromocionCliente_PromoItem_SucItem) this.f21917q0.elementAt(this.f21908m - 1);
                        this.f21925u0 = sdtsdtPromocionCliente_PromoItem_SucItem;
                        if (d0.strcmp("", sdtsdtPromocionCliente_PromoItem_SucItem.getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom()) != 0) {
                            if (this.f21900i == 0) {
                                sb4 = new StringBuilder();
                                sb4.append(this.Z);
                                str6 = "<li>";
                            } else {
                                sb4 = new StringBuilder();
                                sb4.append(this.Z);
                                str6 = "<li> ";
                            }
                            sb4.append(str6);
                            sb4.append(this.f21925u0.getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom());
                            sb4.append("</li>");
                            this.Z = sb4.toString();
                        }
                        i11 = this.f21908m + 1;
                    }
                    this.Z += "</ul>";
                }
                StringBuilder sb37 = new StringBuilder();
                sb37.append(this.f21903j0);
                sb37.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                sb37.append("[\"Tpromoclientesucursales\",\"Caption\",\"");
                sb37.append(d0.encodeJSON(this.Z));
                sb37.append("\"]");
                this.f21903j0 = sb37.toString();
                if (d0.strcmp(this.f21895d0, "PAGOS") == 0 || d0.strcmp(this.f21895d0, "PAGOS_SIN_TIMBRE") == 0) {
                    StringBuilder sb38 = new StringBuilder();
                    sb38.append(this.f21903j0);
                    sb38.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb38.append("[\"Versucursal1\",\"Visible\",\"False\"]");
                    this.f21903j0 = sb38.toString();
                    StringBuilder sb39 = new StringBuilder();
                    sb39.append(this.f21903j0);
                    sb39.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb39.append("[\"Versucursal2\",\"Visible\",\"True\"]");
                    this.f21903j0 = sb39.toString();
                    StringBuilder sb40 = new StringBuilder();
                    sb40.append(this.f21903j0);
                    sb40.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb40.append("[\"Verpromo1\",\"Visible\",\"False\"]");
                    this.f21903j0 = sb40.toString();
                    sb5 = new StringBuilder();
                    sb5.append(this.f21903j0);
                    sb5.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    str8 = "[\"Verpromo2\",\"Visible\",\"True\"]";
                } else {
                    StringBuilder sb41 = new StringBuilder();
                    sb41.append(this.f21903j0);
                    sb41.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb41.append("[\"Versucursal1\",\"Visible\",\"True\"]");
                    this.f21903j0 = sb41.toString();
                    StringBuilder sb42 = new StringBuilder();
                    sb42.append(this.f21903j0);
                    sb42.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb42.append("[\"Versucursal2\",\"Visible\",\"False\"]");
                    this.f21903j0 = sb42.toString();
                    StringBuilder sb43 = new StringBuilder();
                    sb43.append(this.f21903j0);
                    sb43.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    sb43.append("[\"Verpromo1\",\"Visible\",\"True\"]");
                    this.f21903j0 = sb43.toString();
                    sb5 = new StringBuilder();
                    sb5.append(this.f21903j0);
                    sb5.append(d0.strcmp(this.f21903j0, "") == 0 ? "" : ", ");
                    str8 = "[\"Verpromo2\",\"Visible\",\"False\"]";
                }
                sb5.append(str8);
                this.f21903j0 = sb5.toString();
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoid(this.f21896e0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promotit(this.f21897f0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima(this.f21905k0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(this.f21898g0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(this.f21907l0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(this.f21899h0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(this.f21909m0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(this.f21901i0);
                this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop("[ " + this.f21903j0 + " ]");
                this.f21903j0 = "";
                this.f21919r0.l(this.f21927v0, 0);
                this.f21927v0 = new SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
                this.f21906l = this.f21906l + 1;
                str10 = str2;
            }
            str = str10;
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoid(this.f21896e0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promotit(this.f21897f0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima(this.f21905k0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(this.f21898g0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(this.f21907l0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(this.f21899h0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(this.f21909m0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(this.f21901i0);
            this.f21927v0.setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop("[ " + this.f21903j0 + " ]");
            this.f21903j0 = "";
        } else {
            str = "gxvar_Promocioncliente";
        }
        this.f21913o0.setObject(this.f21916q + "gxvar_Promocionclientepromos", this.f21915p0);
        this.f21913o0.c(this.f21916q + "gxvar_Strformato", this.f21894c0);
        this.f21913o0.c(this.f21916q + "gxvar_Smartdevicetype", d0.str(this.f21900i, 1, 0));
        this.f21913o0.setObject(this.f21916q + str, this.f21921s0);
        this.f21913o0.c(this.f21916q + "gxvar_Cpanel_origen", this.f21895d0);
        this.f21913o0.c(this.f21916q + "gxvar_Promoid", this.f21896e0);
        this.f21913o0.c(this.f21916q + "gxvar_Promotit", this.f21897f0);
        this.f21913o0.c(this.f21916q + "gxvar_Promoima", this.f21898g0);
        this.f21913o0.c(this.f21916q + "gxvar_Imgsucursal", this.f21899h0);
        this.f21913o0.c(this.f21916q + "gxvar_Imgpromocion", this.f21901i0);
        i();
    }
}
