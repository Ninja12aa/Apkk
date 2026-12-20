package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIAutocomplete_predictionsItem_structured_formatting extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8842k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8843a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8844b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8845c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8846d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8847e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8848f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8849g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8850h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8851i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f8852j;

    public SdtAPIAutocomplete_predictionsItem_structured_formatting() {
        this(new u0(SdtAPIAutocomplete_predictionsItem_structured_formatting.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8842k.get(str);
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text() {
        return this.f8850h;
    }

    public h2.p getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text_matched_substrings() {
        if (this.f8852j == null) {
            this.f8852j = new h2.p(SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem.class, "APIAutocomplete.predictionsItem.structured_formatting.main_text_matched_substringsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8844b = (byte) 0;
        this.f8843a = (byte) 0;
        return this.f8852j;
    }

    public boolean getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text_matched_substrings_IsNull() {
        return this.f8852j == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text_matched_substrings_N() {
        return this.f8844b;
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Secondary_text() {
        return this.f8851i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8850h = "";
        this.f8843a = (byte) 1;
        this.f8844b = (byte) 1;
        this.f8851i = "";
        this.f8847e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8849g = false;
        this.f8847e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8846d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8847e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8845c = (short) 0;
                this.f8848f = false;
                if (d0.strcmp2(jVar.h0(), "main_text")) {
                    this.f8850h = jVar.m0();
                    this.f8848f = true;
                    if (t02 > 0) {
                        this.f8845c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "main_text_matched_substrings")) {
                    if (this.f8852j == null) {
                        this.f8852j = new h2.p(SdtAPIAutocomplete_predictionsItem_structured_formatting_main_text_matched_substringsItem.class, "APIAutocomplete.predictionsItem.structured_formatting.main_text_matched_substringsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8852j.T(jVar, "main_text_matched_substrings", "main_text_matched_substringsItem");
                    }
                    this.f8848f = true;
                    if (t02 > 0) {
                        this.f8845c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "main_text_matched_substrings")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "secondary_text")) {
                    this.f8851i = jVar.m0();
                    this.f8848f = true;
                    if (t02 > 0) {
                        this.f8845c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8848f) {
                    this.f8845c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8846d = (short) (this.f8846d + 1);
                if (this.f8845c == 0 || this.f8849g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8847e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8846d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text(String str) {
        this.f8843a = (byte) 0;
        this.f8850h = str;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text_matched_substrings(h2.p pVar) {
        this.f8844b = (byte) 0;
        this.f8843a = (byte) 0;
        this.f8852j = pVar;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Main_text_matched_substrings_SetNull() {
        this.f8844b = (byte) 1;
        this.f8852j = null;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_structured_formatting_Secondary_text(String str) {
        this.f8843a = (byte) 0;
        this.f8851i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtAPIAutocomplete_predictionsItem_structured_formatting(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIAutocomplete_predictionsItem_structured_formatting");
        this.f8852j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIAutocomplete.predictionsItem.structured_formatting";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("main_text", this.f8850h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8852j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8852j.f0(kVar, "main_text_matched_substrings", str3, "main_text_matched_substringsItem", str3);
        }
        kVar.s("secondary_text", this.f8851i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtAPIAutocomplete_predictionsItem_structured_formatting(u0 u0Var) {
        super(u0Var, "SdtAPIAutocomplete_predictionsItem_structured_formatting");
        this.f8852j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("main_text", this.f8850h, false, false);
        h2.p pVar = this.f8852j;
        if (pVar != null) {
            AddObjectProperty("main_text_matched_substrings", pVar, false, false);
        }
        AddObjectProperty("secondary_text", this.f8851i, false, false);
    }
}
