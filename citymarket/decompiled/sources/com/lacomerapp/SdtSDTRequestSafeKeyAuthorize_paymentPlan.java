package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_paymentPlan extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f13594i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13595a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13596b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13597c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13598d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13599e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13600f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13601g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13602h;

    public SdtSDTRequestSafeKeyAuthorize_paymentPlan() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_paymentPlan.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13594i.get(str);
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_paymentPlan_Numberofpayments() {
        return this.f13602h;
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_paymentPlan_Planid() {
        return this.f13601g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13601g = "";
        this.f13595a = (byte) 1;
        this.f13602h = "";
        this.f13598d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13600f = false;
        this.f13598d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13597c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13598d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13596b = (short) 0;
                this.f13599e = false;
                if (d0.strcmp2(jVar.h0(), "planId")) {
                    this.f13601g = jVar.m0();
                    this.f13599e = true;
                    if (t02 > 0) {
                        this.f13596b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numberOfPayments")) {
                    this.f13602h = jVar.m0();
                    this.f13599e = true;
                    if (t02 > 0) {
                        this.f13596b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13599e) {
                    this.f13596b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13597c = (short) (this.f13597c + 1);
                if (this.f13596b == 0 || this.f13600f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13598d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13597c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_paymentPlan_Numberofpayments(String str) {
        this.f13595a = (byte) 0;
        this.f13602h = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_paymentPlan_Planid(String str) {
        this.f13595a = (byte) 0;
        this.f13601g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_paymentPlan(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_paymentPlan");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.paymentPlan";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("planId", this.f13601g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numberOfPayments", this.f13602h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_paymentPlan(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_paymentPlan");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("planId", this.f13601g, false, false);
        AddObjectProperty("numberOfPayments", this.f13602h, false, false);
    }
}
