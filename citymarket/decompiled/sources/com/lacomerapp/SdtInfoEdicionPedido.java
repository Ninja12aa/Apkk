package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtInfoEdicionPedido extends com.genexus.xml.c {
    private static HashMap L = new HashMap();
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
    protected SdtInfoEdicionPedido_InformacionPago K;

    /* renamed from: a, reason: collision with root package name */
    protected byte f9609a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9610b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9611c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f9612d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9613e;

    /* renamed from: f, reason: collision with root package name */
    protected short f9614f;

    /* renamed from: g, reason: collision with root package name */
    protected short f9615g;

    /* renamed from: h, reason: collision with root package name */
    protected short f9616h;

    /* renamed from: i, reason: collision with root package name */
    protected int f9617i;

    /* renamed from: j, reason: collision with root package name */
    protected int f9618j;

    /* renamed from: k, reason: collision with root package name */
    protected int f9619k;

    /* renamed from: l, reason: collision with root package name */
    protected int f9620l;

    /* renamed from: m, reason: collision with root package name */
    protected int f9621m;

    /* renamed from: n, reason: collision with root package name */
    protected long f9622n;

    /* renamed from: o, reason: collision with root package name */
    protected long f9623o;

    /* renamed from: p, reason: collision with root package name */
    protected long f9624p;

    /* renamed from: q, reason: collision with root package name */
    protected long f9625q;

    /* renamed from: r, reason: collision with root package name */
    protected long f9626r;

    /* renamed from: s, reason: collision with root package name */
    protected BigDecimal f9627s;

    /* renamed from: t, reason: collision with root package name */
    protected String f9628t;

    /* renamed from: u, reason: collision with root package name */
    protected String f9629u;

    /* renamed from: v, reason: collision with root package name */
    protected boolean f9630v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f9631w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f9632x;

    /* renamed from: y, reason: collision with root package name */
    protected boolean f9633y;

    /* renamed from: z, reason: collision with root package name */
    protected boolean f9634z;

    public SdtInfoEdicionPedido() {
        this(new u0(SdtInfoEdicionPedido.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) L.get(str);
    }

    public long getgxTv_SdtInfoEdicionPedido_Anterior_carritoid() {
        return this.f9625q;
    }

    public String getgxTv_SdtInfoEdicionPedido_Anterior_formato() {
        return this.F;
    }

    public long getgxTv_SdtInfoEdicionPedido_Anterior_pedidoid() {
        return this.f9626r;
    }

    public String getgxTv_SdtInfoEdicionPedido_Anterior_sucursaldescripcion() {
        return this.E;
    }

    public int getgxTv_SdtInfoEdicionPedido_Anterior_sucursalid() {
        return this.f9620l;
    }

    public int getgxTv_SdtInfoEdicionPedido_Anterior_sucursalvirtualid() {
        return this.f9621m;
    }

    public long getgxTv_SdtInfoEdicionPedido_Carritoid() {
        return this.f9624p;
    }

    public long getgxTv_SdtInfoEdicionPedido_Clienteid() {
        return this.f9622n;
    }

    public short getgxTv_SdtInfoEdicionPedido_Clientetipdir() {
        return this.f9614f;
    }

    public String getgxTv_SdtInfoEdicionPedido_Codigopostal() {
        return this.f9628t;
    }

    public boolean getgxTv_SdtInfoEdicionPedido_Desucursalvirtual() {
        return this.f9630v;
    }

    public String getgxTv_SdtInfoEdicionPedido_Direccion() {
        return this.D;
    }

    public String getgxTv_SdtInfoEdicionPedido_Fechatexto() {
        return this.I;
    }

    public byte getgxTv_SdtInfoEdicionPedido_Formapago() {
        return this.f9610b;
    }

    public int getgxTv_SdtInfoEdicionPedido_Horarioid() {
        return this.f9619k;
    }

    public String getgxTv_SdtInfoEdicionPedido_Horatexto() {
        return this.H;
    }

    public SdtInfoEdicionPedido_InformacionPago getgxTv_SdtInfoEdicionPedido_Informacionpago() {
        if (this.K == null) {
            this.K = new SdtInfoEdicionPedido_InformacionPago(this.remoteHandle, this.context);
        }
        this.f9612d = (byte) 0;
        this.f9609a = (byte) 0;
        return this.K;
    }

    public boolean getgxTv_SdtInfoEdicionPedido_Informacionpago_IsNull() {
        return this.K == null;
    }

    public byte getgxTv_SdtInfoEdicionPedido_Informacionpago_N() {
        return this.f9612d;
    }

    public String getgxTv_SdtInfoEdicionPedido_Observaciones() {
        return this.B;
    }

    public boolean getgxTv_SdtInfoEdicionPedido_Pagado() {
        return this.f9632x;
    }

    public boolean getgxTv_SdtInfoEdicionPedido_Pagoenlinea() {
        return this.f9631w;
    }

    public long getgxTv_SdtInfoEdicionPedido_Pedidoid() {
        return this.f9623o;
    }

    public byte getgxTv_SdtInfoEdicionPedido_Pedidoorigen() {
        return this.f9611c;
    }

    public String getgxTv_SdtInfoEdicionPedido_Respaldocarritojson() {
        return this.J;
    }

    public String getgxTv_SdtInfoEdicionPedido_Sucursaldescripcion() {
        return this.A;
    }

    public int getgxTv_SdtInfoEdicionPedido_Sucursalid() {
        return this.f9617i;
    }

    public int getgxTv_SdtInfoEdicionPedido_Sucursalvirtualid() {
        return this.f9618j;
    }

    public short getgxTv_SdtInfoEdicionPedido_Tipoentrega() {
        return this.f9613e;
    }

    public String getgxTv_SdtInfoEdicionPedido_Tipoentregatexto() {
        return this.G;
    }

    public String getgxTv_SdtInfoEdicionPedido_Tipopago() {
        return this.C;
    }

    public BigDecimal getgxTv_SdtInfoEdicionPedido_Total() {
        return this.f9627s;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9634z = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9609a = (byte) 1;
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f9628t = "";
        this.f9627s = h2.k.f28513a;
        this.f9612d = (byte) 1;
        this.f9629u = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9634z = false;
        this.f9629u = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9616h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9629u) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9615g = (short) 0;
                this.f9633y = false;
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f9622n = getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f9623o = getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f9617i = (int) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalDescripcion")) {
                    this.A = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalVirtualId")) {
                    this.f9618j = (int) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Observaciones")) {
                    this.B = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoEntrega")) {
                    this.f9613e = (short) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoPago")) {
                    this.C = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FormaPago")) {
                    this.f9610b = (byte) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HorarioId")) {
                    this.f9619k = (int) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteTipDir")) {
                    this.f9614f = (short) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Direccion")) {
                    this.D = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f9624p = getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_CarritoId")) {
                    this.f9625q = getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_SucursalId")) {
                    this.f9620l = (int) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_SucursalDescripcion")) {
                    this.E = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_Formato")) {
                    this.F = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_SucursalVirtualId")) {
                    this.f9621m = (int) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeSucursalVirtual")) {
                    this.f9630v = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anterior_PedidoId")) {
                    this.f9626r = getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoEntregaTexto")) {
                    this.G = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraTexto")) {
                    this.H = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaTexto")) {
                    this.I = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RespaldoCarritoJson")) {
                    this.J = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoOrigen")) {
                    this.f9611c = (byte) getnumericvalue(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CodigoPostal")) {
                    this.f9628t = jVar.m0();
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PagoEnLinea")) {
                    this.f9631w = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f9627s = h2.k.f(jVar.m0());
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pagado")) {
                    this.f9632x = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f9633y = true;
                    if (t02 > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "InformacionPago")) {
                    if (this.K == null) {
                        this.K = new SdtInfoEdicionPedido_InformacionPago(this.remoteHandle, this.context);
                    }
                    short readxml = this.K.readxml(jVar, "InformacionPago");
                    this.f9633y = true;
                    if (readxml > 0) {
                        this.f9615g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9633y) {
                    this.f9615g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9616h = (short) (this.f9616h + 1);
                if (this.f9615g == 0 || this.f9634z) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9629u);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9616h * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ClienteId", d0.trim(d0.str(this.f9622n, 10, 0)));
        dVar.b("PedidoId", d0.trim(d0.str(this.f9623o, 10, 0)));
        dVar.b("SucursalId", d0.trim(d0.str(this.f9617i, 8, 0)));
        dVar.b("SucursalDescripcion", d0.trim(this.A));
        dVar.b("SucursalVirtualId", d0.trim(d0.str(this.f9618j, 8, 0)));
        dVar.b("Observaciones", d0.trim(this.B));
        dVar.b("TipoEntrega", d0.trim(d0.str(this.f9613e, 4, 0)));
        dVar.b("TipoPago", d0.trim(this.C));
        dVar.b("FormaPago", d0.trim(d0.str(this.f9610b, 2, 0)));
        dVar.b("HorarioId", d0.trim(d0.str(this.f9619k, 8, 0)));
        dVar.b("ClienteTipDir", d0.trim(d0.str(this.f9614f, 4, 0)));
        dVar.b("Direccion", d0.trim(this.D));
        dVar.b("CarritoId", d0.trim(d0.str(this.f9624p, 14, 0)));
        dVar.b("Anterior_CarritoId", d0.trim(d0.str(this.f9625q, 14, 0)));
        dVar.b("Anterior_SucursalId", d0.trim(d0.str(this.f9620l, 8, 0)));
        dVar.b("Anterior_SucursalDescripcion", d0.trim(this.E));
        dVar.b("Anterior_Formato", d0.trim(this.F));
        dVar.b("Anterior_SucursalVirtualId", d0.trim(d0.str(this.f9621m, 8, 0)));
        dVar.b("DeSucursalVirtual", d0.trim(d0.booltostr(this.f9630v)));
        dVar.b("Anterior_PedidoId", d0.trim(d0.str(this.f9626r, 10, 0)));
        dVar.b("TipoEntregaTexto", d0.trim(this.G));
        dVar.b("HoraTexto", d0.trim(this.H));
        dVar.b("FechaTexto", d0.trim(this.I));
        dVar.b("RespaldoCarritoJson", d0.trim(this.J));
        dVar.b("PedidoOrigen", d0.trim(d0.str(this.f9611c, 2, 0)));
        dVar.b("CodigoPostal", d0.trim(this.f9628t));
        dVar.b("PagoEnLinea", d0.trim(d0.booltostr(this.f9631w)));
        dVar.b("Total", d0.trim(d0.str(this.f9627s, 18, 2)));
        dVar.b("Pagado", d0.trim(d0.booltostr(this.f9632x)));
        b2.d j10 = b2.a.f5233a.j("", "InfoEdicionPedido.InformacionPago", dVar);
        SdtInfoEdicionPedido_InformacionPago sdtInfoEdicionPedido_InformacionPago = this.K;
        if (sdtInfoEdicionPedido_InformacionPago != null) {
            sdtInfoEdicionPedido_InformacionPago.sdttoentity(j10);
        }
        dVar.b("InformacionPago", j10);
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_carritoid(long j10) {
        this.f9609a = (byte) 0;
        this.f9625q = j10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_formato(String str) {
        this.f9609a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_pedidoid(long j10) {
        this.f9609a = (byte) 0;
        this.f9626r = j10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_sucursaldescripcion(String str) {
        this.f9609a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_sucursalid(int i10) {
        this.f9609a = (byte) 0;
        this.f9620l = i10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Anterior_sucursalvirtualid(int i10) {
        this.f9609a = (byte) 0;
        this.f9621m = i10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Carritoid(long j10) {
        this.f9609a = (byte) 0;
        this.f9624p = j10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Clienteid(long j10) {
        this.f9609a = (byte) 0;
        this.f9622n = j10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Clientetipdir(short s10) {
        this.f9609a = (byte) 0;
        this.f9614f = s10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Codigopostal(String str) {
        this.f9609a = (byte) 0;
        this.f9628t = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Desucursalvirtual(boolean z10) {
        this.f9609a = (byte) 0;
        this.f9630v = z10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Direccion(String str) {
        this.f9609a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Fechatexto(String str) {
        this.f9609a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Formapago(byte b10) {
        this.f9609a = (byte) 0;
        this.f9610b = b10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Horarioid(int i10) {
        this.f9609a = (byte) 0;
        this.f9619k = i10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Horatexto(String str) {
        this.f9609a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Informacionpago(SdtInfoEdicionPedido_InformacionPago sdtInfoEdicionPedido_InformacionPago) {
        this.f9612d = (byte) 0;
        this.f9609a = (byte) 0;
        this.K = sdtInfoEdicionPedido_InformacionPago;
    }

    public void setgxTv_SdtInfoEdicionPedido_Informacionpago_SetNull() {
        this.f9612d = (byte) 1;
        this.K = null;
    }

    public void setgxTv_SdtInfoEdicionPedido_Observaciones(String str) {
        this.f9609a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Pagado(boolean z10) {
        this.f9609a = (byte) 0;
        this.f9632x = z10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Pagoenlinea(boolean z10) {
        this.f9609a = (byte) 0;
        this.f9631w = z10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Pedidoid(long j10) {
        this.f9609a = (byte) 0;
        this.f9623o = j10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Pedidoorigen(byte b10) {
        this.f9609a = (byte) 0;
        this.f9611c = b10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Respaldocarritojson(String str) {
        this.f9609a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Sucursaldescripcion(String str) {
        this.f9609a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Sucursalid(int i10) {
        this.f9609a = (byte) 0;
        this.f9617i = i10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Sucursalvirtualid(int i10) {
        this.f9609a = (byte) 0;
        this.f9618j = i10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Tipoentrega(short s10) {
        this.f9609a = (byte) 0;
        this.f9613e = s10;
    }

    public void setgxTv_SdtInfoEdicionPedido_Tipoentregatexto(String str) {
        this.f9609a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Tipopago(String str) {
        this.f9609a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtInfoEdicionPedido_Total(BigDecimal bigDecimal) {
        this.f9609a = (byte) 0;
        this.f9627s = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtInfoEdicionPedido(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtInfoEdicionPedido");
        this.K = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "InfoEdicionPedido";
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
        kVar.s("ClienteId", d0.trim(d0.str(this.f9622n, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f9623o, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f9617i, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalDescripcion", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalVirtualId", d0.trim(d0.str(this.f9618j, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Observaciones", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoEntrega", d0.trim(d0.str(this.f9613e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoPago", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FormaPago", d0.trim(d0.str(this.f9610b, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HorarioId", d0.trim(d0.str(this.f9619k, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteTipDir", d0.trim(d0.str(this.f9614f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Direccion", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f9624p, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_CarritoId", d0.trim(d0.str(this.f9625q, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_SucursalId", d0.trim(d0.str(this.f9620l, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_SucursalDescripcion", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_Formato", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_SucursalVirtualId", d0.trim(d0.str(this.f9621m, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeSucursalVirtual", d0.booltostr(this.f9630v));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Anterior_PedidoId", d0.trim(d0.str(this.f9626r, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoEntregaTexto", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraTexto", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaTexto", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RespaldoCarritoJson", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoOrigen", d0.trim(d0.str(this.f9611c, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CodigoPostal", this.f9628t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PagoEnLinea", d0.booltostr(this.f9631w));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f9627s, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pagado", d0.booltostr(this.f9632x));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.K != null) {
            this.K.writexml(kVar, "InformacionPago", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtInfoEdicionPedido(u0 u0Var) {
        super(u0Var, "SdtInfoEdicionPedido");
        this.K = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteId", Long.valueOf(this.f9622n), false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f9623o), false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f9617i), false, false);
        AddObjectProperty("SucursalDescripcion", this.A, false, false);
        AddObjectProperty("SucursalVirtualId", Integer.valueOf(this.f9618j), false, false);
        AddObjectProperty("Observaciones", this.B, false, false);
        AddObjectProperty("TipoEntrega", Short.valueOf(this.f9613e), false, false);
        AddObjectProperty("TipoPago", this.C, false, false);
        AddObjectProperty("FormaPago", Byte.valueOf(this.f9610b), false, false);
        AddObjectProperty("HorarioId", Integer.valueOf(this.f9619k), false, false);
        AddObjectProperty("ClienteTipDir", Short.valueOf(this.f9614f), false, false);
        AddObjectProperty("Direccion", this.D, false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f9624p), false, false);
        AddObjectProperty("Anterior_CarritoId", Long.valueOf(this.f9625q), false, false);
        AddObjectProperty("Anterior_SucursalId", Integer.valueOf(this.f9620l), false, false);
        AddObjectProperty("Anterior_SucursalDescripcion", this.E, false, false);
        AddObjectProperty("Anterior_Formato", this.F, false, false);
        AddObjectProperty("Anterior_SucursalVirtualId", Integer.valueOf(this.f9621m), false, false);
        AddObjectProperty("DeSucursalVirtual", Boolean.valueOf(this.f9630v), false, false);
        AddObjectProperty("Anterior_PedidoId", Long.valueOf(this.f9626r), false, false);
        AddObjectProperty("TipoEntregaTexto", this.G, false, false);
        AddObjectProperty("HoraTexto", this.H, false, false);
        AddObjectProperty("FechaTexto", this.I, false, false);
        AddObjectProperty("RespaldoCarritoJson", this.J, false, false);
        AddObjectProperty("PedidoOrigen", Byte.valueOf(this.f9611c), false, false);
        AddObjectProperty("CodigoPostal", this.f9628t, false, false);
        AddObjectProperty("PagoEnLinea", Boolean.valueOf(this.f9631w), false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f9627s, 18, 2)), false, false);
        AddObjectProperty("Pagado", Boolean.valueOf(this.f9632x), false, false);
        SdtInfoEdicionPedido_InformacionPago sdtInfoEdicionPedido_InformacionPago = this.K;
        if (sdtInfoEdicionPedido_InformacionPago != null) {
            AddObjectProperty("InformacionPago", sdtInfoEdicionPedido_InformacionPago, false, false);
        }
    }
}
