package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcSuscripciones_reglas_acumuladoMensual extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f15342j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15343a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15344b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15345c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15346d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15347e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15348f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15349g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15350h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15351i;

    public SdtcSuscripciones_reglas_acumuladoMensual() {
        this(new u0(SdtcSuscripciones_reglas_acumuladoMensual.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15342j.get(str);
    }

    public BigDecimal getgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Minimomonto() {
        return this.f15348f;
    }

    public short getgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Minimopedidos() {
        return this.f15345c;
    }

    public short getgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Tipoevaluacion() {
        return this.f15344b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15351i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15343a = (byte) 1;
        this.f15348f = h2.k.f28513a;
        this.f15349g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15351i = false;
        this.f15349g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15347e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15349g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15346d = (short) 0;
                this.f15350h = false;
                if (d0.strcmp2(jVar.h0(), "tipoEvaluacion")) {
                    this.f15344b = (short) getnumericvalue(jVar.m0());
                    this.f15350h = true;
                    if (t02 > 0) {
                        this.f15346d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoMonto")) {
                    this.f15348f = h2.k.f(jVar.m0());
                    this.f15350h = true;
                    if (t02 > 0) {
                        this.f15346d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoPedidos")) {
                    this.f15345c = (short) getnumericvalue(jVar.m0());
                    this.f15350h = true;
                    if (t02 > 0) {
                        this.f15346d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15350h) {
                    this.f15346d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15347e = (short) (this.f15347e + 1);
                if (this.f15346d == 0 || this.f15351i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15349g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15347e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tipoEvaluacion", d0.trim(d0.str(this.f15344b, 4, 0)));
        dVar.b("minimoMonto", d0.trim(d0.str(this.f15348f, 10, 2)));
        dVar.b("minimoPedidos", d0.trim(d0.str(this.f15345c, 4, 0)));
    }

    public void setgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Minimomonto(BigDecimal bigDecimal) {
        this.f15343a = (byte) 0;
        this.f15348f = bigDecimal;
    }

    public void setgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Minimopedidos(short s10) {
        this.f15343a = (byte) 0;
        this.f15345c = s10;
    }

    public void setgxTv_SdtcSuscripciones_reglas_acumuladoMensual_Tipoevaluacion(short s10) {
        this.f15343a = (byte) 0;
        this.f15344b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtcSuscripciones_reglas_acumuladoMensual(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcSuscripciones_reglas_acumuladoMensual");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cSuscripciones.reglas.acumuladoMensual";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoEvaluacion", d0.trim(d0.str(this.f15344b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoMonto", d0.trim(d0.strNoRound(this.f15348f, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoPedidos", d0.trim(d0.str(this.f15345c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtcSuscripciones_reglas_acumuladoMensual(u0 u0Var) {
        super(u0Var, "SdtcSuscripciones_reglas_acumuladoMensual");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoEvaluacion", Short.valueOf(this.f15344b), false, false);
        AddObjectProperty("minimoMonto", this.f15348f, false, false);
        AddObjectProperty("minimoPedidos", Short.valueOf(this.f15345c), false, false);
    }
}
