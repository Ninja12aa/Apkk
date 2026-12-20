package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdplantillaregistroc_level_detail extends y implements b2.g {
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
    private b2.h T;
    private b2.h U;
    private SdtSDPlantillaRegistroC_Level_DetailSdt[] V;
    private b2.b W;
    private h2.p X;
    private SdtSDPlantillaRegistroC_Level_DetailSdt Y;

    /* renamed from: i, reason: collision with root package name */
    private short f21698i;

    /* renamed from: j, reason: collision with root package name */
    private int f21699j;

    /* renamed from: k, reason: collision with root package name */
    private int f21700k;

    /* renamed from: l, reason: collision with root package name */
    private long f21701l;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f21702m;

    /* renamed from: n, reason: collision with root package name */
    private String f21703n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f21704o;

    /* renamed from: p, reason: collision with root package name */
    private String f21705p;

    /* renamed from: q, reason: collision with root package name */
    private Date f21706q;

    /* renamed from: r, reason: collision with root package name */
    private String f21707r;

    /* renamed from: s, reason: collision with root package name */
    private String f21708s;

    /* renamed from: t, reason: collision with root package name */
    private String f21709t;

    /* renamed from: u, reason: collision with root package name */
    private String f21710u;

    /* renamed from: v, reason: collision with root package name */
    private String f21711v;

    /* renamed from: w, reason: collision with root package name */
    private String f21712w;

    /* renamed from: x, reason: collision with root package name */
    private String f21713x;

    /* renamed from: y, reason: collision with root package name */
    private String f21714y;

    /* renamed from: z, reason: collision with root package name */
    private String f21715z;

    public sdplantillaregistroc_level_detail(int i10) {
        super(i10, new u0(sdplantillaregistroc_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDPlantillaRegistroC_Level_DetailSdt[] sdtSDPlantillaRegistroC_Level_DetailSdtArr) {
        this.f21707r = str;
        this.f21699j = i10;
        this.V = sdtSDPlantillaRegistroC_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDPlantillaRegistroC_Level_DetailSdt[] sdtSDPlantillaRegistroC_Level_DetailSdtArr = {new SdtSDPlantillaRegistroC_Level_DetailSdt()};
        j(hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDPlantillaRegistroC_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDPlantillaRegistroC_Level_Detail", null);
        SdtSDPlantillaRegistroC_Level_DetailSdt sdtSDPlantillaRegistroC_Level_DetailSdt = sdtSDPlantillaRegistroC_Level_DetailSdtArr[0];
        if (sdtSDPlantillaRegistroC_Level_DetailSdt != null) {
            sdtSDPlantillaRegistroC_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.V[0] = this.Y;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDPlantillaRegistroC_Level_DetailSdt[] sdtSDPlantillaRegistroC_Level_DetailSdtArr) {
        k(str, i10, sdtSDPlantillaRegistroC_Level_DetailSdtArr);
    }

    public void l() {
        this.Y = new SdtSDPlantillaRegistroC_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21703n = "";
        this.W = b2.a.f5233a.k();
        this.f21708s = "";
        this.f21704o = new String[1];
        this.N = "";
        this.f21709t = "";
        this.X = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f21710u = "";
        this.O = "";
        this.f21711v = "";
        this.f21702m = h2.k.f28513a;
        this.f21712w = "";
        this.P = "";
        this.f21713x = "";
        this.f21714y = "";
        this.f21715z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.f21706q = d0.nullDate();
        this.D = "";
        this.Q = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.R = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.S = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.f21705p = "SDPlantillaRegistroC";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21699j, 8, 0);
        this.f21703n = str;
        if (d0.strcmp(this.W.b(str), "") == 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.T = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
            this.T.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
            this.f21704o[0] = this.f21708s;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.T);
            this.U = c10;
            if (c10 != null) {
                this.f21708s = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            String str2 = this.f21708s;
            this.N = str2;
            this.f21709t = h2.r.d(str2, this.f28599b.j());
            this.W.c(this.f21703n + "gxvar_Monederoayuimage", this.f21709t);
            this.W.c(this.f21703n + "gxvar_Formatoseleccionado", this.f21707r);
            this.W.c(this.f21703n, "true");
        } else {
            this.f21707r = this.W.b(this.f21703n + "gxvar_Formatoseleccionado");
            this.f21709t = this.W.b(this.f21703n + "gxvar_Monederoayuimage");
            this.N = "";
        }
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Sdtsugerenciabusqueda(this.X);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Totalarticulos(this.f21700k);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Sucursalnombre(this.f21710u);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Flechaseleccion(this.O);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Flechaseleccion_gxi(this.f21711v);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Importetotal(this.f21702m);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Titulo(this.f21712w);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Logoimage(this.P);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Logoimage_gxi(this.f21713x);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Nombre(this.f21714y);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Telefono(this.f21701l);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Correo(this.f21715z);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Contrasena(this.A);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Valcontrasena(this.B);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Fechanacimiento(this.C);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Date(this.f21706q);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Monederotexto(this.D);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Switchimage(this.Q);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Switchimage_gxi(this.E);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Aceptarterminos(this.f21698i);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Msgv(this.F);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Campobusqueda(this.G);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Monederoayuimage(this.N);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Monederoayuimage_gxi(this.f21709t);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Titulologo(this.R);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Titulologo_gxi(this.H);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Descripcionmensaje(this.I);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Nip(this.J);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Logo(this.S);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Logo_gxi(this.K);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Monederocodigo(this.L);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Menuseccion(this.M);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Formatoseleccionado(this.f21707r);
        this.Y.setgxTv_SdtSDPlantillaRegistroC_Level_DetailSdt_Pgmname(this.f21705p);
        this.W.c(this.f21703n + "gxvar_Formatoseleccionado", this.f21707r);
        i();
    }
}
