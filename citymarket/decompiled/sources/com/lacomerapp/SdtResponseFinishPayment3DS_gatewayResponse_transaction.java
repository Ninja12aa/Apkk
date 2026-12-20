package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_transaction extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f10478r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10479a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10480b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10481c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10482d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f10483e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10484f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10485g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10486h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10487i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10488j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10489k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10490l;

    /* renamed from: m, reason: collision with root package name */
    protected String f10491m;

    /* renamed from: n, reason: collision with root package name */
    protected String f10492n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10493o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10494p;

    /* renamed from: q, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer f10495q;

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_transaction.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10478r.get(str);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Acquirer() {
        if (this.f10495q == null) {
            this.f10495q = new SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer(this.remoteHandle, this.context);
        }
        this.f10479a = (byte) 0;
        this.f10480b = (byte) 0;
        return this.f10495q;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Acquirer_IsNull() {
        return this.f10495q == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Acquirer_N() {
        return this.f10479a;
    }

    public BigDecimal getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Amount() {
        return this.f10483e;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Authorizationcode() {
        return this.f10487i;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Currency() {
        return this.f10488j;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Id() {
        return this.f10489k;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Receipt() {
        return this.f10490l;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Source() {
        return this.f10491m;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Stan() {
        return this.f10492n;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Terminal() {
        return this.f10493o;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Type() {
        return this.f10494p;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10479a = (byte) 1;
        this.f10480b = (byte) 1;
        this.f10483e = h2.k.f28513a;
        this.f10487i = "";
        this.f10488j = "";
        this.f10489k = "";
        this.f10490l = "";
        this.f10491m = "";
        this.f10492n = "";
        this.f10493o = "";
        this.f10494p = "";
        this.f10484f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10486h = false;
        this.f10484f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10482d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10484f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10481c = (short) 0;
                this.f10485g = false;
                if (d0.strcmp2(jVar.h0(), "acquirer")) {
                    if (this.f10495q == null) {
                        this.f10495q = new SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10495q.readxml(jVar, "acquirer");
                    this.f10485g = true;
                    if (readxml > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f10483e = h2.k.f(jVar.m0());
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "authorizationCode")) {
                    this.f10487i = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f10488j = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f10489k = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "receipt")) {
                    this.f10490l = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "source")) {
                    this.f10491m = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "stan")) {
                    this.f10492n = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "terminal")) {
                    this.f10493o = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f10494p = jVar.m0();
                    this.f10485g = true;
                    if (t02 > 0) {
                        this.f10481c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10485g) {
                    this.f10481c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10482d = (short) (this.f10482d + 1);
                if (this.f10481c == 0 || this.f10486h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10484f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10482d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Acquirer(SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer sdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer) {
        this.f10479a = (byte) 0;
        this.f10480b = (byte) 0;
        this.f10495q = sdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Acquirer_SetNull() {
        this.f10479a = (byte) 1;
        this.f10495q = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Amount(BigDecimal bigDecimal) {
        this.f10480b = (byte) 0;
        this.f10483e = bigDecimal;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Authorizationcode(String str) {
        this.f10480b = (byte) 0;
        this.f10487i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Currency(String str) {
        this.f10480b = (byte) 0;
        this.f10488j = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Id(String str) {
        this.f10480b = (byte) 0;
        this.f10489k = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Receipt(String str) {
        this.f10480b = (byte) 0;
        this.f10490l = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Source(String str) {
        this.f10480b = (byte) 0;
        this.f10491m = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Stan(String str) {
        this.f10480b = (byte) 0;
        this.f10492n = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Terminal(String str) {
        this.f10480b = (byte) 0;
        this.f10493o = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_transaction_Type(String str) {
        this.f10480b = (byte) 0;
        this.f10494p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_transaction");
        this.f10495q = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.transaction";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10495q != null) {
            this.f10495q.writexml(kVar, "acquirer", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f10483e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("authorizationCode", this.f10487i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f10488j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f10489k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("receipt", this.f10490l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("source", this.f10491m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("stan", this.f10492n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("terminal", this.f10493o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f10494p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_transaction");
        this.f10495q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer sdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer = this.f10495q;
        if (sdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer != null) {
            AddObjectProperty("acquirer", sdtResponseFinishPayment3DS_gatewayResponse_transaction_acquirer, false, false);
        }
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f10483e, 18, 2)), false, false);
        AddObjectProperty("authorizationCode", this.f10487i, false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f10488j, false, false);
        AddObjectProperty("id", this.f10489k, false, false);
        AddObjectProperty("receipt", this.f10490l, false, false);
        AddObjectProperty("source", this.f10491m, false, false);
        AddObjectProperty("stan", this.f10492n, false, false);
        AddObjectProperty("terminal", this.f10493o, false, false);
        AddObjectProperty("type", this.f10494p, false, false);
    }
}
