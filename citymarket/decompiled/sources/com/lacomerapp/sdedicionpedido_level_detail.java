package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdedicionpedido_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private b2.h E;
    private b2.h F;
    private List G;
    private SdtSDEdicionPedido_Level_DetailSdt[] H;
    private b2.b I;
    private b0 J;
    private h2.p K;
    private h2.p L;
    private h2.p[] M;
    private SdtSDEdicionPedido_Level_DetailSdt N;

    /* renamed from: i, reason: collision with root package name */
    private int f21037i;

    /* renamed from: j, reason: collision with root package name */
    private int f21038j;

    /* renamed from: k, reason: collision with root package name */
    private int f21039k;

    /* renamed from: l, reason: collision with root package name */
    private int f21040l;

    /* renamed from: m, reason: collision with root package name */
    private int f21041m;

    /* renamed from: n, reason: collision with root package name */
    private long f21042n;

    /* renamed from: o, reason: collision with root package name */
    private String f21043o;

    /* renamed from: p, reason: collision with root package name */
    private String f21044p;

    /* renamed from: q, reason: collision with root package name */
    private String f21045q;

    /* renamed from: r, reason: collision with root package name */
    private String f21046r;

    /* renamed from: s, reason: collision with root package name */
    private String f21047s;

    /* renamed from: t, reason: collision with root package name */
    private String f21048t;

    /* renamed from: u, reason: collision with root package name */
    private String f21049u;

    /* renamed from: v, reason: collision with root package name */
    private String f21050v;

    /* renamed from: w, reason: collision with root package name */
    private String f21051w;

    /* renamed from: x, reason: collision with root package name */
    private String f21052x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f21053y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f21054z;

    public sdedicionpedido_level_detail(int i10) {
        super(i10, new u0(sdedicionpedido_level_detail.class), "");
    }

    private void k(String str, long j10, int i10, String str2, boolean z10, String str3, int i11, SdtSDEdicionPedido_Level_DetailSdt[] sdtSDEdicionPedido_Level_DetailSdtArr) {
        this.A = str;
        this.f21042n = j10;
        this.f21037i = i10;
        this.B = str2;
        this.f21053y = z10;
        this.C = str3;
        this.f21038j = i11;
        this.H = sdtSDEdicionPedido_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDEdicionPedido_Level_DetailSdt[] sdtSDEdicionPedido_Level_DetailSdtArr = {new SdtSDEdicionPedido_Level_DetailSdt()};
        j(hVar.k("Formato"), d0.lval(hVar.k("ClienteId")), (int) d0.lval(hVar.k("SucursalId")), hVar.k("SeguridadJSON"), d0.boolval(hVar.k("IsEditOrder")), hVar.k("Json"), (int) d0.lval(hVar.k("gxid")), sdtSDEdicionPedido_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDEdicionPedido_Level_Detail", null);
        SdtSDEdicionPedido_Level_DetailSdt sdtSDEdicionPedido_Level_DetailSdt = sdtSDEdicionPedido_Level_DetailSdtArr[0];
        if (sdtSDEdicionPedido_Level_DetailSdt != null) {
            sdtSDEdicionPedido_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.H[0] = this.N;
        h();
        g();
    }

    public void j(String str, long j10, int i10, String str2, boolean z10, String str3, int i11, SdtSDEdicionPedido_Level_DetailSdt[] sdtSDEdicionPedido_Level_DetailSdtArr) {
        k(str, j10, i10, str2, z10, str3, i11, sdtSDEdicionPedido_Level_DetailSdtArr);
    }

    public void l() {
        this.N = new SdtSDEdicionPedido_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21043o = "";
        this.I = b2.a.f5233a.k();
        this.K = new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.L = new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.M = new h2.p[1];
        this.D = "";
        this.f21044p = "";
        this.f21045q = "";
        this.f21046r = "";
        this.f21047s = "";
        this.f21048t = "";
        this.f21049u = "";
        this.f21050v = "";
        this.f21051w = "";
        this.f21052x = "";
        this.J = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        StringBuilder sb4;
        String str2;
        String str3 = "gxid_" + d0.str(this.f21038j, 8, 0);
        this.f21043o = str3;
        if (d0.strcmp(this.I.b(str3), "") == 0) {
            this.I.setObject(this.f21043o + "gxvar_Sdtlistapedidos", this.K);
            this.I.c(this.f21043o, "true");
        } else {
            this.K = (h2.p) this.I.getObject(this.f21043o + "gxvar_Sdtlistapedidos");
        }
        this.L = this.K;
        b2.h m10 = b2.a.f5233a.m();
        this.E = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.A));
        this.E.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.C));
        this.M[0] = this.L;
        b2.h c10 = b2.a.f5233a.c("getedicionpedido", this.E);
        this.F = c10;
        if (c10 != null) {
            this.L = new h2.p();
            List<b2.d> list = (List) this.F.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.G = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtsdtListaPedidos_Item sdtsdtListaPedidos_Item = new SdtsdtListaPedidos_Item();
                    sdtsdtListaPedidos_Item.entitytosdt(dVar);
                    this.L.add(sdtsdtListaPedidos_Item);
                }
            }
        }
        this.K = this.L;
        this.f21039k = 1;
        while (this.f21039k <= this.K.size()) {
            h2.p pVar = this.K;
            pVar.D((SdtsdtListaPedidos_Item) pVar.elementAt(this.f21039k - 1));
            if (d0.strcmp(((SdtsdtListaPedidos_Item) this.K.E()).getgxTv_SdtsdtListaPedidos_Item_Statusorder(), "FINC") == 0 || d0.strcmp(((SdtsdtListaPedidos_Item) this.K.E()).getgxTv_SdtsdtListaPedidos_Item_Statusorder(), "RECT") == 0 || d0.strcmp(((SdtsdtListaPedidos_Item) this.K.E()).getgxTv_SdtsdtListaPedidos_Item_Statusorder(), "ASIG") == 0 || d0.strcmp(((SdtsdtListaPedidos_Item) this.K.E()).getgxTv_SdtsdtListaPedidos_Item_Statusorder(), "IARM") == 0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.D);
                sb5.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb5.append("[\"Tborderstatus\",\"Visible\",\"True\"]");
                this.D = sb5.toString();
                sb2 = new StringBuilder();
                sb2.append(this.D);
                sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                str = "[\"Tborderdelivery\",\"Visible\",\"False\"]";
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.D);
                sb6.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb6.append("[\"Tborderstatus\",\"Visible\",\"False\"]");
                this.D = sb6.toString();
                sb2 = new StringBuilder();
                sb2.append(this.D);
                sb2.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                str = "[\"Tborderdelivery\",\"Visible\",\"True\"]";
            }
            sb2.append(str);
            this.D = sb2.toString();
            if (this.f21053y) {
                this.f21054z = ((SdtsdtListaPedidos_Item) this.K.E()).getgxTv_SdtsdtListaPedidos_Item_Editable();
                sb3 = new StringBuilder();
                sb3.append(this.D);
                sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb3.append("[\"Txtedit\",\"Visible\",\"");
                sb3.append(d0.encodeJSON(d0.booltostr(this.f21054z)));
                sb3.append("\"]");
            } else {
                sb3 = new StringBuilder();
                sb3.append(this.D);
                sb3.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb3.append("[\"Txtedit\",\"Visible\",\"False\"]");
            }
            this.D = sb3.toString();
            if (d0.strcmp(this.A, "LC") == 0) {
                this.f21044p = "Att_B_12_Naranja";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.D);
                sb7.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb7.append("[\"Txtedit\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.f21044p));
                sb7.append("\"]");
                this.D = sb7.toString();
                this.f21045q = "Att_B_14_Naranja";
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.D);
                sb8.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb8.append("[\"Ctlestatus\",\"Class\",\"");
                sb8.append(d0.encodeJSON(this.f21045q));
                sb8.append("\"]");
                this.D = sb8.toString();
                this.f21046r = "Att_B_14_Naranja";
                sb4 = new StringBuilder();
                sb4.append(this.D);
                sb4.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlhoraentrega\",\"Class\",\"");
                str2 = this.f21046r;
            } else if (d0.strcmp(this.A, "F") == 0) {
                this.f21047s = "Att_B_12_Verde";
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.D);
                sb9.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb9.append("[\"Txtedit\",\"Class\",\"");
                sb9.append(d0.encodeJSON(this.f21047s));
                sb9.append("\"]");
                this.D = sb9.toString();
                this.f21048t = "Att_B_14_Verde";
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.D);
                sb10.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb10.append("[\"Ctlestatus\",\"Class\",\"");
                sb10.append(d0.encodeJSON(this.f21048t));
                sb10.append("\"]");
                this.D = sb10.toString();
                this.f21049u = "Att_B_14_Verde";
                sb4 = new StringBuilder();
                sb4.append(this.D);
                sb4.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlhoraentrega\",\"Class\",\"");
                str2 = this.f21049u;
            } else if (d0.strcmp(this.A, "CM") == 0) {
                this.f21050v = "Att_B_12_Vino";
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.D);
                sb11.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb11.append("[\"Txtedit\",\"Class\",\"");
                sb11.append(d0.encodeJSON(this.f21050v));
                sb11.append("\"]");
                this.D = sb11.toString();
                this.f21051w = "Att_B_14_Vino";
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.D);
                sb12.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb12.append("[\"Ctlestatus\",\"Class\",\"");
                sb12.append(d0.encodeJSON(this.f21051w));
                sb12.append("\"]");
                this.D = sb12.toString();
                this.f21052x = "Att_B_14_Vino";
                sb4 = new StringBuilder();
                sb4.append(this.D);
                sb4.append(d0.strcmp(this.D, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlhoraentrega\",\"Class\",\"");
                str2 = this.f21052x;
            } else {
                String str4 = "[" + this.D + "]";
                this.D = str4;
                this.J.l(str4, 0);
                this.D = "";
                this.f21039k++;
            }
            sb4.append(d0.encodeJSON(str2));
            sb4.append("\"]");
            this.D = sb4.toString();
            String str42 = "[" + this.D + "]";
            this.D = str42;
            this.J.l(str42, 0);
            this.D = "";
            this.f21039k++;
        }
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Gxprops_sdtlistapedidos(this.J.Z(false));
        this.J.clear();
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sdtlistapedidos(this.K);
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Slidertime(this.f21040l);
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Reloadtime(this.f21041m);
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Clienteid(this.f21042n);
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sucursalid(this.f21037i);
        this.N.setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Seguridadjson(this.B);
        this.I.setObject(this.f21043o + "gxvar_Sdtlistapedidos", this.K);
        i();
    }
}
