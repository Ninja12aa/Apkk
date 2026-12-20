package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8853i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8854a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8855b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8856c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f8857d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f8858e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8859f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8860g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8861h;

    public SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem() {
        this(new u0(SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8853i.get(str);
    }

    public BigDecimal getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem_Length() {
        return this.f8857d;
    }

    public BigDecimal getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem_Offset() {
        return this.f8858e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f8857d = bigDecimal;
        this.f8854a = (byte) 1;
        this.f8858e = bigDecimal;
        this.f8859f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8861h = false;
        this.f8859f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8856c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8859f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8855b = (short) 0;
                this.f8860g = false;
                if (d0.strcmp2(jVar.h0(), "length")) {
                    this.f8857d = h2.k.f(jVar.m0());
                    this.f8860g = true;
                    if (t02 > 0) {
                        this.f8855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "offset")) {
                    this.f8858e = h2.k.f(jVar.m0());
                    this.f8860g = true;
                    if (t02 > 0) {
                        this.f8855b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8860g) {
                    this.f8855b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8856c = (short) (this.f8856c + 1);
                if (this.f8855b == 0 || this.f8861h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8859f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8856c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem_Length(BigDecimal bigDecimal) {
        this.f8854a = (byte) 0;
        this.f8857d = bigDecimal;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem_Offset(BigDecimal bigDecimal) {
        this.f8854a = (byte) 0;
        this.f8858e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIAutocomplete.predictionsItem.structured_formatting.main_text_matched_substringsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("length", d0.trim(d0.strNoRound(this.f8857d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("offset", d0.trim(d0.strNoRound(this.f8858e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem(u0 u0Var) {
        super(u0Var, "SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("length", this.f8857d, false, false);
        AddObjectProperty("offset", this.f8858e, false, false);
    }
}
