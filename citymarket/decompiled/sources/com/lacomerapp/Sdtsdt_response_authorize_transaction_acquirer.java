package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize_transaction_acquirer extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f17038j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f17039a;

    /* renamed from: b, reason: collision with root package name */
    protected short f17040b;

    /* renamed from: c, reason: collision with root package name */
    protected short f17041c;

    /* renamed from: d, reason: collision with root package name */
    protected short f17042d;

    /* renamed from: e, reason: collision with root package name */
    protected String f17043e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f17044f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f17045g;

    /* renamed from: h, reason: collision with root package name */
    protected String f17046h;

    /* renamed from: i, reason: collision with root package name */
    protected String f17047i;

    public Sdtsdt_response_authorize_transaction_acquirer() {
        this(new u0(Sdtsdt_response_authorize_transaction_acquirer.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f17038j.get(str);
    }

    public short getgxTv_Sdtsdt_response_authorize_transaction_acquirer_Batch() {
        return this.f17040b;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_acquirer_Id() {
        return this.f17046h;
    }

    public String getgxTv_Sdtsdt_response_authorize_transaction_acquirer_Merchantid() {
        return this.f17047i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f17045g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f17039a = (byte) 1;
        this.f17046h = "";
        this.f17047i = "";
        this.f17043e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f17045g = false;
        this.f17043e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f17042d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f17043e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f17041c = (short) 0;
                this.f17044f = false;
                if (d0.strcmp2(jVar.h0(), "batch")) {
                    this.f17040b = (short) getnumericvalue(jVar.m0());
                    this.f17044f = true;
                    if (t02 > 0) {
                        this.f17041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f17046h = jVar.m0();
                    this.f17044f = true;
                    if (t02 > 0) {
                        this.f17041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchantId")) {
                    this.f17047i = jVar.m0();
                    this.f17044f = true;
                    if (t02 > 0) {
                        this.f17041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f17044f) {
                    this.f17041c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f17042d = (short) (this.f17042d + 1);
                if (this.f17041c == 0 || this.f17045g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f17043e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f17042d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("batch", d0.trim(d0.str(this.f17040b, 4, 0)));
        dVar.b("id", d0.trim(this.f17046h));
        dVar.b("merchantId", d0.trim(this.f17047i));
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_acquirer_Batch(short s10) {
        this.f17039a = (byte) 0;
        this.f17040b = s10;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_acquirer_Id(String str) {
        this.f17039a = (byte) 0;
        this.f17046h = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_transaction_acquirer_Merchantid(String str) {
        this.f17039a = (byte) 0;
        this.f17047i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_response_authorize_transaction_acquirer(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize_transaction_acquirer");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize.transaction.acquirer";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("batch", d0.trim(d0.str(this.f17040b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", this.f17046h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchantId", this.f17047i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize_transaction_acquirer(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize_transaction_acquirer");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("batch", Short.valueOf(this.f17040b), false, false);
        AddObjectProperty("id", this.f17046h, false, false);
        AddObjectProperty("merchantId", this.f17047i, false, false);
    }
}
