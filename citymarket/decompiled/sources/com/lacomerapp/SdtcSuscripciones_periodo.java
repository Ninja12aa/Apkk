package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcSuscripciones_periodo extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f15321i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15322a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15323b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15324c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15325d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15326e;

    /* renamed from: f, reason: collision with root package name */
    protected String f15327f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15328g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15329h;

    public SdtcSuscripciones_periodo() {
        this(new u0(SdtcSuscripciones_periodo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15321i.get(str);
    }

    public short getgxTv_SdtcSuscripciones_periodo_Cantidad() {
        return this.f15324c;
    }

    public short getgxTv_SdtcSuscripciones_periodo_Tipo() {
        return this.f15323b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15329h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15322a = (byte) 1;
        this.f15327f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15329h = false;
        this.f15327f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15326e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15327f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15325d = (short) 0;
                this.f15328g = false;
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f15323b = (short) getnumericvalue(jVar.m0());
                    this.f15328g = true;
                    if (t02 > 0) {
                        this.f15325d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantidad")) {
                    this.f15324c = (short) getnumericvalue(jVar.m0());
                    this.f15328g = true;
                    if (t02 > 0) {
                        this.f15325d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15328g) {
                    this.f15325d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15326e = (short) (this.f15326e + 1);
                if (this.f15325d == 0 || this.f15329h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15327f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15326e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tipo", d0.trim(d0.str(this.f15323b, 4, 0)));
        dVar.b("cantidad", d0.trim(d0.str(this.f15324c, 4, 0)));
    }

    public void setgxTv_SdtcSuscripciones_periodo_Cantidad(short s10) {
        this.f15322a = (byte) 0;
        this.f15324c = s10;
    }

    public void setgxTv_SdtcSuscripciones_periodo_Tipo(short s10) {
        this.f15322a = (byte) 0;
        this.f15323b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtcSuscripciones_periodo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcSuscripciones_periodo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cSuscripciones.periodo";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("tipo", d0.trim(d0.str(this.f15323b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantidad", d0.trim(d0.str(this.f15324c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtcSuscripciones_periodo(u0 u0Var) {
        super(u0Var, "SdtcSuscripciones_periodo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tipo", Short.valueOf(this.f15323b), false, false);
        AddObjectProperty("cantidad", Short.valueOf(this.f15324c), false, false);
    }
}
