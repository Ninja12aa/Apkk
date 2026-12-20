package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13623i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13624a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13625b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13626c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13627d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13628e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13629f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13630g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13631h;

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13623i.get(str);
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card_Nameoncard() {
        return this.f13630g;
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card_Securitycode() {
        return this.f13631h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13630g = "";
        this.f13624a = (byte) 1;
        this.f13631h = "";
        this.f13627d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13629f = false;
        this.f13627d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13626c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13627d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13625b = (short) 0;
                this.f13628e = false;
                if (d0.strcmp2(jVar.h0(), "nameOnCard")) {
                    this.f13630g = jVar.m0();
                    this.f13628e = true;
                    if (t02 > 0) {
                        this.f13625b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "securityCode")) {
                    this.f13631h = jVar.m0();
                    this.f13628e = true;
                    if (t02 > 0) {
                        this.f13625b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13628e) {
                    this.f13625b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13626c = (short) (this.f13626c + 1);
                if (this.f13625b == 0 || this.f13629f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13627d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13626c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card_Nameoncard(String str) {
        this.f13624a = (byte) 0;
        this.f13630g = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card_Securitycode(String str) {
        this.f13624a = (byte) 0;
        this.f13631h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.sourceOfFunds.provided.card";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("nameOnCard", this.f13630g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("securityCode", this.f13631h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_sourceOfFunds_provided_card");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("nameOnCard", this.f13630g, false, false);
        AddObjectProperty("securityCode", this.f13631h, false, false);
    }
}
