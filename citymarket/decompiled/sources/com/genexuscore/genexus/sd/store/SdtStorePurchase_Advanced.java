package com.genexuscore.genexus.sd.store;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtStorePurchase_Advanced extends c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f8495p;

    /* renamed from: a, reason: collision with root package name */
    protected byte f8496a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8497b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8498c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8499d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8500e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8501f;

    /* renamed from: g, reason: collision with root package name */
    protected short f8502g;

    /* renamed from: h, reason: collision with root package name */
    protected short f8503h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8504i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8505j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f8506k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f8507l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f8508m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f8509n;

    /* renamed from: o, reason: collision with root package name */
    protected SdtPurchaseResult f8510o;

    static {
        HashMap hashMap = new HashMap();
        f8495p = hashMap;
        hashMap.put("consumed", "Consumed");
        f8495p.put("qty", "Quantity");
        f8495p.put("willRenew", "Subscriptionwillautorenew");
        f8495p.put("cancelReason", "Cancelreason");
        f8495p.put("isTrial", "Istrialperiod");
        f8495p.put("originalPurchase", "Originalpurchase");
        f8495p.put("acknowledgementState", "Acknowledgementstate");
    }

    public SdtStorePurchase_Advanced() {
        this(new u0(SdtStorePurchase_Advanced.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8495p.get(str);
    }

    public byte getgxTv_SdtStorePurchase_Advanced_Acknowledgementstate() {
        return this.f8498c;
    }

    public byte getgxTv_SdtStorePurchase_Advanced_Acknowledgementstate_N() {
        return this.f8499d;
    }

    public short getgxTv_SdtStorePurchase_Advanced_Cancelreason() {
        return this.f8501f;
    }

    public boolean getgxTv_SdtStorePurchase_Advanced_Consumed() {
        return this.f8505j;
    }

    public boolean getgxTv_SdtStorePurchase_Advanced_Istrialperiod() {
        return this.f8507l;
    }

    public SdtPurchaseResult getgxTv_SdtStorePurchase_Advanced_Originalpurchase() {
        if (this.f8510o == null) {
            this.f8510o = new SdtPurchaseResult(this.remoteHandle, this.context);
        }
        this.f8497b = (byte) 0;
        this.f8496a = (byte) 0;
        return this.f8510o;
    }

    public boolean getgxTv_SdtStorePurchase_Advanced_Originalpurchase_IsNull() {
        return this.f8510o == null;
    }

    public byte getgxTv_SdtStorePurchase_Advanced_Originalpurchase_N() {
        return this.f8497b;
    }

    public short getgxTv_SdtStorePurchase_Advanced_Quantity() {
        return this.f8500e;
    }

    public boolean getgxTv_SdtStorePurchase_Advanced_Subscriptionwillautorenew() {
        return this.f8506k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8509n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8496a = (byte) 1;
        this.f8497b = (byte) 1;
        this.f8499d = (byte) 1;
        this.f8504i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8509n = false;
        this.f8504i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8503h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8504i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8502g = (short) 0;
                this.f8508m = false;
                if (d0.strcmp2(jVar.h0(), "Consumed")) {
                    this.f8505j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Quantity")) {
                    this.f8500e = (short) getnumericvalue(jVar.m0());
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SubscriptionWillAutoRenew")) {
                    this.f8506k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CancelReason")) {
                    this.f8501f = (short) getnumericvalue(jVar.m0());
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsTrialPeriod")) {
                    this.f8507l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OriginalPurchase")) {
                    if (this.f8510o == null) {
                        this.f8510o = new SdtPurchaseResult(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8510o.readxml(jVar, "OriginalPurchase");
                    this.f8508m = true;
                    if (readxml > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AcknowledgementState")) {
                    this.f8498c = (byte) getnumericvalue(jVar.m0());
                    this.f8508m = true;
                    if (t02 > 0) {
                        this.f8502g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8508m) {
                    this.f8502g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8503h = (short) (this.f8503h + 1);
                if (this.f8502g == 0 || this.f8509n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8504i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8503h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Acknowledgementstate(byte b10) {
        this.f8499d = (byte) 0;
        this.f8496a = (byte) 0;
        this.f8498c = b10;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Cancelreason(short s10) {
        this.f8496a = (byte) 0;
        this.f8501f = s10;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Consumed(boolean z10) {
        this.f8496a = (byte) 0;
        this.f8505j = z10;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Istrialperiod(boolean z10) {
        this.f8496a = (byte) 0;
        this.f8507l = z10;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Originalpurchase(SdtPurchaseResult sdtPurchaseResult) {
        this.f8497b = (byte) 0;
        this.f8496a = (byte) 0;
        this.f8510o = sdtPurchaseResult;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Originalpurchase_SetNull() {
        this.f8497b = (byte) 1;
        this.f8510o = null;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Quantity(short s10) {
        this.f8496a = (byte) 0;
        this.f8500e = s10;
    }

    public void setgxTv_SdtStorePurchase_Advanced_Subscriptionwillautorenew(boolean z10) {
        this.f8496a = (byte) 0;
        this.f8506k = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtStorePurchase_Advanced(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtStorePurchase_Advanced");
        this.f8510o = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "StorePurchase.Advanced";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Consumed", d0.booltostr(this.f8505j));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Quantity", d0.trim(d0.str(this.f8500e, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("SubscriptionWillAutoRenew", d0.booltostr(this.f8506k));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CancelReason", d0.trim(d0.str(this.f8501f, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("IsTrialPeriod", d0.booltostr(this.f8507l));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8510o != null) {
            this.f8510o.writexml(kVar, "OriginalPurchase", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.s("AcknowledgementState", d0.trim(d0.str(this.f8498c, 2, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtStorePurchase_Advanced(u0 u0Var) {
        super(u0Var, "SdtStorePurchase_Advanced");
        this.f8510o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("consumed", Boolean.valueOf(this.f8505j), false, false);
        AddObjectProperty("qty", Short.valueOf(this.f8500e), false, false);
        AddObjectProperty("willRenew", Boolean.valueOf(this.f8506k), false, false);
        AddObjectProperty("cancelReason", Short.valueOf(this.f8501f), false, false);
        AddObjectProperty("isTrial", Boolean.valueOf(this.f8507l), false, false);
        SdtPurchaseResult sdtPurchaseResult = this.f8510o;
        if (sdtPurchaseResult != null) {
            AddObjectProperty("originalPurchase", sdtPurchaseResult, false, false);
        }
        if (this.f8499d != 1) {
            AddObjectProperty("acknowledgementState", Byte.valueOf(this.f8498c), false, false);
        }
    }
}
