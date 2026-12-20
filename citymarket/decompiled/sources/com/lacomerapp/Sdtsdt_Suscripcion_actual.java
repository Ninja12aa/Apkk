package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual extends com.genexus.xml.c {

    /* renamed from: w, reason: collision with root package name */
    private static HashMap f16667w = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16668a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16669b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16670c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16671d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16672e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16673f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16674g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16675h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16676i;

    /* renamed from: j, reason: collision with root package name */
    protected long f16677j;

    /* renamed from: k, reason: collision with root package name */
    protected long f16678k;

    /* renamed from: l, reason: collision with root package name */
    protected long f16679l;

    /* renamed from: m, reason: collision with root package name */
    protected BigDecimal f16680m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16681n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16682o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f16683p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f16684q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f16685r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f16686s;

    /* renamed from: t, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_suscripcion f16687t;

    /* renamed from: u, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_acumuladoMensual f16688u;

    /* renamed from: v, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante f16689v;

    public Sdtsdt_Suscripcion_actual() {
        this(new u0(Sdtsdt_Suscripcion_actual.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16667w.get(str);
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensual getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensual() {
        if (this.f16688u == null) {
            this.f16688u = new Sdtsdt_Suscripcion_actual_acumuladoMensual(this.remoteHandle, this.context);
        }
        this.f16670c = (byte) 0;
        this.f16669b = (byte) 0;
        return this.f16688u;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensual_IsNull() {
        return this.f16688u == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensual_N() {
        return this.f16670c;
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensualfaltante() {
        if (this.f16689v == null) {
            this.f16689v = new Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante(this.remoteHandle, this.context);
        }
        this.f16671d = (byte) 0;
        this.f16669b = (byte) 0;
        return this.f16689v;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensualfaltante_IsNull() {
        return this.f16689v == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensualfaltante_N() {
        return this.f16671d;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Cumplemonedero() {
        return this.f16683p;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Diaspreviosrenovacion() {
        return this.f16675h;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Estatus() {
        return this.f16676i;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Folio() {
        return this.f16678k;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Notificarrenovacion() {
        return this.f16682o;
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripcion_actual_Pago() {
        return this.f16680m;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Pedidos() {
        return this.f16674g;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Puederenovar() {
        return this.f16684q;
    }

    public Sdtsdt_Suscripcion_actual_suscripcion getgxTv_Sdtsdt_Suscripcion_actual_Suscripcion() {
        if (this.f16687t == null) {
            this.f16687t = new Sdtsdt_Suscripcion_actual_suscripcion(this.remoteHandle, this.context);
        }
        this.f16668a = (byte) 0;
        this.f16669b = (byte) 0;
        return this.f16687t;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_Suscripcion_IsNull() {
        return this.f16687t == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_Suscripcion_N() {
        return this.f16668a;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Vigenciafin() {
        return this.f16677j;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_Vigenciaini() {
        return this.f16679l;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16686s = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16668a = (byte) 1;
        this.f16669b = (byte) 1;
        this.f16670c = (byte) 1;
        this.f16680m = h2.k.f28513a;
        this.f16671d = (byte) 1;
        this.f16681n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16686s = false;
        this.f16681n = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16673f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16681n) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16672e = (short) 0;
                this.f16685r = false;
                if (d0.strcmp2(jVar.h0(), "suscripcion")) {
                    if (this.f16687t == null) {
                        this.f16687t = new Sdtsdt_Suscripcion_actual_suscripcion(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16687t.readxml(jVar, "suscripcion");
                    this.f16685r = true;
                    if (readxml > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "notificarRenovacion")) {
                    this.f16682o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumuladoMensual")) {
                    if (this.f16688u == null) {
                        this.f16688u = new Sdtsdt_Suscripcion_actual_acumuladoMensual(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f16688u.readxml(jVar, "acumuladoMensual");
                    this.f16685r = true;
                    if (readxml2 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pedidos")) {
                    this.f16674g = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "diasPreviosRenovacion")) {
                    this.f16675h = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pago")) {
                    this.f16680m = h2.k.f(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cumpleMonedero")) {
                    this.f16683p = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumuladoMensualFaltante")) {
                    if (this.f16689v == null) {
                        this.f16689v = new Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f16689v.readxml(jVar, "acumuladoMensualFaltante");
                    this.f16685r = true;
                    if (readxml3 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f16676i = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaFin")) {
                    this.f16677j = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "puedeRenovar")) {
                    this.f16684q = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "folio")) {
                    this.f16678k = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "vigenciaIni")) {
                    this.f16679l = getnumericvalue(jVar.m0());
                    this.f16685r = true;
                    if (t02 > 0) {
                        this.f16672e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16685r) {
                    this.f16672e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16673f = (short) (this.f16673f + 1);
                if (this.f16672e == 0 || this.f16686s) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16681n);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16673f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.suscripcion", dVar);
        Sdtsdt_Suscripcion_actual_suscripcion sdtsdt_Suscripcion_actual_suscripcion = this.f16687t;
        if (sdtsdt_Suscripcion_actual_suscripcion != null) {
            sdtsdt_Suscripcion_actual_suscripcion.sdttoentity(j10);
        }
        dVar.b("suscripcion", j10);
        dVar.b("notificarRenovacion", d0.trim(d0.booltostr(this.f16682o)));
        b2.d j11 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.acumuladoMensual", dVar);
        Sdtsdt_Suscripcion_actual_acumuladoMensual sdtsdt_Suscripcion_actual_acumuladoMensual = this.f16688u;
        if (sdtsdt_Suscripcion_actual_acumuladoMensual != null) {
            sdtsdt_Suscripcion_actual_acumuladoMensual.sdttoentity(j11);
        }
        dVar.b("acumuladoMensual", j11);
        dVar.b("pedidos", d0.trim(d0.str(this.f16674g, 10, 0)));
        dVar.b("diasPreviosRenovacion", d0.trim(d0.str(this.f16675h, 10, 0)));
        dVar.b("pago", d0.trim(d0.str(this.f16680m, 10, 2)));
        dVar.b("cumpleMonedero", d0.trim(d0.booltostr(this.f16683p)));
        b2.d j12 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.acumuladoMensualFaltante", dVar);
        Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante sdtsdt_Suscripcion_actual_acumuladoMensualFaltante = this.f16689v;
        if (sdtsdt_Suscripcion_actual_acumuladoMensualFaltante != null) {
            sdtsdt_Suscripcion_actual_acumuladoMensualFaltante.sdttoentity(j12);
        }
        dVar.b("acumuladoMensualFaltante", j12);
        dVar.b("estatus", d0.trim(d0.str(this.f16676i, 10, 0)));
        dVar.b("vigenciaFin", d0.trim(d0.str(this.f16677j, 15, 0)));
        dVar.b("puedeRenovar", d0.trim(d0.booltostr(this.f16684q)));
        dVar.b("folio", d0.trim(d0.str(this.f16678k, 10, 0)));
        dVar.b("vigenciaIni", d0.trim(d0.str(this.f16679l, 15, 0)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensual(Sdtsdt_Suscripcion_actual_acumuladoMensual sdtsdt_Suscripcion_actual_acumuladoMensual) {
        this.f16670c = (byte) 0;
        this.f16669b = (byte) 0;
        this.f16688u = sdtsdt_Suscripcion_actual_acumuladoMensual;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensual_SetNull() {
        this.f16670c = (byte) 1;
        this.f16688u = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensualfaltante(Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante sdtsdt_Suscripcion_actual_acumuladoMensualFaltante) {
        this.f16671d = (byte) 0;
        this.f16669b = (byte) 0;
        this.f16689v = sdtsdt_Suscripcion_actual_acumuladoMensualFaltante;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Acumuladomensualfaltante_SetNull() {
        this.f16671d = (byte) 1;
        this.f16689v = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Cumplemonedero(boolean z10) {
        this.f16669b = (byte) 0;
        this.f16683p = z10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Diaspreviosrenovacion(long j10) {
        this.f16669b = (byte) 0;
        this.f16675h = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Estatus(long j10) {
        this.f16669b = (byte) 0;
        this.f16676i = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Folio(long j10) {
        this.f16669b = (byte) 0;
        this.f16678k = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Notificarrenovacion(boolean z10) {
        this.f16669b = (byte) 0;
        this.f16682o = z10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Pago(BigDecimal bigDecimal) {
        this.f16669b = (byte) 0;
        this.f16680m = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Pedidos(long j10) {
        this.f16669b = (byte) 0;
        this.f16674g = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Puederenovar(boolean z10) {
        this.f16669b = (byte) 0;
        this.f16684q = z10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Suscripcion(Sdtsdt_Suscripcion_actual_suscripcion sdtsdt_Suscripcion_actual_suscripcion) {
        this.f16668a = (byte) 0;
        this.f16669b = (byte) 0;
        this.f16687t = sdtsdt_Suscripcion_actual_suscripcion;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Suscripcion_SetNull() {
        this.f16668a = (byte) 1;
        this.f16687t = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Vigenciafin(long j10) {
        this.f16669b = (byte) 0;
        this.f16677j = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_Vigenciaini(long j10) {
        this.f16669b = (byte) 0;
        this.f16679l = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual");
        this.f16687t = null;
        this.f16688u = null;
        this.f16689v = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f16687t != null) {
            this.f16687t.writexml(kVar, "suscripcion", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("notificarRenovacion", d0.booltostr(this.f16682o));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16688u != null) {
            this.f16688u.writexml(kVar, "acumuladoMensual", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("pedidos", d0.trim(d0.str(this.f16674g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("diasPreviosRenovacion", d0.trim(d0.str(this.f16675h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pago", d0.trim(d0.strNoRound(this.f16680m, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cumpleMonedero", d0.booltostr(this.f16683p));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16689v != null) {
            this.f16689v.writexml(kVar, "acumuladoMensualFaltante", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f16676i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigenciaFin", d0.trim(d0.str(this.f16677j, 15, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("puedeRenovar", d0.booltostr(this.f16684q));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("folio", d0.trim(d0.str(this.f16678k, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("vigenciaIni", d0.trim(d0.str(this.f16679l, 15, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual");
        this.f16687t = null;
        this.f16688u = null;
        this.f16689v = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_Suscripcion_actual_suscripcion sdtsdt_Suscripcion_actual_suscripcion = this.f16687t;
        if (sdtsdt_Suscripcion_actual_suscripcion != null) {
            AddObjectProperty("suscripcion", sdtsdt_Suscripcion_actual_suscripcion, false, false);
        }
        AddObjectProperty("notificarRenovacion", Boolean.valueOf(this.f16682o), false, false);
        Sdtsdt_Suscripcion_actual_acumuladoMensual sdtsdt_Suscripcion_actual_acumuladoMensual = this.f16688u;
        if (sdtsdt_Suscripcion_actual_acumuladoMensual != null) {
            AddObjectProperty("acumuladoMensual", sdtsdt_Suscripcion_actual_acumuladoMensual, false, false);
        }
        AddObjectProperty("pedidos", Long.valueOf(this.f16674g), false, false);
        AddObjectProperty("diasPreviosRenovacion", Long.valueOf(this.f16675h), false, false);
        AddObjectProperty("pago", this.f16680m, false, false);
        AddObjectProperty("cumpleMonedero", Boolean.valueOf(this.f16683p), false, false);
        Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante sdtsdt_Suscripcion_actual_acumuladoMensualFaltante = this.f16689v;
        if (sdtsdt_Suscripcion_actual_acumuladoMensualFaltante != null) {
            AddObjectProperty("acumuladoMensualFaltante", sdtsdt_Suscripcion_actual_acumuladoMensualFaltante, false, false);
        }
        AddObjectProperty("estatus", Long.valueOf(this.f16676i), false, false);
        AddObjectProperty("vigenciaFin", Long.valueOf(this.f16677j), false, false);
        AddObjectProperty("puedeRenovar", Boolean.valueOf(this.f16684q), false, false);
        AddObjectProperty("folio", Long.valueOf(this.f16678k), false, false);
        AddObjectProperty("vigenciaIni", Long.valueOf(this.f16679l), false, false);
    }
}
