package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f16838r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16839a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16840b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16841c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16842d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16843e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f16844f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16845g;

    /* renamed from: h, reason: collision with root package name */
    protected short f16846h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16847i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16848j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16849k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16850l;

    /* renamed from: m, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_authentication f16851m;

    /* renamed from: n, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_order f16852n;

    /* renamed from: o, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_sourceOfFunds f16853o;

    /* renamed from: p, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_paymentPlan f16854p;

    /* renamed from: q, reason: collision with root package name */
    protected Sdtsdt_requestAuthorize_customer f16855q;

    public Sdtsdt_requestAuthorize() {
        this(new u0(Sdtsdt_requestAuthorize.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16838r.get(str);
    }

    public Sdtsdt_requestAuthorize_authentication getgxTv_Sdtsdt_requestAuthorize_Authentication() {
        if (this.f16851m == null) {
            this.f16851m = new Sdtsdt_requestAuthorize_authentication(this.remoteHandle, this.context);
        }
        this.f16839a = (byte) 0;
        this.f16840b = (byte) 0;
        return this.f16851m;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_Authentication_IsNull() {
        return this.f16851m == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_Authentication_N() {
        return this.f16839a;
    }

    public Sdtsdt_requestAuthorize_customer getgxTv_Sdtsdt_requestAuthorize_Customer() {
        if (this.f16855q == null) {
            this.f16855q = new Sdtsdt_requestAuthorize_customer(this.remoteHandle, this.context);
        }
        this.f16840b = (byte) 0;
        return this.f16855q;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_Customer_IsNull() {
        return this.f16855q == null;
    }

    public Sdtsdt_requestAuthorize_order getgxTv_Sdtsdt_requestAuthorize_Order() {
        if (this.f16852n == null) {
            this.f16852n = new Sdtsdt_requestAuthorize_order(this.remoteHandle, this.context);
        }
        this.f16841c = (byte) 0;
        this.f16840b = (byte) 0;
        return this.f16852n;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_Order_IsNull() {
        return this.f16852n == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_Order_N() {
        return this.f16841c;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_Orderid() {
        return this.f16850l;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_Orderid_N() {
        return this.f16844f;
    }

    public Sdtsdt_requestAuthorize_paymentPlan getgxTv_Sdtsdt_requestAuthorize_Paymentplan() {
        if (this.f16854p == null) {
            this.f16854p = new Sdtsdt_requestAuthorize_paymentPlan(this.remoteHandle, this.context);
        }
        this.f16843e = (byte) 0;
        this.f16840b = (byte) 0;
        return this.f16854p;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_Paymentplan_IsNull() {
        return this.f16854p == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_Paymentplan_N() {
        return this.f16843e;
    }

    public Sdtsdt_requestAuthorize_sourceOfFunds getgxTv_Sdtsdt_requestAuthorize_Sourceoffunds() {
        if (this.f16853o == null) {
            this.f16853o = new Sdtsdt_requestAuthorize_sourceOfFunds(this.remoteHandle, this.context);
        }
        this.f16842d = (byte) 0;
        this.f16840b = (byte) 0;
        return this.f16853o;
    }

    public boolean getgxTv_Sdtsdt_requestAuthorize_Sourceoffunds_IsNull() {
        return this.f16853o == null;
    }

    public byte getgxTv_Sdtsdt_requestAuthorize_Sourceoffunds_N() {
        return this.f16842d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16839a = (byte) 1;
        this.f16840b = (byte) 1;
        this.f16841c = (byte) 1;
        this.f16842d = (byte) 1;
        this.f16843e = (byte) 1;
        this.f16850l = "";
        this.f16844f = (byte) 1;
        this.f16847i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16849k = false;
        this.f16847i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16846h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16847i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16845g = (short) 0;
                this.f16848j = false;
                if (d0.strcmp2(jVar.h0(), "authentication")) {
                    if (this.f16851m == null) {
                        this.f16851m = new Sdtsdt_requestAuthorize_authentication(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16851m.readxml(jVar, "authentication");
                    this.f16848j = true;
                    if (readxml > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "order")) {
                    if (this.f16852n == null) {
                        this.f16852n = new Sdtsdt_requestAuthorize_order(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f16852n.readxml(jVar, "order");
                    this.f16848j = true;
                    if (readxml2 > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sourceOfFunds")) {
                    if (this.f16853o == null) {
                        this.f16853o = new Sdtsdt_requestAuthorize_sourceOfFunds(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f16853o.readxml(jVar, "sourceOfFunds");
                    this.f16848j = true;
                    if (readxml3 > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "paymentPlan")) {
                    if (this.f16854p == null) {
                        this.f16854p = new Sdtsdt_requestAuthorize_paymentPlan(this.remoteHandle, this.context);
                    }
                    short readxml4 = this.f16854p.readxml(jVar, "paymentPlan");
                    this.f16848j = true;
                    if (readxml4 > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "customer")) {
                    if (this.f16855q == null) {
                        this.f16855q = new Sdtsdt_requestAuthorize_customer(this.remoteHandle, this.context);
                    }
                    short readxml5 = this.f16855q.readxml(jVar, "customer");
                    this.f16848j = true;
                    if (readxml5 > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orderid")) {
                    this.f16850l = jVar.m0();
                    this.f16848j = true;
                    if (t02 > 0) {
                        this.f16845g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16848j) {
                    this.f16845g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16846h = (short) (this.f16846h + 1);
                if (this.f16845g == 0 || this.f16849k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16847i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16846h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Authentication(Sdtsdt_requestAuthorize_authentication sdtsdt_requestAuthorize_authentication) {
        this.f16839a = (byte) 0;
        this.f16840b = (byte) 0;
        this.f16851m = sdtsdt_requestAuthorize_authentication;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Authentication_SetNull() {
        this.f16839a = (byte) 1;
        this.f16851m = null;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Customer(Sdtsdt_requestAuthorize_customer sdtsdt_requestAuthorize_customer) {
        this.f16840b = (byte) 0;
        this.f16855q = sdtsdt_requestAuthorize_customer;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Customer_SetNull() {
        this.f16855q = null;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Order(Sdtsdt_requestAuthorize_order sdtsdt_requestAuthorize_order) {
        this.f16841c = (byte) 0;
        this.f16840b = (byte) 0;
        this.f16852n = sdtsdt_requestAuthorize_order;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Order_SetNull() {
        this.f16841c = (byte) 1;
        this.f16852n = null;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Orderid(String str) {
        this.f16844f = (byte) 0;
        this.f16840b = (byte) 0;
        this.f16850l = str;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Paymentplan(Sdtsdt_requestAuthorize_paymentPlan sdtsdt_requestAuthorize_paymentPlan) {
        this.f16843e = (byte) 0;
        this.f16840b = (byte) 0;
        this.f16854p = sdtsdt_requestAuthorize_paymentPlan;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Paymentplan_SetNull() {
        this.f16843e = (byte) 1;
        this.f16854p = null;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Sourceoffunds(Sdtsdt_requestAuthorize_sourceOfFunds sdtsdt_requestAuthorize_sourceOfFunds) {
        this.f16842d = (byte) 0;
        this.f16840b = (byte) 0;
        this.f16853o = sdtsdt_requestAuthorize_sourceOfFunds;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_Sourceoffunds_SetNull() {
        this.f16842d = (byte) 1;
        this.f16853o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize";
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
        if (this.f16851m != null) {
            this.f16851m.writexml(kVar, "authentication", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16852n != null) {
            this.f16852n.writexml(kVar, "order", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16853o != null) {
            this.f16853o.writexml(kVar, "sourceOfFunds", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16854p != null) {
            this.f16854p.writexml(kVar, "paymentPlan", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16855q != null) {
            this.f16855q.writexml(kVar, "customer", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.s("orderid", this.f16850l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize");
        this.f16851m = null;
        this.f16852n = null;
        this.f16853o = null;
        this.f16854p = null;
        this.f16855q = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_requestAuthorize(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize");
        this.f16851m = null;
        this.f16852n = null;
        this.f16853o = null;
        this.f16854p = null;
        this.f16855q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_requestAuthorize_authentication sdtsdt_requestAuthorize_authentication = this.f16851m;
        if (sdtsdt_requestAuthorize_authentication != null) {
            AddObjectProperty("authentication", sdtsdt_requestAuthorize_authentication, false, false);
        }
        Sdtsdt_requestAuthorize_order sdtsdt_requestAuthorize_order = this.f16852n;
        if (sdtsdt_requestAuthorize_order != null) {
            AddObjectProperty("order", sdtsdt_requestAuthorize_order, false, false);
        }
        Sdtsdt_requestAuthorize_sourceOfFunds sdtsdt_requestAuthorize_sourceOfFunds = this.f16853o;
        if (sdtsdt_requestAuthorize_sourceOfFunds != null) {
            AddObjectProperty("sourceOfFunds", sdtsdt_requestAuthorize_sourceOfFunds, false, false);
        }
        Sdtsdt_requestAuthorize_paymentPlan sdtsdt_requestAuthorize_paymentPlan = this.f16854p;
        if (sdtsdt_requestAuthorize_paymentPlan != null) {
            AddObjectProperty("paymentPlan", sdtsdt_requestAuthorize_paymentPlan, false, false);
        }
        if (this.f16855q == null) {
            this.f16855q = new Sdtsdt_requestAuthorize_customer(this.remoteHandle, this.context);
        }
        Sdtsdt_requestAuthorize_customer sdtsdt_requestAuthorize_customer = this.f16855q;
        if (sdtsdt_requestAuthorize_customer != null) {
            AddObjectProperty("customer", sdtsdt_requestAuthorize_customer, false, false);
        }
        if (this.f16844f != 1) {
            AddObjectProperty("orderid", this.f16850l, false, false);
        }
    }
}
