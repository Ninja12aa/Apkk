package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIAutocomplete extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8804j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8805a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8806b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8807c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8808d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8809e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8810f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8811g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8812h;

    /* renamed from: i, reason: collision with root package name */
    protected h2.p f8813i;

    public SdtAPIAutocomplete() {
        this(new u0(SdtAPIAutocomplete.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8804j.get(str);
    }

    public h2.p getgxTv_SdtAPIAutocomplete_Predictions() {
        if (this.f8813i == null) {
            this.f8813i = new h2.p(SdtAPIAutocomplete_predictionsItem.class, "APIAutocomplete.predictionsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8805a = (byte) 0;
        this.f8806b = (byte) 0;
        return this.f8813i;
    }

    public boolean getgxTv_SdtAPIAutocomplete_Predictions_IsNull() {
        return this.f8813i == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_Predictions_N() {
        return this.f8805a;
    }

    public String getgxTv_SdtAPIAutocomplete_Status() {
        return this.f8812h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8805a = (byte) 1;
        this.f8806b = (byte) 1;
        this.f8812h = "";
        this.f8809e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8811g = false;
        this.f8809e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8808d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8809e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8807c = (short) 0;
                this.f8810f = false;
                if (d0.strcmp2(jVar.h0(), "predictions")) {
                    if (this.f8813i == null) {
                        this.f8813i = new h2.p(SdtAPIAutocomplete_predictionsItem.class, "APIAutocomplete.predictionsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8813i.T(jVar, "predictions", "predictionsItem");
                    }
                    this.f8810f = true;
                    if (t02 > 0) {
                        this.f8807c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "predictions")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f8812h = jVar.m0();
                    this.f8810f = true;
                    if (t02 > 0) {
                        this.f8807c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8810f) {
                    this.f8807c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8808d = (short) (this.f8808d + 1);
                if (this.f8807c == 0 || this.f8811g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8809e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8808d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIAutocomplete_Predictions(h2.p pVar) {
        this.f8805a = (byte) 0;
        this.f8806b = (byte) 0;
        this.f8813i = pVar;
    }

    public void setgxTv_SdtAPIAutocomplete_Predictions_SetNull() {
        this.f8805a = (byte) 1;
        this.f8813i = null;
    }

    public void setgxTv_SdtAPIAutocomplete_Status(String str) {
        this.f8806b = (byte) 0;
        this.f8812h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIAutocomplete";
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
        if (this.f8813i != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8813i.f0(kVar, "predictions", str3, "predictionsItem", str3);
        }
        kVar.s("status", this.f8812h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIAutocomplete(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIAutocomplete");
        this.f8813i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIAutocomplete(u0 u0Var) {
        super(u0Var, "SdtAPIAutocomplete");
        this.f8813i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f8813i;
        if (pVar != null) {
            AddObjectProperty("predictions", pVar, false, false);
        }
        AddObjectProperty("status", this.f8812h, false, false);
    }
}
