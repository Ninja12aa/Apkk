package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sd_mone_abonarticket_level_detail extends y implements b2.g {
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
    private b2.h N;
    private b2.h O;
    private b2.d P;
    private SdtSD_Mone_AbonarTicket_Level_DetailSdt[] Q;
    private b2.b R;
    private h2.p S;
    private SdtSDT_Mone_Saldo_Header T;
    private SdtSDT_Mone_Saldo_Header[] U;
    private SdtSD_Mone_AbonarTicket_Level_DetailSdt V;

    /* renamed from: i, reason: collision with root package name */
    private int f19954i;

    /* renamed from: j, reason: collision with root package name */
    private int f19955j;

    /* renamed from: k, reason: collision with root package name */
    private int f19956k;

    /* renamed from: l, reason: collision with root package name */
    private long f19957l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f19958m;

    /* renamed from: n, reason: collision with root package name */
    private String f19959n;

    /* renamed from: o, reason: collision with root package name */
    private String f19960o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f19961p;

    /* renamed from: q, reason: collision with root package name */
    private String f19962q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f19963r;

    /* renamed from: s, reason: collision with root package name */
    private boolean[] f19964s;

    /* renamed from: t, reason: collision with root package name */
    private String f19965t;

    /* renamed from: u, reason: collision with root package name */
    private String f19966u;

    /* renamed from: v, reason: collision with root package name */
    private String f19967v;

    /* renamed from: w, reason: collision with root package name */
    private String f19968w;

    /* renamed from: x, reason: collision with root package name */
    private String f19969x;

    /* renamed from: y, reason: collision with root package name */
    private String f19970y;

    /* renamed from: z, reason: collision with root package name */
    private String f19971z;

    public sd_mone_abonarticket_level_detail(int i10) {
        super(i10, new u0(sd_mone_abonarticket_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, long j10, int i10, SdtSD_Mone_AbonarTicket_Level_DetailSdt[] sdtSD_Mone_AbonarTicket_Level_DetailSdtArr) {
        this.f19965t = str;
        this.f19966u = str2;
        this.f19967v = str3;
        this.f19957l = j10;
        this.f19954i = i10;
        this.Q = sdtSD_Mone_AbonarTicket_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_AbonarTicket_Level_DetailSdt[] sdtSD_Mone_AbonarTicket_Level_DetailSdtArr = {new SdtSD_Mone_AbonarTicket_Level_DetailSdt()};
        j(hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_AbonarTicket_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_AbonarTicket_Level_Detail", null);
        SdtSD_Mone_AbonarTicket_Level_DetailSdt sdtSD_Mone_AbonarTicket_Level_DetailSdt = sdtSD_Mone_AbonarTicket_Level_DetailSdtArr[0];
        if (sdtSD_Mone_AbonarTicket_Level_DetailSdt != null) {
            sdtSD_Mone_AbonarTicket_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.Q[0] = this.V;
        h();
        g();
    }

    public void j(String str, String str2, String str3, long j10, int i10, SdtSD_Mone_AbonarTicket_Level_DetailSdt[] sdtSD_Mone_AbonarTicket_Level_DetailSdtArr) {
        k(str, str2, str3, j10, i10, sdtSD_Mone_AbonarTicket_Level_DetailSdtArr);
    }

    public void l() {
        this.V = new SdtSD_Mone_AbonarTicket_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f19959n = "";
        this.R = b2.a.f5233a.k();
        this.f19968w = "";
        this.f19969x = "";
        this.f19970y = "";
        this.f19960o = "";
        this.f19971z = "";
        this.T = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
        this.U = new SdtSDT_Mone_Saldo_Header[1];
        this.A = "";
        this.f19961p = new String[1];
        this.f19964s = new boolean[1];
        this.S = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.B = "";
        this.K = "";
        this.C = "";
        this.f19958m = h2.k.f28513a;
        this.D = "";
        this.L = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.M = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f19962q = "SD_Mone_AbonarTicket";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f19954i, 8, 0);
        this.f19959n = str;
        if (d0.strcmp(this.R.b(str), "") == 0) {
            this.R.c(this.f19959n + "gxvar_Clientenombre", this.f19968w);
            this.R.c(this.f19959n + "gxvar_Promocion", this.f19969x);
            this.R.c(this.f19959n, "true");
        } else {
            this.f19968w = this.R.b(this.f19959n + "gxvar_Clientenombre");
            this.f19969x = this.R.b(this.f19959n + "gxvar_Promocion");
        }
        String str2 = this.f19970y;
        this.f19960o = str2;
        this.f19961p[0] = str2;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f19961p);
        String str3 = this.f19961p[0];
        this.f19960o = str3;
        this.f19970y = str3;
        b2.h m10 = b2.a.f5233a.m();
        this.N = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19967v));
        this.N.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19970y));
        this.N.b("2", d0.trim("DSP"));
        this.N.b("3", d0.trim(d0.str(this.f19957l, 10, 0)));
        this.N.b("4", d0.trim(this.f19965t));
        this.N.b("5", d0.trim(this.f19966u));
        this.N.b("6", d0.trim(this.f19971z));
        this.U[0] = this.T;
        this.f19961p[0] = this.A;
        this.f19964s[0] = this.f19963r;
        b2.h c10 = b2.a.f5233a.c("get_mone_abonarticketv2", this.N);
        this.O = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.P = dVar;
            if (dVar != null) {
                if (this.T == null) {
                    this.T = new SdtSDT_Mone_Saldo_Header(this.f28598a, this.f28599b);
                }
                this.T.entitytosdt(this.P);
            }
            this.A = this.O.k("2");
            this.f19963r = d0.boolval(this.O.k("3"));
        }
        this.f19968w = this.T.getgxTv_SdtSDT_Mone_Saldo_Header_Clientenombre();
        this.f19969x = this.T.getgxTv_SdtSDT_Mone_Saldo_Header_Promocion();
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sdtsugerenciabusqueda(this.S);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Totalarticulos(this.f19955j);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sucursalnombre(this.B);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion(this.K);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion_gxi(this.C);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Importetotal(this.f19958m);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Titulo(this.D);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket(this.L);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket_gxi(this.E);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clientenombre(this.f19968w);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Promocion(this.f19969x);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentamonedero(this.f19965t);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Ticket1(this.f19971z);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Campobusqueda(this.F);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Descripcionmensaje(this.G);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson(this.M);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson_gxi(this.H);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Timercarrito(this.f19956k);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Menuseccion(this.I);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Formatoseleccionado(this.J);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clienteid(this.f19957l);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Pgmname(this.f19962q);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Autbinw(this.f19967v);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Tokenrestric(this.f19970y);
        this.V.setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentaemail(this.f19966u);
        this.R.c(this.f19959n + "gxvar_Clientenombre", this.f19968w);
        this.R.c(this.f19959n + "gxvar_Promocion", this.f19969x);
        i();
    }
}
