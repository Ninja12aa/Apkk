package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTActualizaCliente extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12198j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12199a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12200b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12201c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f12202d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12203e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12204f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12205g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12206h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12207i;

    public SdtSDTActualizaCliente() {
        this(new u0(SdtSDTActualizaCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12198j.get(str);
    }

    public BigDecimal getgxTv_SdtSDTActualizaCliente_Clieid() {
        return this.f12203e;
    }

    public BigDecimal getgxTv_SdtSDTActualizaCliente_Estatus() {
        return this.f12202d;
    }

    public String getgxTv_SdtSDTActualizaCliente_Mensaje() {
        return this.f12207i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12207i = "";
        this.f12199a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12202d = bigDecimal;
        this.f12203e = bigDecimal;
        this.f12204f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12206h = false;
        this.f12204f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12201c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12204f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12200b = (short) 0;
                this.f12205g = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f12207i = jVar.m0();
                    this.f12205g = true;
                    if (t02 > 0) {
                        this.f12200b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f12202d = h2.k.f(jVar.m0());
                    this.f12205g = true;
                    if (t02 > 0) {
                        this.f12200b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f12203e = h2.k.f(jVar.m0());
                    this.f12205g = true;
                    if (t02 > 0) {
                        this.f12200b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12205g) {
                    this.f12200b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12201c = (short) (this.f12201c + 1);
                if (this.f12200b == 0 || this.f12206h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12204f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12201c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTActualizaCliente_Clieid(BigDecimal bigDecimal) {
        this.f12199a = (byte) 0;
        this.f12203e = bigDecimal;
    }

    public void setgxTv_SdtSDTActualizaCliente_Estatus(BigDecimal bigDecimal) {
        this.f12199a = (byte) 0;
        this.f12202d = bigDecimal;
    }

    public void setgxTv_SdtSDTActualizaCliente_Mensaje(String str) {
        this.f12199a = (byte) 0;
        this.f12207i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTActualizaCliente";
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
        kVar.s("mensaje", this.f12207i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.strNoRound(this.f12202d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.strNoRound(this.f12203e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTActualizaCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTActualizaCliente");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTActualizaCliente(u0 u0Var) {
        super(u0Var, "SdtSDTActualizaCliente");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f12207i, false, false);
        AddObjectProperty("estatus", this.f12202d, false, false);
        AddObjectProperty("clieId", this.f12203e, false, false);
    }
}
