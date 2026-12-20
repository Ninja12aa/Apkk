package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_order extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f16940m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16941a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16942b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16943c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f16944d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16945e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16946f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16947g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16948h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16949i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16950j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16951k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16952l;

    public Sdtsdt_response_authorize_order() {
        this(new u0(Sdtsdt_response_authorize_order.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16940m.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_response_authorize_order_Amount() {
        return this.f16944d;
    }

    public String getgxTv_Sdtsdt_response_authorize_order_Authenticationstatus() {
        return this.f16948h;
    }

    public String getgxTv_Sdtsdt_response_authorize_order_Currency() {
        return this.f16949i;
    }

    public String getgxTv_Sdtsdt_response_authorize_order_Id() {
        return this.f16950j;
    }

    public String getgxTv_Sdtsdt_response_authorize_order_Reference() {
        return this.f16951k;
    }

    public String getgxTv_Sdtsdt_response_authorize_order_Totalcapturedamount() {
        return this.f16952l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16944d = h2.k.f28513a;
        this.f16941a = (byte) 1;
        this.f16948h = "";
        this.f16949i = "";
        this.f16950j = "";
        this.f16951k = "";
        this.f16952l = "";
        this.f16945e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16947g = false;
        this.f16945e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16943c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16945e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16942b = (short) 0;
                this.f16946f = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f16944d = h2.k.f(jVar.m0());
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "authenticationStatus")) {
                    this.f16948h = jVar.m0();
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f16949i = jVar.m0();
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f16950j = jVar.m0();
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f16951k = jVar.m0();
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "totalCapturedAmount")) {
                    this.f16952l = jVar.m0();
                    this.f16946f = true;
                    if (t02 > 0) {
                        this.f16942b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16946f) {
                    this.f16942b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16943c = (short) (this.f16943c + 1);
                if (this.f16942b == 0 || this.f16947g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16945e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16943c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("amount", d0.trim(d0.str(this.f16944d, 10, 2)));
        dVar.b("authenticationStatus", d0.trim(this.f16948h));
        dVar.b(FirebaseAnalytics.Param.CURRENCY, d0.trim(this.f16949i));
        dVar.b("id", d0.trim(this.f16950j));
        dVar.b("reference", d0.trim(this.f16951k));
        dVar.b("totalCapturedAmount", d0.trim(this.f16952l));
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Amount(BigDecimal bigDecimal) {
        this.f16941a = (byte) 0;
        this.f16944d = bigDecimal;
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Authenticationstatus(String str) {
        this.f16941a = (byte) 0;
        this.f16948h = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Currency(String str) {
        this.f16941a = (byte) 0;
        this.f16949i = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Id(String str) {
        this.f16941a = (byte) 0;
        this.f16950j = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Reference(String str) {
        this.f16941a = (byte) 0;
        this.f16951k = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_order_Totalcapturedamount(String str) {
        this.f16941a = (byte) 0;
        this.f16952l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_order(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_order");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.order";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f16944d, 10, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("authenticationStatus", this.f16948h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f16949i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f16950j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", this.f16951k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("totalCapturedAmount", this.f16952l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_order(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_order");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", this.f16944d, false, false);
        AddObjectProperty("authenticationStatus", this.f16948h, false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f16949i, false, false);
        AddObjectProperty("id", this.f16950j, false, false);
        AddObjectProperty("reference", this.f16951k, false, false);
        AddObjectProperty("totalCapturedAmount", this.f16952l, false, false);
    }
}
