package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;

/* loaded from: classes3.dex */
public final class sdregistrobiov2_level_detail extends y implements b2.g {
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
    private String f22035a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22036b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22037c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f22038d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f22039e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f22040f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f22041g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f22042h0;

    /* renamed from: i, reason: collision with root package name */
    private short f22043i;

    /* renamed from: i0, reason: collision with root package name */
    private String f22044i0;

    /* renamed from: j, reason: collision with root package name */
    private int f22045j;

    /* renamed from: j0, reason: collision with root package name */
    private String f22046j0;

    /* renamed from: k, reason: collision with root package name */
    private int f22047k;

    /* renamed from: k0, reason: collision with root package name */
    private String f22048k0;

    /* renamed from: l, reason: collision with root package name */
    private long f22049l;

    /* renamed from: l0, reason: collision with root package name */
    private String f22050l0;

    /* renamed from: m, reason: collision with root package name */
    private BigDecimal f22051m;

    /* renamed from: m0, reason: collision with root package name */
    private String f22052m0;

    /* renamed from: n, reason: collision with root package name */
    private String f22053n;

    /* renamed from: n0, reason: collision with root package name */
    private String f22054n0;

    /* renamed from: o, reason: collision with root package name */
    private String[] f22055o;

    /* renamed from: o0, reason: collision with root package name */
    private String f22056o0;

    /* renamed from: p, reason: collision with root package name */
    private Date f22057p;

    /* renamed from: p0, reason: collision with root package name */
    private String f22058p0;

    /* renamed from: q, reason: collision with root package name */
    private String f22059q;

    /* renamed from: q0, reason: collision with root package name */
    private String f22060q0;

    /* renamed from: r, reason: collision with root package name */
    private String f22061r;

    /* renamed from: r0, reason: collision with root package name */
    private String f22062r0;

    /* renamed from: s, reason: collision with root package name */
    private String f22063s;

    /* renamed from: s0, reason: collision with root package name */
    private b2.h f22064s0;

    /* renamed from: t, reason: collision with root package name */
    private String f22065t;

    /* renamed from: t0, reason: collision with root package name */
    private b2.h f22066t0;

    /* renamed from: u, reason: collision with root package name */
    private String f22067u;

    /* renamed from: u0, reason: collision with root package name */
    private SdtSDRegistroBioV2_Level_DetailSdt[] f22068u0;

    /* renamed from: v, reason: collision with root package name */
    private String f22069v;

    /* renamed from: v0, reason: collision with root package name */
    private b2.b f22070v0;

    /* renamed from: w, reason: collision with root package name */
    private String f22071w;

    /* renamed from: w0, reason: collision with root package name */
    private h2.p f22072w0;

    /* renamed from: x, reason: collision with root package name */
    private String f22073x;

    /* renamed from: x0, reason: collision with root package name */
    private SdtSDRegistroBioV2_Level_DetailSdt f22074x0;

    /* renamed from: y, reason: collision with root package name */
    private String f22075y;

    /* renamed from: z, reason: collision with root package name */
    private String f22076z;

    public sdregistrobiov2_level_detail(int i10) {
        super(i10, new u0(sdregistrobiov2_level_detail.class), "");
    }

    private void k(String str, int i10, SdtSDRegistroBioV2_Level_DetailSdt[] sdtSDRegistroBioV2_Level_DetailSdtArr) {
        this.f22059q = str;
        this.f22045j = i10;
        this.f22068u0 = sdtSDRegistroBioV2_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDRegistroBioV2_Level_DetailSdt[] sdtSDRegistroBioV2_Level_DetailSdtArr = {new SdtSDRegistroBioV2_Level_DetailSdt()};
        j(hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDRegistroBioV2_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDRegistroBioV2_Level_Detail", null);
        SdtSDRegistroBioV2_Level_DetailSdt sdtSDRegistroBioV2_Level_DetailSdt = sdtSDRegistroBioV2_Level_DetailSdtArr[0];
        if (sdtSDRegistroBioV2_Level_DetailSdt != null) {
            sdtSDRegistroBioV2_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22068u0[0] = this.f22074x0;
        h();
        g();
    }

    public void j(String str, int i10, SdtSDRegistroBioV2_Level_DetailSdt[] sdtSDRegistroBioV2_Level_DetailSdtArr) {
        k(str, i10, sdtSDRegistroBioV2_Level_DetailSdtArr);
    }

    public void l() {
        this.f22074x0 = new SdtSDRegistroBioV2_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22053n = "";
        this.f22070v0 = b2.a.f5233a.k();
        this.f22061r = "";
        this.f22055o = new String[1];
        this.f22035a0 = "";
        this.f22063s = "";
        this.f22072w0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22065t = "";
        this.f22036b0 = "";
        this.f22067u = "";
        this.f22051m = h2.k.f28513a;
        this.f22069v = "";
        this.f22037c0 = "";
        this.f22071w = "";
        this.f22073x = "";
        this.f22038d0 = "";
        this.f22075y = "";
        this.f22039e0 = "";
        this.f22076z = "";
        this.A = "";
        this.f22040f0 = "";
        this.B = "";
        this.C = "";
        this.f22041g0 = "";
        this.D = "";
        this.f22042h0 = "";
        this.E = "";
        this.f22044i0 = "";
        this.F = "";
        this.f22046j0 = "";
        this.G = "";
        this.f22048k0 = "";
        this.H = "";
        this.I = "";
        this.f22050l0 = "";
        this.J = "";
        this.K = "";
        this.f22052m0 = "";
        this.L = "";
        this.f22054n0 = "";
        this.M = "";
        this.f22056o0 = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.f22058p0 = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.f22060q0 = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.f22062r0 = "";
        this.X = "";
        this.Y = "";
        this.f22057p = d0.nullDate();
        this.Z = "";
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f22045j, 8, 0);
        this.f22053n = str;
        if (d0.strcmp(this.f22070v0.b(str), "") == 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.f22064s0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
            this.f22064s0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
            this.f22055o[0] = this.f22061r;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.f22064s0);
            this.f22066t0 = c10;
            if (c10 != null) {
                this.f22061r = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            String str2 = this.f22061r;
            this.f22035a0 = str2;
            this.f22063s = h2.r.d(str2, this.f28599b.j());
            this.f22070v0.c(this.f22053n + "gxvar_Monederoayuimage", this.f22063s);
            this.f22070v0.c(this.f22053n + "gxvar_Formatoseleccionado", this.f22059q);
            this.f22070v0.c(this.f22053n, "true");
        } else {
            this.f22059q = this.f22070v0.b(this.f22053n + "gxvar_Formatoseleccionado");
            this.f22063s = this.f22070v0.b(this.f22053n + "gxvar_Monederoayuimage");
            this.f22035a0 = "";
        }
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sdtsugerenciabusqueda(this.f22072w0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Totalarticulos(this.f22047k);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sucursalnombre(this.f22065t);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Flechaseleccion(this.f22036b0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Flechaseleccion_gxi(this.f22067u);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Importetotal(this.f22051m);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Titulo(this.f22069v);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Logoimage(this.f22037c0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Logoimage_gxi(this.f22071w);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Nombre(this.f22073x);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Namecheck(this.f22038d0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Namecheck_gxi(this.f22075y);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Gendercheck(this.f22039e0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Gendercheck_gxi(this.f22076z);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Apellidos(this.A);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Lastnamecheck(this.f22040f0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Lastnamecheck_gxi(this.B);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Correo(this.C);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Emailcheck(this.f22041g0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Emailcheck_gxi(this.D);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Telefono(this.f22049l);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Phonecheck(this.f22042h0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Phonecheck_gxi(this.E);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchwallet(this.f22044i0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchwallet_gxi(this.F);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchwallet2(this.f22046j0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchwallet2_gxi(this.G);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sign_escaneo(this.f22048k0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sign_escaneo_gxi(this.H);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Monederotexto(this.I);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sign_calendario(this.f22050l0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Sign_calendario_gxi(this.J);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Fechanacimiento(this.K);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Imgbio(this.f22052m0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Imgbio_gxi(this.L);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Biooption(this.f22054n0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Biooption_gxi(this.M);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Imgkey(this.f22056o0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Imgkey_gxi(this.N);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Contrasena(this.O);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Valcontrasena(this.P);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Credencialinapam(this.Q);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchimage(this.f22058p0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Switchimage_gxi(this.R);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Aceptarterminos(this.f22043i);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Msgv(this.S);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Campobusqueda(this.T);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Monederoayuimage(this.f22035a0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Monederoayuimage_gxi(this.f22063s);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Titulologo(this.f22060q0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Titulologo_gxi(this.U);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Descripcionmensaje(this.V);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Nip(this.W);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Logo(this.f22062r0);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Logo_gxi(this.X);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Monederocodigo(this.Y);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Date(this.f22057p);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Menuseccion(this.Z);
        this.f22074x0.setgxTv_SdtSDRegistroBioV2_Level_DetailSdt_Formatoseleccionado(this.f22059q);
        this.f22070v0.c(this.f22053n + "gxvar_Formatoseleccionado", this.f22059q);
        i();
    }
}
