package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class compsugeridosart_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private b2.h C;
    private b2.h D;
    private List E;
    private SdtcompSugeridosArt_Level_DetailSdt[] F;
    private b2.b G;
    private b0 H;
    private h2.p I;
    private h2.p J;
    private h2.p[] K;
    private SdtcompSugeridosArt_Level_DetailSdt L;

    /* renamed from: i, reason: collision with root package name */
    private int f17874i;

    /* renamed from: j, reason: collision with root package name */
    private int f17875j;

    /* renamed from: k, reason: collision with root package name */
    private int f17876k;

    /* renamed from: l, reason: collision with root package name */
    private long f17877l;

    /* renamed from: m, reason: collision with root package name */
    private String f17878m;

    /* renamed from: n, reason: collision with root package name */
    private String f17879n;

    /* renamed from: o, reason: collision with root package name */
    private String f17880o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f17881p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f17882q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17883r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17884s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17885t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f17886u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17887v;

    /* renamed from: w, reason: collision with root package name */
    private String f17888w;

    /* renamed from: x, reason: collision with root package name */
    private String f17889x;

    /* renamed from: y, reason: collision with root package name */
    private String f17890y;

    /* renamed from: z, reason: collision with root package name */
    private String f17891z;

    public compsugeridosart_level_detail(int i10) {
        super(i10, new u0(compsugeridosart_level_detail.class), "");
    }

    private void k(boolean z10, long j10, String str, String str2, int i10, String str3, String str4, boolean z11, int i11, SdtcompSugeridosArt_Level_DetailSdt[] sdtcompSugeridosArt_Level_DetailSdtArr) {
        this.f17881p = z10;
        this.f17877l = j10;
        this.f17888w = str;
        this.f17889x = str2;
        this.f17874i = i10;
        this.f17890y = str3;
        this.f17891z = str4;
        this.f17882q = z11;
        this.f17875j = i11;
        this.F = sdtcompSugeridosArt_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcompSugeridosArt_Level_DetailSdt[] sdtcompSugeridosArt_Level_DetailSdtArr = {new SdtcompSugeridosArt_Level_DetailSdt()};
        j(d0.boolval(hVar.k("IsPrimerCarga")), d0.lval(hVar.k("DepartamentoId")), hVar.k("ArtEan"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("SuccId")), hVar.k("StringClieId"), hVar.k("ArticulosTimbresJson"), d0.boolval(hVar.k("isCargaDiferida")), (int) d0.lval(hVar.k("gxid")), sdtcompSugeridosArt_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "compSugeridosArt_Level_Detail", null);
        SdtcompSugeridosArt_Level_DetailSdt sdtcompSugeridosArt_Level_DetailSdt = sdtcompSugeridosArt_Level_DetailSdtArr[0];
        if (sdtcompSugeridosArt_Level_DetailSdt != null) {
            sdtcompSugeridosArt_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.L;
        h();
        g();
    }

    public void j(boolean z10, long j10, String str, String str2, int i10, String str3, String str4, boolean z11, int i11, SdtcompSugeridosArt_Level_DetailSdt[] sdtcompSugeridosArt_Level_DetailSdtArr) {
        k(z10, j10, str, str2, i10, str3, str4, z11, i11, sdtcompSugeridosArt_Level_DetailSdtArr);
    }

    public void l() {
        this.L = new SdtcompSugeridosArt_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17878m = "";
        this.G = b2.a.f5233a.k();
        this.I = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.J = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.K = new h2.p[1];
        this.A = "";
        this.B = "";
        this.f17879n = "";
        this.f17880o = "";
        this.H = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f17875j, 8, 0);
        this.f17878m = str2;
        if (d0.strcmp(this.G.b(str2), "") == 0) {
            this.G.setObject(this.f17878m + "gxvar_Sdtsugeridos", this.I);
            this.G.c(this.f17878m, "true");
        } else {
            this.I = (h2.p) this.G.getObject(this.f17878m + "gxvar_Sdtsugeridos");
        }
        if (this.f17882q) {
            this.J = this.I;
            b2.h m10 = b2.a.f5233a.m();
            this.C = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f17877l, 10, 0)));
            this.C.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17888w));
            this.C.b("2", d0.trim(this.f17889x));
            this.C.b("3", d0.trim(d0.str(this.f17874i, 8, 0)));
            this.C.b("4", d0.trim(this.f17890y));
            this.C.b("5", d0.trim(this.f17891z));
            this.K[0] = this.J;
            b2.h c10 = b2.a.f5233a.c("get_articulo_sugeridos", this.C);
            this.D = c10;
            if (c10 != null) {
                this.J = new h2.p();
                List<b2.d> list = (List) this.D.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.E = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                        sdtSDTProducto.entitytosdt(dVar);
                        this.J.add(sdtSDTProducto);
                    }
                }
            }
            h2.p pVar = this.J;
            this.I = pVar;
            if (pVar.size() == 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb3.append("[\"Maintable\",\"Visible\",\"False\"]");
                this.A = sb3.toString();
            }
        } else {
            this.I = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        }
        this.f17876k = 1;
        while (this.f17876k <= this.I.size()) {
            h2.p pVar2 = this.I;
            pVar2.D((SdtSDTProducto) pVar2.elementAt(this.f17876k - 1));
            this.f17883r = this.f17884s && ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Ismsi();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.B);
            sb4.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
            sb4.append("[\"Ctlimgmsi1\",\"Visible\",\"");
            sb4.append(d0.encodeJSON(d0.booltostr(this.f17883r)));
            sb4.append("\"]");
            this.B = sb4.toString();
            this.f17885t = this.f17886u && ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.B);
            sb5.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
            sb5.append("[\"Ctlimgmedcontrol1\",\"Visible\",\"");
            sb5.append(d0.encodeJSON(d0.booltostr(this.f17885t)));
            sb5.append("\"]");
            this.B = sb5.toString();
            this.f17887v = (d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0 || ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado()) ? false : true;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.B);
            sb6.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
            sb6.append("[\"Ctlenvioexpressug\",\"Visible\",\"");
            sb6.append(d0.encodeJSON(d0.booltostr(this.f17887v)));
            sb6.append("\"]");
            this.B = sb6.toString();
            if (d0.strcmp(this.f17889x, "LC") == 0 || d0.strcmp(this.f17889x, "F") == 0) {
                this.f17879n = "Image80x80CircularCYF";
                sb2 = new StringBuilder();
                sb2.append(this.B);
                sb2.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlimagen1\",\"Class\",\"");
                str = this.f17879n;
            } else if (d0.strcmp(this.f17889x, "CM") == 0) {
                this.f17880o = "Image80x80CircularCITY";
                sb2 = new StringBuilder();
                sb2.append(this.B);
                sb2.append(d0.strcmp(this.B, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlimagen1\",\"Class\",\"");
                str = this.f17880o;
            } else {
                String str3 = "[" + this.B + "]";
                this.B = str3;
                this.H.l(str3, 0);
                this.B = "";
                this.f17876k++;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.B = sb2.toString();
            String str32 = "[" + this.B + "]";
            this.B = str32;
            this.H.l(str32, 0);
            this.B = "";
            this.f17876k++;
        }
        this.L.setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxprops_sdtsugeridos(this.H.Z(false));
        this.H.clear();
        this.L.setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Sdtsugeridos(this.I);
        this.L.setgxTv_SdtcompSugeridosArt_Level_DetailSdt_Gxdynprop("[ " + this.A + " ]");
        this.A = "";
        this.G.setObject(this.f17878m + "gxvar_Sdtsugeridos", this.I);
        i();
    }
}
