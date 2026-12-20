package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdcontactanos_level_detail extends y implements b2.g {
    private b2.h A;
    private b2.h B;
    private b2.d C;
    private SdtSDContactanos_Level_DetailSdt[] D;
    private b2.b E;
    private h2.p F;
    private SdtSDTContacto G;
    private SdtSDTContacto H;
    private SdtSDTContacto[] I;
    private SdtSDContactanos_Level_DetailSdt J;

    /* renamed from: i, reason: collision with root package name */
    private byte f20670i;

    /* renamed from: j, reason: collision with root package name */
    private int f20671j;

    /* renamed from: k, reason: collision with root package name */
    private int f20672k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f20673l;

    /* renamed from: m, reason: collision with root package name */
    private String f20674m;

    /* renamed from: n, reason: collision with root package name */
    private String f20675n;

    /* renamed from: o, reason: collision with root package name */
    private String f20676o;

    /* renamed from: p, reason: collision with root package name */
    private String f20677p;

    /* renamed from: q, reason: collision with root package name */
    private String f20678q;

    /* renamed from: r, reason: collision with root package name */
    private String f20679r;

    /* renamed from: s, reason: collision with root package name */
    private String f20680s;

    /* renamed from: t, reason: collision with root package name */
    private String f20681t;

    /* renamed from: u, reason: collision with root package name */
    private String f20682u;

    /* renamed from: v, reason: collision with root package name */
    private String f20683v;

    /* renamed from: w, reason: collision with root package name */
    private String f20684w;

    /* renamed from: x, reason: collision with root package name */
    private String f20685x;

    /* renamed from: y, reason: collision with root package name */
    private String f20686y;

    /* renamed from: z, reason: collision with root package name */
    private String f20687z;

    public sdcontactanos_level_detail(int i10) {
        super(i10, new u0(sdcontactanos_level_detail.class), "");
    }

    private void k(String str, byte b10, int i10, SdtSDContactanos_Level_DetailSdt[] sdtSDContactanos_Level_DetailSdtArr) {
        this.f20677p = str;
        this.f20670i = b10;
        this.f20671j = i10;
        this.D = sdtSDContactanos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDContactanos_Level_DetailSdt[] sdtSDContactanos_Level_DetailSdtArr = {new SdtSDContactanos_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("gxid")), sdtSDContactanos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDContactanos_Level_Detail", null);
        SdtSDContactanos_Level_DetailSdt sdtSDContactanos_Level_DetailSdt = sdtSDContactanos_Level_DetailSdtArr[0];
        if (sdtSDContactanos_Level_DetailSdt != null) {
            sdtSDContactanos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.J;
        h();
        g();
    }

    public void j(String str, byte b10, int i10, SdtSDContactanos_Level_DetailSdt[] sdtSDContactanos_Level_DetailSdtArr) {
        k(str, b10, i10, sdtSDContactanos_Level_DetailSdtArr);
    }

    public void l() {
        this.J = new SdtSDContactanos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20674m = "";
        this.E = b2.a.f5233a.k();
        this.f20678q = "";
        this.f20679r = "";
        this.G = new SdtSDTContacto(this.f28598a, this.f28599b);
        this.H = new SdtSDTContacto(this.f28598a, this.f28599b);
        this.I = new SdtSDTContacto[1];
        this.F = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20680s = "";
        this.f20686y = "";
        this.f20681t = "";
        this.f20673l = h2.k.f28513a;
        this.f20682u = "";
        this.f20683v = "";
        this.f20687z = "";
        this.f20684w = "";
        this.f20685x = "";
        this.f20675n = "";
        this.f20676o = "";
        this.f20676o = d0.time();
        this.f20675n = "SDContactanos";
        this.f20676o = d0.time();
        this.f20675n = "SDContactanos";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20671j, 8, 0);
        this.f20674m = str;
        if (d0.strcmp(this.E.b(str), "") == 0) {
            this.f20678q = this.f20677p;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20679r);
            sb2.append(d0.strcmp(this.f20679r, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f20679r = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f20679r);
            sb3.append(d0.strcmp(this.f20679r, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f20679r = sb3.toString();
            this.H = this.G;
            b2.h m10 = b2.a.f5233a.m();
            this.A = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f20670i, 1, 0)));
            this.A.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(""));
            this.I[0] = this.H;
            b2.h c10 = b2.a.f5233a.c("dpcontactoapp", this.A);
            this.B = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.C = dVar;
                if (dVar != null) {
                    if (this.H == null) {
                        this.H = new SdtSDTContacto(this.f28598a, this.f28599b);
                    }
                    this.H.entitytosdt(this.C);
                }
            }
            this.G = this.H;
            this.E.c(this.f20674m + "gxvar_Formatoseleccionado", this.f20678q);
            this.E.setObject(this.f20674m + "gxvar_Sdtcontacto", this.G);
            this.E.c(this.f20674m, "true");
        } else {
            this.f20678q = this.E.b(this.f20674m + "gxvar_Formatoseleccionado");
            this.G = (SdtSDTContacto) this.E.getObject(this.f20674m + "gxvar_Sdtcontacto");
        }
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtsugerenciabusqueda(this.F);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Totalarticulos(this.f20672k);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Sucursalnombre(this.f20680s);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion(this.f20686y);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Flechaseleccion_gxi(this.f20681t);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Importetotal(this.f20673l);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Titulo(this.f20682u);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Campobusqueda(this.f20683v);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson(this.f20687z);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Alwayson_gxi(this.f20684w);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Menuseccion(this.f20685x);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Formatoseleccionado(this.f20678q);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Pgmname(this.f20675n);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Time(this.f20676o);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Sdtcontacto(this.G);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Smartdevicetype(this.f20670i);
        this.J.setgxTv_SdtSDContactanos_Level_DetailSdt_Gxdynprop("[ " + this.f20679r + " ]");
        this.f20679r = "";
        i();
    }
}
