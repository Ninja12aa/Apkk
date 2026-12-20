package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_monederotrasferirtimbres_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt[] I;
    private b2.b J;
    private h2.p K;
    private h2.p L;
    private h2.p[] M;
    private h2.p N;
    private SdtsdtListaSeleccion_sdtListaSeleccionItem O;
    private Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt P;

    /* renamed from: i, reason: collision with root package name */
    private short f20277i;

    /* renamed from: j, reason: collision with root package name */
    private int f20278j;

    /* renamed from: k, reason: collision with root package name */
    private int f20279k;

    /* renamed from: l, reason: collision with root package name */
    private int f20280l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f20281m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f20282n;

    /* renamed from: o, reason: collision with root package name */
    private String f20283o;

    /* renamed from: p, reason: collision with root package name */
    private String f20284p;

    /* renamed from: q, reason: collision with root package name */
    private String f20285q;

    /* renamed from: r, reason: collision with root package name */
    private String f20286r;

    /* renamed from: s, reason: collision with root package name */
    private String f20287s;

    /* renamed from: t, reason: collision with root package name */
    private String f20288t;

    /* renamed from: u, reason: collision with root package name */
    private String f20289u;

    /* renamed from: v, reason: collision with root package name */
    private String f20290v;

    /* renamed from: w, reason: collision with root package name */
    private String f20291w;

    /* renamed from: x, reason: collision with root package name */
    private String f20292x;

    /* renamed from: y, reason: collision with root package name */
    private String f20293y;

    /* renamed from: z, reason: collision with root package name */
    private String f20294z;

    public sd_monederotrasferirtimbres_level_detail(int i10) {
        super(i10, new u0(sd_monederotrasferirtimbres_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt[] sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr) {
        this.f20286r = str;
        this.f20287s = str2;
        this.f20278j = i10;
        this.I = sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt[] sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr = {new Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt()};
        j(hVar.k("FormatoSeleccionado"), hVar.k("WallestJSON"), (int) d0.lval(hVar.k("gxid")), sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sd_MonederoTrasferirTimbres_Level_Detail", null);
        Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt sdtsd_MonederoTrasferirTimbres_Level_DetailSdt = sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr[0];
        if (sdtsd_MonederoTrasferirTimbres_Level_DetailSdt != null) {
            sdtsd_MonederoTrasferirTimbres_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.I[0] = this.P;
        h();
        g();
    }

    public void j(String str, String str2, int i10, Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt[] sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr) {
        k(str, str2, i10, sdtsd_MonederoTrasferirTimbres_Level_DetailSdtArr);
    }

    public void l() {
        this.P = new Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20283o = "";
        this.J = b2.a.f5233a.k();
        this.K = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f20288t = "";
        this.f20289u = "";
        this.L = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.M = new h2.p[1];
        this.O = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
        this.f20290v = "";
        this.N = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f20291w = "";
        this.F = "";
        this.f20292x = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f20281m = bigDecimal;
        this.f20293y = "";
        this.G = "";
        this.f20294z = "";
        this.A = "";
        this.B = "";
        this.f20282n = bigDecimal;
        this.C = "";
        this.H = "";
        this.D = "";
        this.E = "";
        this.f20284p = "";
        this.f20285q = "sd_MonederoTrasferirTimbres";
        this.f20284p = d0.time();
        this.f20285q = "sd_MonederoTrasferirTimbres";
        this.f20284p = d0.time();
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f20278j, 8, 0);
        this.f20283o = str;
        if (d0.strcmp(this.J.b(str), "") == 0) {
            this.J.setObject(this.f20283o + "gxvar_Sdtlistaseleccion", this.K);
            this.J.c(this.f20283o + "gxvar_Monederos", this.f20288t);
            this.J.c(this.f20283o + "gxvar_Auxmonederos", this.f20289u);
            this.J.c(this.f20283o, "true");
        } else {
            this.f20288t = this.J.b(this.f20283o + "gxvar_Monederos");
            this.f20289u = this.J.b(this.f20283o + "gxvar_Auxmonederos");
            this.K = (h2.p) this.J.getObject(this.f20283o + "gxvar_Sdtlistaseleccion");
        }
        h2.p pVar = this.K;
        this.L = pVar;
        this.M[0] = pVar;
        new listamonederoscliente(this.f28598a, this.f28599b).j(this.f20287s, this.M);
        h2.p pVar2 = this.M[0];
        this.L = pVar2;
        this.K = pVar2;
        this.f20277i = (short) 1;
        this.f20279k = 1;
        while (true) {
            if (this.f20279k > this.K.size()) {
                break;
            }
            SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = (SdtsdtListaSeleccion_sdtListaSeleccionItem) this.K.elementAt(this.f20279k - 1);
            this.O = sdtsdtListaSeleccion_sdtListaSeleccionItem;
            if (this.f20277i == 1) {
                this.f20289u = sdtsdtListaSeleccion_sdtListaSeleccionItem.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador();
            }
            if (d0.strcmp(this.O.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0) {
                this.f20288t = this.O.getgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador();
                break;
            } else {
                this.f20277i = (short) (this.f20277i + 1);
                this.f20279k++;
            }
        }
        if (d0.strcmp("", this.f20288t) == 0) {
            this.f20288t = this.f20289u;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f20290v);
        sb2.append(d0.strcmp(this.f20290v, "") == 0 ? "" : ", ");
        sb2.append("[\"Componentmenulateral\",\"Object\",\"sd:sdmenulateral?");
        sb2.append(d0.URLEncode(d0.rtrim(this.f20286r)));
        sb2.append("\"]");
        this.f20290v = sb2.toString();
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtsugerenciabusqueda(this.N);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sdtlistaseleccion(this.K);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Totalarticulos(this.f20280l);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Sucursalnombre(this.f20291w);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion(this.F);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Flechaseleccion_gxi(this.f20292x);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Importetotal(this.f20281m);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Titulo(this.f20293y);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres(this.G);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Imagetimbres_gxi(this.f20294z);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederos(this.f20288t);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Monederosdestino(this.A);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Simbolopesos(this.B);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Cantidad(this.f20282n);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Campobusqueda(this.C);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson(this.H);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Alwayson_gxi(this.D);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Menuseccion(this.E);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Formatoseleccionado(this.f20286r);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Time(this.f20284p);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Pgmname(this.f20285q);
        this.P.setgxTv_Sdtsd_MonederoTrasferirTimbres_Level_DetailSdt_Gxdynprop("[ " + this.f20290v + " ]");
        this.f20290v = "";
        this.J.c(this.f20283o + "gxvar_Monederos", this.f20288t);
        this.J.c(this.f20283o + "gxvar_Auxmonederos", this.f20289u);
        this.J.setObject(this.f20283o + "gxvar_Sdtlistaseleccion", this.K);
        i();
    }
}
