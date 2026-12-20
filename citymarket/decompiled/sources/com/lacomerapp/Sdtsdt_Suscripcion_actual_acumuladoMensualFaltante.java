package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16699i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16700a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16701b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16702c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16703d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16704e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16705f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16706g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16707h;

    public Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante() {
        this(new u0(Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16699i.get(str);
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante_Montototalentregados() {
        return this.f16703d;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante_Pedidosentregados() {
        return this.f16704e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16707h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16700a = (byte) 1;
        this.f16705f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16707h = false;
        this.f16705f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16702c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16705f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16701b = (short) 0;
                this.f16706g = false;
                if (d0.strcmp2(jVar.h0(), "montoTotalEntregados")) {
                    this.f16703d = getnumericvalue(jVar.m0());
                    this.f16706g = true;
                    if (t02 > 0) {
                        this.f16701b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pedidosEntregados")) {
                    this.f16704e = getnumericvalue(jVar.m0());
                    this.f16706g = true;
                    if (t02 > 0) {
                        this.f16701b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16706g) {
                    this.f16701b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16702c = (short) (this.f16702c + 1);
                if (this.f16701b == 0 || this.f16707h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16705f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16702c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("montoTotalEntregados", d0.trim(d0.str(this.f16703d, 10, 0)));
        dVar.b("pedidosEntregados", d0.trim(d0.str(this.f16704e, 10, 0)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante_Montototalentregados(long j10) {
        this.f16700a = (byte) 0;
        this.f16703d = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante_Pedidosentregados(long j10) {
        this.f16700a = (byte) 0;
        this.f16704e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.acumuladoMensualFaltante";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("montoTotalEntregados", d0.trim(d0.str(this.f16703d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pedidosEntregados", d0.trim(d0.str(this.f16704e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_acumuladoMensualFaltante");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("montoTotalEntregados", Long.valueOf(this.f16703d), false, false);
        AddObjectProperty("pedidosEntregados", Long.valueOf(this.f16704e), false, false);
    }
}
