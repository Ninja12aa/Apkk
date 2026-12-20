package com.lacomerapp.medalliadigitalsdk;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtParameter extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f18855i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f18856a;

    /* renamed from: b, reason: collision with root package name */
    protected short f18857b;

    /* renamed from: c, reason: collision with root package name */
    protected short f18858c;

    /* renamed from: d, reason: collision with root package name */
    protected String f18859d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f18860e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f18861f;

    /* renamed from: g, reason: collision with root package name */
    protected String f18862g;

    /* renamed from: h, reason: collision with root package name */
    protected String f18863h;

    public SdtParameter() {
        this(new u0(SdtParameter.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18855i.get(str);
    }

    public String getgxTv_SdtParameter_Name() {
        return this.f18862g;
    }

    public String getgxTv_SdtParameter_Value() {
        return this.f18863h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18862g = "";
        this.f18856a = (byte) 1;
        this.f18863h = "";
        this.f18859d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18861f = false;
        this.f18859d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18858c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18859d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18857b = (short) 0;
                this.f18860e = false;
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f18862g = jVar.m0();
                    this.f18860e = true;
                    if (t02 > 0) {
                        this.f18857b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "value")) {
                    this.f18863h = jVar.m0();
                    this.f18860e = true;
                    if (t02 > 0) {
                        this.f18857b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18860e) {
                    this.f18857b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18858c = (short) (this.f18858c + 1);
                if (this.f18857b == 0 || this.f18861f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18859d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18858c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtParameter_Name(String str) {
        this.f18856a = (byte) 0;
        this.f18862g = str;
    }

    public void setgxTv_SdtParameter_Value(String str) {
        this.f18856a = (byte) 0;
        this.f18863h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "Parameter";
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
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f18862g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("value", this.f18863h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtParameter(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtParameter");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtParameter(u0 u0Var) {
        super(u0Var, "SdtParameter");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f18862g, false, false);
        AddObjectProperty("value", this.f18863h, false, false);
    }
}
