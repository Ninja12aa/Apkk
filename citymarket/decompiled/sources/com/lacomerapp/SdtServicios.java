package com.lacomerapp;

import com.genexus.GxSilentTrnSdt;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtServicios extends GxSilentTrnSdt implements b2.f {
    private static HashMap V = new HashMap();
    protected short A;
    protected int B;
    protected int C;
    protected String D;
    protected String E;
    protected boolean F;
    protected boolean G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    protected String R;
    protected String S;
    protected String T;
    protected String U;

    /* renamed from: e, reason: collision with root package name */
    protected byte f15211e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f15212f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f15213g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f15214h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f15215i;

    /* renamed from: j, reason: collision with root package name */
    protected byte f15216j;

    /* renamed from: k, reason: collision with root package name */
    protected byte f15217k;

    /* renamed from: l, reason: collision with root package name */
    protected byte f15218l;

    /* renamed from: m, reason: collision with root package name */
    protected byte f15219m;

    /* renamed from: n, reason: collision with root package name */
    protected byte f15220n;

    /* renamed from: o, reason: collision with root package name */
    protected byte f15221o;

    /* renamed from: p, reason: collision with root package name */
    protected byte f15222p;

    /* renamed from: q, reason: collision with root package name */
    protected byte f15223q;

    /* renamed from: r, reason: collision with root package name */
    protected byte f15224r;

    /* renamed from: s, reason: collision with root package name */
    protected byte f15225s;

    /* renamed from: t, reason: collision with root package name */
    protected byte f15226t;

    /* renamed from: u, reason: collision with root package name */
    protected byte f15227u;

    /* renamed from: v, reason: collision with root package name */
    protected byte f15228v;

    /* renamed from: w, reason: collision with root package name */
    protected short f15229w;

    /* renamed from: x, reason: collision with root package name */
    protected short f15230x;

    /* renamed from: y, reason: collision with root package name */
    protected short f15231y;

    /* renamed from: z, reason: collision with root package name */
    protected short f15232z;

    public SdtServicios(int i10) {
        this(i10, new u0(SdtServicios.class));
    }

    @Override // b2.f
    public boolean a() {
        return p();
    }

    @Override // b2.f
    public void b(b2.d dVar) {
        q().d();
        sdttoentity(dVar);
    }

    @Override // b2.f
    public boolean c(b2.d dVar) {
        entitytosdt(dVar);
        n();
        sdttoentity(dVar);
        return p();
    }

    @Override // b2.f
    public s6.l d() {
        return q().a();
    }

    @Override // b2.f
    public boolean delete() {
        k();
        return p();
    }

    @Override // b2.f
    public String e() {
        return "Servicios";
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtServicios_Servicioid(dVar.k("ServicioId"));
        setgxTv_SdtServicios_Serviciodescripcion(dVar.k("ServicioDescripcion"));
        setgxTv_SdtServicios_Serviciohost(dVar.k("ServicioHost"));
        setgxTv_SdtServicios_Serviciobaseurl(dVar.k("ServicioBaseURL"));
        setgxTv_SdtServicios_Servicioport((int) d0.lval(dVar.k("ServicioPort")));
        setgxTv_SdtServicios_Serviciosecure((byte) d0.lval(dVar.k("ServicioSecure")));
        setgxTv_SdtServicios_Servicioname(dVar.k("ServicioName"));
        setgxTv_SdtServicios_Serviciotimeout((short) d0.lval(dVar.k("ServicioTimeOut")));
        setgxTv_SdtServicios_Servicioauthentication((byte) d0.lval(dVar.k("ServicioAuthentication")));
        setgxTv_SdtServicios_Servicioauthenticationmetod((byte) d0.lval(dVar.k("ServicioAuthenticationMetod")));
        setgxTv_SdtServicios_Servicioauthenticationuser(dVar.k("ServicioAuthenticationUser"));
        setgxTv_SdtServicios_Servicioauthenticationpassword(dVar.k("ServicioAuthenticationPassword"));
    }

    @Override // b2.f
    public boolean f(b2.d dVar) {
        x(dVar.k("ServicioId"));
        sdttoentity(dVar);
        return p();
    }

    @Override // com.genexus.GxSilentTrnSdt, com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) V.get(str);
    }

    public short getgxTv_SdtServicios_Initialized() {
        return this.f15230x;
    }

    public boolean getgxTv_SdtServicios_Initialized_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Mode() {
        return this.D;
    }

    public boolean getgxTv_SdtServicios_Mode_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Servicioauthentication() {
        return this.f15213g;
    }

    public boolean getgxTv_SdtServicios_Servicioauthentication_IsNull() {
        return this.f15225s == 1;
    }

    public byte getgxTv_SdtServicios_Servicioauthentication_N() {
        return this.f15225s;
    }

    public boolean getgxTv_SdtServicios_Servicioauthentication_N_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Servicioauthentication_Z() {
        return this.f15216j;
    }

    public boolean getgxTv_SdtServicios_Servicioauthentication_Z_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Servicioauthenticationmetod() {
        return this.f15214h;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationmetod_IsNull() {
        return this.f15226t == 1;
    }

    public byte getgxTv_SdtServicios_Servicioauthenticationmetod_N() {
        return this.f15226t;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationmetod_N_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Servicioauthenticationmetod_Z() {
        return this.f15217k;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationmetod_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioauthenticationpassword() {
        return this.N;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationpassword_IsNull() {
        return this.f15228v == 1;
    }

    public byte getgxTv_SdtServicios_Servicioauthenticationpassword_N() {
        return this.f15228v;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationpassword_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioauthenticationpassword_Z() {
        return this.U;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationpassword_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioauthenticationuser() {
        return this.M;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationuser_IsNull() {
        return this.f15227u == 1;
    }

    public byte getgxTv_SdtServicios_Servicioauthenticationuser_N() {
        return this.f15227u;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationuser_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioauthenticationuser_Z() {
        return this.T;
    }

    public boolean getgxTv_SdtServicios_Servicioauthenticationuser_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciobaseurl() {
        return this.K;
    }

    public boolean getgxTv_SdtServicios_Serviciobaseurl_IsNull() {
        return this.f15220n == 1;
    }

    public byte getgxTv_SdtServicios_Serviciobaseurl_N() {
        return this.f15220n;
    }

    public boolean getgxTv_SdtServicios_Serviciobaseurl_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciobaseurl_Z() {
        return this.R;
    }

    public boolean getgxTv_SdtServicios_Serviciobaseurl_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciodescripcion() {
        return this.I;
    }

    public boolean getgxTv_SdtServicios_Serviciodescripcion_IsNull() {
        return this.f15218l == 1;
    }

    public byte getgxTv_SdtServicios_Serviciodescripcion_N() {
        return this.f15218l;
    }

    public boolean getgxTv_SdtServicios_Serviciodescripcion_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciodescripcion_Z() {
        return this.P;
    }

    public boolean getgxTv_SdtServicios_Serviciodescripcion_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciohost() {
        return this.J;
    }

    public boolean getgxTv_SdtServicios_Serviciohost_IsNull() {
        return this.f15219m == 1;
    }

    public byte getgxTv_SdtServicios_Serviciohost_N() {
        return this.f15219m;
    }

    public boolean getgxTv_SdtServicios_Serviciohost_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Serviciohost_Z() {
        return this.Q;
    }

    public boolean getgxTv_SdtServicios_Serviciohost_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioid() {
        return this.H;
    }

    public String getgxTv_SdtServicios_Servicioid_Z() {
        return this.O;
    }

    public boolean getgxTv_SdtServicios_Servicioid_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioname() {
        return this.L;
    }

    public boolean getgxTv_SdtServicios_Servicioname_IsNull() {
        return this.f15223q == 1;
    }

    public byte getgxTv_SdtServicios_Servicioname_N() {
        return this.f15223q;
    }

    public boolean getgxTv_SdtServicios_Servicioname_N_IsNull() {
        return false;
    }

    public String getgxTv_SdtServicios_Servicioname_Z() {
        return this.S;
    }

    public boolean getgxTv_SdtServicios_Servicioname_Z_IsNull() {
        return false;
    }

    public int getgxTv_SdtServicios_Servicioport() {
        return this.B;
    }

    public boolean getgxTv_SdtServicios_Servicioport_IsNull() {
        return this.f15221o == 1;
    }

    public byte getgxTv_SdtServicios_Servicioport_N() {
        return this.f15221o;
    }

    public boolean getgxTv_SdtServicios_Servicioport_N_IsNull() {
        return false;
    }

    public int getgxTv_SdtServicios_Servicioport_Z() {
        return this.C;
    }

    public boolean getgxTv_SdtServicios_Servicioport_Z_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Serviciosecure() {
        return this.f15212f;
    }

    public boolean getgxTv_SdtServicios_Serviciosecure_IsNull() {
        return this.f15222p == 1;
    }

    public byte getgxTv_SdtServicios_Serviciosecure_N() {
        return this.f15222p;
    }

    public boolean getgxTv_SdtServicios_Serviciosecure_N_IsNull() {
        return false;
    }

    public byte getgxTv_SdtServicios_Serviciosecure_Z() {
        return this.f15215i;
    }

    public boolean getgxTv_SdtServicios_Serviciosecure_Z_IsNull() {
        return false;
    }

    public short getgxTv_SdtServicios_Serviciotimeout() {
        return this.f15229w;
    }

    public boolean getgxTv_SdtServicios_Serviciotimeout_IsNull() {
        return this.f15224r == 1;
    }

    public byte getgxTv_SdtServicios_Serviciotimeout_N() {
        return this.f15224r;
    }

    public boolean getgxTv_SdtServicios_Serviciotimeout_N_IsNull() {
        return false;
    }

    public short getgxTv_SdtServicios_Serviciotimeout_Z() {
        return this.f15231y;
    }

    public boolean getgxTv_SdtServicios_Serviciotimeout_Z_IsNull() {
        return false;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.G = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.GxSilentTrnSdt, com.genexus.xml.c
    public void initialize() {
        this.H = "";
        this.f15211e = (byte) 1;
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.D = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.E = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.G = false;
        this.E = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.A = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.E) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15232z = (short) 0;
                this.F = false;
                if (d0.strcmp2(jVar.h0(), "ServicioId")) {
                    this.H = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioDescripcion")) {
                    this.I = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHost")) {
                    this.J = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioBaseURL")) {
                    this.K = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioPort")) {
                    this.B = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioSecure")) {
                    this.f15212f = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioName")) {
                    this.L = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioTimeOut")) {
                    this.f15229w = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthentication")) {
                    this.f15213g = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationMetod")) {
                    this.f15214h = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationUser")) {
                    this.M = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationPassword")) {
                    this.N = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mode")) {
                    this.D = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Initialized")) {
                    this.f15230x = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioId_Z")) {
                    this.O = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioDescripcion_Z")) {
                    this.P = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHost_Z")) {
                    this.Q = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioBaseURL_Z")) {
                    this.R = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioPort_Z")) {
                    this.C = (int) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioSecure_Z")) {
                    this.f15215i = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioName_Z")) {
                    this.S = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioTimeOut_Z")) {
                    this.f15231y = (short) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthentication_Z")) {
                    this.f15216j = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationMetod_Z")) {
                    this.f15217k = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationUser_Z")) {
                    this.T = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationPassword_Z")) {
                    this.U = jVar.m0();
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioDescripcion_N")) {
                    this.f15218l = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHost_N")) {
                    this.f15219m = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioBaseURL_N")) {
                    this.f15220n = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioPort_N")) {
                    this.f15221o = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioSecure_N")) {
                    this.f15222p = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioName_N")) {
                    this.f15223q = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioTimeOut_N")) {
                    this.f15224r = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthentication_N")) {
                    this.f15225s = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationMetod_N")) {
                    this.f15226t = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationUser_N")) {
                    this.f15227u = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationPassword_N")) {
                    this.f15228v = (byte) getnumericvalue(jVar.m0());
                    this.F = true;
                    if (t02 > 0) {
                        this.f15232z = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.F) {
                    this.f15232z = (short) 1;
                    t02 = jVar.t0();
                }
                this.A = (short) (this.A + 1);
                if (this.f15232z == 0 || this.G) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.E);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.A * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ServicioId", d0.trim(this.H));
        dVar.b("ServicioDescripcion", d0.trim(this.I));
        dVar.b("ServicioHost", d0.trim(this.J));
        dVar.b("ServicioBaseURL", d0.trim(this.K));
        dVar.b("ServicioPort", d0.trim(d0.str(this.B, 5, 0)));
        dVar.b("ServicioSecure", d0.trim(d0.str(this.f15212f, 1, 0)));
        dVar.b("ServicioName", d0.trim(this.L));
        dVar.b("ServicioTimeOut", d0.trim(d0.str(this.f15229w, 4, 0)));
        dVar.b("ServicioAuthentication", d0.trim(d0.str(this.f15213g, 1, 0)));
        dVar.b("ServicioAuthenticationMetod", d0.trim(d0.str(this.f15214h, 1, 0)));
        dVar.b("ServicioAuthenticationUser", d0.trim(this.M));
        dVar.b("ServicioAuthenticationPassword", d0.trim(this.N));
    }

    public void setgxTv_SdtServicios_Initialized(short s10) {
        this.f15211e = (byte) 0;
        o("Initialized");
        this.f15230x = s10;
    }

    public void setgxTv_SdtServicios_Initialized_SetNull() {
        this.f15230x = (short) 0;
        o("Initialized");
    }

    public void setgxTv_SdtServicios_Mode(String str) {
        this.f15211e = (byte) 0;
        o("Mode");
        this.D = str;
    }

    public void setgxTv_SdtServicios_Mode_SetNull() {
        this.D = "";
        o("Mode");
    }

    public void setgxTv_SdtServicios_Servicioauthentication(byte b10) {
        this.f15225s = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioauthentication");
        this.f15213g = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthentication_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthentication_N");
        this.f15225s = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthentication_N_SetNull() {
        this.f15225s = (byte) 0;
        o("Servicioauthentication_N");
    }

    public void setgxTv_SdtServicios_Servicioauthentication_SetNull() {
        this.f15225s = (byte) 1;
        this.f15213g = (byte) 0;
        o("Servicioauthentication");
    }

    public void setgxTv_SdtServicios_Servicioauthentication_Z(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthentication_Z");
        this.f15216j = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthentication_Z_SetNull() {
        this.f15216j = (byte) 0;
        o("Servicioauthentication_Z");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod(byte b10) {
        this.f15226t = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioauthenticationmetod");
        this.f15214h = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationmetod_N");
        this.f15226t = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod_N_SetNull() {
        this.f15226t = (byte) 0;
        o("Servicioauthenticationmetod_N");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod_SetNull() {
        this.f15226t = (byte) 1;
        this.f15214h = (byte) 0;
        o("Servicioauthenticationmetod");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod_Z(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationmetod_Z");
        this.f15217k = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationmetod_Z_SetNull() {
        this.f15217k = (byte) 0;
        o("Servicioauthenticationmetod_Z");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword(String str) {
        this.f15228v = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioauthenticationpassword");
        this.N = str;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationpassword_N");
        this.f15228v = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword_N_SetNull() {
        this.f15228v = (byte) 0;
        o("Servicioauthenticationpassword_N");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword_SetNull() {
        this.f15228v = (byte) 1;
        this.N = "";
        o("Servicioauthenticationpassword");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword_Z(String str) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationpassword_Z");
        this.U = str;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationpassword_Z_SetNull() {
        this.U = "";
        o("Servicioauthenticationpassword_Z");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser(String str) {
        this.f15227u = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioauthenticationuser");
        this.M = str;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationuser_N");
        this.f15227u = b10;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser_N_SetNull() {
        this.f15227u = (byte) 0;
        o("Servicioauthenticationuser_N");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser_SetNull() {
        this.f15227u = (byte) 1;
        this.M = "";
        o("Servicioauthenticationuser");
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser_Z(String str) {
        this.f15211e = (byte) 0;
        o("Servicioauthenticationuser_Z");
        this.T = str;
    }

    public void setgxTv_SdtServicios_Servicioauthenticationuser_Z_SetNull() {
        this.T = "";
        o("Servicioauthenticationuser_Z");
    }

    public void setgxTv_SdtServicios_Serviciobaseurl(String str) {
        this.f15220n = (byte) 0;
        this.f15211e = (byte) 0;
        o("Serviciobaseurl");
        this.K = str;
    }

    public void setgxTv_SdtServicios_Serviciobaseurl_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciobaseurl_N");
        this.f15220n = b10;
    }

    public void setgxTv_SdtServicios_Serviciobaseurl_N_SetNull() {
        this.f15220n = (byte) 0;
        o("Serviciobaseurl_N");
    }

    public void setgxTv_SdtServicios_Serviciobaseurl_SetNull() {
        this.f15220n = (byte) 1;
        this.K = "";
        o("Serviciobaseurl");
    }

    public void setgxTv_SdtServicios_Serviciobaseurl_Z(String str) {
        this.f15211e = (byte) 0;
        o("Serviciobaseurl_Z");
        this.R = str;
    }

    public void setgxTv_SdtServicios_Serviciobaseurl_Z_SetNull() {
        this.R = "";
        o("Serviciobaseurl_Z");
    }

    public void setgxTv_SdtServicios_Serviciodescripcion(String str) {
        this.f15218l = (byte) 0;
        this.f15211e = (byte) 0;
        o("Serviciodescripcion");
        this.I = str;
    }

    public void setgxTv_SdtServicios_Serviciodescripcion_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciodescripcion_N");
        this.f15218l = b10;
    }

    public void setgxTv_SdtServicios_Serviciodescripcion_N_SetNull() {
        this.f15218l = (byte) 0;
        o("Serviciodescripcion_N");
    }

    public void setgxTv_SdtServicios_Serviciodescripcion_SetNull() {
        this.f15218l = (byte) 1;
        this.I = "";
        o("Serviciodescripcion");
    }

    public void setgxTv_SdtServicios_Serviciodescripcion_Z(String str) {
        this.f15211e = (byte) 0;
        o("Serviciodescripcion_Z");
        this.P = str;
    }

    public void setgxTv_SdtServicios_Serviciodescripcion_Z_SetNull() {
        this.P = "";
        o("Serviciodescripcion_Z");
    }

    public void setgxTv_SdtServicios_Serviciohost(String str) {
        this.f15219m = (byte) 0;
        this.f15211e = (byte) 0;
        o("Serviciohost");
        this.J = str;
    }

    public void setgxTv_SdtServicios_Serviciohost_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciohost_N");
        this.f15219m = b10;
    }

    public void setgxTv_SdtServicios_Serviciohost_N_SetNull() {
        this.f15219m = (byte) 0;
        o("Serviciohost_N");
    }

    public void setgxTv_SdtServicios_Serviciohost_SetNull() {
        this.f15219m = (byte) 1;
        this.J = "";
        o("Serviciohost");
    }

    public void setgxTv_SdtServicios_Serviciohost_Z(String str) {
        this.f15211e = (byte) 0;
        o("Serviciohost_Z");
        this.Q = str;
    }

    public void setgxTv_SdtServicios_Serviciohost_Z_SetNull() {
        this.Q = "";
        o("Serviciohost_Z");
    }

    public void setgxTv_SdtServicios_Servicioid(String str) {
        this.f15211e = (byte) 0;
        if (d0.strcmp(this.H, str) != 0) {
            this.D = "INS";
            setgxTv_SdtServicios_Servicioid_Z_SetNull();
            setgxTv_SdtServicios_Serviciodescripcion_Z_SetNull();
            setgxTv_SdtServicios_Serviciohost_Z_SetNull();
            setgxTv_SdtServicios_Serviciobaseurl_Z_SetNull();
            setgxTv_SdtServicios_Servicioport_Z_SetNull();
            setgxTv_SdtServicios_Serviciosecure_Z_SetNull();
            setgxTv_SdtServicios_Servicioname_Z_SetNull();
            setgxTv_SdtServicios_Serviciotimeout_Z_SetNull();
            setgxTv_SdtServicios_Servicioauthentication_Z_SetNull();
            setgxTv_SdtServicios_Servicioauthenticationmetod_Z_SetNull();
            setgxTv_SdtServicios_Servicioauthenticationuser_Z_SetNull();
            setgxTv_SdtServicios_Servicioauthenticationpassword_Z_SetNull();
        }
        o("Servicioid");
        this.H = str;
    }

    public void setgxTv_SdtServicios_Servicioid_Z(String str) {
        this.f15211e = (byte) 0;
        o("Servicioid_Z");
        this.O = str;
    }

    public void setgxTv_SdtServicios_Servicioid_Z_SetNull() {
        this.O = "";
        o("Servicioid_Z");
    }

    public void setgxTv_SdtServicios_Servicioname(String str) {
        this.f15223q = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioname");
        this.L = str;
    }

    public void setgxTv_SdtServicios_Servicioname_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioname_N");
        this.f15223q = b10;
    }

    public void setgxTv_SdtServicios_Servicioname_N_SetNull() {
        this.f15223q = (byte) 0;
        o("Servicioname_N");
    }

    public void setgxTv_SdtServicios_Servicioname_SetNull() {
        this.f15223q = (byte) 1;
        this.L = "";
        o("Servicioname");
    }

    public void setgxTv_SdtServicios_Servicioname_Z(String str) {
        this.f15211e = (byte) 0;
        o("Servicioname_Z");
        this.S = str;
    }

    public void setgxTv_SdtServicios_Servicioname_Z_SetNull() {
        this.S = "";
        o("Servicioname_Z");
    }

    public void setgxTv_SdtServicios_Servicioport(int i10) {
        this.f15221o = (byte) 0;
        this.f15211e = (byte) 0;
        o("Servicioport");
        this.B = i10;
    }

    public void setgxTv_SdtServicios_Servicioport_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Servicioport_N");
        this.f15221o = b10;
    }

    public void setgxTv_SdtServicios_Servicioport_N_SetNull() {
        this.f15221o = (byte) 0;
        o("Servicioport_N");
    }

    public void setgxTv_SdtServicios_Servicioport_SetNull() {
        this.f15221o = (byte) 1;
        this.B = 0;
        o("Servicioport");
    }

    public void setgxTv_SdtServicios_Servicioport_Z(int i10) {
        this.f15211e = (byte) 0;
        o("Servicioport_Z");
        this.C = i10;
    }

    public void setgxTv_SdtServicios_Servicioport_Z_SetNull() {
        this.C = 0;
        o("Servicioport_Z");
    }

    public void setgxTv_SdtServicios_Serviciosecure(byte b10) {
        this.f15222p = (byte) 0;
        this.f15211e = (byte) 0;
        o("Serviciosecure");
        this.f15212f = b10;
    }

    public void setgxTv_SdtServicios_Serviciosecure_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciosecure_N");
        this.f15222p = b10;
    }

    public void setgxTv_SdtServicios_Serviciosecure_N_SetNull() {
        this.f15222p = (byte) 0;
        o("Serviciosecure_N");
    }

    public void setgxTv_SdtServicios_Serviciosecure_SetNull() {
        this.f15222p = (byte) 1;
        this.f15212f = (byte) 0;
        o("Serviciosecure");
    }

    public void setgxTv_SdtServicios_Serviciosecure_Z(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciosecure_Z");
        this.f15215i = b10;
    }

    public void setgxTv_SdtServicios_Serviciosecure_Z_SetNull() {
        this.f15215i = (byte) 0;
        o("Serviciosecure_Z");
    }

    public void setgxTv_SdtServicios_Serviciotimeout(short s10) {
        this.f15224r = (byte) 0;
        this.f15211e = (byte) 0;
        o("Serviciotimeout");
        this.f15229w = s10;
    }

    public void setgxTv_SdtServicios_Serviciotimeout_N(byte b10) {
        this.f15211e = (byte) 0;
        o("Serviciotimeout_N");
        this.f15224r = b10;
    }

    public void setgxTv_SdtServicios_Serviciotimeout_N_SetNull() {
        this.f15224r = (byte) 0;
        o("Serviciotimeout_N");
    }

    public void setgxTv_SdtServicios_Serviciotimeout_SetNull() {
        this.f15224r = (byte) 1;
        this.f15229w = (short) 0;
        o("Serviciotimeout");
    }

    public void setgxTv_SdtServicios_Serviciotimeout_Z(short s10) {
        this.f15211e = (byte) 0;
        o("Serviciotimeout_Z");
        this.f15231y = s10;
    }

    public void setgxTv_SdtServicios_Serviciotimeout_Z_SetNull() {
        this.f15231y = (short) 0;
        o("Serviciotimeout_Z");
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Servicios";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("ServicioId", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioDescripcion", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioHost", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioBaseURL", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioPort", d0.trim(d0.str(this.B, 5, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioSecure", d0.trim(d0.str(this.f15212f, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioName", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioTimeOut", d0.trim(d0.str(this.f15229w, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthentication", d0.trim(d0.str(this.f15213g, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationMetod", d0.trim(d0.str(this.f15214h, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationUser", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationPassword", this.N);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (z10) {
            kVar.s("Mode", this.D);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("Initialized", d0.trim(d0.str(this.f15230x, 4, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioId_Z", this.O);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioDescripcion_Z", this.P);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioHost_Z", this.Q);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioBaseURL_Z", this.R);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioPort_Z", d0.trim(d0.str(this.C, 5, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioSecure_Z", d0.trim(d0.str(this.f15215i, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioName_Z", this.S);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioTimeOut_Z", d0.trim(d0.str(this.f15231y, 4, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthentication_Z", d0.trim(d0.str(this.f15216j, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationMetod_Z", d0.trim(d0.str(this.f15217k, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationUser_Z", this.T);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationPassword_Z", this.U);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioDescripcion_N", d0.trim(d0.str(this.f15218l, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioHost_N", d0.trim(d0.str(this.f15219m, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioBaseURL_N", d0.trim(d0.str(this.f15220n, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioPort_N", d0.trim(d0.str(this.f15221o, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioSecure_N", d0.trim(d0.str(this.f15222p, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioName_N", d0.trim(d0.str(this.f15223q, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioTimeOut_N", d0.trim(d0.str(this.f15224r, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthentication_N", d0.trim(d0.str(this.f15225s, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationMetod_N", d0.trim(d0.str(this.f15226t, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationUser_N", d0.trim(d0.str(this.f15227u, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ServicioAuthenticationPassword_N", d0.trim(d0.str(this.f15228v, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.t();
    }

    public void x(String str) {
        q().c(new Object[]{str});
    }

    public SdtServicios(int i10, u0 u0Var) {
        super(u0Var, "SdtServicios");
        initialize(i10);
    }

    public void initialize(int i10) {
        initialize();
        y6.e eVar = new y6.e(i10, this.context);
        eVar.F();
        eVar.n(this, (byte) 1);
        t(eVar);
        eVar.j("INS");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ServicioId", this.H, false, z11);
        AddObjectProperty("ServicioDescripcion", this.I, false, z11);
        AddObjectProperty("ServicioDescripcion_N", Byte.valueOf(this.f15218l), false, z11);
        AddObjectProperty("ServicioHost", this.J, false, z11);
        AddObjectProperty("ServicioHost_N", Byte.valueOf(this.f15219m), false, z11);
        AddObjectProperty("ServicioBaseURL", this.K, false, z11);
        AddObjectProperty("ServicioBaseURL_N", Byte.valueOf(this.f15220n), false, z11);
        AddObjectProperty("ServicioPort", Integer.valueOf(this.B), false, z11);
        AddObjectProperty("ServicioPort_N", Byte.valueOf(this.f15221o), false, z11);
        AddObjectProperty("ServicioSecure", Byte.valueOf(this.f15212f), false, z11);
        AddObjectProperty("ServicioSecure_N", Byte.valueOf(this.f15222p), false, z11);
        AddObjectProperty("ServicioName", this.L, false, z11);
        AddObjectProperty("ServicioName_N", Byte.valueOf(this.f15223q), false, z11);
        AddObjectProperty("ServicioTimeOut", Short.valueOf(this.f15229w), false, z11);
        AddObjectProperty("ServicioTimeOut_N", Byte.valueOf(this.f15224r), false, z11);
        AddObjectProperty("ServicioAuthentication", Byte.valueOf(this.f15213g), false, z11);
        AddObjectProperty("ServicioAuthentication_N", Byte.valueOf(this.f15225s), false, z11);
        AddObjectProperty("ServicioAuthenticationMetod", Byte.valueOf(this.f15214h), false, z11);
        AddObjectProperty("ServicioAuthenticationMetod_N", Byte.valueOf(this.f15226t), false, z11);
        AddObjectProperty("ServicioAuthenticationUser", this.M, false, z11);
        AddObjectProperty("ServicioAuthenticationUser_N", Byte.valueOf(this.f15227u), false, z11);
        AddObjectProperty("ServicioAuthenticationPassword", this.N, false, z11);
        AddObjectProperty("ServicioAuthenticationPassword_N", Byte.valueOf(this.f15228v), false, z11);
        if (z10) {
            AddObjectProperty("Mode", this.D, false, z11);
            AddObjectProperty("Initialized", Short.valueOf(this.f15230x), false, z11);
            AddObjectProperty("ServicioId_Z", this.O, false, z11);
            AddObjectProperty("ServicioDescripcion_Z", this.P, false, z11);
            AddObjectProperty("ServicioHost_Z", this.Q, false, z11);
            AddObjectProperty("ServicioBaseURL_Z", this.R, false, z11);
            AddObjectProperty("ServicioPort_Z", Integer.valueOf(this.C), false, z11);
            AddObjectProperty("ServicioSecure_Z", Byte.valueOf(this.f15215i), false, z11);
            AddObjectProperty("ServicioName_Z", this.S, false, z11);
            AddObjectProperty("ServicioTimeOut_Z", Short.valueOf(this.f15231y), false, z11);
            AddObjectProperty("ServicioAuthentication_Z", Byte.valueOf(this.f15216j), false, z11);
            AddObjectProperty("ServicioAuthenticationMetod_Z", Byte.valueOf(this.f15217k), false, z11);
            AddObjectProperty("ServicioAuthenticationUser_Z", this.T, false, z11);
            AddObjectProperty("ServicioAuthenticationPassword_Z", this.U, false, z11);
            AddObjectProperty("ServicioDescripcion_N", Byte.valueOf(this.f15218l), false, z11);
            AddObjectProperty("ServicioHost_N", Byte.valueOf(this.f15219m), false, z11);
            AddObjectProperty("ServicioBaseURL_N", Byte.valueOf(this.f15220n), false, z11);
            AddObjectProperty("ServicioPort_N", Byte.valueOf(this.f15221o), false, z11);
            AddObjectProperty("ServicioSecure_N", Byte.valueOf(this.f15222p), false, z11);
            AddObjectProperty("ServicioName_N", Byte.valueOf(this.f15223q), false, z11);
            AddObjectProperty("ServicioTimeOut_N", Byte.valueOf(this.f15224r), false, z11);
            AddObjectProperty("ServicioAuthentication_N", Byte.valueOf(this.f15225s), false, z11);
            AddObjectProperty("ServicioAuthenticationMetod_N", Byte.valueOf(this.f15226t), false, z11);
            AddObjectProperty("ServicioAuthenticationUser_N", Byte.valueOf(this.f15227u), false, z11);
            AddObjectProperty("ServicioAuthenticationPassword_N", Byte.valueOf(this.f15228v), false, z11);
        }
    }
}
