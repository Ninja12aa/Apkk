package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeySession extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13632l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13633a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13634b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13635c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f13636d;

    /* renamed from: e, reason: collision with root package name */
    protected String f13637e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13638f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13639g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13640h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13641i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13642j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13643k;

    public SdtSDTRequestSafeKeySession() {
        this(new u0(SdtSDTRequestSafeKeySession.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13632l.get(str);
    }

    public BigDecimal getgxTv_SdtSDTRequestSafeKeySession_Amount() {
        return this.f13636d;
    }

    public String getgxTv_SdtSDTRequestSafeKeySession_Currency() {
        return this.f13642j;
    }

    public String getgxTv_SdtSDTRequestSafeKeySession_Orderid() {
        return this.f13640h;
    }

    public String getgxTv_SdtSDTRequestSafeKeySession_Redirectresponseurl() {
        return this.f13643k;
    }

    public String getgxTv_SdtSDTRequestSafeKeySession_Token() {
        return this.f13641i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13640h = "";
        this.f13633a = (byte) 1;
        this.f13641i = "";
        this.f13636d = h2.k.f28513a;
        this.f13642j = "";
        this.f13643k = "";
        this.f13637e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13639g = false;
        this.f13637e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13635c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13637e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13634b = (short) 0;
                this.f13638f = false;
                if (d0.strcmp2(jVar.h0(), "orderId")) {
                    this.f13640h = jVar.m0();
                    this.f13638f = true;
                    if (t02 > 0) {
                        this.f13634b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f13641i = jVar.m0();
                    this.f13638f = true;
                    if (t02 > 0) {
                        this.f13634b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f13636d = h2.k.f(jVar.m0());
                    this.f13638f = true;
                    if (t02 > 0) {
                        this.f13634b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f13642j = jVar.m0();
                    this.f13638f = true;
                    if (t02 > 0) {
                        this.f13634b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "redirectResponseUrl")) {
                    this.f13643k = jVar.m0();
                    this.f13638f = true;
                    if (t02 > 0) {
                        this.f13634b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13638f) {
                    this.f13634b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13635c = (short) (this.f13635c + 1);
                if (this.f13634b == 0 || this.f13639g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13637e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13635c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeySession_Amount(BigDecimal bigDecimal) {
        this.f13633a = (byte) 0;
        this.f13636d = bigDecimal;
    }

    public void setgxTv_SdtSDTRequestSafeKeySession_Currency(String str) {
        this.f13633a = (byte) 0;
        this.f13642j = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeySession_Orderid(String str) {
        this.f13633a = (byte) 0;
        this.f13640h = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeySession_Redirectresponseurl(String str) {
        this.f13633a = (byte) 0;
        this.f13643k = str;
    }

    public void setgxTv_SdtSDTRequestSafeKeySession_Token(String str) {
        this.f13633a = (byte) 0;
        this.f13641i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeySession";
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
        kVar.s("orderId", this.f13640h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f13641i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f13636d, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f13642j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("redirectResponseUrl", this.f13643k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeySession(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeySession");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRequestSafeKeySession(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeySession");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("orderId", this.f13640h, false, false);
        AddObjectProperty("token", this.f13641i, false, false);
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f13636d, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f13642j, false, false);
        AddObjectProperty("redirectResponseUrl", this.f13643k, false, false);
    }
}
