package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10364i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10365a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10366b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10367c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f10368d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10369e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10370f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10371g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10372h;

    public SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10364i.get(str);
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback_Amount() {
        return this.f10368d;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback_Currency() {
        return this.f10372h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10368d = h2.k.f28513a;
        this.f10365a = (byte) 1;
        this.f10372h = "";
        this.f10369e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10371g = false;
        this.f10369e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10367c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10369e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10366b = (short) 0;
                this.f10370f = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f10368d = h2.k.f(jVar.m0());
                    this.f10370f = true;
                    if (t02 > 0) {
                        this.f10366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f10372h = jVar.m0();
                    this.f10370f = true;
                    if (t02 > 0) {
                        this.f10366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10370f) {
                    this.f10366b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10367c = (short) (this.f10367c + 1);
                if (this.f10366b == 0 || this.f10371g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10369e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10367c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback_Amount(BigDecimal bigDecimal) {
        this.f10365a = (byte) 0;
        this.f10368d = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback_Currency(String str) {
        this.f10365a = (byte) 0;
        this.f10372h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.order.chargeback";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f10368d, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f10372h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f10368d, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f10372h, false, false);
    }
}
