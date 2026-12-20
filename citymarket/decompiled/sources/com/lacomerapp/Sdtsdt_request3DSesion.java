package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_request3DSesion extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f16826l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16827a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16828b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16829c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f16830d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16831e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16832f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16833g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16834h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16835i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16836j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16837k;

    public Sdtsdt_request3DSesion() {
        this(new u0(Sdtsdt_request3DSesion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16826l.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_request3DSesion_Amount() {
        return this.f16830d;
    }

    public String getgxTv_Sdtsdt_request3DSesion_Currency() {
        return this.f16836j;
    }

    public String getgxTv_Sdtsdt_request3DSesion_Orderid() {
        return this.f16834h;
    }

    public String getgxTv_Sdtsdt_request3DSesion_Redirectresponseurl() {
        return this.f16837k;
    }

    public String getgxTv_Sdtsdt_request3DSesion_Token() {
        return this.f16835i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16834h = "";
        this.f16827a = (byte) 1;
        this.f16835i = "";
        this.f16830d = h2.k.f28513a;
        this.f16836j = "";
        this.f16837k = "";
        this.f16831e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16833g = false;
        this.f16831e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16829c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16831e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16828b = (short) 0;
                this.f16832f = false;
                if (d0.strcmp2(jVar.h0(), "orderId")) {
                    this.f16834h = jVar.m0();
                    this.f16832f = true;
                    if (t02 > 0) {
                        this.f16828b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "token")) {
                    this.f16835i = jVar.m0();
                    this.f16832f = true;
                    if (t02 > 0) {
                        this.f16828b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f16830d = h2.k.f(jVar.m0());
                    this.f16832f = true;
                    if (t02 > 0) {
                        this.f16828b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f16836j = jVar.m0();
                    this.f16832f = true;
                    if (t02 > 0) {
                        this.f16828b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "redirectResponseUrl")) {
                    this.f16837k = jVar.m0();
                    this.f16832f = true;
                    if (t02 > 0) {
                        this.f16828b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16832f) {
                    this.f16828b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16829c = (short) (this.f16829c + 1);
                if (this.f16828b == 0 || this.f16833g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16831e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16829c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_request3DSesion_Amount(BigDecimal bigDecimal) {
        this.f16827a = (byte) 0;
        this.f16830d = bigDecimal;
    }

    public void setgxTv_Sdtsdt_request3DSesion_Currency(String str) {
        this.f16827a = (byte) 0;
        this.f16836j = str;
    }

    public void setgxTv_Sdtsdt_request3DSesion_Orderid(String str) {
        this.f16827a = (byte) 0;
        this.f16834h = str;
    }

    public void setgxTv_Sdtsdt_request3DSesion_Redirectresponseurl(String str) {
        this.f16827a = (byte) 0;
        this.f16837k = str;
    }

    public void setgxTv_Sdtsdt_request3DSesion_Token(String str) {
        this.f16827a = (byte) 0;
        this.f16835i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_request3DSesion";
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
        kVar.s("orderId", this.f16834h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("token", this.f16835i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f16830d, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f16836j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("redirectResponseUrl", this.f16837k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_request3DSesion(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_request3DSesion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_request3DSesion(u0 u0Var) {
        super(u0Var, "Sdtsdt_request3DSesion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("orderId", this.f16834h, false, false);
        AddObjectProperty("token", this.f16835i, false, false);
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f16830d, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f16836j, false, false);
        AddObjectProperty("redirectResponseUrl", this.f16837k, false, false);
    }
}
