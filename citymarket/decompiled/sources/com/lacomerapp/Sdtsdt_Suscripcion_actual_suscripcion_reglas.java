package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_suscripcion_reglas extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f16741l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16742a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16743b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16744c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16745d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16746e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16747f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16748g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16749h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16750i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16751j;

    /* renamed from: k, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual f16752k;

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas() {
        this(new u0(Sdtsdt_Suscripcion_actual_suscripcion_reglas.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16741l.get(str);
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Acumuladomensual() {
        if (this.f16752k == null) {
            this.f16752k = new Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual(this.remoteHandle, this.context);
        }
        this.f16743b = (byte) 0;
        this.f16742a = (byte) 0;
        return this.f16752k;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Acumuladomensual_IsNull() {
        return this.f16752k == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Acumuladomensual_N() {
        return this.f16743b;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Maxpedidosmes() {
        return this.f16746e;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Montominimopedido() {
        return this.f16747f;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Requieremonedero() {
        return this.f16749h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16751j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16742a = (byte) 1;
        this.f16743b = (byte) 1;
        this.f16748g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16751j = false;
        this.f16748g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16745d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16748g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16744c = (short) 0;
                this.f16750i = false;
                if (d0.strcmp2(jVar.h0(), "requiereMonedero")) {
                    this.f16749h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16750i = true;
                    if (t02 > 0) {
                        this.f16744c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "acumuladoMensual")) {
                    if (this.f16752k == null) {
                        this.f16752k = new Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16752k.readxml(jVar, "acumuladoMensual");
                    this.f16750i = true;
                    if (readxml > 0) {
                        this.f16744c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "maxPedidosMes")) {
                    this.f16746e = getnumericvalue(jVar.m0());
                    this.f16750i = true;
                    if (t02 > 0) {
                        this.f16744c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "montoMinimoPedido")) {
                    this.f16747f = getnumericvalue(jVar.m0());
                    this.f16750i = true;
                    if (t02 > 0) {
                        this.f16744c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16750i) {
                    this.f16744c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16745d = (short) (this.f16745d + 1);
                if (this.f16744c == 0 || this.f16751j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16748g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16745d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("requiereMonedero", d0.trim(d0.booltostr(this.f16749h)));
        b2.d j10 = b2.a.f5233a.j("", "sdt_Suscripcion.actual.suscripcion.reglas.acumuladoMensual", dVar);
        Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual = this.f16752k;
        if (sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual != null) {
            sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual.sdttoentity(j10);
        }
        dVar.b("acumuladoMensual", j10);
        dVar.b("maxPedidosMes", d0.trim(d0.str(this.f16746e, 10, 0)));
        dVar.b("montoMinimoPedido", d0.trim(d0.str(this.f16747f, 10, 0)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Acumuladomensual(Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual) {
        this.f16743b = (byte) 0;
        this.f16742a = (byte) 0;
        this.f16752k = sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Acumuladomensual_SetNull() {
        this.f16743b = (byte) 1;
        this.f16752k = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Maxpedidosmes(long j10) {
        this.f16742a = (byte) 0;
        this.f16746e = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Montominimopedido(long j10) {
        this.f16742a = (byte) 0;
        this.f16747f = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_Requieremonedero(boolean z10) {
        this.f16742a = (byte) 0;
        this.f16749h = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_reglas");
        this.f16752k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.suscripcion.reglas";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("requiereMonedero", d0.booltostr(this.f16749h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16752k != null) {
            this.f16752k.writexml(kVar, "acumuladoMensual", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("maxPedidosMes", d0.trim(d0.str(this.f16746e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("montoMinimoPedido", d0.trim(d0.str(this.f16747f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_reglas");
        this.f16752k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("requiereMonedero", Boolean.valueOf(this.f16749h), false, false);
        Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual = this.f16752k;
        if (sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual != null) {
            AddObjectProperty("acumuladoMensual", sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual, false, false);
        }
        AddObjectProperty("maxPedidosMes", Long.valueOf(this.f16746e), false, false);
        AddObjectProperty("montoMinimoPedido", Long.valueOf(this.f16747f), false, false);
    }
}
