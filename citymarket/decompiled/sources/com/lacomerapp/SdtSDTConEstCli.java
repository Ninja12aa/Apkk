package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConEstCli extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12424i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12425a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12426b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12427c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12428d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12429e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12430f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12431g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12432h;

    public SdtSDTConEstCli() {
        this(new u0(SdtSDTConEstCli.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12424i.get(str);
    }

    public String getgxTv_SdtSDTConEstCli_Message() {
        return this.f12431g;
    }

    public String getgxTv_SdtSDTConEstCli_Status() {
        return this.f12432h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12431g = "";
        this.f12425a = (byte) 1;
        this.f12432h = "";
        this.f12428d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12430f = false;
        this.f12428d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12427c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12428d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12426b = (short) 0;
                this.f12429e = false;
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f12431g = jVar.m0();
                    this.f12429e = true;
                    if (t02 > 0) {
                        this.f12426b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f12432h = jVar.m0();
                    this.f12429e = true;
                    if (t02 > 0) {
                        this.f12426b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12429e) {
                    this.f12426b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12427c = (short) (this.f12427c + 1);
                if (this.f12426b == 0 || this.f12430f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12428d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12427c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConEstCli_Message(String str) {
        this.f12425a = (byte) 0;
        this.f12431g = str;
    }

    public void setgxTv_SdtSDTConEstCli_Status(String str) {
        this.f12425a = (byte) 0;
        this.f12432h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConEstCli";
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
        kVar.s("message", this.f12431g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", this.f12432h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTConEstCli(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConEstCli");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConEstCli(u0 u0Var) {
        super(u0Var, "SdtSDTConEstCli");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("message", this.f12431g, false, false);
        AddObjectProperty("status", this.f12432h, false, false);
    }
}
