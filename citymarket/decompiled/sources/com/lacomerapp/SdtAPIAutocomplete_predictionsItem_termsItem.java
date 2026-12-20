package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIAutocomplete_predictionsItem_termsItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8862i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8863a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8864b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8865c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f8866d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8867e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8868f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8869g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8870h;

    public SdtAPIAutocomplete_predictionsItem_termsItem() {
        this(new u0(SdtAPIAutocomplete_predictionsItem_termsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8862i.get(str);
    }

    public BigDecimal getgxTv_SdtAPIAutocomplete_predictionsItem_termsItem_Offset() {
        return this.f8866d;
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_termsItem_Value() {
        return this.f8870h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8866d = h2.k.f28513a;
        this.f8863a = (byte) 1;
        this.f8870h = "";
        this.f8867e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8869g = false;
        this.f8867e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8865c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8867e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8864b = (short) 0;
                this.f8868f = false;
                if (d0.strcmp2(jVar.h0(), "offset")) {
                    this.f8866d = h2.k.f(jVar.m0());
                    this.f8868f = true;
                    if (t02 > 0) {
                        this.f8864b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "value")) {
                    this.f8870h = jVar.m0();
                    this.f8868f = true;
                    if (t02 > 0) {
                        this.f8864b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8868f) {
                    this.f8864b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8865c = (short) (this.f8865c + 1);
                if (this.f8864b == 0 || this.f8869g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8867e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8865c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_termsItem_Offset(BigDecimal bigDecimal) {
        this.f8863a = (byte) 0;
        this.f8866d = bigDecimal;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_termsItem_Value(String str) {
        this.f8863a = (byte) 0;
        this.f8870h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIAutocomplete.predictionsItem.termsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("offset", d0.trim(d0.strNoRound(this.f8866d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("value", this.f8870h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIAutocomplete_predictionsItem_termsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIAutocomplete_predictionsItem_termsItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIAutocomplete_predictionsItem_termsItem(u0 u0Var) {
        super(u0Var, "SdtAPIAutocomplete_predictionsItem_termsItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("offset", this.f8866d, false, false);
        AddObjectProperty("value", this.f8870h, false, false);
    }
}
