package com.lacomerapp.appsflyersdk;

import b2.d;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtEventParameterCustom extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f17156i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17157a;

    /* renamed from: b, reason: collision with root package name */
    protected short f17158b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17159c;

    /* renamed from: d, reason: collision with root package name */
    protected String f17160d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f17161e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17162f;

    /* renamed from: g, reason: collision with root package name */
    protected String f17163g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17164h;

    public SdtEventParameterCustom() {
        this(new u0(SdtEventParameterCustom.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17156i.get(str);
    }

    public String getgxTv_SdtEventParameterCustom_Parametername() {
        return this.f17163g;
    }

    public String getgxTv_SdtEventParameterCustom_Parametervalue() {
        return this.f17164h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17163g = "";
        this.f17157a = (byte) 1;
        this.f17164h = "";
        this.f17160d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f17162f = false;
        this.f17160d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17159c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17160d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17158b = (short) 0;
                this.f17161e = false;
                if (d0.strcmp2(jVar.h0(), "parameterName")) {
                    this.f17163g = jVar.m0();
                    this.f17161e = true;
                    if (t02 > 0) {
                        this.f17158b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "parameterValue")) {
                    this.f17164h = jVar.m0();
                    this.f17161e = true;
                    if (t02 > 0) {
                        this.f17158b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17161e) {
                    this.f17158b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17159c = (short) (this.f17159c + 1);
                if (this.f17158b == 0 || this.f17162f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17160d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17159c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        dVar.b("parameterName", d0.trim(this.f17163g));
        dVar.b("parameterValue", d0.trim(this.f17164h));
    }

    public void setgxTv_SdtEventParameterCustom_Parametername(String str) {
        this.f17157a = (byte) 0;
        this.f17163g = str;
    }

    public void setgxTv_SdtEventParameterCustom_Parametervalue(String str) {
        this.f17157a = (byte) 0;
        this.f17164h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "EventParameterCustom";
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
        kVar.s("parameterName", this.f17163g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("parameterValue", this.f17164h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtEventParameterCustom(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtEventParameterCustom");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtEventParameterCustom(u0 u0Var) {
        super(u0Var, "SdtEventParameterCustom");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("parameterName", this.f17163g, false, false);
        AddObjectProperty("parameterValue", this.f17164h, false, false);
    }
}
