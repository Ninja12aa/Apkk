package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdeliminarcuenta_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private b2.h D;
    private b2.h E;
    private b2.d F;
    private SdtSDEliminarCuenta_Level_DetailSdt[] G;
    private b2.b H;
    private h2.p I;
    private SdtSDTContacto J;
    private SdtSDTContacto K;
    private SdtSDTContacto[] L;
    private SdtSDEliminarCuenta_Level_DetailSdt M;

    /* renamed from: i, reason: collision with root package name */
    private byte f21055i;

    /* renamed from: j, reason: collision with root package name */
    private int f21056j;

    /* renamed from: k, reason: collision with root package name */
    private int f21057k;

    /* renamed from: l, reason: collision with root package name */
    private BigDecimal f21058l;

    /* renamed from: m, reason: collision with root package name */
    private String f21059m;

    /* renamed from: n, reason: collision with root package name */
    private String f21060n;

    /* renamed from: o, reason: collision with root package name */
    private String f21061o;

    /* renamed from: p, reason: collision with root package name */
    private String f21062p;

    /* renamed from: q, reason: collision with root package name */
    private String f21063q;

    /* renamed from: r, reason: collision with root package name */
    private String f21064r;

    /* renamed from: s, reason: collision with root package name */
    private String f21065s;

    /* renamed from: t, reason: collision with root package name */
    private String f21066t;

    /* renamed from: u, reason: collision with root package name */
    private String f21067u;

    /* renamed from: v, reason: collision with root package name */
    private String f21068v;

    /* renamed from: w, reason: collision with root package name */
    private String f21069w;

    /* renamed from: x, reason: collision with root package name */
    private String f21070x;

    /* renamed from: y, reason: collision with root package name */
    private String f21071y;

    /* renamed from: z, reason: collision with root package name */
    private String f21072z;

    public sdeliminarcuenta_level_detail(int i10) {
        super(i10, new u0(sdeliminarcuenta_level_detail.class), "");
    }

    private void k(String str, byte b10, int i10, SdtSDEliminarCuenta_Level_DetailSdt[] sdtSDEliminarCuenta_Level_DetailSdtArr) {
        this.f21063q = str;
        this.f21055i = b10;
        this.f21056j = i10;
        this.G = sdtSDEliminarCuenta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDEliminarCuenta_Level_DetailSdt[] sdtSDEliminarCuenta_Level_DetailSdtArr = {new SdtSDEliminarCuenta_Level_DetailSdt()};
        j(hVar.k("FormatoSel"), (byte) d0.lval(hVar.k("SmartDeviceType")), (int) d0.lval(hVar.k("gxid")), sdtSDEliminarCuenta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDEliminarCuenta_Level_Detail", null);
        SdtSDEliminarCuenta_Level_DetailSdt sdtSDEliminarCuenta_Level_DetailSdt = sdtSDEliminarCuenta_Level_DetailSdtArr[0];
        if (sdtSDEliminarCuenta_Level_DetailSdt != null) {
            sdtSDEliminarCuenta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.G[0] = this.M;
        h();
        g();
    }

    public void j(String str, byte b10, int i10, SdtSDEliminarCuenta_Level_DetailSdt[] sdtSDEliminarCuenta_Level_DetailSdtArr) {
        k(str, b10, i10, sdtSDEliminarCuenta_Level_DetailSdtArr);
    }

    public void l() {
        this.M = new SdtSDEliminarCuenta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21059m = "";
        this.H = b2.a.f5233a.k();
        this.f21064r = "";
        this.f21065s = "";
        this.J = new SdtSDTContacto(this.f28598a, this.f28599b);
        this.K = new SdtSDTContacto(this.f28598a, this.f28599b);
        this.L = new SdtSDTContacto[1];
        this.I = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21066t = "";
        this.B = "";
        this.f21067u = "";
        this.f21058l = h2.k.f28513a;
        this.f21068v = "";
        this.f21062p = "";
        this.f21069w = "";
        this.C = "";
        this.f21070x = "";
        this.f21071y = "";
        this.f21072z = "";
        this.A = "";
        this.f21060n = "";
        this.f21061o = "";
        this.f21061o = d0.time();
        this.f21060n = "SDEliminarCuenta";
        this.f21061o = d0.time();
        this.f21060n = "SDEliminarCuenta";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21056j, 8, 0);
        this.f21059m = str;
        if (d0.strcmp(this.H.b(str), "") == 0) {
            this.f21064r = this.f21063q;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f21065s);
            sb2.append(d0.strcmp(this.f21065s, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f21065s = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f21065s);
            sb3.append(d0.strcmp(this.f21065s, "") == 0 ? "" : ", ");
            sb3.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f21065s = sb3.toString();
            this.K = this.J;
            b2.h m10 = b2.a.f5233a.m();
            this.D = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f21055i, 1, 0)));
            this.D.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(""));
            this.L[0] = this.K;
            b2.h c10 = b2.a.f5233a.c("dpcontactoapp", this.D);
            this.E = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.F = dVar;
                if (dVar != null) {
                    if (this.K == null) {
                        this.K = new SdtSDTContacto(this.f28598a, this.f28599b);
                    }
                    this.K.entitytosdt(this.F);
                }
            }
            this.J = this.K;
            this.H.c(this.f21059m + "gxvar_Formatoseleccionado", this.f21064r);
            this.H.c(this.f21059m, "true");
        } else {
            this.f21064r = this.H.b(this.f21059m + "gxvar_Formatoseleccionado");
        }
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sdtsugerenciabusqueda(this.I);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Totalarticulos(this.f21057k);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Sucursalnombre(this.f21066t);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion(this.B);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Flechaseleccion_gxi(this.f21067u);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Importetotal(this.f21058l);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Titulo(this.f21068v);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Motivobaja(this.f21062p);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Campobusqueda(this.f21069w);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo(this.C);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Logo_gxi(this.f21070x);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Monederocodigo(this.f21071y);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Descripcionmensaje(this.f21072z);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Menuseccion(this.A);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Formatoseleccionado(this.f21064r);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Pgmname(this.f21060n);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Time(this.f21061o);
        this.M.setgxTv_SdtSDEliminarCuenta_Level_DetailSdt_Gxdynprop("[ " + this.f21065s + " ]");
        this.f21065s = "";
        i();
    }
}
