package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtListaPedidos_Item extends com.genexus.xml.c {
    private static HashMap M = new HashMap();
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

    /* renamed from: a, reason: collision with root package name */
    protected byte f16028a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16029b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16030c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16031d;

    /* renamed from: e, reason: collision with root package name */
    protected int f16032e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16033f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16034g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16035h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16036i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16037j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16038k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16039l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16040m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16041n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16042o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16043p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16044q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16045r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16046s;

    /* renamed from: t, reason: collision with root package name */
    protected String f16047t;

    /* renamed from: u, reason: collision with root package name */
    protected String f16048u;

    /* renamed from: v, reason: collision with root package name */
    protected String f16049v;

    /* renamed from: w, reason: collision with root package name */
    protected String f16050w;

    /* renamed from: x, reason: collision with root package name */
    protected String f16051x;

    /* renamed from: y, reason: collision with root package name */
    protected String f16052y;

    /* renamed from: z, reason: collision with root package name */
    protected String f16053z;

    public SdtsdtListaPedidos_Item() {
        this(new u0(SdtsdtListaPedidos_Item.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtsdtListaPedidos_Item_Pedidoid(d0.lval(dVar.k("PedidoId")));
        setgxTv_SdtsdtListaPedidos_Item_Pedidoetiqueta(dVar.k("PedidoEtiqueta"));
        setgxTv_SdtsdtListaPedidos_Item_Diaentrega(dVar.k("DiaEntrega"));
        setgxTv_SdtsdtListaPedidos_Item_Diames(dVar.k("DiaMes"));
        setgxTv_SdtsdtListaPedidos_Item_Horaentrega(dVar.k("HoraEntrega"));
        setgxTv_SdtsdtListaPedidos_Item_Tipoentrega(dVar.k("TipoEntrega"));
        setgxTv_SdtsdtListaPedidos_Item_Estatusverde(dVar.k("EstatusVerde"));
        setgxTv_SdtsdtListaPedidos_Item_Estatusnaranja(dVar.k("EstatusNaranja"));
        setgxTv_SdtsdtListaPedidos_Item_Estatusvino(dVar.k("EstatusVino"));
        setgxTv_SdtsdtListaPedidos_Item_Estatusgris(dVar.k("EstatusGris"));
        setgxTv_SdtsdtListaPedidos_Item_Imgboton(dVar.k("ImgBoton"));
        setgxTv_SdtsdtListaPedidos_Item_Estatusimg(dVar.k("EstatusImg"));
        setgxTv_SdtsdtListaPedidos_Item_Editable(d0.boolval(dVar.k("Editable")));
        setgxTv_SdtsdtListaPedidos_Item_Mensajeverde(dVar.k("MensajeVerde"));
        setgxTv_SdtsdtListaPedidos_Item_Mensajenaranja(dVar.k("MensajeNaranja"));
        setgxTv_SdtsdtListaPedidos_Item_Mensajevino(dVar.k("MensajeVino"));
        setgxTv_SdtsdtListaPedidos_Item_Sucursalid((int) d0.lval(dVar.k("SucursalId")));
        setgxTv_SdtsdtListaPedidos_Item_Sucursaldescripcion(dVar.k("SucursalDescripcion"));
        setgxTv_SdtsdtListaPedidos_Item_Horarioid(d0.lval(dVar.k("HorarioId")));
        setgxTv_SdtsdtListaPedidos_Item_Clientetipdir((short) d0.lval(dVar.k("ClienteTipDir")));
        setgxTv_SdtsdtListaPedidos_Item_Formapago(dVar.k("FormaPago"));
        setgxTv_SdtsdtListaPedidos_Item_Estatus(dVar.k("Estatus"));
        setgxTv_SdtsdtListaPedidos_Item_Timerimg(dVar.k("TimerImg"));
        setgxTv_SdtsdtListaPedidos_Item_Calendarimg(dVar.k("CalendarImg"));
        setgxTv_SdtsdtListaPedidos_Item_Statusorder(dVar.k("StatusOrder"));
        setgxTv_SdtsdtListaPedidos_Item_Fechaetiqueta(dVar.k("FechaEtiqueta"));
        setgxTv_SdtsdtListaPedidos_Item_Entregaetiqueta(dVar.k("EntregaEtiqueta"));
        setgxTv_SdtsdtListaPedidos_Item_Entregadomicilio(d0.boolval(dVar.k("EntregaDomicilio")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) M.get(str);
    }

    @k0
    public String getgxTv_SdtsdtListaPedidos_Item_Calendarimg() {
        return this.L;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Calendarimg_gxi() {
        return this.E;
    }

    public short getgxTv_SdtsdtListaPedidos_Item_Clientetipdir() {
        return this.f16029b;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Diaentrega() {
        return this.f16041n;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Diames() {
        return this.f16042o;
    }

    public boolean getgxTv_SdtsdtListaPedidos_Item_Editable() {
        return this.f16036i;
    }

    public boolean getgxTv_SdtsdtListaPedidos_Item_Entregadomicilio() {
        return this.f16037j;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Entregaetiqueta() {
        return this.H;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatus() {
        return this.C;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatusgris() {
        return this.f16048u;
    }

    @k0
    public String getgxTv_SdtsdtListaPedidos_Item_Estatusimg() {
        return this.J;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatusimg_gxi() {
        return this.f16050w;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatusnaranja() {
        return this.f16046s;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatusverde() {
        return this.f16045r;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Estatusvino() {
        return this.f16047t;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Fechaetiqueta() {
        return this.G;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Formapago() {
        return this.B;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Horaentrega() {
        return this.f16043p;
    }

    public long getgxTv_SdtsdtListaPedidos_Item_Horarioid() {
        return this.f16034g;
    }

    @k0
    public String getgxTv_SdtsdtListaPedidos_Item_Imgboton() {
        return this.I;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Imgboton_gxi() {
        return this.f16049v;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Mensajenaranja() {
        return this.f16052y;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Mensajeverde() {
        return this.f16051x;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Mensajevino() {
        return this.f16053z;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Pedidoetiqueta() {
        return this.f16040m;
    }

    public long getgxTv_SdtsdtListaPedidos_Item_Pedidoid() {
        return this.f16033f;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Statusorder() {
        return this.F;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Sucursaldescripcion() {
        return this.A;
    }

    public int getgxTv_SdtsdtListaPedidos_Item_Sucursalid() {
        return this.f16032e;
    }

    @k0
    public String getgxTv_SdtsdtListaPedidos_Item_Timerimg() {
        return this.K;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Timerimg_gxi() {
        return this.D;
    }

    public String getgxTv_SdtsdtListaPedidos_Item_Tipoentrega() {
        return this.f16044q;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16039l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16028a = (byte) 1;
        this.f16040m = "";
        this.f16041n = "";
        this.f16042o = "";
        this.f16043p = "";
        this.f16044q = "";
        this.f16045r = "";
        this.f16046s = "";
        this.f16047t = "";
        this.f16048u = "";
        this.I = "";
        this.f16049v = "";
        this.J = "";
        this.f16050w = "";
        this.f16051x = "";
        this.f16052y = "";
        this.f16053z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.K = "";
        this.D = "";
        this.L = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.f16035h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16039l = false;
        this.f16035h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16031d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16035h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16030c = (short) 0;
                this.f16038k = false;
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f16033f = getnumericvalue(jVar.m0());
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoEtiqueta")) {
                    this.f16040m = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaEntrega")) {
                    this.f16041n = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaMes")) {
                    this.f16042o = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraEntrega")) {
                    this.f16043p = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoEntrega")) {
                    this.f16044q = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusVerde")) {
                    this.f16045r = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusNaranja")) {
                    this.f16046s = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusVino")) {
                    this.f16047t = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusGris")) {
                    this.f16048u = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgBoton")) {
                    this.I = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgBoton_GXI")) {
                    this.f16049v = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusImg")) {
                    this.J = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EstatusImg_GXI")) {
                    this.f16050w = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Editable")) {
                    this.f16036i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MensajeVerde")) {
                    this.f16051x = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MensajeNaranja")) {
                    this.f16052y = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MensajeVino")) {
                    this.f16053z = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f16032e = (int) getnumericvalue(jVar.m0());
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalDescripcion")) {
                    this.A = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HorarioId")) {
                    this.f16034g = getnumericvalue(jVar.m0());
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteTipDir")) {
                    this.f16029b = (short) getnumericvalue(jVar.m0());
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FormaPago")) {
                    this.B = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Estatus")) {
                    this.C = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TimerImg")) {
                    this.K = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TimerImg_GXI")) {
                    this.D = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CalendarImg")) {
                    this.L = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CalendarImg_GXI")) {
                    this.E = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StatusOrder")) {
                    this.F = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaEtiqueta")) {
                    this.G = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EntregaEtiqueta")) {
                    this.H = jVar.m0();
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EntregaDomicilio")) {
                    this.f16037j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16038k = true;
                    if (t02 > 0) {
                        this.f16030c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16038k) {
                    this.f16030c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16031d = (short) (this.f16031d + 1);
                if (this.f16030c == 0 || this.f16039l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16035h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16031d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("PedidoId", d0.trim(d0.str(this.f16033f, 10, 0)));
        dVar.b("PedidoEtiqueta", d0.trim(this.f16040m));
        dVar.b("DiaEntrega", d0.trim(this.f16041n));
        dVar.b("DiaMes", d0.trim(this.f16042o));
        dVar.b("HoraEntrega", d0.trim(this.f16043p));
        dVar.b("TipoEntrega", d0.trim(this.f16044q));
        dVar.b("EstatusVerde", d0.trim(this.f16045r));
        dVar.b("EstatusNaranja", d0.trim(this.f16046s));
        dVar.b("EstatusVino", d0.trim(this.f16047t));
        dVar.b("EstatusGris", d0.trim(this.f16048u));
        String str = this.I;
        dVar.b("ImgBoton", (str == null || str.length() != 0) ? d0.trim(this.I) : h2.r.b(this.f16049v));
        String str2 = this.J;
        dVar.b("EstatusImg", (str2 == null || str2.length() != 0) ? d0.trim(this.J) : h2.r.b(this.f16050w));
        dVar.b("Editable", d0.trim(d0.booltostr(this.f16036i)));
        dVar.b("MensajeVerde", d0.trim(this.f16051x));
        dVar.b("MensajeNaranja", d0.trim(this.f16052y));
        dVar.b("MensajeVino", d0.trim(this.f16053z));
        dVar.b("SucursalId", d0.trim(d0.str(this.f16032e, 8, 0)));
        dVar.b("SucursalDescripcion", d0.trim(this.A));
        dVar.b("HorarioId", d0.trim(d0.str(this.f16034g, 10, 0)));
        dVar.b("ClienteTipDir", d0.trim(d0.str(this.f16029b, 4, 0)));
        dVar.b("FormaPago", d0.trim(this.B));
        dVar.b("Estatus", d0.trim(this.C));
        String str3 = this.K;
        dVar.b("TimerImg", (str3 == null || str3.length() != 0) ? d0.trim(this.K) : h2.r.b(this.D));
        String str4 = this.L;
        dVar.b("CalendarImg", (str4 == null || str4.length() != 0) ? d0.trim(this.L) : h2.r.b(this.E));
        dVar.b("StatusOrder", d0.trim(this.F));
        dVar.b("FechaEtiqueta", d0.trim(this.G));
        dVar.b("EntregaEtiqueta", d0.trim(this.H));
        dVar.b("EntregaDomicilio", d0.trim(d0.booltostr(this.f16037j)));
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Calendarimg(String str) {
        this.f16028a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Calendarimg_gxi(String str) {
        this.f16028a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Clientetipdir(short s10) {
        this.f16028a = (byte) 0;
        this.f16029b = s10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Diaentrega(String str) {
        this.f16028a = (byte) 0;
        this.f16041n = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Diames(String str) {
        this.f16028a = (byte) 0;
        this.f16042o = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Editable(boolean z10) {
        this.f16028a = (byte) 0;
        this.f16036i = z10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Entregadomicilio(boolean z10) {
        this.f16028a = (byte) 0;
        this.f16037j = z10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Entregaetiqueta(String str) {
        this.f16028a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatus(String str) {
        this.f16028a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusgris(String str) {
        this.f16028a = (byte) 0;
        this.f16048u = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusimg(String str) {
        this.f16028a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusimg_gxi(String str) {
        this.f16028a = (byte) 0;
        this.f16050w = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusnaranja(String str) {
        this.f16028a = (byte) 0;
        this.f16046s = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusverde(String str) {
        this.f16028a = (byte) 0;
        this.f16045r = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Estatusvino(String str) {
        this.f16028a = (byte) 0;
        this.f16047t = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Fechaetiqueta(String str) {
        this.f16028a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Formapago(String str) {
        this.f16028a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Horaentrega(String str) {
        this.f16028a = (byte) 0;
        this.f16043p = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Horarioid(long j10) {
        this.f16028a = (byte) 0;
        this.f16034g = j10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Imgboton(String str) {
        this.f16028a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Imgboton_gxi(String str) {
        this.f16028a = (byte) 0;
        this.f16049v = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Mensajenaranja(String str) {
        this.f16028a = (byte) 0;
        this.f16052y = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Mensajeverde(String str) {
        this.f16028a = (byte) 0;
        this.f16051x = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Mensajevino(String str) {
        this.f16028a = (byte) 0;
        this.f16053z = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Pedidoetiqueta(String str) {
        this.f16028a = (byte) 0;
        this.f16040m = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Pedidoid(long j10) {
        this.f16028a = (byte) 0;
        this.f16033f = j10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Statusorder(String str) {
        this.f16028a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Sucursaldescripcion(String str) {
        this.f16028a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Sucursalid(int i10) {
        this.f16028a = (byte) 0;
        this.f16032e = i10;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Timerimg(String str) {
        this.f16028a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Timerimg_gxi(String str) {
        this.f16028a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtsdtListaPedidos_Item_Tipoentrega(String str) {
        this.f16028a = (byte) 0;
        this.f16044q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtListaPedidos.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f16033f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoEtiqueta", this.f16040m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaEntrega", this.f16041n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaMes", this.f16042o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraEntrega", this.f16043p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoEntrega", this.f16044q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusVerde", this.f16045r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusNaranja", this.f16046s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusVino", this.f16047t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusGris", this.f16048u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgBoton", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgBoton_GXI", this.f16049v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusImg", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EstatusImg_GXI", this.f16050w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Editable", d0.booltostr(this.f16036i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MensajeVerde", this.f16051x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MensajeNaranja", this.f16052y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MensajeVino", this.f16053z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalId", d0.trim(d0.str(this.f16032e, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalDescripcion", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HorarioId", d0.trim(d0.str(this.f16034g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteTipDir", d0.trim(d0.str(this.f16029b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FormaPago", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Estatus", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TimerImg", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TimerImg_GXI", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CalendarImg", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CalendarImg_GXI", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StatusOrder", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaEtiqueta", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EntregaEtiqueta", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("EntregaDomicilio", d0.booltostr(this.f16037j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtListaPedidos_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtListaPedidos_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtListaPedidos_Item(u0 u0Var) {
        super(u0Var, "SdtsdtListaPedidos_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("PedidoId", Long.valueOf(this.f16033f), false, false);
        AddObjectProperty("PedidoEtiqueta", this.f16040m, false, false);
        AddObjectProperty("DiaEntrega", this.f16041n, false, false);
        AddObjectProperty("DiaMes", this.f16042o, false, false);
        AddObjectProperty("HoraEntrega", this.f16043p, false, false);
        AddObjectProperty("TipoEntrega", this.f16044q, false, false);
        AddObjectProperty("EstatusVerde", this.f16045r, false, false);
        AddObjectProperty("EstatusNaranja", this.f16046s, false, false);
        AddObjectProperty("EstatusVino", this.f16047t, false, false);
        AddObjectProperty("EstatusGris", this.f16048u, false, false);
        AddObjectProperty("ImgBoton", this.I, false, false);
        AddObjectProperty("ImgBoton_GXI", this.f16049v, false, false);
        AddObjectProperty("EstatusImg", this.J, false, false);
        AddObjectProperty("EstatusImg_GXI", this.f16050w, false, false);
        AddObjectProperty("Editable", Boolean.valueOf(this.f16036i), false, false);
        AddObjectProperty("MensajeVerde", this.f16051x, false, false);
        AddObjectProperty("MensajeNaranja", this.f16052y, false, false);
        AddObjectProperty("MensajeVino", this.f16053z, false, false);
        AddObjectProperty("SucursalId", Integer.valueOf(this.f16032e), false, false);
        AddObjectProperty("SucursalDescripcion", this.A, false, false);
        AddObjectProperty("HorarioId", Long.valueOf(this.f16034g), false, false);
        AddObjectProperty("ClienteTipDir", Short.valueOf(this.f16029b), false, false);
        AddObjectProperty("FormaPago", this.B, false, false);
        AddObjectProperty("Estatus", this.C, false, false);
        AddObjectProperty("TimerImg", this.K, false, false);
        AddObjectProperty("TimerImg_GXI", this.D, false, false);
        AddObjectProperty("CalendarImg", this.L, false, false);
        AddObjectProperty("CalendarImg_GXI", this.E, false, false);
        AddObjectProperty("StatusOrder", this.F, false, false);
        AddObjectProperty("FechaEtiqueta", this.G, false, false);
        AddObjectProperty("EntregaEtiqueta", this.H, false, false);
        AddObjectProperty("EntregaDomicilio", Boolean.valueOf(this.f16037j), false, false);
    }
}
