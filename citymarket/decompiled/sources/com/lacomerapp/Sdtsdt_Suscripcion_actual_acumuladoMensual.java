package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_acumuladoMensual extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16690i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16691a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16692b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16693c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f16694d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16695e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16696f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16697g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16698h;

    public Sdtsdt_Suscripcion_actual_acumuladoMensual() {
        this(new u0(Sdtsdt_Suscripcion_actual_acumuladoMensual.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16690i.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensual_Montototalentregados() {
        return this.f16694d;
    }

    public BigDecimal getgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensual_Pedidosentregados() {
        return this.f16695e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16694d = bigDecimal;
        this.f16691a = (byte) 1;
        this.f16695e = bigDecimal;
        this.f16696f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16698h = false;
        this.f16696f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16693c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16696f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16692b = (short) 0;
                this.f16697g = false;
                if (d0.strcmp2(jVar.h0(), "montoTotalEntregados")) {
                    this.f16694d = h2.k.f(jVar.m0());
                    this.f16697g = true;
                    if (t02 > 0) {
                        this.f16692b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pedidosEntregados")) {
                    this.f16695e = h2.k.f(jVar.m0());
                    this.f16697g = true;
                    if (t02 > 0) {
                        this.f16692b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16697g) {
                    this.f16692b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16693c = (short) (this.f16693c + 1);
                if (this.f16692b == 0 || this.f16698h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16696f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16693c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("montoTotalEntregados", d0.trim(d0.str(this.f16694d, 10, 5)));
        dVar.b("pedidosEntregados", d0.trim(d0.str(this.f16695e, 10, 5)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensual_Montototalentregados(BigDecimal bigDecimal) {
        this.f16691a = (byte) 0;
        this.f16694d = bigDecimal;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_acumuladoMensual_Pedidosentregados(BigDecimal bigDecimal) {
        this.f16691a = (byte) 0;
        this.f16695e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensual(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_acumuladoMensual");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.acumuladoMensual";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("montoTotalEntregados", d0.trim(d0.strNoRound(this.f16694d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pedidosEntregados", d0.trim(d0.strNoRound(this.f16695e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_acumuladoMensual(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_acumuladoMensual");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("montoTotalEntregados", this.f16694d, false, false);
        AddObjectProperty("pedidosEntregados", this.f16695e, false, false);
    }
}
