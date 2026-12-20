package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_CencelaSuscripcion extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16503i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16504a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16505b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16506c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16507d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16508e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16509f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16510g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16511h;

    public Sdtsdt_CencelaSuscripcion() {
        this(new u0(Sdtsdt_CencelaSuscripcion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16503i.get(str);
    }

    public String getgxTv_Sdtsdt_CencelaSuscripcion_Mensaje() {
        return this.f16511h;
    }

    public short getgxTv_Sdtsdt_CencelaSuscripcion_Status() {
        return this.f16505b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16510g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16511h = "";
        this.f16504a = (byte) 1;
        this.f16508e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16510g = false;
        this.f16508e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16507d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16508e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16506c = (short) 0;
                this.f16509f = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f16511h = jVar.m0();
                    this.f16509f = true;
                    if (t02 > 0) {
                        this.f16506c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f16505b = (short) getnumericvalue(jVar.m0());
                    this.f16509f = true;
                    if (t02 > 0) {
                        this.f16506c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16509f) {
                    this.f16506c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16507d = (short) (this.f16507d + 1);
                if (this.f16506c == 0 || this.f16510g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16508e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16507d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_CencelaSuscripcion_Mensaje(String str) {
        this.f16504a = (byte) 0;
        this.f16511h = str;
    }

    public void setgxTv_Sdtsdt_CencelaSuscripcion_Status(short s10) {
        this.f16504a = (byte) 0;
        this.f16505b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_CencelaSuscripcion";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("mensaje", this.f16511h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f16505b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_CencelaSuscripcion(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_CencelaSuscripcion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_CencelaSuscripcion(u0 u0Var) {
        super(u0Var, "Sdtsdt_CencelaSuscripcion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f16511h, false, false);
        AddObjectProperty("status", Short.valueOf(this.f16505b), false, false);
    }
}
