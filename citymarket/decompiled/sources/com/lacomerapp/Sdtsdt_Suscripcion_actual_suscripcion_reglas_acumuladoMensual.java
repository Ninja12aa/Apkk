package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16753j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16754a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16755b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16756c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16757d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16758e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16759f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16760g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16761h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16762i;

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual() {
        this(new u0(Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16753j.get(str);
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Minimomonto() {
        return this.f16758e;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Minimopedidos() {
        return this.f16759f;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Tipoevaluacion() {
        return this.f16757d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16762i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16754a = (byte) 1;
        this.f16760g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16762i = false;
        this.f16760g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16756c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16760g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16755b = (short) 0;
                this.f16761h = false;
                if (d0.strcmp2(jVar.h0(), "tipoEvaluacion")) {
                    this.f16757d = getnumericvalue(jVar.m0());
                    this.f16761h = true;
                    if (t02 > 0) {
                        this.f16755b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoMonto")) {
                    this.f16758e = getnumericvalue(jVar.m0());
                    this.f16761h = true;
                    if (t02 > 0) {
                        this.f16755b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "minimoPedidos")) {
                    this.f16759f = getnumericvalue(jVar.m0());
                    this.f16761h = true;
                    if (t02 > 0) {
                        this.f16755b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16761h) {
                    this.f16755b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16756c = (short) (this.f16756c + 1);
                if (this.f16755b == 0 || this.f16762i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16760g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16756c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tipoEvaluacion", d0.trim(d0.str(this.f16757d, 10, 0)));
        dVar.b("minimoMonto", d0.trim(d0.str(this.f16758e, 10, 0)));
        dVar.b("minimoPedidos", d0.trim(d0.str(this.f16759f, 10, 0)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Minimomonto(long j10) {
        this.f16754a = (byte) 0;
        this.f16758e = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Minimopedidos(long j10) {
        this.f16754a = (byte) 0;
        this.f16759f = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual_Tipoevaluacion(long j10) {
        this.f16754a = (byte) 0;
        this.f16757d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.suscripcion.reglas.acumuladoMensual";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipoEvaluacion", d0.trim(d0.str(this.f16757d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoMonto", d0.trim(d0.str(this.f16758e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("minimoPedidos", d0.trim(d0.str(this.f16759f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_reglas_acumuladoMensual");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipoEvaluacion", Long.valueOf(this.f16757d), false, false);
        AddObjectProperty("minimoMonto", Long.valueOf(this.f16758e), false, false);
        AddObjectProperty("minimoPedidos", Long.valueOf(this.f16759f), false, false);
    }
}
