package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponseCupones extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13678j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13679a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13680b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13681c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13682d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13683e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13684f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13685g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13686h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13687i;

    public SdtSDTResponseCupones() {
        this(new u0(SdtSDTResponseCupones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13678j.get(str);
    }

    public String getgxTv_SdtSDTResponseCupones_Cupones() {
        return this.f13686h;
    }

    public String getgxTv_SdtSDTResponseCupones_Mensaje() {
        return this.f13687i;
    }

    public short getgxTv_SdtSDTResponseCupones_Status() {
        return this.f13680b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13685g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13686h = "";
        this.f13679a = (byte) 1;
        this.f13687i = "";
        this.f13683e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13685g = false;
        this.f13683e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13682d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13683e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13681c = (short) 0;
                this.f13684f = false;
                if (d0.strcmp2(jVar.h0(), "cupones")) {
                    this.f13686h = jVar.m0();
                    this.f13684f = true;
                    if (t02 > 0) {
                        this.f13681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f13687i = jVar.m0();
                    this.f13684f = true;
                    if (t02 > 0) {
                        this.f13681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f13680b = (short) getnumericvalue(jVar.m0());
                    this.f13684f = true;
                    if (t02 > 0) {
                        this.f13681c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13684f) {
                    this.f13681c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13682d = (short) (this.f13682d + 1);
                if (this.f13681c == 0 || this.f13685g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13683e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13682d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponseCupones_Cupones(String str) {
        this.f13679a = (byte) 0;
        this.f13686h = str;
    }

    public void setgxTv_SdtSDTResponseCupones_Mensaje(String str) {
        this.f13679a = (byte) 0;
        this.f13687i = str;
    }

    public void setgxTv_SdtSDTResponseCupones_Status(short s10) {
        this.f13679a = (byte) 0;
        this.f13680b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponseCupones";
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
        kVar.s("cupones", this.f13686h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f13687i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f13680b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponseCupones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponseCupones");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTResponseCupones(u0 u0Var) {
        super(u0Var, "SdtSDTResponseCupones");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("cupones", this.f13686h, false, false);
        AddObjectProperty("mensaje", this.f13687i, false, false);
        AddObjectProperty("status", Short.valueOf(this.f13680b), false, false);
    }
}
