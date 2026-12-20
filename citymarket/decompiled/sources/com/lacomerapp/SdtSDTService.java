package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtSDTService extends com.genexus.xml.c {

    /* renamed from: l0, reason: collision with root package name */
    private static HashMap f13929l0 = new HashMap();
    protected byte A;
    protected byte B;
    protected short C;
    protected short D;
    protected short E;
    protected short F;
    protected short G;
    protected short H;
    protected short I;
    protected int J;
    protected String K;
    protected String L;
    protected boolean M;
    protected boolean N;
    protected boolean O;
    protected boolean P;
    protected boolean Q;
    protected boolean R;
    protected boolean S;
    protected boolean T;
    protected String U;
    protected String V;
    protected String W;
    protected String X;
    protected String Y;
    protected String Z;

    /* renamed from: a, reason: collision with root package name */
    protected byte f13930a;

    /* renamed from: a0, reason: collision with root package name */
    protected String f13931a0;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13932b;

    /* renamed from: b0, reason: collision with root package name */
    protected String f13933b0;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13934c;

    /* renamed from: c0, reason: collision with root package name */
    protected String f13935c0;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13936d;

    /* renamed from: d0, reason: collision with root package name */
    protected String f13937d0;

    /* renamed from: e, reason: collision with root package name */
    protected byte f13938e;

    /* renamed from: e0, reason: collision with root package name */
    protected String f13939e0;

    /* renamed from: f, reason: collision with root package name */
    protected byte f13940f;

    /* renamed from: f0, reason: collision with root package name */
    protected String f13941f0;

    /* renamed from: g, reason: collision with root package name */
    protected byte f13942g;

    /* renamed from: g0, reason: collision with root package name */
    protected String f13943g0;

    /* renamed from: h, reason: collision with root package name */
    protected byte f13944h;

    /* renamed from: h0, reason: collision with root package name */
    protected String f13945h0;

    /* renamed from: i, reason: collision with root package name */
    protected byte f13946i;

    /* renamed from: i0, reason: collision with root package name */
    protected String f13947i0;

    /* renamed from: j, reason: collision with root package name */
    protected byte f13948j;

    /* renamed from: j0, reason: collision with root package name */
    protected h2.p f13949j0;

    /* renamed from: k, reason: collision with root package name */
    protected byte f13950k;

    /* renamed from: k0, reason: collision with root package name */
    protected h2.p f13951k0;

    /* renamed from: l, reason: collision with root package name */
    protected byte f13952l;

    /* renamed from: m, reason: collision with root package name */
    protected byte f13953m;

    /* renamed from: n, reason: collision with root package name */
    protected byte f13954n;

    /* renamed from: o, reason: collision with root package name */
    protected byte f13955o;

    /* renamed from: p, reason: collision with root package name */
    protected byte f13956p;

    /* renamed from: q, reason: collision with root package name */
    protected byte f13957q;

    /* renamed from: r, reason: collision with root package name */
    protected byte f13958r;

    /* renamed from: s, reason: collision with root package name */
    protected byte f13959s;

    /* renamed from: t, reason: collision with root package name */
    protected byte f13960t;

    /* renamed from: u, reason: collision with root package name */
    protected byte f13961u;

    /* renamed from: v, reason: collision with root package name */
    protected byte f13962v;

    /* renamed from: w, reason: collision with root package name */
    protected byte f13963w;

    /* renamed from: x, reason: collision with root package name */
    protected byte f13964x;

    /* renamed from: y, reason: collision with root package name */
    protected byte f13965y;

    /* renamed from: z, reason: collision with root package name */
    protected byte f13966z;

    public SdtSDTService() {
        this(new u0(SdtSDTService.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTService_Servicioid(dVar.k("ServicioId"));
        setgxTv_SdtSDTService_Serviciodescripcion(dVar.k("ServicioDescripcion"));
        setgxTv_SdtSDTService_Serviciohost(dVar.k("ServicioHost"));
        setgxTv_SdtSDTService_Serviciobaseurl(dVar.k("ServicioBaseURL"));
        setgxTv_SdtSDTService_Servicioport((int) d0.lval(dVar.k("ServicioPort")));
        setgxTv_SdtSDTService_Serviciosecure((byte) d0.lval(dVar.k("ServicioSecure")));
        setgxTv_SdtSDTService_Servicioname(dVar.k("ServicioName"));
        setgxTv_SdtSDTService_Serviciotimeout((short) d0.lval(dVar.k("ServicioTimeOut")));
        setgxTv_SdtSDTService_Servicioauthentication((byte) d0.lval(dVar.k("ServicioAuthentication")));
        setgxTv_SdtSDTService_Servicioauthenticationmetod((byte) d0.lval(dVar.k("ServicioAuthenticationMetod")));
        setgxTv_SdtSDTService_Servicioauthenticationuser(dVar.k("ServicioAuthenticationUser"));
        setgxTv_SdtSDTService_Servicioauthenticationpassword(dVar.k("ServicioAuthenticationPassword"));
        setgxTv_SdtSDTService_Serviciometodo(dVar.k("ServicioMetodo"));
        setgxTv_SdtSDTService_Serviciourl(dVar.k("ServicioUrl"));
        setgxTv_SdtSDTService_Servicioerrcode((short) d0.lval(dVar.k("ServicioErrCode")));
        setgxTv_SdtSDTService_Serviciostatuscode((short) d0.lval(dVar.k("ServicioStatusCode")));
        setgxTv_SdtSDTService_Servicioerrdescription(dVar.k("ServicioErrDescription"));
        setgxTv_SdtSDTService_Servicioresponse(dVar.k("ServicioResponse"));
        setgxTv_SdtSDTService_Serviciohabcache(d0.boolval(dVar.k("ServicioHabCache")));
        setgxTv_SdtSDTService_Serviciohabwebsession(d0.boolval(dVar.k("ServicioHabWebSession")));
        setgxTv_SdtSDTService_Serviciodata(dVar.k("ServicioData"));
        setgxTv_SdtSDTService_Serviciotoken(dVar.k("ServicioToken"));
        setgxTv_SdtSDTService_Serviciologlevel((short) d0.lval(dVar.k("ServicioLogLevel")));
        setgxTv_SdtSDTService_Serviciolog(dVar.k("ServicioLog"));
        setgxTv_SdtSDTService_Servicioforce(d0.boolval(dVar.k("ServicioForce")));
        setgxTv_SdtSDTService_Serviciourlencoding(dVar.k("ServicioUrlEncoding"));
        setgxTv_SdtSDTService_Serviciourlencode(d0.boolval(dVar.k("ServicioUrlEncode")));
        setgxTv_SdtSDTService_Intento((short) d0.lval(dVar.k("Intento")));
        setgxTv_SdtSDTService_Servicioautenticabasic(d0.boolval(dVar.k("ServicioAutenticaBasic")));
        setgxTv_SdtSDTService_Servicioautbinw(dVar.k("ServicioAutBinw"));
        setgxTv_SdtSDTService_Isoff(d0.boolval(dVar.k("IsOFF")));
        List<b2.d> list = (List) dVar.a("Strings");
        if (list != null) {
            this.f13949j0 = getgxTv_SdtSDTService_Strings();
            for (b2.d dVar2 : list) {
                SdtSDTService_String sdtSDTService_String = new SdtSDTService_String();
                sdtSDTService_String.entitytosdt(dVar2);
                this.f13949j0.add(sdtSDTService_String);
            }
        }
        List<b2.d> list2 = (List) dVar.a("Headers");
        if (list2 != null) {
            this.f13951k0 = getgxTv_SdtSDTService_Headers();
            for (b2.d dVar3 : list2) {
                SdtSDTService_HeaderItem sdtSDTService_HeaderItem = new SdtSDTService_HeaderItem();
                sdtSDTService_HeaderItem.entitytosdt(dVar3);
                this.f13951k0.add(sdtSDTService_HeaderItem);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13929l0.get(str);
    }

    public h2.p getgxTv_SdtSDTService_Headers() {
        if (this.f13951k0 == null) {
            this.f13951k0 = new h2.p(SdtSDTService_HeaderItem.class, "SDTService.HeaderItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.B = (byte) 0;
        this.f13932b = (byte) 0;
        return this.f13951k0;
    }

    public boolean getgxTv_SdtSDTService_Headers_IsNull() {
        return this.f13951k0 == null;
    }

    public byte getgxTv_SdtSDTService_Headers_N() {
        return this.B;
    }

    public short getgxTv_SdtSDTService_Intento() {
        return this.G;
    }

    public boolean getgxTv_SdtSDTService_Isoff() {
        return this.R;
    }

    public byte getgxTv_SdtSDTService_Isoff_N() {
        return this.f13966z;
    }

    public String getgxTv_SdtSDTService_Servicioautbinw() {
        return this.f13947i0;
    }

    public byte getgxTv_SdtSDTService_Servicioautbinw_N() {
        return this.f13965y;
    }

    public boolean getgxTv_SdtSDTService_Servicioautenticabasic() {
        return this.Q;
    }

    public byte getgxTv_SdtSDTService_Servicioauthentication() {
        return this.f13950k;
    }

    public byte getgxTv_SdtSDTService_Servicioauthentication_N() {
        return this.f13952l;
    }

    public byte getgxTv_SdtSDTService_Servicioauthenticationmetod() {
        return this.f13953m;
    }

    public byte getgxTv_SdtSDTService_Servicioauthenticationmetod_N() {
        return this.f13954n;
    }

    public String getgxTv_SdtSDTService_Servicioauthenticationpassword() {
        return this.f13933b0;
    }

    public byte getgxTv_SdtSDTService_Servicioauthenticationpassword_N() {
        return this.f13956p;
    }

    public String getgxTv_SdtSDTService_Servicioauthenticationuser() {
        return this.f13931a0;
    }

    public byte getgxTv_SdtSDTService_Servicioauthenticationuser_N() {
        return this.f13955o;
    }

    public String getgxTv_SdtSDTService_Serviciobaseurl() {
        return this.Y;
    }

    public byte getgxTv_SdtSDTService_Serviciobaseurl_N() {
        return this.f13938e;
    }

    public String getgxTv_SdtSDTService_Serviciodata() {
        return this.U;
    }

    public String getgxTv_SdtSDTService_Serviciodescripcion() {
        return this.W;
    }

    public byte getgxTv_SdtSDTService_Serviciodescripcion_N() {
        return this.f13934c;
    }

    public short getgxTv_SdtSDTService_Servicioerrcode() {
        return this.D;
    }

    public byte getgxTv_SdtSDTService_Servicioerrcode_N() {
        return this.f13959s;
    }

    public String getgxTv_SdtSDTService_Servicioerrdescription() {
        return this.f13939e0;
    }

    public byte getgxTv_SdtSDTService_Servicioerrdescription_N() {
        return this.f13961u;
    }

    public boolean getgxTv_SdtSDTService_Servicioforce() {
        return this.O;
    }

    public boolean getgxTv_SdtSDTService_Serviciohabcache() {
        return this.M;
    }

    public byte getgxTv_SdtSDTService_Serviciohabcache_N() {
        return this.f13963w;
    }

    public boolean getgxTv_SdtSDTService_Serviciohabwebsession() {
        return this.N;
    }

    public byte getgxTv_SdtSDTService_Serviciohabwebsession_N() {
        return this.f13964x;
    }

    public String getgxTv_SdtSDTService_Serviciohost() {
        return this.X;
    }

    public byte getgxTv_SdtSDTService_Serviciohost_N() {
        return this.f13936d;
    }

    public String getgxTv_SdtSDTService_Servicioid() {
        return this.V;
    }

    public byte getgxTv_SdtSDTService_Servicioid_N() {
        return this.f13930a;
    }

    public String getgxTv_SdtSDTService_Serviciolog() {
        return this.f13945h0;
    }

    public short getgxTv_SdtSDTService_Serviciologlevel() {
        return this.F;
    }

    public String getgxTv_SdtSDTService_Serviciometodo() {
        return this.f13935c0;
    }

    public byte getgxTv_SdtSDTService_Serviciometodo_N() {
        return this.f13957q;
    }

    public String getgxTv_SdtSDTService_Servicioname() {
        return this.Z;
    }

    public byte getgxTv_SdtSDTService_Servicioname_N() {
        return this.f13946i;
    }

    public int getgxTv_SdtSDTService_Servicioport() {
        return this.J;
    }

    public byte getgxTv_SdtSDTService_Servicioport_N() {
        return this.f13940f;
    }

    public String getgxTv_SdtSDTService_Servicioresponse() {
        return this.f13941f0;
    }

    public byte getgxTv_SdtSDTService_Servicioresponse_N() {
        return this.f13962v;
    }

    public byte getgxTv_SdtSDTService_Serviciosecure() {
        return this.f13942g;
    }

    public byte getgxTv_SdtSDTService_Serviciosecure_N() {
        return this.f13944h;
    }

    public short getgxTv_SdtSDTService_Serviciostatuscode() {
        return this.E;
    }

    public byte getgxTv_SdtSDTService_Serviciostatuscode_N() {
        return this.f13960t;
    }

    public short getgxTv_SdtSDTService_Serviciotimeout() {
        return this.C;
    }

    public byte getgxTv_SdtSDTService_Serviciotimeout_N() {
        return this.f13948j;
    }

    public String getgxTv_SdtSDTService_Serviciotoken() {
        return this.f13943g0;
    }

    public String getgxTv_SdtSDTService_Serviciourl() {
        return this.f13937d0;
    }

    public byte getgxTv_SdtSDTService_Serviciourl_N() {
        return this.f13958r;
    }

    public boolean getgxTv_SdtSDTService_Serviciourlencode() {
        return this.P;
    }

    public String getgxTv_SdtSDTService_Serviciourlencoding() {
        return this.K;
    }

    public h2.p getgxTv_SdtSDTService_Strings() {
        if (this.f13949j0 == null) {
            this.f13949j0 = new h2.p(SdtSDTService_String.class, "SDTService.String", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.A = (byte) 0;
        this.f13932b = (byte) 0;
        return this.f13949j0;
    }

    public boolean getgxTv_SdtSDTService_Strings_IsNull() {
        return this.f13949j0 == null;
    }

    public byte getgxTv_SdtSDTService_Strings_N() {
        return this.A;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.T = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.V = "";
        this.f13930a = (byte) 1;
        this.f13932b = (byte) 1;
        this.W = "";
        this.f13934c = (byte) 1;
        this.X = "";
        this.f13936d = (byte) 1;
        this.Y = "";
        this.f13938e = (byte) 1;
        this.f13940f = (byte) 1;
        this.f13944h = (byte) 1;
        this.Z = "";
        this.f13946i = (byte) 1;
        this.f13948j = (byte) 1;
        this.f13952l = (byte) 1;
        this.f13954n = (byte) 1;
        this.f13931a0 = "";
        this.f13955o = (byte) 1;
        this.f13933b0 = "";
        this.f13956p = (byte) 1;
        this.f13935c0 = "";
        this.f13957q = (byte) 1;
        this.f13937d0 = "";
        this.f13958r = (byte) 1;
        this.f13959s = (byte) 1;
        this.f13960t = (byte) 1;
        this.f13939e0 = "";
        this.f13961u = (byte) 1;
        this.f13941f0 = "";
        this.f13962v = (byte) 1;
        this.f13963w = (byte) 1;
        this.f13964x = (byte) 1;
        this.U = "";
        this.f13943g0 = "";
        this.f13945h0 = "";
        this.K = "";
        this.f13947i0 = "";
        this.f13965y = (byte) 1;
        this.f13966z = (byte) 1;
        this.A = (byte) 1;
        this.B = (byte) 1;
        this.L = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.T = false;
        this.L = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.I = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.L) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.H = (short) 0;
                this.S = false;
                if (d0.strcmp2(jVar.h0(), "ServicioId")) {
                    this.V = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioDescripcion")) {
                    this.W = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHost")) {
                    this.X = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioBaseURL")) {
                    this.Y = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioPort")) {
                    this.J = (int) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioSecure")) {
                    this.f13942g = (byte) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioName")) {
                    this.Z = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioTimeOut")) {
                    this.C = (short) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthentication")) {
                    this.f13950k = (byte) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationMetod")) {
                    this.f13953m = (byte) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationUser")) {
                    this.f13931a0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAuthenticationPassword")) {
                    this.f13933b0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioMetodo")) {
                    this.f13935c0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioUrl")) {
                    this.f13937d0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioErrCode")) {
                    this.D = (short) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioStatusCode")) {
                    this.E = (short) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioErrDescription")) {
                    this.f13939e0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioResponse")) {
                    this.f13941f0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHabCache")) {
                    this.M = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioHabWebSession")) {
                    this.N = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioData")) {
                    this.U = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioToken")) {
                    this.f13943g0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioLogLevel")) {
                    this.F = (short) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioLog")) {
                    this.f13945h0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioForce")) {
                    this.O = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioUrlEncoding")) {
                    this.K = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioUrlEncode")) {
                    this.P = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Intento")) {
                    this.G = (short) getnumericvalue(jVar.m0());
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAutenticaBasic")) {
                    this.Q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioAutBinw")) {
                    this.f13947i0 = jVar.m0();
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOFF")) {
                    this.R = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Strings")) {
                    if (this.f13949j0 == null) {
                        this.f13949j0 = new h2.p(SdtSDTService_String.class, "SDTService.String", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13949j0.T(jVar, "Strings", "String");
                    }
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Strings")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Headers")) {
                    if (this.f13951k0 == null) {
                        this.f13951k0 = new h2.p(SdtSDTService_HeaderItem.class, "SDTService.HeaderItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13951k0.T(jVar, "Headers", "HeaderItem");
                    }
                    this.S = true;
                    if (t02 > 0) {
                        this.H = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Headers")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.S) {
                    this.H = (short) 1;
                    t02 = jVar.t0();
                }
                this.I = (short) (this.I + 1);
                if (this.H == 0 || this.T) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.L);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.I * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ServicioId", d0.trim(this.V));
        dVar.b("ServicioDescripcion", d0.trim(this.W));
        dVar.b("ServicioHost", d0.trim(this.X));
        dVar.b("ServicioBaseURL", d0.trim(this.Y));
        dVar.b("ServicioPort", d0.trim(d0.str(this.J, 5, 0)));
        dVar.b("ServicioSecure", d0.trim(d0.str(this.f13942g, 1, 0)));
        dVar.b("ServicioName", d0.trim(this.Z));
        dVar.b("ServicioTimeOut", d0.trim(d0.str(this.C, 4, 0)));
        dVar.b("ServicioAuthentication", d0.trim(d0.str(this.f13950k, 1, 0)));
        dVar.b("ServicioAuthenticationMetod", d0.trim(d0.str(this.f13953m, 1, 0)));
        dVar.b("ServicioAuthenticationUser", d0.trim(this.f13931a0));
        dVar.b("ServicioAuthenticationPassword", d0.trim(this.f13933b0));
        dVar.b("ServicioMetodo", d0.trim(this.f13935c0));
        dVar.b("ServicioUrl", d0.trim(this.f13937d0));
        dVar.b("ServicioErrCode", d0.trim(d0.str(this.D, 4, 0)));
        dVar.b("ServicioStatusCode", d0.trim(d0.str(this.E, 4, 0)));
        dVar.b("ServicioErrDescription", d0.trim(this.f13939e0));
        dVar.b("ServicioResponse", d0.trim(this.f13941f0));
        dVar.b("ServicioHabCache", d0.trim(d0.booltostr(this.M)));
        dVar.b("ServicioHabWebSession", d0.trim(d0.booltostr(this.N)));
        dVar.b("ServicioData", d0.trim(this.U));
        dVar.b("ServicioToken", d0.trim(this.f13943g0));
        dVar.b("ServicioLogLevel", d0.trim(d0.str(this.F, 4, 0)));
        dVar.b("ServicioLog", d0.trim(this.f13945h0));
        dVar.b("ServicioForce", d0.trim(d0.booltostr(this.O)));
        dVar.b("ServicioUrlEncoding", d0.trim(this.K));
        dVar.b("ServicioUrlEncode", d0.trim(d0.booltostr(this.P)));
        dVar.b("Intento", d0.trim(d0.str(this.G, 4, 0)));
        dVar.b("ServicioAutenticaBasic", d0.trim(d0.booltostr(this.Q)));
        dVar.b("ServicioAutBinw", d0.trim(this.f13947i0));
        dVar.b("IsOFF", d0.trim(d0.booltostr(this.R)));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f13949j0 != null) {
            for (int i10 = 0; i10 < this.f13949j0.size(); i10++) {
                SdtSDTService_String sdtSDTService_String = (SdtSDTService_String) this.f13949j0.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTService.String", dVar, f10);
                sdtSDTService_String.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Strings", f10);
        b2.e f11 = b2.a.f5233a.f();
        if (this.f13951k0 != null) {
            for (int i11 = 0; i11 < this.f13951k0.size(); i11++) {
                SdtSDTService_HeaderItem sdtSDTService_HeaderItem = (SdtSDTService_HeaderItem) this.f13951k0.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTService.HeaderItem", dVar, f11);
                sdtSDTService_HeaderItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("Headers", f11);
    }

    public void setgxTv_SdtSDTService_Headers(h2.p pVar) {
        this.B = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13951k0 = pVar;
    }

    public void setgxTv_SdtSDTService_Headers_SetNull() {
        this.B = (byte) 1;
        this.f13951k0 = null;
    }

    public void setgxTv_SdtSDTService_Intento(short s10) {
        this.f13932b = (byte) 0;
        this.G = s10;
    }

    public void setgxTv_SdtSDTService_Isoff(boolean z10) {
        this.f13966z = (byte) 0;
        this.f13932b = (byte) 0;
        this.R = z10;
    }

    public void setgxTv_SdtSDTService_Servicioautbinw(String str) {
        this.f13965y = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13947i0 = str;
    }

    public void setgxTv_SdtSDTService_Servicioautenticabasic(boolean z10) {
        this.f13932b = (byte) 0;
        this.Q = z10;
    }

    public void setgxTv_SdtSDTService_Servicioauthentication(byte b10) {
        this.f13952l = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13950k = b10;
    }

    public void setgxTv_SdtSDTService_Servicioauthenticationmetod(byte b10) {
        this.f13954n = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13953m = b10;
    }

    public void setgxTv_SdtSDTService_Servicioauthenticationpassword(String str) {
        this.f13956p = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13933b0 = str;
    }

    public void setgxTv_SdtSDTService_Servicioauthenticationuser(String str) {
        this.f13955o = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13931a0 = str;
    }

    public void setgxTv_SdtSDTService_Serviciobaseurl(String str) {
        this.f13938e = (byte) 0;
        this.f13932b = (byte) 0;
        this.Y = str;
    }

    public void setgxTv_SdtSDTService_Serviciodata(String str) {
        this.f13932b = (byte) 0;
        this.U = str;
    }

    public void setgxTv_SdtSDTService_Serviciodescripcion(String str) {
        this.f13934c = (byte) 0;
        this.f13932b = (byte) 0;
        this.W = str;
    }

    public void setgxTv_SdtSDTService_Servicioerrcode(short s10) {
        this.f13959s = (byte) 0;
        this.f13932b = (byte) 0;
        this.D = s10;
    }

    public void setgxTv_SdtSDTService_Servicioerrdescription(String str) {
        this.f13961u = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13939e0 = str;
    }

    public void setgxTv_SdtSDTService_Servicioforce(boolean z10) {
        this.f13932b = (byte) 0;
        this.O = z10;
    }

    public void setgxTv_SdtSDTService_Serviciohabcache(boolean z10) {
        this.f13963w = (byte) 0;
        this.f13932b = (byte) 0;
        this.M = z10;
    }

    public void setgxTv_SdtSDTService_Serviciohabwebsession(boolean z10) {
        this.f13964x = (byte) 0;
        this.f13932b = (byte) 0;
        this.N = z10;
    }

    public void setgxTv_SdtSDTService_Serviciohost(String str) {
        this.f13936d = (byte) 0;
        this.f13932b = (byte) 0;
        this.X = str;
    }

    public void setgxTv_SdtSDTService_Servicioid(String str) {
        this.f13930a = (byte) 0;
        this.f13932b = (byte) 0;
        this.V = str;
    }

    public void setgxTv_SdtSDTService_Serviciolog(String str) {
        this.f13932b = (byte) 0;
        this.f13945h0 = str;
    }

    public void setgxTv_SdtSDTService_Serviciologlevel(short s10) {
        this.f13932b = (byte) 0;
        this.F = s10;
    }

    public void setgxTv_SdtSDTService_Serviciometodo(String str) {
        this.f13957q = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13935c0 = str;
    }

    public void setgxTv_SdtSDTService_Servicioname(String str) {
        this.f13946i = (byte) 0;
        this.f13932b = (byte) 0;
        this.Z = str;
    }

    public void setgxTv_SdtSDTService_Servicioport(int i10) {
        this.f13940f = (byte) 0;
        this.f13932b = (byte) 0;
        this.J = i10;
    }

    public void setgxTv_SdtSDTService_Servicioresponse(String str) {
        this.f13962v = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13941f0 = str;
    }

    public void setgxTv_SdtSDTService_Serviciosecure(byte b10) {
        this.f13944h = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13942g = b10;
    }

    public void setgxTv_SdtSDTService_Serviciostatuscode(short s10) {
        this.f13960t = (byte) 0;
        this.f13932b = (byte) 0;
        this.E = s10;
    }

    public void setgxTv_SdtSDTService_Serviciotimeout(short s10) {
        this.f13948j = (byte) 0;
        this.f13932b = (byte) 0;
        this.C = s10;
    }

    public void setgxTv_SdtSDTService_Serviciotoken(String str) {
        this.f13932b = (byte) 0;
        this.f13943g0 = str;
    }

    public void setgxTv_SdtSDTService_Serviciourl(String str) {
        this.f13958r = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13937d0 = str;
    }

    public void setgxTv_SdtSDTService_Serviciourlencode(boolean z10) {
        this.f13932b = (byte) 0;
        this.P = z10;
    }

    public void setgxTv_SdtSDTService_Serviciourlencoding(String str) {
        this.f13932b = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDTService_Strings(h2.p pVar) {
        this.A = (byte) 0;
        this.f13932b = (byte) 0;
        this.f13949j0 = pVar;
    }

    public void setgxTv_SdtSDTService_Strings_SetNull() {
        this.A = (byte) 1;
        this.f13949j0 = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTService";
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
        kVar.s("ServicioId", this.V);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioDescripcion", this.W);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioHost", this.X);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioBaseURL", this.Y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioPort", d0.trim(d0.str(this.J, 5, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioSecure", d0.trim(d0.str(this.f13942g, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioName", this.Z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioTimeOut", d0.trim(d0.str(this.C, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthentication", d0.trim(d0.str(this.f13950k, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationMetod", d0.trim(d0.str(this.f13953m, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationUser", this.f13931a0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAuthenticationPassword", this.f13933b0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioMetodo", this.f13935c0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioUrl", this.f13937d0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioErrCode", d0.trim(d0.str(this.D, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioStatusCode", d0.trim(d0.str(this.E, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioErrDescription", this.f13939e0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioResponse", this.f13941f0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioHabCache", d0.booltostr(this.M));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioHabWebSession", d0.booltostr(this.N));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioData", this.U);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioToken", this.f13943g0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioLogLevel", d0.trim(d0.str(this.F, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioLog", this.f13945h0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioForce", d0.booltostr(this.O));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioUrlEncoding", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioUrlEncode", d0.booltostr(this.P));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Intento", d0.trim(d0.str(this.G, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAutenticaBasic", d0.booltostr(this.Q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioAutBinw", this.f13947i0);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOFF", d0.booltostr(this.R));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13949j0 != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13949j0.f0(kVar, "Strings", str3, "String", str3);
        }
        if (this.f13951k0 != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13951k0.f0(kVar, "Headers", str4, "HeaderItem", str4);
        }
        kVar.t();
    }

    public SdtSDTService(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTService");
        this.f13949j0 = null;
        this.f13951k0 = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTService(u0 u0Var) {
        super(u0Var, "SdtSDTService");
        this.f13949j0 = null;
        this.f13951k0 = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f13930a != 1) {
            AddObjectProperty("ServicioId", this.V, false, false);
        }
        if (this.f13934c != 1) {
            AddObjectProperty("ServicioDescripcion", this.W, false, false);
        }
        if (this.f13936d != 1) {
            AddObjectProperty("ServicioHost", this.X, false, false);
        }
        if (this.f13938e != 1) {
            AddObjectProperty("ServicioBaseURL", this.Y, false, false);
        }
        if (this.f13940f != 1) {
            AddObjectProperty("ServicioPort", Integer.valueOf(this.J), false, false);
        }
        if (this.f13944h != 1) {
            AddObjectProperty("ServicioSecure", Byte.valueOf(this.f13942g), false, false);
        }
        if (this.f13946i != 1) {
            AddObjectProperty("ServicioName", this.Z, false, false);
        }
        if (this.f13948j != 1) {
            AddObjectProperty("ServicioTimeOut", Short.valueOf(this.C), false, false);
        }
        if (this.f13952l != 1) {
            AddObjectProperty("ServicioAuthentication", Byte.valueOf(this.f13950k), false, false);
        }
        if (this.f13954n != 1) {
            AddObjectProperty("ServicioAuthenticationMetod", Byte.valueOf(this.f13953m), false, false);
        }
        if (this.f13955o != 1) {
            AddObjectProperty("ServicioAuthenticationUser", this.f13931a0, false, false);
        }
        if (this.f13956p != 1) {
            AddObjectProperty("ServicioAuthenticationPassword", this.f13933b0, false, false);
        }
        if (this.f13957q != 1) {
            AddObjectProperty("ServicioMetodo", this.f13935c0, false, false);
        }
        if (this.f13958r != 1) {
            AddObjectProperty("ServicioUrl", this.f13937d0, false, false);
        }
        if (this.f13959s != 1) {
            AddObjectProperty("ServicioErrCode", Short.valueOf(this.D), false, false);
        }
        if (this.f13960t != 1) {
            AddObjectProperty("ServicioStatusCode", Short.valueOf(this.E), false, false);
        }
        if (this.f13961u != 1) {
            AddObjectProperty("ServicioErrDescription", this.f13939e0, false, false);
        }
        if (this.f13962v != 1) {
            AddObjectProperty("ServicioResponse", this.f13941f0, false, false);
        }
        if (this.f13963w != 1) {
            AddObjectProperty("ServicioHabCache", Boolean.valueOf(this.M), false, false);
        }
        if (this.f13964x != 1) {
            AddObjectProperty("ServicioHabWebSession", Boolean.valueOf(this.N), false, false);
        }
        AddObjectProperty("ServicioData", this.U, false, false);
        AddObjectProperty("ServicioToken", this.f13943g0, false, false);
        AddObjectProperty("ServicioLogLevel", Short.valueOf(this.F), false, false);
        AddObjectProperty("ServicioLog", this.f13945h0, false, false);
        AddObjectProperty("ServicioForce", Boolean.valueOf(this.O), false, false);
        AddObjectProperty("ServicioUrlEncoding", this.K, false, false);
        AddObjectProperty("ServicioUrlEncode", Boolean.valueOf(this.P), false, false);
        AddObjectProperty("Intento", Short.valueOf(this.G), false, false);
        AddObjectProperty("ServicioAutenticaBasic", Boolean.valueOf(this.Q), false, false);
        if (this.f13965y != 1) {
            AddObjectProperty("ServicioAutBinw", this.f13947i0, false, false);
        }
        if (this.f13966z != 1) {
            AddObjectProperty("IsOFF", Boolean.valueOf(this.R), false, false);
        }
        h2.p pVar = this.f13949j0;
        if (pVar != null) {
            AddObjectProperty("Strings", pVar, false, false);
        }
        h2.p pVar2 = this.f13951k0;
        if (pVar2 != null) {
            AddObjectProperty("Headers", pVar2, false, false);
        }
    }
}
