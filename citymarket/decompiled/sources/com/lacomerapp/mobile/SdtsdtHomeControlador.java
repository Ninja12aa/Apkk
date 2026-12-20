package com.lacomerapp.mobile;

import b2.d;
import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.k;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtHomeControlador extends com.genexus.xml.c {
    private static HashMap S = new HashMap();
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    protected boolean F;
    protected boolean G;
    protected boolean H;
    protected boolean I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    protected String R;

    /* renamed from: a, reason: collision with root package name */
    protected byte f19010a;

    /* renamed from: b, reason: collision with root package name */
    protected short f19011b;

    /* renamed from: c, reason: collision with root package name */
    protected short f19012c;

    /* renamed from: d, reason: collision with root package name */
    protected short f19013d;

    /* renamed from: e, reason: collision with root package name */
    protected long f19014e;

    /* renamed from: f, reason: collision with root package name */
    protected long f19015f;

    /* renamed from: g, reason: collision with root package name */
    protected long f19016g;

    /* renamed from: h, reason: collision with root package name */
    protected long f19017h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f19018i;

    /* renamed from: j, reason: collision with root package name */
    protected String f19019j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f19020k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f19021l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f19022m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f19023n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f19024o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f19025p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f19026q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f19027r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f19028s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f19029t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f19030u;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f19031v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f19032w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f19033x;

    /* renamed from: y, reason: collision with root package name */
    protected boolean f19034y;

    /* renamed from: z, reason: collision with root package name */
    protected boolean f19035z;

    public SdtsdtHomeControlador() {
        this(new u0(SdtsdtHomeControlador.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) S.get(str);
    }

    public long getgxTv_SdtsdtHomeControlador_Carritoid() {
        return this.f19016g;
    }

    public BigDecimal getgxTv_SdtsdtHomeControlador_Carritoimporte() {
        return this.f19018i;
    }

    public long getgxTv_SdtsdtHomeControlador_Carrtitoarticulocount() {
        return this.f19017h;
    }

    public long getgxTv_SdtsdtHomeControlador_Clieid() {
        return this.f19014e;
    }

    public String getgxTv_SdtsdtHomeControlador_Clienom() {
        return this.J;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clientehaserrorcredentials() {
        return this.f19029t;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clientehasmonedero() {
        return this.f19025p;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clienteisloginbio() {
        return this.f19024o;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clienteispromo() {
        return this.f19023n;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clienteissuscripcion() {
        return this.f19028s;
    }

    public String getgxTv_SdtsdtHomeControlador_Clientemonedero() {
        return this.M;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clientemonederoerr() {
        return this.f19026q;
    }

    public String getgxTv_SdtsdtHomeControlador_Clientemsgcierreapp() {
        return this.N;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Clientenotificacionestatus() {
        return this.G;
    }

    public String getgxTv_SdtsdtHomeControlador_Clienteseguridadjson() {
        return this.P;
    }

    public String getgxTv_SdtsdtHomeControlador_Clientesuscripcionjson() {
        return this.O;
    }

    public short getgxTv_SdtsdtHomeControlador_Contadorexpress() {
        return this.f19011b;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Homeissucursalcercana() {
        return this.f19027r;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isbannersuscripcion() {
        return this.f19034y;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Iscarritovacio() {
        return this.f19031v;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isenabletop() {
        return this.A;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isenvioexpress() {
        return this.f19030u;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isexistemonedero() {
        return this.f19032w;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isnewdetarticuloactivo() {
        return this.D;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isnotificacionpost() {
        return this.F;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isorderedited() {
        return this.C;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Ispushactivo() {
        return this.E;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Issmartlist() {
        return this.B;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Issuscripcionactiva() {
        return this.f19035z;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Isvtacontrolada() {
        return this.f19033x;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Medaliaisactive() {
        return this.f19020k;
    }

    public String getgxTv_SdtsdtHomeControlador_Monedero() {
        return this.Q;
    }

    public String getgxTv_SdtsdtHomeControlador_Pedidoedicionjson() {
        return this.L;
    }

    public long getgxTv_SdtsdtHomeControlador_Pedidoid() {
        return this.f19015f;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Pedidoisedicion() {
        return this.f19022m;
    }

    public boolean getgxTv_SdtsdtHomeControlador_Salesforceisactive() {
        return this.f19021l;
    }

    public String getgxTv_SdtsdtHomeControlador_Salesforcejson() {
        return this.K;
    }

    public String getgxTv_SdtsdtHomeControlador_Titulotop() {
        return this.R;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.I = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f19010a = (byte) 1;
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.f19018i = k.f28513a;
        this.Q = "";
        this.R = "";
        this.f19019j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.I = false;
        this.f19019j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f19013d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f19019j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f19012c = (short) 0;
                this.H = false;
                if (d0.strcmp2(jVar.h0(), "ClieId")) {
                    this.f19014e = getnumericvalue(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClieNom")) {
                    this.J = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f19015f = getnumericvalue(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f19016g = getnumericvalue(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MedaliaIsActive")) {
                    this.f19020k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SalesForceIsActive")) {
                    this.f19021l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SalesForceJson")) {
                    this.K = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoIsEdicion")) {
                    this.f19022m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoEdicionJson")) {
                    this.L = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteIsPromo")) {
                    this.f19023n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteIsLoginBio")) {
                    this.f19024o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteMonedero")) {
                    this.M = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteHasMonedero")) {
                    this.f19025p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteMonederoErr")) {
                    this.f19026q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HomeIsSucursalCercana")) {
                    this.f19027r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteMsgCierreApp")) {
                    this.N = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteIsSuscripcion")) {
                    this.f19028s = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteSuscripcionJson")) {
                    this.O = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteSeguridadJson")) {
                    this.P = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoImporte")) {
                    this.f19018i = k.f(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarrtitoArticuloCount")) {
                    this.f19017h = getnumericvalue(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteHasErrorCredentials")) {
                    this.f19029t = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isEnvioExpress")) {
                    this.f19030u = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsCarritoVacio")) {
                    this.f19031v = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ContadorExpress")) {
                    this.f19011b = (short) getnumericvalue(jVar.m0());
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.Q = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsExisteMonedero")) {
                    this.f19032w = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsVtaControlada")) {
                    this.f19033x = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TituloTop")) {
                    this.R = jVar.m0();
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsBannerSuscripcion")) {
                    this.f19034y = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSuscripcionActiva")) {
                    this.f19035z = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isEnableTop")) {
                    this.A = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSmartList")) {
                    this.B = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsOrderEdited")) {
                    this.C = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isNewDetArticuloActivo")) {
                    this.D = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsPushActivo")) {
                    this.E = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsNotificacionPost")) {
                    this.F = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteNotificacionEstatus")) {
                    this.G = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.H = true;
                    if (t02 > 0) {
                        this.f19012c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.H) {
                    this.f19012c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f19013d = (short) (this.f19013d + 1);
                if (this.f19012c == 0 || this.I) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f19019j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f19013d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        dVar.b("ClieId", d0.trim(d0.str(this.f19014e, 10, 0)));
        dVar.b("ClieNom", d0.trim(this.J));
        dVar.b("PedidoId", d0.trim(d0.str(this.f19015f, 10, 0)));
        dVar.b("CarritoId", d0.trim(d0.str(this.f19016g, 14, 0)));
        dVar.b("MedaliaIsActive", d0.trim(d0.booltostr(this.f19020k)));
        dVar.b("SalesForceIsActive", d0.trim(d0.booltostr(this.f19021l)));
        dVar.b("SalesForceJson", d0.trim(this.K));
        dVar.b("PedidoIsEdicion", d0.trim(d0.booltostr(this.f19022m)));
        dVar.b("PedidoEdicionJson", d0.trim(this.L));
        dVar.b("ClienteIsPromo", d0.trim(d0.booltostr(this.f19023n)));
        dVar.b("ClienteIsLoginBio", d0.trim(d0.booltostr(this.f19024o)));
        dVar.b("ClienteMonedero", d0.trim(this.M));
        dVar.b("ClienteHasMonedero", d0.trim(d0.booltostr(this.f19025p)));
        dVar.b("ClienteMonederoErr", d0.trim(d0.booltostr(this.f19026q)));
        dVar.b("HomeIsSucursalCercana", d0.trim(d0.booltostr(this.f19027r)));
        dVar.b("ClienteMsgCierreApp", d0.trim(this.N));
        dVar.b("ClienteIsSuscripcion", d0.trim(d0.booltostr(this.f19028s)));
        dVar.b("ClienteSuscripcionJson", d0.trim(this.O));
        dVar.b("ClienteSeguridadJson", d0.trim(this.P));
        dVar.b("CarritoImporte", d0.trim(d0.str(this.f19018i, 18, 2)));
        dVar.b("CarrtitoArticuloCount", d0.trim(d0.str(this.f19017h, 18, 0)));
        dVar.b("ClienteHasErrorCredentials", d0.trim(d0.booltostr(this.f19029t)));
        dVar.b("isEnvioExpress", d0.trim(d0.booltostr(this.f19030u)));
        dVar.b("IsCarritoVacio", d0.trim(d0.booltostr(this.f19031v)));
        dVar.b("ContadorExpress", d0.trim(d0.str(this.f19011b, 4, 0)));
        dVar.b("Monedero", d0.trim(this.Q));
        dVar.b("IsExisteMonedero", d0.trim(d0.booltostr(this.f19032w)));
        dVar.b("IsVtaControlada", d0.trim(d0.booltostr(this.f19033x)));
        dVar.b("TituloTop", d0.trim(this.R));
        dVar.b("IsBannerSuscripcion", d0.trim(d0.booltostr(this.f19034y)));
        dVar.b("IsSuscripcionActiva", d0.trim(d0.booltostr(this.f19035z)));
        dVar.b("isEnableTop", d0.trim(d0.booltostr(this.A)));
        dVar.b("IsSmartList", d0.trim(d0.booltostr(this.B)));
        dVar.b("IsOrderEdited", d0.trim(d0.booltostr(this.C)));
        dVar.b("isNewDetArticuloActivo", d0.trim(d0.booltostr(this.D)));
        dVar.b("IsPushActivo", d0.trim(d0.booltostr(this.E)));
        dVar.b("IsNotificacionPost", d0.trim(d0.booltostr(this.F)));
        dVar.b("ClienteNotificacionEstatus", d0.trim(d0.booltostr(this.G)));
    }

    public void setgxTv_SdtsdtHomeControlador_Carritoid(long j10) {
        this.f19010a = (byte) 0;
        this.f19016g = j10;
    }

    public void setgxTv_SdtsdtHomeControlador_Carritoimporte(BigDecimal bigDecimal) {
        this.f19010a = (byte) 0;
        this.f19018i = bigDecimal;
    }

    public void setgxTv_SdtsdtHomeControlador_Carrtitoarticulocount(long j10) {
        this.f19010a = (byte) 0;
        this.f19017h = j10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clieid(long j10) {
        this.f19010a = (byte) 0;
        this.f19014e = j10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clienom(String str) {
        this.f19010a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientehaserrorcredentials(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19029t = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientehasmonedero(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19025p = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clienteisloginbio(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19024o = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clienteispromo(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19023n = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clienteissuscripcion(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19028s = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientemonedero(String str) {
        this.f19010a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientemonederoerr(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19026q = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientemsgcierreapp(String str) {
        this.f19010a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientenotificacionestatus(boolean z10) {
        this.f19010a = (byte) 0;
        this.G = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Clienteseguridadjson(String str) {
        this.f19010a = (byte) 0;
        this.P = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Clientesuscripcionjson(String str) {
        this.f19010a = (byte) 0;
        this.O = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Contadorexpress(short s10) {
        this.f19010a = (byte) 0;
        this.f19011b = s10;
    }

    public void setgxTv_SdtsdtHomeControlador_Homeissucursalcercana(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19027r = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isbannersuscripcion(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19034y = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Iscarritovacio(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19031v = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isenabletop(boolean z10) {
        this.f19010a = (byte) 0;
        this.A = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isenvioexpress(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19030u = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isexistemonedero(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19032w = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isnewdetarticuloactivo(boolean z10) {
        this.f19010a = (byte) 0;
        this.D = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isnotificacionpost(boolean z10) {
        this.f19010a = (byte) 0;
        this.F = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isorderedited(boolean z10) {
        this.f19010a = (byte) 0;
        this.C = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Ispushactivo(boolean z10) {
        this.f19010a = (byte) 0;
        this.E = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Issmartlist(boolean z10) {
        this.f19010a = (byte) 0;
        this.B = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Issuscripcionactiva(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19035z = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Isvtacontrolada(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19033x = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Medaliaisactive(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19020k = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Monedero(String str) {
        this.f19010a = (byte) 0;
        this.Q = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Pedidoedicionjson(String str) {
        this.f19010a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Pedidoid(long j10) {
        this.f19010a = (byte) 0;
        this.f19015f = j10;
    }

    public void setgxTv_SdtsdtHomeControlador_Pedidoisedicion(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19022m = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Salesforceisactive(boolean z10) {
        this.f19010a = (byte) 0;
        this.f19021l = z10;
    }

    public void setgxTv_SdtsdtHomeControlador_Salesforcejson(String str) {
        this.f19010a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtsdtHomeControlador_Titulotop(String str) {
        this.f19010a = (byte) 0;
        this.R = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtsdtHomeControlador(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtHomeControlador");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtHomeControlador";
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
        kVar.s("ClieId", d0.trim(d0.str(this.f19014e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClieNom", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f19015f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f19016g, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MedaliaIsActive", d0.booltostr(this.f19020k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SalesForceIsActive", d0.booltostr(this.f19021l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SalesForceJson", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoIsEdicion", d0.booltostr(this.f19022m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoEdicionJson", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteIsPromo", d0.booltostr(this.f19023n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteIsLoginBio", d0.booltostr(this.f19024o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteMonedero", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteHasMonedero", d0.booltostr(this.f19025p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteMonederoErr", d0.booltostr(this.f19026q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HomeIsSucursalCercana", d0.booltostr(this.f19027r));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteMsgCierreApp", this.N);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteIsSuscripcion", d0.booltostr(this.f19028s));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteSuscripcionJson", this.O);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteSeguridadJson", this.P);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoImporte", d0.trim(d0.strNoRound(this.f19018i, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarrtitoArticuloCount", d0.trim(d0.str(this.f19017h, 18, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteHasErrorCredentials", d0.booltostr(this.f19029t));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isEnvioExpress", d0.booltostr(this.f19030u));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsCarritoVacio", d0.booltostr(this.f19031v));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ContadorExpress", d0.trim(d0.str(this.f19011b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", this.Q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsExisteMonedero", d0.booltostr(this.f19032w));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsVtaControlada", d0.booltostr(this.f19033x));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TituloTop", this.R);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsBannerSuscripcion", d0.booltostr(this.f19034y));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSuscripcionActiva", d0.booltostr(this.f19035z));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isEnableTop", d0.booltostr(this.A));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSmartList", d0.booltostr(this.B));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsOrderEdited", d0.booltostr(this.C));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isNewDetArticuloActivo", d0.booltostr(this.D));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsPushActivo", d0.booltostr(this.E));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsNotificacionPost", d0.booltostr(this.F));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteNotificacionEstatus", d0.booltostr(this.G));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtHomeControlador(u0 u0Var) {
        super(u0Var, "SdtsdtHomeControlador");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClieId", Long.valueOf(this.f19014e), false, false);
        AddObjectProperty("ClieNom", this.J, false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f19015f), false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f19016g), false, false);
        AddObjectProperty("MedaliaIsActive", Boolean.valueOf(this.f19020k), false, false);
        AddObjectProperty("SalesForceIsActive", Boolean.valueOf(this.f19021l), false, false);
        AddObjectProperty("SalesForceJson", this.K, false, false);
        AddObjectProperty("PedidoIsEdicion", Boolean.valueOf(this.f19022m), false, false);
        AddObjectProperty("PedidoEdicionJson", this.L, false, false);
        AddObjectProperty("ClienteIsPromo", Boolean.valueOf(this.f19023n), false, false);
        AddObjectProperty("ClienteIsLoginBio", Boolean.valueOf(this.f19024o), false, false);
        AddObjectProperty("ClienteMonedero", this.M, false, false);
        AddObjectProperty("ClienteHasMonedero", Boolean.valueOf(this.f19025p), false, false);
        AddObjectProperty("ClienteMonederoErr", Boolean.valueOf(this.f19026q), false, false);
        AddObjectProperty("HomeIsSucursalCercana", Boolean.valueOf(this.f19027r), false, false);
        AddObjectProperty("ClienteMsgCierreApp", this.N, false, false);
        AddObjectProperty("ClienteIsSuscripcion", Boolean.valueOf(this.f19028s), false, false);
        AddObjectProperty("ClienteSuscripcionJson", this.O, false, false);
        AddObjectProperty("ClienteSeguridadJson", this.P, false, false);
        AddObjectProperty("CarritoImporte", d0.ltrim(d0.strNoRound(this.f19018i, 18, 2)), false, false);
        AddObjectProperty("CarrtitoArticuloCount", d0.ltrim(d0.str(this.f19017h, 18, 0)), false, false);
        AddObjectProperty("ClienteHasErrorCredentials", Boolean.valueOf(this.f19029t), false, false);
        AddObjectProperty("isEnvioExpress", Boolean.valueOf(this.f19030u), false, false);
        AddObjectProperty("IsCarritoVacio", Boolean.valueOf(this.f19031v), false, false);
        AddObjectProperty("ContadorExpress", Short.valueOf(this.f19011b), false, false);
        AddObjectProperty("Monedero", this.Q, false, false);
        AddObjectProperty("IsExisteMonedero", Boolean.valueOf(this.f19032w), false, false);
        AddObjectProperty("IsVtaControlada", Boolean.valueOf(this.f19033x), false, false);
        AddObjectProperty("TituloTop", this.R, false, false);
        AddObjectProperty("IsBannerSuscripcion", Boolean.valueOf(this.f19034y), false, false);
        AddObjectProperty("IsSuscripcionActiva", Boolean.valueOf(this.f19035z), false, false);
        AddObjectProperty("isEnableTop", Boolean.valueOf(this.A), false, false);
        AddObjectProperty("IsSmartList", Boolean.valueOf(this.B), false, false);
        AddObjectProperty("IsOrderEdited", Boolean.valueOf(this.C), false, false);
        AddObjectProperty("isNewDetArticuloActivo", Boolean.valueOf(this.D), false, false);
        AddObjectProperty("IsPushActivo", Boolean.valueOf(this.E), false, false);
        AddObjectProperty("IsNotificacionPost", Boolean.valueOf(this.F), false, false);
        AddObjectProperty("ClienteNotificacionEstatus", Boolean.valueOf(this.G), false, false);
    }
}
