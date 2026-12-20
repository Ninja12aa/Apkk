package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f13550q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13551a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13552b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13553c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f13554d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f13555e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f13556f;

    /* renamed from: g, reason: collision with root package name */
    protected short f13557g;

    /* renamed from: h, reason: collision with root package name */
    protected short f13558h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13559i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13560j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13561k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_authentication f13562l;

    /* renamed from: m, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_order f13563m;

    /* renamed from: n, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_sourceOfFunds f13564n;

    /* renamed from: o, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_paymentPlan f13565o;

    /* renamed from: p, reason: collision with root package name */
    protected SdtSDTRequestSafeKeyAuthorize_customer f13566p;

    public SdtSDTRequestSafeKeyAuthorize() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13550q.get(str);
    }

    public SdtSDTRequestSafeKeyAuthorize_authentication getgxTv_SdtSDTRequestSafeKeyAuthorize_Authentication() {
        if (this.f13562l == null) {
            this.f13562l = new SdtSDTRequestSafeKeyAuthorize_authentication(this.remoteHandle, this.context);
        }
        this.f13551a = (byte) 0;
        this.f13552b = (byte) 0;
        return this.f13562l;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_Authentication_IsNull() {
        return this.f13562l == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_Authentication_N() {
        return this.f13551a;
    }

    public SdtSDTRequestSafeKeyAuthorize_customer getgxTv_SdtSDTRequestSafeKeyAuthorize_Customer() {
        if (this.f13566p == null) {
            this.f13566p = new SdtSDTRequestSafeKeyAuthorize_customer(this.remoteHandle, this.context);
        }
        this.f13556f = (byte) 0;
        this.f13552b = (byte) 0;
        return this.f13566p;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_Customer_IsNull() {
        return this.f13566p == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_Customer_N() {
        return this.f13556f;
    }

    public SdtSDTRequestSafeKeyAuthorize_order getgxTv_SdtSDTRequestSafeKeyAuthorize_Order() {
        if (this.f13563m == null) {
            this.f13563m = new SdtSDTRequestSafeKeyAuthorize_order(this.remoteHandle, this.context);
        }
        this.f13553c = (byte) 0;
        this.f13552b = (byte) 0;
        return this.f13563m;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_Order_IsNull() {
        return this.f13563m == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_Order_N() {
        return this.f13553c;
    }

    public SdtSDTRequestSafeKeyAuthorize_paymentPlan getgxTv_SdtSDTRequestSafeKeyAuthorize_Paymentplan() {
        if (this.f13565o == null) {
            this.f13565o = new SdtSDTRequestSafeKeyAuthorize_paymentPlan(this.remoteHandle, this.context);
        }
        this.f13555e = (byte) 0;
        this.f13552b = (byte) 0;
        return this.f13565o;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_Paymentplan_IsNull() {
        return this.f13565o == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_Paymentplan_N() {
        return this.f13555e;
    }

    public SdtSDTRequestSafeKeyAuthorize_sourceOfFunds getgxTv_SdtSDTRequestSafeKeyAuthorize_Sourceoffunds() {
        if (this.f13564n == null) {
            this.f13564n = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds(this.remoteHandle, this.context);
        }
        this.f13554d = (byte) 0;
        this.f13552b = (byte) 0;
        return this.f13564n;
    }

    public boolean getgxTv_SdtSDTRequestSafeKeyAuthorize_Sourceoffunds_IsNull() {
        return this.f13564n == null;
    }

    public byte getgxTv_SdtSDTRequestSafeKeyAuthorize_Sourceoffunds_N() {
        return this.f13554d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13551a = (byte) 1;
        this.f13552b = (byte) 1;
        this.f13553c = (byte) 1;
        this.f13554d = (byte) 1;
        this.f13555e = (byte) 1;
        this.f13556f = (byte) 1;
        this.f13559i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13561k = false;
        this.f13559i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13558h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13559i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13557g = (short) 0;
                this.f13560j = false;
                if (d0.strcmp2(jVar.h0(), "authentication")) {
                    if (this.f13562l == null) {
                        this.f13562l = new SdtSDTRequestSafeKeyAuthorize_authentication(this.remoteHandle, this.context);
                    }
                    short readxml = this.f13562l.readxml(jVar, "authentication");
                    this.f13560j = true;
                    if (readxml > 0) {
                        this.f13557g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "order")) {
                    if (this.f13563m == null) {
                        this.f13563m = new SdtSDTRequestSafeKeyAuthorize_order(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f13563m.readxml(jVar, "order");
                    this.f13560j = true;
                    if (readxml2 > 0) {
                        this.f13557g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sourceOfFunds")) {
                    if (this.f13564n == null) {
                        this.f13564n = new SdtSDTRequestSafeKeyAuthorize_sourceOfFunds(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f13564n.readxml(jVar, "sourceOfFunds");
                    this.f13560j = true;
                    if (readxml3 > 0) {
                        this.f13557g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "paymentPlan")) {
                    if (this.f13565o == null) {
                        this.f13565o = new SdtSDTRequestSafeKeyAuthorize_paymentPlan(this.remoteHandle, this.context);
                    }
                    short readxml4 = this.f13565o.readxml(jVar, "paymentPlan");
                    this.f13560j = true;
                    if (readxml4 > 0) {
                        this.f13557g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "customer")) {
                    if (this.f13566p == null) {
                        this.f13566p = new SdtSDTRequestSafeKeyAuthorize_customer(this.remoteHandle, this.context);
                    }
                    short readxml5 = this.f13566p.readxml(jVar, "customer");
                    this.f13560j = true;
                    if (readxml5 > 0) {
                        this.f13557g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13560j) {
                    this.f13557g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13558h = (short) (this.f13558h + 1);
                if (this.f13557g == 0 || this.f13561k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13559i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13558h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Authentication(SdtSDTRequestSafeKeyAuthorize_authentication sdtSDTRequestSafeKeyAuthorize_authentication) {
        this.f13551a = (byte) 0;
        this.f13552b = (byte) 0;
        this.f13562l = sdtSDTRequestSafeKeyAuthorize_authentication;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Authentication_SetNull() {
        this.f13551a = (byte) 1;
        this.f13562l = null;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Customer(SdtSDTRequestSafeKeyAuthorize_customer sdtSDTRequestSafeKeyAuthorize_customer) {
        this.f13556f = (byte) 0;
        this.f13552b = (byte) 0;
        this.f13566p = sdtSDTRequestSafeKeyAuthorize_customer;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Customer_SetNull() {
        this.f13556f = (byte) 1;
        this.f13566p = null;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Order(SdtSDTRequestSafeKeyAuthorize_order sdtSDTRequestSafeKeyAuthorize_order) {
        this.f13553c = (byte) 0;
        this.f13552b = (byte) 0;
        this.f13563m = sdtSDTRequestSafeKeyAuthorize_order;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Order_SetNull() {
        this.f13553c = (byte) 1;
        this.f13563m = null;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Paymentplan(SdtSDTRequestSafeKeyAuthorize_paymentPlan sdtSDTRequestSafeKeyAuthorize_paymentPlan) {
        this.f13555e = (byte) 0;
        this.f13552b = (byte) 0;
        this.f13565o = sdtSDTRequestSafeKeyAuthorize_paymentPlan;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Paymentplan_SetNull() {
        this.f13555e = (byte) 1;
        this.f13565o = null;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Sourceoffunds(SdtSDTRequestSafeKeyAuthorize_sourceOfFunds sdtSDTRequestSafeKeyAuthorize_sourceOfFunds) {
        this.f13554d = (byte) 0;
        this.f13552b = (byte) 0;
        this.f13564n = sdtSDTRequestSafeKeyAuthorize_sourceOfFunds;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_Sourceoffunds_SetNull() {
        this.f13554d = (byte) 1;
        this.f13564n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize";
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
        if (this.f13562l != null) {
            this.f13562l.writexml(kVar, "authentication", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13563m != null) {
            this.f13563m.writexml(kVar, "order", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13564n != null) {
            this.f13564n.writexml(kVar, "sourceOfFunds", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13565o != null) {
            this.f13565o.writexml(kVar, "paymentPlan", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f13566p != null) {
            this.f13566p.writexml(kVar, "customer", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize");
        this.f13562l = null;
        this.f13563m = null;
        this.f13564n = null;
        this.f13565o = null;
        this.f13566p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestSafeKeyAuthorize(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize");
        this.f13562l = null;
        this.f13563m = null;
        this.f13564n = null;
        this.f13565o = null;
        this.f13566p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtSDTRequestSafeKeyAuthorize_authentication sdtSDTRequestSafeKeyAuthorize_authentication = this.f13562l;
        if (sdtSDTRequestSafeKeyAuthorize_authentication != null) {
            AddObjectProperty("authentication", sdtSDTRequestSafeKeyAuthorize_authentication, false, false);
        }
        SdtSDTRequestSafeKeyAuthorize_order sdtSDTRequestSafeKeyAuthorize_order = this.f13563m;
        if (sdtSDTRequestSafeKeyAuthorize_order != null) {
            AddObjectProperty("order", sdtSDTRequestSafeKeyAuthorize_order, false, false);
        }
        SdtSDTRequestSafeKeyAuthorize_sourceOfFunds sdtSDTRequestSafeKeyAuthorize_sourceOfFunds = this.f13564n;
        if (sdtSDTRequestSafeKeyAuthorize_sourceOfFunds != null) {
            AddObjectProperty("sourceOfFunds", sdtSDTRequestSafeKeyAuthorize_sourceOfFunds, false, false);
        }
        SdtSDTRequestSafeKeyAuthorize_paymentPlan sdtSDTRequestSafeKeyAuthorize_paymentPlan = this.f13565o;
        if (sdtSDTRequestSafeKeyAuthorize_paymentPlan != null) {
            AddObjectProperty("paymentPlan", sdtSDTRequestSafeKeyAuthorize_paymentPlan, false, false);
        }
        SdtSDTRequestSafeKeyAuthorize_customer sdtSDTRequestSafeKeyAuthorize_customer = this.f13566p;
        if (sdtSDTRequestSafeKeyAuthorize_customer != null) {
            AddObjectProperty("customer", sdtSDTRequestSafeKeyAuthorize_customer, false, false);
        }
    }
}
