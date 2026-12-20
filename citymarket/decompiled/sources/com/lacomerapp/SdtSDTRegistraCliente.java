package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRegistraCliente extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13488j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13489a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13490b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13491c;

    /* renamed from: d, reason: collision with root package name */
    protected long f13492d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13493e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13494f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13495g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13496h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13497i;

    public SdtSDTRegistraCliente() {
        this(new u0(SdtSDTRegistraCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13488j.get(str);
    }

    public long getgxTv_SdtSDTRegistraCliente_Clieid() {
        return this.f13493e;
    }

    public long getgxTv_SdtSDTRegistraCliente_Estatus() {
        return this.f13492d;
    }

    public String getgxTv_SdtSDTRegistraCliente_Mensaje() {
        return this.f13497i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13496h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13497i = "";
        this.f13489a = (byte) 1;
        this.f13494f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13496h = false;
        this.f13494f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13491c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13494f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13490b = (short) 0;
                this.f13495g = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13497i = jVar.m0();
                    this.f13495g = true;
                    if (t02 > 0) {
                        this.f13490b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f13492d = getnumericvalue(jVar.m0());
                    this.f13495g = true;
                    if (t02 > 0) {
                        this.f13490b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f13493e = getnumericvalue(jVar.m0());
                    this.f13495g = true;
                    if (t02 > 0) {
                        this.f13490b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13495g) {
                    this.f13490b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13491c = (short) (this.f13491c + 1);
                if (this.f13490b == 0 || this.f13496h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13494f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13491c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRegistraCliente_Clieid(long j10) {
        this.f13489a = (byte) 0;
        this.f13493e = j10;
    }

    public void setgxTv_SdtSDTRegistraCliente_Estatus(long j10) {
        this.f13489a = (byte) 0;
        this.f13492d = j10;
    }

    public void setgxTv_SdtSDTRegistraCliente_Mensaje(String str) {
        this.f13489a = (byte) 0;
        this.f13497i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRegistraCliente";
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
        kVar.s("mensaje", this.f13497i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f13492d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f13493e, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRegistraCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRegistraCliente");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRegistraCliente(u0 u0Var) {
        super(u0Var, "SdtSDTRegistraCliente");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f13497i, false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f13492d), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f13493e), false, false);
    }
}
