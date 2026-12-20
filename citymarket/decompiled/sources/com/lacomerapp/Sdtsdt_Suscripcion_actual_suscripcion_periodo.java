package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion_actual_suscripcion_periodo extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16732i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16733a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16734b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16735c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16736d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16737e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16738f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16739g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16740h;

    public Sdtsdt_Suscripcion_actual_suscripcion_periodo() {
        this(new u0(Sdtsdt_Suscripcion_actual_suscripcion_periodo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16732i.get(str);
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_periodo_Cantidad() {
        return this.f16737e;
    }

    public long getgxTv_Sdtsdt_Suscripcion_actual_suscripcion_periodo_Tipo() {
        return this.f16736d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16740h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16733a = (byte) 1;
        this.f16738f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16740h = false;
        this.f16738f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16735c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16738f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16734b = (short) 0;
                this.f16739g = false;
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f16736d = getnumericvalue(jVar.m0());
                    this.f16739g = true;
                    if (t02 > 0) {
                        this.f16734b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f16737e = getnumericvalue(jVar.m0());
                    this.f16739g = true;
                    if (t02 > 0) {
                        this.f16734b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16739g) {
                    this.f16734b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16735c = (short) (this.f16735c + 1);
                if (this.f16734b == 0 || this.f16740h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16738f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16735c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tipo", d0.trim(d0.str(this.f16736d, 10, 0)));
        dVar.b("cantidad", d0.trim(d0.str(this.f16737e, 10, 0)));
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_periodo_Cantidad(long j10) {
        this.f16733a = (byte) 0;
        this.f16737e = j10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_actual_suscripcion_periodo_Tipo(long j10) {
        this.f16733a = (byte) 0;
        this.f16736d = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_periodo(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_periodo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion.actual.suscripcion.periodo";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipo", d0.trim(d0.str(this.f16736d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.str(this.f16737e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion_actual_suscripcion_periodo(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion_actual_suscripcion_periodo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipo", Long.valueOf(this.f16736d), false, false);
        AddObjectProperty("cantidad", Long.valueOf(this.f16737e), false, false);
    }
}
