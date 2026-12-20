package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_requestAuthorize_order extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f16874j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16875a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16876b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16877c;

    /* renamed from: d, reason: collision with root package name */
    protected int f16878d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f16879e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16880f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16881g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16882h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16883i;

    public Sdtsdt_requestAuthorize_order() {
        this(new u0(Sdtsdt_requestAuthorize_order.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16874j.get(str);
    }

    public BigDecimal getgxTv_Sdtsdt_requestAuthorize_order_Amount() {
        return this.f16879e;
    }

    public String getgxTv_Sdtsdt_requestAuthorize_order_Currency() {
        return this.f16883i;
    }

    public int getgxTv_Sdtsdt_requestAuthorize_order_Reference() {
        return this.f16878d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16882h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16879e = h2.k.f28513a;
        this.f16875a = (byte) 1;
        this.f16883i = "";
        this.f16880f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16882h = false;
        this.f16880f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16877c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16880f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16876b = (short) 0;
                this.f16881g = false;
                if (d0.strcmp2(jVar.h0(), "amount")) {
                    this.f16879e = h2.k.f(jVar.m0());
                    this.f16881g = true;
                    if (t02 > 0) {
                        this.f16876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Param.CURRENCY)) {
                    this.f16883i = jVar.m0();
                    this.f16881g = true;
                    if (t02 > 0) {
                        this.f16876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "reference")) {
                    this.f16878d = (int) getnumericvalue(jVar.m0());
                    this.f16881g = true;
                    if (t02 > 0) {
                        this.f16876b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16881g) {
                    this.f16876b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16877c = (short) (this.f16877c + 1);
                if (this.f16876b == 0 || this.f16882h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16880f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16877c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_order_Amount(BigDecimal bigDecimal) {
        this.f16875a = (byte) 0;
        this.f16879e = bigDecimal;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_order_Currency(String str) {
        this.f16875a = (byte) 0;
        this.f16883i = str;
    }

    public void setgxTv_Sdtsdt_requestAuthorize_order_Reference(int i10) {
        this.f16875a = (byte) 0;
        this.f16878d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_requestAuthorize_order(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_requestAuthorize_order");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_requestAuthorize.order";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("amount", d0.trim(d0.strNoRound(this.f16879e, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Param.CURRENCY, this.f16883i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("reference", d0.trim(d0.str(this.f16878d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_requestAuthorize_order(u0 u0Var) {
        super(u0Var, "Sdtsdt_requestAuthorize_order");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("amount", d0.ltrim(d0.strNoRound(this.f16879e, 18, 2)), false, false);
        AddObjectProperty(FirebaseAnalytics.Param.CURRENCY, this.f16883i, false, false);
        AddObjectProperty("reference", Integer.valueOf(this.f16878d), false, false);
    }
}
