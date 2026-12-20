package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16816j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16817a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16818b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16819c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16820d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16821e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16822f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16823g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16824h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16825i;

    public Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual() {
        this(new u0(Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16816j.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Minimomonto() {
        return this.f16822f;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Minimopedidos() {
        return this.f16819c;
    }

    public short getgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Tipoevaluacion() {
        return this.f16818b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16825i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16817a = (byte) 1;
        this.f16822f = h2.k.f28513a;
        this.f16823g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16825i = false;
        this.f16823g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16821e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16823g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16820d = (short) 0;
                this.f16824h = false;
                if (d0.strcmp2(jVar.h0(), "tipoEvaluacion")) {
                    this.f16818b = (short) getnumericvalue(jVar.m0());
                    this.f16824h = true;
                    if (t02 > 0) {
                        this.f16820d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoMonto")) {
                    this.f16822f = h2.k.f(jVar.m0());
                    this.f16824h = true;
                    if (t02 > 0) {
                        this.f16820d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoPedidos")) {
                    this.f16819c = (short) getnumericvalue(jVar.m0());
                    this.f16824h = true;
                    if (t02 > 0) {
                        this.f16820d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16824h) {
                    this.f16820d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16821e = (short) (this.f16821e + 1);
                if (this.f16820d == 0 || this.f16825i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16823g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16821e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Minimomonto(BigDecimal bigDecimal) {
        this.f16817a = (byte) 0;
        this.f16822f = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Minimopedidos(short s10) {
        this.f16817a = (byte) 0;
        this.f16819c = s10;
    }

    public void setgxTv_Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual_Tipoevaluacion(short s10) {
        this.f16817a = (byte) 0;
        this.f16818b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripciones.suscripcionesItem.reglas.acumuladoMensual";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoEvaluacion", d0.trim(d0.str(this.f16818b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoMonto", d0.trim(d0.strNoRound(this.f16822f, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoPedidos", d0.trim(d0.str(this.f16819c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripciones_suscripcionesItem_reglas_acumuladoMensual");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoEvaluacion", Short.valueOf(this.f16818b), false, false);
        AddObjectProperty("minimoMonto", this.f16822f, false, false);
        AddObjectProperty("minimoPedidos", Short.valueOf(this.f16819c), false, false);
    }
}
