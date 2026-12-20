package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTXYZ extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f14219i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14220a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14221b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14222c;

    /* renamed from: d, reason: collision with root package name */
    protected long f14223d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14224e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14225f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14226g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14227h;

    public SdtSDTXYZ() {
        this(new u0(SdtSDTXYZ.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14219i.get(str);
    }

    public long getgxTv_SdtSDTXYZ_Clieid() {
        return this.f14223d;
    }

    public String getgxTv_SdtSDTXYZ_Deviceid() {
        return this.f14227h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14226g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14227h = "";
        this.f14220a = (byte) 1;
        this.f14224e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14226g = false;
        this.f14224e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14222c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14224e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14221b = (short) 0;
                this.f14225f = false;
                if (d0.strcmp2(jVar.h0(), "DeviceId")) {
                    this.f14227h = jVar.m0();
                    this.f14225f = true;
                    if (t02 > 0) {
                        this.f14221b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClieId")) {
                    this.f14223d = getnumericvalue(jVar.m0());
                    this.f14225f = true;
                    if (t02 > 0) {
                        this.f14221b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14225f) {
                    this.f14221b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14222c = (short) (this.f14222c + 1);
                if (this.f14221b == 0 || this.f14226g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14224e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14222c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTXYZ_Clieid(long j10) {
        this.f14220a = (byte) 0;
        this.f14223d = j10;
    }

    public void setgxTv_SdtSDTXYZ_Deviceid(String str) {
        this.f14220a = (byte) 0;
        this.f14227h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTXYZ";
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
        kVar.s("DeviceId", this.f14227h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClieId", d0.trim(d0.str(this.f14223d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTXYZ(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTXYZ");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTXYZ(u0 u0Var) {
        super(u0Var, "SdtSDTXYZ");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DeviceId", this.f14227h, false, false);
        AddObjectProperty("ClieId", Long.valueOf(this.f14223d), false, false);
    }
}
