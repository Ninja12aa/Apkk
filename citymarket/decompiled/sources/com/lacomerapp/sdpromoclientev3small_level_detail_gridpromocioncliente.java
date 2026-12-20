package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdpromoclientev3small_level_detail_gridpromocioncliente extends y implements b2.g {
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
    private String f21950a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21951b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f21952c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f21953d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f21954e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f21955f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f21956g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f21957h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f21958i;

    /* renamed from: i0, reason: collision with root package name */
    private String f21959i0;

    /* renamed from: j, reason: collision with root package name */
    private int f21960j;

    /* renamed from: j0, reason: collision with root package name */
    private String f21961j0;

    /* renamed from: k, reason: collision with root package name */
    private int f21962k;

    /* renamed from: k0, reason: collision with root package name */
    private String f21963k0;

    /* renamed from: l, reason: collision with root package name */
    private int f21964l;

    /* renamed from: l0, reason: collision with root package name */
    private String f21965l0;

    /* renamed from: m, reason: collision with root package name */
    private int f21966m;

    /* renamed from: m0, reason: collision with root package name */
    private String f21967m0;

    /* renamed from: n, reason: collision with root package name */
    private long f21968n;

    /* renamed from: n0, reason: collision with root package name */
    private String f21969n0;

    /* renamed from: o, reason: collision with root package name */
    private long f21970o;

    /* renamed from: o0, reason: collision with root package name */
    private String f21971o0;

    /* renamed from: p, reason: collision with root package name */
    private long f21972p;

    /* renamed from: p0, reason: collision with root package name */
    private h2.p[] f21973p0;

    /* renamed from: q, reason: collision with root package name */
    private String f21974q;

    /* renamed from: q0, reason: collision with root package name */
    private b2.b f21975q0;

    /* renamed from: r, reason: collision with root package name */
    private String f21976r;

    /* renamed from: r0, reason: collision with root package name */
    private h2.p f21977r0;

    /* renamed from: s, reason: collision with root package name */
    private String f21978s;

    /* renamed from: s0, reason: collision with root package name */
    private h2.p f21979s0;

    /* renamed from: t, reason: collision with root package name */
    private String f21980t;

    /* renamed from: t0, reason: collision with root package name */
    private h2.p f21981t0;

    /* renamed from: u, reason: collision with root package name */
    private String f21982u;

    /* renamed from: u0, reason: collision with root package name */
    private SdtsdtPromocionCliente f21983u0;

    /* renamed from: v, reason: collision with root package name */
    private String f21984v;

    /* renamed from: v0, reason: collision with root package name */
    private SdtsdtPromocionCliente_PromoItem f21985v0;

    /* renamed from: w, reason: collision with root package name */
    private String f21986w;

    /* renamed from: w0, reason: collision with root package name */
    private SdtsdtPromocionCliente_PromoItem_SucItem f21987w0;

    /* renamed from: x, reason: collision with root package name */
    private String f21988x;

    /* renamed from: x0, reason: collision with root package name */
    private SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item f21989x0;

    /* renamed from: y, reason: collision with root package name */
    private String f21990y;

    /* renamed from: z, reason: collision with root package name */
    private String f21991z;

    public sdpromoclientev3small_level_detail_gridpromocioncliente(int i10) {
        super(i10, new u0(sdpromoclientev3small_level_detail_gridpromocioncliente.class), "");
    }

    private void k(long j10, String str, String str2, String str3, long j11, long j12, int i10, h2.p[] pVarArr) {
        this.f21968n = j10;
        this.f21951b0 = str;
        this.Z = str2;
        this.f21952c0 = str3;
        this.f21970o = j11;
        this.f21972p = j12;
        this.f21960j = i10;
        this.f21973p0 = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item.class, "sdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt.Item", "http://tempuri.org/", this.f28598a)};
        j(d0.lval(hVar.k("ClienteId")), hVar.k("pstrformato"), hVar.k("sPromo"), hVar.k("PANEL_ORIGEN"), d0.lval(hVar.k("start")), d0.lval(hVar.k("count")), (int) d0.lval(hVar.k("gxid")), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item sdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item = (SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdPromoClientev3Small_Level_Detail_GridPromocionCliente", null, f10);
                sdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Gx_Output", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21973p0[0] = this.f21981t0;
        h();
        g();
    }

    public void j(long j10, String str, String str2, String str3, long j11, long j12, int i10, h2.p[] pVarArr) {
        k(j10, str, str2, str3, j11, j12, i10, pVarArr);
    }

    public void l() {
        this.f21981t0 = new h2.p(SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item.class, "sdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt.Item", "http://tempuri.org/", this.f28598a);
        this.f21974q = "";
        this.f21983u0 = new SdtsdtPromocionCliente(this.f28598a, this.f28599b);
        this.f21975q0 = b2.a.f5233a.k();
        this.f21977r0 = new h2.p(SdtsdtPromocionCliente_PromoItem.class, "sdtPromocionCliente.PromoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21953d0 = "";
        this.f21954e0 = "";
        this.f21955f0 = "";
        this.f21956g0 = "";
        this.f21957h0 = "";
        this.f21967m0 = "";
        this.f21959i0 = "";
        this.f21969n0 = "";
        this.f21961j0 = "";
        this.f21971o0 = "";
        this.f21989x0 = new SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
        this.f21976r = "";
        this.f21963k0 = "";
        this.f21965l0 = "";
        this.f21985v0 = new SdtsdtPromocionCliente_PromoItem(this.f28598a, this.f28599b);
        this.f21978s = "";
        this.f21980t = "";
        this.f21982u = "";
        this.f21984v = "";
        this.f21986w = "";
        this.f21988x = "";
        this.f21990y = "";
        this.f21991z = "";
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
        this.Y = "";
        this.f21950a0 = "";
        this.f21979s0 = new h2.p(SdtsdtPromocionCliente_PromoItem_SucItem.class, "sdtPromocionCliente.PromoItem.SucItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f21987w0 = new SdtsdtPromocionCliente_PromoItem_SucItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        String str3;
        String str4;
        StringBuilder sb3;
        String str5;
        p0 j10;
        String g10;
        String str6;
        StringBuilder sb4;
        String str7;
        h2.p pVar;
        String str8;
        StringBuilder sb5;
        String str9;
        StringBuilder sb6;
        String str10;
        this.f21974q = "gxid_" + d0.str(this.f21960j, 8, 0);
        this.f21983u0 = (SdtsdtPromocionCliente) this.f21975q0.getObject(this.f21974q + "gxvar_Promocioncliente");
        this.f21977r0 = (h2.p) this.f21975q0.getObject(this.f21974q + "gxvar_Promocionclientepromos");
        this.f21953d0 = this.f21975q0.b(this.f21974q + "gxvar_Strformato");
        b2.b bVar = this.f21975q0;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f21974q);
        String str11 = "gxvar_Smartdevicetype";
        sb7.append("gxvar_Smartdevicetype");
        this.f21958i = (byte) d0.lval(bVar.b(sb7.toString()));
        this.f21954e0 = this.f21975q0.b(this.f21974q + "gxvar_Cpanel_origen");
        this.f21955f0 = this.f21975q0.b(this.f21974q + "gxvar_Promoid");
        this.f21956g0 = this.f21975q0.b(this.f21974q + "gxvar_Promotit");
        this.f21957h0 = this.f21975q0.b(this.f21974q + "gxvar_Promoima");
        this.f21967m0 = "";
        this.f21959i0 = this.f21975q0.b(this.f21974q + "gxvar_Imgsucursal");
        this.f21969n0 = "";
        this.f21961j0 = this.f21975q0.b(this.f21974q + "gxvar_Imgpromocion");
        this.f21971o0 = "";
        int i10 = ((int) (-this.f21970o)) + 1;
        this.f21962k = i10;
        if (i10 > 0) {
            this.f21989x0 = new SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
            String str12 = ", ";
            if (d0.strcmp("", this.f21983u0.getgxTv_SdtsdtPromocionCliente_Titulo()) == 0) {
                this.f21976r = "¡Felicidades!";
                sb2 = new StringBuilder();
                sb2.append(this.f21963k0);
                sb2.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : ", ");
                sb2.append("[\"Lbltitulogeneral\",\"Caption\",\"");
                str2 = this.f21976r;
            } else {
                this.f21965l0 = this.f21983u0.getgxTv_SdtsdtPromocionCliente_Titulo();
                sb2 = new StringBuilder();
                sb2.append(this.f21963k0);
                sb2.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : ", ");
                sb2.append("[\"Lbltitulogeneral\",\"Caption\",\"");
                str2 = this.f21965l0;
            }
            sb2.append(d0.encodeJSON(str2));
            sb2.append("\"]");
            this.f21963k0 = sb2.toString();
            this.f21964l = 1;
            while (this.f21964l <= this.f21977r0.size()) {
                this.f21985v0 = (SdtsdtPromocionCliente_PromoItem) this.f21977r0.elementAt(this.f21964l - 1);
                if (d0.strcmp(this.f21953d0, "CM") == 0) {
                    str4 = str12;
                    if (this.f21958i == 0) {
                        this.f21978s = "TxtApp_B_RojoCity_10";
                        StringBuilder sb8 = new StringBuilder();
                        str3 = str11;
                        sb8.append(this.f21963k0);
                        sb8.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb8.append("[\"&Promotit\",\"Class\",\"");
                        sb8.append(d0.encodeJSON(this.f21978s));
                        sb8.append("\"]");
                        this.f21963k0 = sb8.toString();
                        this.f21980t = "TxtApp_B_RojoCity_12";
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(this.f21963k0);
                        sb9.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb9.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                        sb9.append(d0.encodeJSON(this.f21980t));
                        sb9.append("\"]");
                        this.f21963k0 = sb9.toString();
                        this.f21982u = "TxtApp_B_RojoCity_14";
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(this.f21963k0);
                        sb10.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb10.append("[\"Lblsucursal\",\"Class\",\"");
                        sb10.append(d0.encodeJSON(this.f21982u));
                        sb10.append("\"]");
                        this.f21963k0 = sb10.toString();
                        this.f21984v = "TxtApp_B_RojoCity_14";
                        sb6 = new StringBuilder();
                        sb6.append(this.f21963k0);
                        sb6.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb6.append("[\"Lblpromocion\",\"Class\",\"");
                        str10 = this.f21984v;
                    } else {
                        str3 = str11;
                        this.f21986w = "TxtApp_B_RojoCity_10";
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append(this.f21963k0);
                        sb11.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb11.append("[\"&Promotit\",\"Class\",\"");
                        sb11.append(d0.encodeJSON(this.f21986w));
                        sb11.append("\"]");
                        this.f21963k0 = sb11.toString();
                        this.f21988x = "TxtApp_B_RojoCity_12";
                        StringBuilder sb12 = new StringBuilder();
                        sb12.append(this.f21963k0);
                        sb12.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb12.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                        sb12.append(d0.encodeJSON(this.f21988x));
                        sb12.append("\"]");
                        this.f21963k0 = sb12.toString();
                        this.f21990y = "TxtApp_B_RojoCity_14";
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append(this.f21963k0);
                        sb13.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb13.append("[\"Lblsucursal\",\"Class\",\"");
                        sb13.append(d0.encodeJSON(this.f21990y));
                        sb13.append("\"]");
                        this.f21963k0 = sb13.toString();
                        this.f21991z = "TxtApp_B_RojoCity_14";
                        sb6 = new StringBuilder();
                        sb6.append(this.f21963k0);
                        sb6.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb6.append("[\"Lblpromocion\",\"Class\",\"");
                        str10 = this.f21991z;
                    }
                    sb6.append(d0.encodeJSON(str10));
                    sb6.append("\"]");
                    this.f21963k0 = sb6.toString();
                    this.A = "TableListPromoCity_V2";
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(this.f21963k0);
                    sb14.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb14.append("[\"Tableitempromodetalle\",\"Class\",\"");
                    sb14.append(d0.encodeJSON(this.A));
                    sb14.append("\"]");
                    this.f21963k0 = sb14.toString();
                    this.B = "ButtonAppCity";
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.f21963k0);
                    sb15.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb15.append("[\"Versucursal\",\"Class\",\"");
                    sb15.append(d0.encodeJSON(this.B));
                    sb15.append("\"]");
                    this.f21963k0 = sb15.toString();
                    this.C = "ButtonAppCity";
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(this.f21963k0);
                    sb16.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb16.append("[\"Verpromo\",\"Class\",\"");
                    sb16.append(d0.encodeJSON(this.C));
                    sb16.append("\"]");
                    this.f21963k0 = sb16.toString();
                    this.f21969n0 = this.f28599b.j().c("1a37d94d-c9e0-46f5-b9b5-f45fcd5380f3", "", this.f28599b.j().g());
                    this.f21959i0 = h2.r.d(this.f28599b.j().c("1a37d94d-c9e0-46f5-b9b5-f45fcd5380f3", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str6 = "9d0a9d1b-61e7-42f5-b3c2-3d8b3b3bb28d";
                } else {
                    str3 = str11;
                    str4 = str12;
                    if (d0.strcmp(this.f21953d0, "F") == 0) {
                        if (this.f21958i == 0) {
                            this.D = "TxtApp_B_Verde_10";
                            StringBuilder sb17 = new StringBuilder();
                            sb17.append(this.f21963k0);
                            sb17.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb17.append("[\"&Promotit\",\"Class\",\"");
                            sb17.append(d0.encodeJSON(this.D));
                            sb17.append("\"]");
                            this.f21963k0 = sb17.toString();
                            this.E = "TxtApp_B_Verde_12";
                            StringBuilder sb18 = new StringBuilder();
                            sb18.append(this.f21963k0);
                            sb18.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb18.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb18.append(d0.encodeJSON(this.E));
                            sb18.append("\"]");
                            this.f21963k0 = sb18.toString();
                            this.F = "TxtApp_B_Verde_14";
                            StringBuilder sb19 = new StringBuilder();
                            sb19.append(this.f21963k0);
                            sb19.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb19.append("[\"Lblsucursal\",\"Class\",\"");
                            sb19.append(d0.encodeJSON(this.F));
                            sb19.append("\"]");
                            this.f21963k0 = sb19.toString();
                            this.G = "TxtApp_B_Verde_14";
                            sb4 = new StringBuilder();
                            sb4.append(this.f21963k0);
                            sb4.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb4.append("[\"Lblpromocion\",\"Class\",\"");
                            str7 = this.G;
                        } else {
                            this.H = "TxtApp_B_Verde_10";
                            StringBuilder sb20 = new StringBuilder();
                            sb20.append(this.f21963k0);
                            sb20.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb20.append("[\"&Promotit\",\"Class\",\"");
                            sb20.append(d0.encodeJSON(this.H));
                            sb20.append("\"]");
                            this.f21963k0 = sb20.toString();
                            this.I = "TxtApp_B_Verde_12";
                            StringBuilder sb21 = new StringBuilder();
                            sb21.append(this.f21963k0);
                            sb21.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb21.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb21.append(d0.encodeJSON(this.I));
                            sb21.append("\"]");
                            this.f21963k0 = sb21.toString();
                            this.J = "TxtApp_B_Verde_14";
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append(this.f21963k0);
                            sb22.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb22.append("[\"Lblsucursal\",\"Class\",\"");
                            sb22.append(d0.encodeJSON(this.J));
                            sb22.append("\"]");
                            this.f21963k0 = sb22.toString();
                            this.K = "TxtApp_B_Verde_14";
                            sb4 = new StringBuilder();
                            sb4.append(this.f21963k0);
                            sb4.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb4.append("[\"Lblpromocion\",\"Class\",\"");
                            str7 = this.K;
                        }
                        sb4.append(d0.encodeJSON(str7));
                        sb4.append("\"]");
                        this.f21963k0 = sb4.toString();
                        this.L = "TableListPromoFresko_V2";
                        StringBuilder sb23 = new StringBuilder();
                        sb23.append(this.f21963k0);
                        sb23.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb23.append("[\"Tableitempromodetalle\",\"Class\",\"");
                        sb23.append(d0.encodeJSON(this.L));
                        sb23.append("\"]");
                        this.f21963k0 = sb23.toString();
                        this.M = "ButtonAppFresko";
                        StringBuilder sb24 = new StringBuilder();
                        sb24.append(this.f21963k0);
                        sb24.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb24.append("[\"Versucursal\",\"Class\",\"");
                        sb24.append(d0.encodeJSON(this.M));
                        sb24.append("\"]");
                        this.f21963k0 = sb24.toString();
                        this.N = "ButtonAppFresko";
                        StringBuilder sb25 = new StringBuilder();
                        sb25.append(this.f21963k0);
                        sb25.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb25.append("[\"Verpromo\",\"Class\",\"");
                        sb25.append(d0.encodeJSON(this.N));
                        sb25.append("\"]");
                        this.f21963k0 = sb25.toString();
                        this.f21969n0 = this.f28599b.j().c("25024ac3-585b-42a0-a4a0-badab3f63945", "", this.f28599b.j().g());
                        this.f21959i0 = h2.r.d(this.f28599b.j().c("25024ac3-585b-42a0-a4a0-badab3f63945", "", this.f28599b.j().g()), this.f28599b.j());
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str6 = "c3c0d0e7-8036-490b-ac3a-663158fa4917";
                    } else {
                        if (this.f21958i == 0) {
                            this.O = "TxtApp_B_Naranja_10";
                            StringBuilder sb26 = new StringBuilder();
                            sb26.append(this.f21963k0);
                            sb26.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb26.append("[\"&Promotit\",\"Class\",\"");
                            sb26.append(d0.encodeJSON(this.O));
                            sb26.append("\"]");
                            this.f21963k0 = sb26.toString();
                            this.P = "TxtApp_B_Naranja_12";
                            StringBuilder sb27 = new StringBuilder();
                            sb27.append(this.f21963k0);
                            sb27.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb27.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb27.append(d0.encodeJSON(this.P));
                            sb27.append("\"]");
                            this.f21963k0 = sb27.toString();
                            this.Q = "TxtApp_B_Naranja_14";
                            StringBuilder sb28 = new StringBuilder();
                            sb28.append(this.f21963k0);
                            sb28.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb28.append("[\"Lblsucursal\",\"Class\",\"");
                            sb28.append(d0.encodeJSON(this.Q));
                            sb28.append("\"]");
                            this.f21963k0 = sb28.toString();
                            this.R = "TxtApp_B_Naranja_14";
                            sb3 = new StringBuilder();
                            sb3.append(this.f21963k0);
                            sb3.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb3.append("[\"Lblpromocion\",\"Class\",\"");
                            str5 = this.R;
                        } else {
                            this.S = "TxtApp_B_Naranja_10";
                            StringBuilder sb29 = new StringBuilder();
                            sb29.append(this.f21963k0);
                            sb29.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb29.append("[\"&Promotit\",\"Class\",\"");
                            sb29.append(d0.encodeJSON(this.S));
                            sb29.append("\"]");
                            this.f21963k0 = sb29.toString();
                            this.T = "TxtApp_B_Naranja_12";
                            StringBuilder sb30 = new StringBuilder();
                            sb30.append(this.f21963k0);
                            sb30.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb30.append("[\"Tpromoclientetitulosuc\",\"Class\",\"");
                            sb30.append(d0.encodeJSON(this.T));
                            sb30.append("\"]");
                            this.f21963k0 = sb30.toString();
                            this.U = "TxtApp_B_Naranja_14";
                            StringBuilder sb31 = new StringBuilder();
                            sb31.append(this.f21963k0);
                            sb31.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb31.append("[\"Lblsucursal\",\"Class\",\"");
                            sb31.append(d0.encodeJSON(this.U));
                            sb31.append("\"]");
                            this.f21963k0 = sb31.toString();
                            this.V = "TxtApp_B_Naranja_14";
                            sb3 = new StringBuilder();
                            sb3.append(this.f21963k0);
                            sb3.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                            sb3.append("[\"Lblpromocion\",\"Class\",\"");
                            str5 = this.V;
                        }
                        sb3.append(d0.encodeJSON(str5));
                        sb3.append("\"]");
                        this.f21963k0 = sb3.toString();
                        this.W = "TableListPromoComer_V2";
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(this.f21963k0);
                        sb32.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb32.append("[\"Tableitempromodetalle\",\"Class\",\"");
                        sb32.append(d0.encodeJSON(this.W));
                        sb32.append("\"]");
                        this.f21963k0 = sb32.toString();
                        this.X = "ButtonAppComer";
                        StringBuilder sb33 = new StringBuilder();
                        sb33.append(this.f21963k0);
                        sb33.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb33.append("[\"Versucursal\",\"Class\",\"");
                        sb33.append(d0.encodeJSON(this.X));
                        sb33.append("\"]");
                        this.f21963k0 = sb33.toString();
                        this.Y = "ButtonAppComer";
                        StringBuilder sb34 = new StringBuilder();
                        sb34.append(this.f21963k0);
                        sb34.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                        sb34.append("[\"Verpromo\",\"Class\",\"");
                        sb34.append(d0.encodeJSON(this.Y));
                        sb34.append("\"]");
                        this.f21963k0 = sb34.toString();
                        this.f21969n0 = this.f28599b.j().c("7021d8e8-15a9-4c69-9581-7f304169b727", "", this.f28599b.j().g());
                        this.f21959i0 = h2.r.d(this.f28599b.j().c("7021d8e8-15a9-4c69-9581-7f304169b727", "", this.f28599b.j().g()), this.f28599b.j());
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str6 = "bcb3523b-31a6-4c5a-b5ab-26e7e709caf6";
                    }
                }
                this.f21971o0 = j10.c(str6, "", g10);
                this.f21961j0 = h2.r.d(this.f28599b.j().c(str6, "", this.f28599b.j().g()), this.f28599b.j());
                this.f21967m0 = this.f28599b.j().c(str6, "", this.f28599b.j().g());
                this.f21957h0 = h2.r.d(this.f28599b.j().c(str6, "", this.f28599b.j().g()), this.f28599b.j());
                this.f21955f0 = this.f21985v0.getgxTv_SdtsdtPromocionCliente_PromoItem_Id();
                this.f21956g0 = this.f21985v0.getgxTv_SdtsdtPromocionCliente_PromoItem_Titulo();
                if (this.f21985v0.getgxTv_SdtsdtPromocionCliente_PromoItem_Suc().size() == 0) {
                    this.f21950a0 = "";
                    StringBuilder sb35 = new StringBuilder();
                    sb35.append(this.f21963k0);
                    sb35.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb35.append("[\"Tableitempromobase\",\"Visible\",\"False\"]");
                    this.f21963k0 = sb35.toString();
                } else {
                    StringBuilder sb36 = new StringBuilder();
                    sb36.append(this.f21963k0);
                    sb36.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb36.append("[\"Tableitempromobase\",\"Visible\",\"True\"]");
                    this.f21963k0 = sb36.toString();
                    this.f21950a0 = "<ul>";
                    this.f21979s0 = this.f21985v0.getgxTv_SdtsdtPromocionCliente_PromoItem_Suc();
                    if (this.f21983u0.getgxTv_SdtsdtPromocionCliente_Sucorden()) {
                        if (this.f21983u0.getgxTv_SdtsdtPromocionCliente_Sucordentype()) {
                            pVar = this.f21979s0;
                            str8 = "Ord";
                        } else {
                            pVar = this.f21979s0;
                            str8 = "[Ord]";
                        }
                        pVar.U(str8);
                    }
                    int i11 = 1;
                    while (true) {
                        this.f21966m = i11;
                        if (this.f21966m > this.f21979s0.size()) {
                            break;
                        }
                        SdtsdtPromocionCliente_PromoItem_SucItem sdtsdtPromocionCliente_PromoItem_SucItem = (SdtsdtPromocionCliente_PromoItem_SucItem) this.f21979s0.elementAt(this.f21966m - 1);
                        this.f21987w0 = sdtsdtPromocionCliente_PromoItem_SucItem;
                        if (d0.strcmp("", sdtsdtPromocionCliente_PromoItem_SucItem.getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom()) != 0) {
                            this.f21950a0 += "<li> " + this.f21987w0.getgxTv_SdtsdtPromocionCliente_PromoItem_SucItem_Nom() + " </li>";
                        }
                        i11 = this.f21966m + 1;
                    }
                    this.f21950a0 += "</ul>";
                }
                StringBuilder sb37 = new StringBuilder();
                sb37.append(this.f21963k0);
                sb37.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                sb37.append("[\"Tpromoclientesucursales\",\"Caption\",\"");
                sb37.append(d0.encodeJSON(this.f21950a0));
                sb37.append("\"]");
                this.f21963k0 = sb37.toString();
                if (d0.strcmp(this.f21954e0, "PAGOS") == 0 || d0.strcmp(this.f21954e0, "PAGOS_SIN_TIMBRE") == 0) {
                    StringBuilder sb38 = new StringBuilder();
                    sb38.append(this.f21963k0);
                    sb38.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb38.append("[\"Versucursal1\",\"Visible\",\"False\"]");
                    this.f21963k0 = sb38.toString();
                    StringBuilder sb39 = new StringBuilder();
                    sb39.append(this.f21963k0);
                    sb39.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb39.append("[\"Versucursal2\",\"Visible\",\"True\"]");
                    this.f21963k0 = sb39.toString();
                    StringBuilder sb40 = new StringBuilder();
                    sb40.append(this.f21963k0);
                    sb40.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb40.append("[\"Verpromo1\",\"Visible\",\"False\"]");
                    this.f21963k0 = sb40.toString();
                    sb5 = new StringBuilder();
                    sb5.append(this.f21963k0);
                    sb5.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    str9 = "[\"Verpromo2\",\"Visible\",\"True\"]";
                } else {
                    StringBuilder sb41 = new StringBuilder();
                    sb41.append(this.f21963k0);
                    sb41.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb41.append("[\"Versucursal1\",\"Visible\",\"True\"]");
                    this.f21963k0 = sb41.toString();
                    StringBuilder sb42 = new StringBuilder();
                    sb42.append(this.f21963k0);
                    sb42.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb42.append("[\"Versucursal2\",\"Visible\",\"False\"]");
                    this.f21963k0 = sb42.toString();
                    StringBuilder sb43 = new StringBuilder();
                    sb43.append(this.f21963k0);
                    sb43.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    sb43.append("[\"Verpromo1\",\"Visible\",\"True\"]");
                    this.f21963k0 = sb43.toString();
                    sb5 = new StringBuilder();
                    sb5.append(this.f21963k0);
                    sb5.append(d0.strcmp(this.f21963k0, "") == 0 ? "" : str4);
                    str9 = "[\"Verpromo2\",\"Visible\",\"False\"]";
                }
                sb5.append(str9);
                this.f21963k0 = sb5.toString();
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoid(this.f21955f0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promotit(this.f21956g0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima(this.f21967m0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(this.f21957h0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(this.f21969n0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(this.f21959i0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(this.f21971o0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(this.f21961j0);
                this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop("[ " + this.f21963k0 + " ]");
                this.f21963k0 = "";
                this.f21981t0.l(this.f21989x0, 0);
                this.f21989x0 = new SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item(this.f28598a, this.f28599b);
                this.f21964l = this.f21964l + 1;
                str12 = str4;
                str11 = str3;
            }
            str = str11;
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoid(this.f21955f0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promotit(this.f21956g0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima(this.f21967m0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(this.f21957h0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(this.f21969n0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(this.f21959i0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(this.f21971o0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(this.f21961j0);
            this.f21989x0.setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop("[ " + this.f21963k0 + " ]");
            this.f21963k0 = "";
        } else {
            str = "gxvar_Smartdevicetype";
        }
        this.f21975q0.setObject(this.f21974q + "gxvar_Promocioncliente", this.f21983u0);
        this.f21975q0.setObject(this.f21974q + "gxvar_Promocionclientepromos", this.f21977r0);
        this.f21975q0.c(this.f21974q + "gxvar_Strformato", this.f21953d0);
        this.f21975q0.c(this.f21974q + str, d0.str(this.f21958i, 1, 0));
        this.f21975q0.c(this.f21974q + "gxvar_Cpanel_origen", this.f21954e0);
        this.f21975q0.c(this.f21974q + "gxvar_Promoid", this.f21955f0);
        this.f21975q0.c(this.f21974q + "gxvar_Promotit", this.f21956g0);
        this.f21975q0.c(this.f21974q + "gxvar_Promoima", this.f21957h0);
        this.f21975q0.c(this.f21974q + "gxvar_Imgsucursal", this.f21959i0);
        this.f21975q0.c(this.f21974q + "gxvar_Imgpromocion", this.f21961j0);
        i();
    }
}
