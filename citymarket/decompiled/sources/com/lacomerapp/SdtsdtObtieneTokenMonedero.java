package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtObtieneTokenMonedero extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f16094i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16095a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16096b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16097c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16098d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16099e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16100f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16101g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16102h;

    public SdtsdtObtieneTokenMonedero() {
        this(new u0(SdtsdtObtieneTokenMonedero.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16094i.get(str);
    }

    public long getgxTv_SdtsdtObtieneTokenMonedero_Clienteid() {
        return this.f16098d;
    }

    public String getgxTv_SdtsdtObtieneTokenMonedero_Monedero() {
        return this.f16102h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16101g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16095a = (byte) 1;
        this.f16102h = "";
        this.f16099e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16101g = false;
        this.f16099e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16097c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16099e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16096b = (short) 0;
                this.f16100f = false;
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f16098d = getnumericvalue(jVar.m0());
                    this.f16100f = true;
                    if (t02 > 0) {
                        this.f16096b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f16102h = jVar.m0();
                    this.f16100f = true;
                    if (t02 > 0) {
                        this.f16096b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16100f) {
                    this.f16096b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16097c = (short) (this.f16097c + 1);
                if (this.f16096b == 0 || this.f16101g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16099e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16097c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtObtieneTokenMonedero_Clienteid(long j10) {
        this.f16095a = (byte) 0;
        this.f16098d = j10;
    }

    public void setgxTv_SdtsdtObtieneTokenMonedero_Monedero(String str) {
        this.f16095a = (byte) 0;
        this.f16102h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtObtieneTokenMonedero";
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
        kVar.s("ClienteId", d0.trim(d0.str(this.f16098d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Monedero", this.f16102h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtObtieneTokenMonedero(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtObtieneTokenMonedero");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtObtieneTokenMonedero(u0 u0Var) {
        super(u0Var, "SdtsdtObtieneTokenMonedero");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteId", Long.valueOf(this.f16098d), false, false);
        AddObjectProperty("Monedero", this.f16102h, false, false);
    }
}
