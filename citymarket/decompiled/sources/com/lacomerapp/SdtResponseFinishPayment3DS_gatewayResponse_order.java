package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_order extends com.genexus.xml.c {

    /* renamed from: v, reason: collision with root package name */
    private static HashMap f10342v = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10343a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10344b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10345c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10346d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f10347e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f10348f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f10349g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f10350h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f10351i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10352j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f10353k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f10354l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10355m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10356n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10357o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10358p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10359q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10360r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10361s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10362t;

    /* renamed from: u, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback f10363u;

    public SdtResponseFinishPayment3DS_gatewayResponse_order() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_order.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10342v.get(str);
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Amount() {
        return this.f10347e;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Chargeback() {
        if (this.f10363u == null) {
            this.f10363u = new SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback(this.remoteHandle, this.context);
        }
        this.f10344b = (byte) 0;
        this.f10343a = (byte) 0;
        return this.f10363u;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Chargeback_IsNull() {
        return this.f10363u == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Chargeback_N() {
        return this.f10344b;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Creationtime() {
        return this.f10355m;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Currency() {
        return this.f10356n;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Id() {
        return this.f10357o;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Lastupdatedtime() {
        return this.f10358p;
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantamount() {
        return this.f10348f;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantcategorycode() {
        return this.f10359q;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantcurrency() {
        return this.f10360r;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Reference() {
        return this.f10361s;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Status() {
        return this.f10362t;
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalauthorizedamount() {
        return this.f10349g;
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalcapturedamount() {
        return this.f10350h;
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalrefundedamount() {
        return this.f10351i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f10347e = bigDecimal;
        this.f10343a = (byte) 1;
        this.f10344b = (byte) 1;
        this.f10355m = "";
        this.f10356n = "";
        this.f10357o = "";
        this.f10358p = "";
        this.f10348f = bigDecimal;
        this.f10359q = "";
        this.f10360r = "";
        this.f10361s = "";
        this.f10362t = "";
        this.f10349g = bigDecimal;
        this.f10350h = bigDecimal;
        this.f10351i = bigDecimal;
        this.f10352j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10354l = false;
        this.f10352j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10346d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10352j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10345c = (short) 0;
                this.f10353k = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f10347e = h2.k.f(jVar.m0());
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "chargeback")) {
                    if (this.f10363u == null) {
                        this.f10363u = new SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10363u.readxml(jVar, "chargeback");
                    this.f10353k = true;
                    if (readxml > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "creationTime")) {
                    this.f10355m = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f10356n = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f10357o = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "lastUpdatedTime")) {
                    this.f10358p = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantAmount")) {
                    this.f10348f = h2.k.f(jVar.m0());
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantCategoryCode")) {
                    this.f10359q = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantCurrency")) {
                    this.f10360r = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f10361s = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f10362t = jVar.m0();
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalAuthorizedAmount")) {
                    this.f10349g = h2.k.f(jVar.m0());
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalCapturedAmount")) {
                    this.f10350h = h2.k.f(jVar.m0());
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalRefundedAmount")) {
                    this.f10351i = h2.k.f(jVar.m0());
                    this.f10353k = true;
                    if (t02 > 0) {
                        this.f10345c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10353k) {
                    this.f10345c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10346d = (short) (this.f10346d + 1);
                if (this.f10345c == 0 || this.f10354l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10352j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10346d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Amount(BigDecimal bigDecimal) {
        this.f10343a = (byte) 0;
        this.f10347e = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Chargeback(SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback sdtResponseFinishPayment3DS_gatewayResponse_order_chargeback) {
        this.f10344b = (byte) 0;
        this.f10343a = (byte) 0;
        this.f10363u = sdtResponseFinishPayment3DS_gatewayResponse_order_chargeback;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Chargeback_SetNull() {
        this.f10344b = (byte) 1;
        this.f10363u = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Creationtime(String str) {
        this.f10343a = (byte) 0;
        this.f10355m = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Currency(String str) {
        this.f10343a = (byte) 0;
        this.f10356n = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Id(String str) {
        this.f10343a = (byte) 0;
        this.f10357o = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Lastupdatedtime(String str) {
        this.f10343a = (byte) 0;
        this.f10358p = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantamount(BigDecimal bigDecimal) {
        this.f10343a = (byte) 0;
        this.f10348f = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantcategorycode(String str) {
        this.f10343a = (byte) 0;
        this.f10359q = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Merchantcurrency(String str) {
        this.f10343a = (byte) 0;
        this.f10360r = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Reference(String str) {
        this.f10343a = (byte) 0;
        this.f10361s = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Status(String str) {
        this.f10343a = (byte) 0;
        this.f10362t = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalauthorizedamount(BigDecimal bigDecimal) {
        this.f10343a = (byte) 0;
        this.f10349g = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalcapturedamount(BigDecimal bigDecimal) {
        this.f10343a = (byte) 0;
        this.f10350h = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_order_Totalrefundedamount(BigDecimal bigDecimal) {
        this.f10343a = (byte) 0;
        this.f10351i = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_order");
        this.f10363u = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.order";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f10347e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10363u != null) {
            this.f10363u.writexml(kVar, "chargeback", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("creationTime", this.f10355m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f10356n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f10357o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("lastUpdatedTime", this.f10358p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantAmount", d0.trim(d0.strNoRound(this.f10348f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantCategoryCode", this.f10359q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantCurrency", this.f10360r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", this.f10361s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", this.f10362t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalAuthorizedAmount", d0.trim(d0.strNoRound(this.f10349g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalCapturedAmount", d0.trim(d0.strNoRound(this.f10350h, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalRefundedAmount", d0.trim(d0.strNoRound(this.f10351i, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_order");
        this.f10363u = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f10347e, 18, 2)), false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_order_chargeback sdtResponseFinishPayment3DS_gatewayResponse_order_chargeback = this.f10363u;
        if (sdtResponseFinishPayment3DS_gatewayResponse_order_chargeback != null) {
            AddObjectProperty("chargeback", sdtResponseFinishPayment3DS_gatewayResponse_order_chargeback, false, false);
        }
        AddObjectProperty("creationTime", this.f10355m, false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f10356n, false, false);
        AddObjectProperty("id", this.f10357o, false, false);
        AddObjectProperty("lastUpdatedTime", this.f10358p, false, false);
        AddObjectProperty("merchantAmount", d0.ltrim(d0.strNoRound(this.f10348f, 18, 2)), false, false);
        AddObjectProperty("merchantCategoryCode", this.f10359q, false, false);
        AddObjectProperty("merchantCurrency", this.f10360r, false, false);
        AddObjectProperty("reference", this.f10361s, false, false);
        AddObjectProperty("status", this.f10362t, false, false);
        AddObjectProperty("totalAuthorizedAmount", d0.ltrim(d0.strNoRound(this.f10349g, 18, 2)), false, false);
        AddObjectProperty("totalCapturedAmount", d0.ltrim(d0.strNoRound(this.f10350h, 18, 2)), false, false);
        AddObjectProperty("totalRefundedAmount", d0.ltrim(d0.strNoRound(this.f10351i, 18, 2)), false, false);
    }
}
