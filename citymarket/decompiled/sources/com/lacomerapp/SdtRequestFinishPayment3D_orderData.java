package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRequestFinishPayment3D_orderData extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10145k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10146a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10147b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10148c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f10149d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10150e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10151f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10152g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10153h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10154i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10155j;

    public SdtRequestFinishPayment3D_orderData() {
        this(new u0(SdtRequestFinishPayment3D_orderData.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10145k.get(str);
    }

    public BigDecimal getgxTv_SdtRequestFinishPayment3D_orderData_Amount() {
        return this.f10149d;
    }

    public String getgxTv_SdtRequestFinishPayment3D_orderData_Currency() {
        return this.f10153h;
    }

    public String getgxTv_SdtRequestFinishPayment3D_orderData_Orderid() {
        return this.f10154i;
    }

    public String getgxTv_SdtRequestFinishPayment3D_orderData_Referencesuccid() {
        return this.f10155j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10149d = h2.k.f28513a;
        this.f10146a = (byte) 1;
        this.f10153h = "";
        this.f10154i = "";
        this.f10155j = "";
        this.f10150e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10152g = false;
        this.f10150e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10148c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10150e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10147b = (short) 0;
                this.f10151f = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f10149d = h2.k.f(jVar.m0());
                    this.f10151f = true;
                    if (t02 > 0) {
                        this.f10147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f10153h = jVar.m0();
                    this.f10151f = true;
                    if (t02 > 0) {
                        this.f10147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orderId")) {
                    this.f10154i = jVar.m0();
                    this.f10151f = true;
                    if (t02 > 0) {
                        this.f10147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "referenceSuccId")) {
                    this.f10155j = jVar.m0();
                    this.f10151f = true;
                    if (t02 > 0) {
                        this.f10147b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10151f) {
                    this.f10147b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10148c = (short) (this.f10148c + 1);
                if (this.f10147b == 0 || this.f10152g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10150e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10148c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRequestFinishPayment3D_orderData_Amount(BigDecimal bigDecimal) {
        this.f10146a = (byte) 0;
        this.f10149d = bigDecimal;
    }

    public void setgxTv_SdtRequestFinishPayment3D_orderData_Currency(String str) {
        this.f10146a = (byte) 0;
        this.f10153h = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_orderData_Orderid(String str) {
        this.f10146a = (byte) 0;
        this.f10154i = str;
    }

    public void setgxTv_SdtRequestFinishPayment3D_orderData_Referencesuccid(String str) {
        this.f10146a = (byte) 0;
        this.f10155j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtRequestFinishPayment3D_orderData(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRequestFinishPayment3D_orderData");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RequestFinishPayment3D.orderData";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f10149d, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f10153h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orderId", this.f10154i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("referenceSuccId", this.f10155j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRequestFinishPayment3D_orderData(u0 u0Var) {
        super(u0Var, "SdtRequestFinishPayment3D_orderData");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f10149d, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f10153h, false, false);
        AddObjectProperty("orderId", this.f10154i, false, false);
        AddObjectProperty("referenceSuccId", this.f10155j, false, false);
    }
}
