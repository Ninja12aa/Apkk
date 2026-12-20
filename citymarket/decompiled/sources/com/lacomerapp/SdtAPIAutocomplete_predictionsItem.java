package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtAPIAutocomplete_predictionsItem extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f8814s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8815a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8816b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8817c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8818d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f8819e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8820f;

    /* renamed from: g, reason: collision with root package name */
    protected short f8821g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8822h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8823i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8824j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8825k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8826l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8827m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8828n;

    /* renamed from: o, reason: collision with root package name */
    protected b0 f8829o;

    /* renamed from: p, reason: collision with root package name */
    protected h2.p f8830p;

    /* renamed from: q, reason: collision with root package name */
    protected h2.p f8831q;

    /* renamed from: r, reason: collision with root package name */
    protected SdtAPIAutocomplete_predictionsItem_structured_formatting f8832r;

    public SdtAPIAutocomplete_predictionsItem() {
        this(new u0(SdtAPIAutocomplete_predictionsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8814s.get(str);
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_Description() {
        return this.f8825k;
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_Id() {
        return this.f8826l;
    }

    public h2.p getgxTv_SdtAPIAutocomplete_predictionsItem_Matched_substrings() {
        if (this.f8830p == null) {
            this.f8830p = new h2.p(SdtAPIAutocomplete_predictionsItem_matched_substringsItem.class, "APIAutocomplete.predictionsItem.matched_substringsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8816b = (byte) 0;
        this.f8815a = (byte) 0;
        return this.f8830p;
    }

    public boolean getgxTv_SdtAPIAutocomplete_predictionsItem_Matched_substrings_IsNull() {
        return this.f8830p == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_predictionsItem_Matched_substrings_N() {
        return this.f8816b;
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_Place_id() {
        return this.f8827m;
    }

    public String getgxTv_SdtAPIAutocomplete_predictionsItem_Reference() {
        return this.f8828n;
    }

    public SdtAPIAutocomplete_predictionsItem_structured_formatting getgxTv_SdtAPIAutocomplete_predictionsItem_Structured_formatting() {
        if (this.f8832r == null) {
            this.f8832r = new SdtAPIAutocomplete_predictionsItem_structured_formatting(this.remoteHandle, this.context);
        }
        this.f8817c = (byte) 0;
        this.f8815a = (byte) 0;
        return this.f8832r;
    }

    public boolean getgxTv_SdtAPIAutocomplete_predictionsItem_Structured_formatting_IsNull() {
        return this.f8832r == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_predictionsItem_Structured_formatting_N() {
        return this.f8817c;
    }

    public h2.p getgxTv_SdtAPIAutocomplete_predictionsItem_Terms() {
        if (this.f8831q == null) {
            this.f8831q = new h2.p(SdtAPIAutocomplete_predictionsItem_termsItem.class, "APIAutocomplete.predictionsItem.termsItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f8818d = (byte) 0;
        this.f8815a = (byte) 0;
        return this.f8831q;
    }

    public boolean getgxTv_SdtAPIAutocomplete_predictionsItem_Terms_IsNull() {
        return this.f8831q == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_predictionsItem_Terms_N() {
        return this.f8818d;
    }

    public b0 getgxTv_SdtAPIAutocomplete_predictionsItem_Types() {
        if (this.f8829o == null) {
            this.f8829o = new b0(String.class, "internal", "");
        }
        this.f8819e = (byte) 0;
        this.f8815a = (byte) 0;
        return this.f8829o;
    }

    public boolean getgxTv_SdtAPIAutocomplete_predictionsItem_Types_IsNull() {
        return this.f8829o == null;
    }

    public byte getgxTv_SdtAPIAutocomplete_predictionsItem_Types_N() {
        return this.f8819e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8825k = "";
        this.f8815a = (byte) 1;
        this.f8826l = "";
        this.f8816b = (byte) 1;
        this.f8827m = "";
        this.f8828n = "";
        this.f8817c = (byte) 1;
        this.f8818d = (byte) 1;
        this.f8819e = (byte) 1;
        this.f8822h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f8824j = false;
        this.f8822h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8821g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8822h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8820f = (short) 0;
                this.f8823i = false;
                if (d0.strcmp2(jVar.h0(), "description")) {
                    this.f8825k = jVar.m0();
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f8826l = jVar.m0();
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "matched_substrings")) {
                    if (this.f8830p == null) {
                        this.f8830p = new h2.p(SdtAPIAutocomplete_predictionsItem_matched_substringsItem.class, "APIAutocomplete.predictionsItem.matched_substringsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8830p.T(jVar, "matched_substrings", "matched_substringsItem");
                    }
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "matched_substrings")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "place_id")) {
                    this.f8827m = jVar.m0();
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f8828n = jVar.m0();
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "structured_formatting")) {
                    if (this.f8832r == null) {
                        this.f8832r = new SdtAPIAutocomplete_predictionsItem_structured_formatting(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8832r.readxml(jVar, "structured_formatting");
                    this.f8823i = true;
                    if (readxml > 0) {
                        this.f8820f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "terms")) {
                    if (this.f8831q == null) {
                        this.f8831q = new h2.p(SdtAPIAutocomplete_predictionsItem_termsItem.class, "APIAutocomplete.predictionsItem.termsItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8831q.T(jVar, "terms", "termsItem");
                    }
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "terms")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "types")) {
                    if (this.f8829o == null) {
                        this.f8829o = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8829o.T(jVar, "types", "Item");
                    }
                    this.f8823i = true;
                    if (t02 > 0) {
                        this.f8820f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "types")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8823i) {
                    this.f8820f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8821g = (short) (this.f8821g + 1);
                if (this.f8820f == 0 || this.f8824j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8822h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8821g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Description(String str) {
        this.f8815a = (byte) 0;
        this.f8825k = str;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Id(String str) {
        this.f8815a = (byte) 0;
        this.f8826l = str;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Matched_substrings(h2.p pVar) {
        this.f8816b = (byte) 0;
        this.f8815a = (byte) 0;
        this.f8830p = pVar;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Matched_substrings_SetNull() {
        this.f8816b = (byte) 1;
        this.f8830p = null;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Place_id(String str) {
        this.f8815a = (byte) 0;
        this.f8827m = str;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Reference(String str) {
        this.f8815a = (byte) 0;
        this.f8828n = str;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Structured_formatting(SdtAPIAutocomplete_predictionsItem_structured_formatting sdtAPIAutocomplete_predictionsItem_structured_formatting) {
        this.f8817c = (byte) 0;
        this.f8815a = (byte) 0;
        this.f8832r = sdtAPIAutocomplete_predictionsItem_structured_formatting;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Structured_formatting_SetNull() {
        this.f8817c = (byte) 1;
        this.f8832r = null;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Terms(h2.p pVar) {
        this.f8818d = (byte) 0;
        this.f8815a = (byte) 0;
        this.f8831q = pVar;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Terms_SetNull() {
        this.f8818d = (byte) 1;
        this.f8831q = null;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Types(b0 b0Var) {
        this.f8819e = (byte) 0;
        this.f8815a = (byte) 0;
        this.f8829o = b0Var;
    }

    public void setgxTv_SdtAPIAutocomplete_predictionsItem_Types_SetNull() {
        this.f8819e = (byte) 1;
        this.f8829o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "APIAutocomplete.predictionsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("description", this.f8825k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f8826l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8830p != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8830p.f0(kVar, "matched_substrings", str3, "matched_substringsItem", str3);
        }
        kVar.s("place_id", this.f8827m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", this.f8828n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f8832r != null) {
            this.f8832r.writexml(kVar, "structured_formatting", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f8831q != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8831q.f0(kVar, "terms", str4, "termsItem", str4);
        }
        if (this.f8829o != null) {
            String str5 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f8829o.f0(kVar, "types", str5, "Item", str5);
        }
        kVar.t();
    }

    public SdtAPIAutocomplete_predictionsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAPIAutocomplete_predictionsItem");
        this.f8829o = null;
        this.f8830p = null;
        this.f8831q = null;
        this.f8832r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAPIAutocomplete_predictionsItem(u0 u0Var) {
        super(u0Var, "SdtAPIAutocomplete_predictionsItem");
        this.f8829o = null;
        this.f8830p = null;
        this.f8831q = null;
        this.f8832r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("description", this.f8825k, false, false);
        AddObjectProperty("id", this.f8826l, false, false);
        h2.p pVar = this.f8830p;
        if (pVar != null) {
            AddObjectProperty("matched_substrings", pVar, false, false);
        }
        AddObjectProperty("place_id", this.f8827m, false, false);
        AddObjectProperty("reference", this.f8828n, false, false);
        SdtAPIAutocomplete_predictionsItem_structured_formatting sdtAPIAutocomplete_predictionsItem_structured_formatting = this.f8832r;
        if (sdtAPIAutocomplete_predictionsItem_structured_formatting != null) {
            AddObjectProperty("structured_formatting", sdtAPIAutocomplete_predictionsItem_structured_formatting, false, false);
        }
        h2.p pVar2 = this.f8831q;
        if (pVar2 != null) {
            AddObjectProperty("terms", pVar2, false, false);
        }
        b0 b0Var = this.f8829o;
        if (b0Var != null) {
            AddObjectProperty("types", b0Var, false, false);
        }
    }
}
