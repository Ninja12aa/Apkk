package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtGxKeyValue extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f9600i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9601a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9602b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9603c;

    /* renamed from: d, reason: collision with root package name */
    protected String f9604d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f9605e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9606f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9607g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9608h;

    public SdtGxKeyValue() {
        this(new u0(SdtGxKeyValue.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9600i.get(str);
    }

    public String getgxTv_SdtGxKeyValue_Key() {
        return this.f9607g;
    }

    public String getgxTv_SdtGxKeyValue_Value() {
        return this.f9608h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9607g = "";
        this.f9601a = (byte) 1;
        this.f9608h = "";
        this.f9604d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9606f = false;
        this.f9604d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9603c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9604d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9602b = (short) 0;
                this.f9605e = false;
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_KEY)) {
                    this.f9607g = jVar.m0();
                    this.f9605e = true;
                    if (t02 > 0) {
                        this.f9602b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_VALUE)) {
                    this.f9608h = jVar.m0();
                    this.f9605e = true;
                    if (t02 > 0) {
                        this.f9602b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9605e) {
                    this.f9602b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9603c = (short) (this.f9603c + 1);
                if (this.f9602b == 0 || this.f9606f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9604d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9603c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtGxKeyValue_Key(String str) {
        this.f9601a = (byte) 0;
        this.f9607g = str;
    }

    public void setgxTv_SdtGxKeyValue_Value(String str) {
        this.f9601a = (byte) 0;
        this.f9608h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GxKeyValue";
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
        kVar.s(PropertyTypeAPI.PROPERTY_KEY, this.f9607g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_VALUE, this.f9608h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtGxKeyValue(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGxKeyValue");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGxKeyValue(u0 u0Var) {
        super(u0Var, "SdtGxKeyValue");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(PropertyTypeAPI.PROPERTY_KEY, this.f9607g, false, false);
        AddObjectProperty(PropertyTypeAPI.PROPERTY_VALUE, this.f9608h, false, false);
    }
}
