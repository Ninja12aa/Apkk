package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTCalificaApp extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f12365i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12366a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12367b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12368c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12369d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12370e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12371f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12372g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12373h;

    public SdtSDTCalificaApp() {
        this(new u0(SdtSDTCalificaApp.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12365i.get(str);
    }

    public String getgxTv_SdtSDTCalificaApp_Mensaje() {
        return this.f12373h;
    }

    public short getgxTv_SdtSDTCalificaApp_Status() {
        return this.f12367b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12372g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12373h = "";
        this.f12366a = (byte) 1;
        this.f12370e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12372g = false;
        this.f12370e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12369d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12370e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12368c = (short) 0;
                this.f12371f = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f12373h = jVar.m0();
                    this.f12371f = true;
                    if (t02 > 0) {
                        this.f12368c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f12367b = (short) getnumericvalue(jVar.m0());
                    this.f12371f = true;
                    if (t02 > 0) {
                        this.f12368c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12371f) {
                    this.f12368c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12369d = (short) (this.f12369d + 1);
                if (this.f12368c == 0 || this.f12372g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12370e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12369d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTCalificaApp_Mensaje(String str) {
        this.f12366a = (byte) 0;
        this.f12373h = str;
    }

    public void setgxTv_SdtSDTCalificaApp_Status(short s10) {
        this.f12366a = (byte) 0;
        this.f12367b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTCalificaApp";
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
        kVar.s("mensaje", this.f12373h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f12367b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTCalificaApp(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTCalificaApp");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTCalificaApp(u0 u0Var) {
        super(u0Var, "SdtSDTCalificaApp");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f12373h, false, false);
        AddObjectProperty("status", Short.valueOf(this.f12367b), false, false);
    }
}
