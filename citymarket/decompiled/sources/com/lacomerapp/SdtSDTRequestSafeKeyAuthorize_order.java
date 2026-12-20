package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_order extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13584j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13585a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13586b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13587c;

    /* renamed from: d, reason: collision with root package name */
    protected int f13588d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f13589e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13590f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13591g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13592h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13593i;

    public SdtSDTRequestSafeKeyAuthorize_order() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_order.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13584j.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRequestSafeKeyAuthorize_order_Amount() {
        return this.f13589e;
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_order_Currency() {
        return this.f13593i;
    }

    public int getgxTv_SdtSDTRequestSafeKeyAuthorize_order_Reference() {
        return this.f13588d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13592h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13589e = h2.k.f28513a;
        this.f13585a = (byte) 1;
        this.f13593i = "";
        this.f13590f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13592h = false;
        this.f13590f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13587c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13590f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13586b = (short) 0;
                this.f13591g = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f13589e = h2.k.f(jVar.m0());
                    this.f13591g = true;
                    if (t02 > 0) {
                        this.f13586b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f13593i = jVar.m0();
                    this.f13591g = true;
                    if (t02 > 0) {
                        this.f13586b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f13588d = (int) getnumericvalue(jVar.m0());
                    this.f13591g = true;
                    if (t02 > 0) {
                        this.f13586b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13591g) {
                    this.f13586b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13587c = (short) (this.f13587c + 1);
                if (this.f13586b == 0 || this.f13592h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13590f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13587c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_order_Amount(BigDecimal bigDecimal) {
        this.f13585a = (byte) 0;
        this.f13589e = bigDecimal;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_order_Currency(String str) {
        this.f13585a = (byte) 0;
        this.f13593i = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_order_Reference(int i10) {
        this.f13585a = (byte) 0;
        this.f13588d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_order(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_order");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.order";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f13589e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f13593i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", d0.trim(d0.str(this.f13588d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_order(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_order");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f13589e, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f13593i, false, false);
        AddObjectProperty("reference", Integer.valueOf(this.f13588d), false, false);
    }
}
