package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_CtrlArticulo extends com.genexus.xml.c {
    private static HashMap O = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;

    /* renamed from: a, reason: collision with root package name */
    protected byte f16512a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16513b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16514c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16515d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16516e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16517f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16518g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16519h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16520i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16521j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16522k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16523l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f16524m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f16525n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16526o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f16527p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f16528q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f16529r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f16530s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f16531t;

    /* renamed from: u, reason: collision with root package name */
    protected String f16532u;

    /* renamed from: v, reason: collision with root package name */
    protected String f16533v;

    /* renamed from: w, reason: collision with root package name */
    protected String f16534w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16535x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16536y;

    /* renamed from: z, reason: collision with root package name */
    protected String f16537z;

    public Sdtsdt_CtrlArticulo() {
        this(new u0(Sdtsdt_CtrlArticulo.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_Sdtsdt_CtrlArticulo_Ismsi(d0.boolval(dVar.k("isMsi")));
        setgxTv_Sdtsdt_CtrlArticulo_Isvtacontrolada(d0.boolval(dVar.k("isVtaControlada")));
        setgxTv_Sdtsdt_CtrlArticulo_Isartresurtido(d0.boolval(dVar.k("isArtResurtido")));
        setgxTv_Sdtsdt_CtrlArticulo_Isfichatecnica(d0.boolval(dVar.k("isFichaTecnica")));
        setgxTv_Sdtsdt_CtrlArticulo_Isinfonutri(d0.boolval(dVar.k("isInfoNutri")));
        setgxTv_Sdtsdt_CtrlArticulo_Tiemposaldo(d0.lval(dVar.k("TiempoSaldo")));
        setgxTv_Sdtsdt_CtrlArticulo_Pedidoid(d0.lval(dVar.k("PedidoId")));
        setgxTv_Sdtsdt_CtrlArticulo_Envioexpress(d0.boolval(dVar.k("EnvioExpress")));
        setgxTv_Sdtsdt_CtrlArticulo_Carritovacio(d0.boolval(dVar.k("CarritoVacio")));
        setgxTv_Sdtsdt_CtrlArticulo_Contadorexpress(d0.lval(dVar.k("ContadorExpress")));
        setgxTv_Sdtsdt_CtrlArticulo_Imgformato(dVar.k("imgFormato"));
        setgxTv_Sdtsdt_CtrlArticulo_Imggloblo(dVar.k("imgGloblo"));
        setgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion(dVar.k("imgFlechaSeleccion"));
        setgxTv_Sdtsdt_CtrlArticulo_Istotalart(d0.boolval(dVar.k("isTotalArt")));
        setgxTv_Sdtsdt_CtrlArticulo_Productos(dVar.k("Productos"));
        setgxTv_Sdtsdt_CtrlArticulo_Imgoferta(dVar.k("imgOferta"));
        setgxTv_Sdtsdt_CtrlArticulo_Icolista(dVar.k("IcoLista"));
        setgxTv_Sdtsdt_CtrlArticulo_Icolistaagregado(dVar.k("IcoListaAgregado"));
        setgxTv_Sdtsdt_CtrlArticulo_Iconocancelacion(dVar.k("IconoCancelacion"));
        setgxTv_Sdtsdt_CtrlArticulo_Iconocierraaviso(dVar.k("IconoCierraAviso"));
        setgxTv_Sdtsdt_CtrlArticulo_Listajson(dVar.k("ListaJSON"));
        setgxTv_Sdtsdt_CtrlArticulo_Actuallistaid(d0.lval(dVar.k("ActualListaId")));
        setgxTv_Sdtsdt_CtrlArticulo_Texto(dVar.k("Texto"));
        setgxTv_Sdtsdt_CtrlArticulo_Listaid(d0.lval(dVar.k("ListaId")));
        setgxTv_Sdtsdt_CtrlArticulo_Icono((short) d0.lval(dVar.k("Icono")));
        setgxTv_Sdtsdt_CtrlArticulo_Sugeridosjson(dVar.k("SugeridosJSON"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) O.get(str);
    }

    public long getgxTv_Sdtsdt_CtrlArticulo_Actuallistaid() {
        return this.f16519h;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Carritovacio() {
        return this.f16528q;
    }

    public long getgxTv_Sdtsdt_CtrlArticulo_Contadorexpress() {
        return this.f16518g;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Envioexpress() {
        return this.f16527p;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Icolista() {
        return this.K;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Icolista_gxi() {
        return this.f16537z;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Icolistaagregado() {
        return this.L;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Icolistaagregado_gxi() {
        return this.A;
    }

    public short getgxTv_Sdtsdt_CtrlArticulo_Icono() {
        return this.f16513b;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Iconocancelacion() {
        return this.M;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Iconocancelacion_gxi() {
        return this.B;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Iconocierraaviso() {
        return this.N;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Iconocierraaviso_gxi() {
        return this.C;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion() {
        return this.I;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion_gxi() {
        return this.f16535x;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Imgformato() {
        return this.G;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Imgformato_gxi() {
        return this.f16533v;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Imggloblo() {
        return this.H;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Imggloblo_gxi() {
        return this.f16534w;
    }

    @k0
    public String getgxTv_Sdtsdt_CtrlArticulo_Imgoferta() {
        return this.J;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Imgoferta_gxi() {
        return this.f16536y;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Isartresurtido() {
        return this.f16524m;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Isfichatecnica() {
        return this.f16525n;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Isinfonutri() {
        return this.f16526o;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Ismsi() {
        return this.f16522k;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Istotalart() {
        return this.f16529r;
    }

    public boolean getgxTv_Sdtsdt_CtrlArticulo_Isvtacontrolada() {
        return this.f16523l;
    }

    public long getgxTv_Sdtsdt_CtrlArticulo_Listaid() {
        return this.f16520i;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Listajson() {
        return this.D;
    }

    public long getgxTv_Sdtsdt_CtrlArticulo_Pedidoid() {
        return this.f16517f;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Productos() {
        return this.f16532u;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Sugeridosjson() {
        return this.F;
    }

    public String getgxTv_Sdtsdt_CtrlArticulo_Texto() {
        return this.E;
    }

    public long getgxTv_Sdtsdt_CtrlArticulo_Tiemposaldo() {
        return this.f16516e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16531t = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16512a = (byte) 1;
        this.G = "";
        this.f16533v = "";
        this.H = "";
        this.f16534w = "";
        this.I = "";
        this.f16535x = "";
        this.f16532u = "";
        this.J = "";
        this.f16536y = "";
        this.K = "";
        this.f16537z = "";
        this.L = "";
        this.A = "";
        this.M = "";
        this.B = "";
        this.N = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.f16521j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16531t = false;
        this.f16521j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16515d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16521j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16514c = (short) 0;
                this.f16530s = false;
                if (d0.strcmp2(jVar.h0(), "isMsi")) {
                    this.f16522k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isVtaControlada")) {
                    this.f16523l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isArtResurtido")) {
                    this.f16524m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isFichaTecnica")) {
                    this.f16525n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isInfoNutri")) {
                    this.f16526o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TiempoSaldo")) {
                    this.f16516e = getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f16517f = getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EnvioExpress")) {
                    this.f16527p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoVacio")) {
                    this.f16528q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ContadorExpress")) {
                    this.f16518g = getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgFormato")) {
                    this.G = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgFormato_GXI")) {
                    this.f16533v = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgGloblo")) {
                    this.H = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgGloblo_GXI")) {
                    this.f16534w = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgFlechaSeleccion")) {
                    this.I = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgFlechaSeleccion_GXI")) {
                    this.f16535x = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "isTotalArt")) {
                    this.f16529r = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Productos")) {
                    this.f16532u = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgOferta")) {
                    this.J = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imgOferta_GXI")) {
                    this.f16536y = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoLista")) {
                    this.K = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoLista_GXI")) {
                    this.f16537z = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoListaAgregado")) {
                    this.L = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoListaAgregado_GXI")) {
                    this.A = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoCancelacion")) {
                    this.M = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoCancelacion_GXI")) {
                    this.B = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoCierraAviso")) {
                    this.N = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoCierraAviso_GXI")) {
                    this.C = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaJSON")) {
                    this.D = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ActualListaId")) {
                    this.f16519h = getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.E = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaId")) {
                    this.f16520i = getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f16513b = (short) getnumericvalue(jVar.m0());
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SugeridosJSON")) {
                    this.F = jVar.m0();
                    this.f16530s = true;
                    if (t02 > 0) {
                        this.f16514c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16530s) {
                    this.f16514c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16515d = (short) (this.f16515d + 1);
                if (this.f16514c == 0 || this.f16531t) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16521j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16515d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("isMsi", d0.trim(d0.booltostr(this.f16522k)));
        dVar.b("isVtaControlada", d0.trim(d0.booltostr(this.f16523l)));
        dVar.b("isArtResurtido", d0.trim(d0.booltostr(this.f16524m)));
        dVar.b("isFichaTecnica", d0.trim(d0.booltostr(this.f16525n)));
        dVar.b("isInfoNutri", d0.trim(d0.booltostr(this.f16526o)));
        dVar.b("TiempoSaldo", d0.trim(d0.str(this.f16516e, 10, 0)));
        dVar.b("PedidoId", d0.trim(d0.str(this.f16517f, 10, 0)));
        dVar.b("EnvioExpress", d0.trim(d0.booltostr(this.f16527p)));
        dVar.b("CarritoVacio", d0.trim(d0.booltostr(this.f16528q)));
        dVar.b("ContadorExpress", d0.trim(d0.str(this.f16518g, 10, 0)));
        String str = this.G;
        dVar.b("imgFormato", (str == null || str.length() != 0) ? d0.trim(this.G) : h2.r.b(this.f16533v));
        String str2 = this.H;
        dVar.b("imgGloblo", (str2 == null || str2.length() != 0) ? d0.trim(this.H) : h2.r.b(this.f16534w));
        String str3 = this.I;
        dVar.b("imgFlechaSeleccion", (str3 == null || str3.length() != 0) ? d0.trim(this.I) : h2.r.b(this.f16535x));
        dVar.b("isTotalArt", d0.trim(d0.booltostr(this.f16529r)));
        dVar.b("Productos", d0.trim(this.f16532u));
        String str4 = this.J;
        dVar.b("imgOferta", (str4 == null || str4.length() != 0) ? d0.trim(this.J) : h2.r.b(this.f16536y));
        String str5 = this.K;
        dVar.b("IcoLista", (str5 == null || str5.length() != 0) ? d0.trim(this.K) : h2.r.b(this.f16537z));
        String str6 = this.L;
        dVar.b("IcoListaAgregado", (str6 == null || str6.length() != 0) ? d0.trim(this.L) : h2.r.b(this.A));
        String str7 = this.M;
        dVar.b("IconoCancelacion", (str7 == null || str7.length() != 0) ? d0.trim(this.M) : h2.r.b(this.B));
        String str8 = this.N;
        dVar.b("IconoCierraAviso", (str8 == null || str8.length() != 0) ? d0.trim(this.N) : h2.r.b(this.C));
        dVar.b("ListaJSON", d0.trim(this.D));
        dVar.b("ActualListaId", d0.trim(d0.str(this.f16519h, 10, 0)));
        dVar.b("Texto", d0.trim(this.E));
        dVar.b("ListaId", d0.trim(d0.str(this.f16520i, 10, 0)));
        dVar.b("Icono", d0.trim(d0.str(this.f16513b, 4, 0)));
        dVar.b("SugeridosJSON", d0.trim(this.F));
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Actuallistaid(long j10) {
        this.f16512a = (byte) 0;
        this.f16519h = j10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Carritovacio(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16528q = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Contadorexpress(long j10) {
        this.f16512a = (byte) 0;
        this.f16518g = j10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Envioexpress(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16527p = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Icolista(String str) {
        this.f16512a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Icolista_gxi(String str) {
        this.f16512a = (byte) 0;
        this.f16537z = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Icolistaagregado(String str) {
        this.f16512a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Icolistaagregado_gxi(String str) {
        this.f16512a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Icono(short s10) {
        this.f16512a = (byte) 0;
        this.f16513b = s10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Iconocancelacion(String str) {
        this.f16512a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Iconocancelacion_gxi(String str) {
        this.f16512a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Iconocierraaviso(String str) {
        this.f16512a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Iconocierraaviso_gxi(String str) {
        this.f16512a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion(String str) {
        this.f16512a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgflechaseleccion_gxi(String str) {
        this.f16512a = (byte) 0;
        this.f16535x = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgformato(String str) {
        this.f16512a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgformato_gxi(String str) {
        this.f16512a = (byte) 0;
        this.f16533v = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imggloblo(String str) {
        this.f16512a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imggloblo_gxi(String str) {
        this.f16512a = (byte) 0;
        this.f16534w = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgoferta(String str) {
        this.f16512a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Imgoferta_gxi(String str) {
        this.f16512a = (byte) 0;
        this.f16536y = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Isartresurtido(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16524m = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Isfichatecnica(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16525n = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Isinfonutri(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16526o = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Ismsi(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16522k = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Istotalart(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16529r = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Isvtacontrolada(boolean z10) {
        this.f16512a = (byte) 0;
        this.f16523l = z10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Listaid(long j10) {
        this.f16512a = (byte) 0;
        this.f16520i = j10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Listajson(String str) {
        this.f16512a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Pedidoid(long j10) {
        this.f16512a = (byte) 0;
        this.f16517f = j10;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Productos(String str) {
        this.f16512a = (byte) 0;
        this.f16532u = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Sugeridosjson(String str) {
        this.f16512a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Texto(String str) {
        this.f16512a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_Sdtsdt_CtrlArticulo_Tiemposaldo(long j10) {
        this.f16512a = (byte) 0;
        this.f16516e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_CtrlArticulo(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_CtrlArticulo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCtrlArticulo";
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
        kVar.s("isMsi", d0.booltostr(this.f16522k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isVtaControlada", d0.booltostr(this.f16523l));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isArtResurtido", d0.booltostr(this.f16524m));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isFichaTecnica", d0.booltostr(this.f16525n));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isInfoNutri", d0.booltostr(this.f16526o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TiempoSaldo", d0.trim(d0.str(this.f16516e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f16517f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EnvioExpress", d0.booltostr(this.f16527p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoVacio", d0.booltostr(this.f16528q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ContadorExpress", d0.trim(d0.str(this.f16518g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgFormato", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgFormato_GXI", this.f16533v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgGloblo", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgGloblo_GXI", this.f16534w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgFlechaSeleccion", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgFlechaSeleccion_GXI", this.f16535x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("isTotalArt", d0.booltostr(this.f16529r));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Productos", this.f16532u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgOferta", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imgOferta_GXI", this.f16536y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoLista", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoLista_GXI", this.f16537z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoListaAgregado", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoListaAgregado_GXI", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoCancelacion", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoCancelacion_GXI", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoCierraAviso", this.N);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoCierraAviso_GXI", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaJSON", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ActualListaId", d0.trim(d0.str(this.f16519h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Texto", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaId", d0.trim(d0.str(this.f16520i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Icono", d0.trim(d0.str(this.f16513b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SugeridosJSON", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_CtrlArticulo(u0 u0Var) {
        super(u0Var, "Sdtsdt_CtrlArticulo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("isMsi", Boolean.valueOf(this.f16522k), false, false);
        AddObjectProperty("isVtaControlada", Boolean.valueOf(this.f16523l), false, false);
        AddObjectProperty("isArtResurtido", Boolean.valueOf(this.f16524m), false, false);
        AddObjectProperty("isFichaTecnica", Boolean.valueOf(this.f16525n), false, false);
        AddObjectProperty("isInfoNutri", Boolean.valueOf(this.f16526o), false, false);
        AddObjectProperty("TiempoSaldo", Long.valueOf(this.f16516e), false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f16517f), false, false);
        AddObjectProperty("EnvioExpress", Boolean.valueOf(this.f16527p), false, false);
        AddObjectProperty("CarritoVacio", Boolean.valueOf(this.f16528q), false, false);
        AddObjectProperty("ContadorExpress", Long.valueOf(this.f16518g), false, false);
        AddObjectProperty("imgFormato", this.G, false, false);
        AddObjectProperty("imgFormato_GXI", this.f16533v, false, false);
        AddObjectProperty("imgGloblo", this.H, false, false);
        AddObjectProperty("imgGloblo_GXI", this.f16534w, false, false);
        AddObjectProperty("imgFlechaSeleccion", this.I, false, false);
        AddObjectProperty("imgFlechaSeleccion_GXI", this.f16535x, false, false);
        AddObjectProperty("isTotalArt", Boolean.valueOf(this.f16529r), false, false);
        AddObjectProperty("Productos", this.f16532u, false, false);
        AddObjectProperty("imgOferta", this.J, false, false);
        AddObjectProperty("imgOferta_GXI", this.f16536y, false, false);
        AddObjectProperty("IcoLista", this.K, false, false);
        AddObjectProperty("IcoLista_GXI", this.f16537z, false, false);
        AddObjectProperty("IcoListaAgregado", this.L, false, false);
        AddObjectProperty("IcoListaAgregado_GXI", this.A, false, false);
        AddObjectProperty("IconoCancelacion", this.M, false, false);
        AddObjectProperty("IconoCancelacion_GXI", this.B, false, false);
        AddObjectProperty("IconoCierraAviso", this.N, false, false);
        AddObjectProperty("IconoCierraAviso_GXI", this.C, false, false);
        AddObjectProperty("ListaJSON", this.D, false, false);
        AddObjectProperty("ActualListaId", Long.valueOf(this.f16519h), false, false);
        AddObjectProperty("Texto", this.E, false, false);
        AddObjectProperty("ListaId", Long.valueOf(this.f16520i), false, false);
        AddObjectProperty("Icono", Short.valueOf(this.f16513b), false, false);
        AddObjectProperty("SugeridosJSON", this.F, false, false);
    }
}
