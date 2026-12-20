package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_response_authorize extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f16923q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16924a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16925b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16926c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16927d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16928e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16929f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16930g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16931h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16932i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16933j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16934k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16935l;

    /* renamed from: m, reason: collision with root package name */
    protected Sdtsdt_response_authorize_order f16936m;

    /* renamed from: n, reason: collision with root package name */
    protected Sdtsdt_response_authorize_response f16937n;

    /* renamed from: o, reason: collision with root package name */
    protected Sdtsdt_response_authorize_sourceOfFunds f16938o;

    /* renamed from: p, reason: collision with root package name */
    protected Sdtsdt_response_authorize_transaction f16939p;

    public Sdtsdt_response_authorize() {
        this(new u0(Sdtsdt_response_authorize.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16923q.get(str);
    }

    public Sdtsdt_response_authorize_order getgxTv_Sdtsdt_response_authorize_Order() {
        if (this.f16936m == null) {
            this.f16936m = new Sdtsdt_response_authorize_order(this.remoteHandle, this.context);
        }
        this.f16924a = (byte) 0;
        this.f16925b = (byte) 0;
        return this.f16936m;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_Order_IsNull() {
        return this.f16936m == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_Order_N() {
        return this.f16924a;
    }

    public Sdtsdt_response_authorize_response getgxTv_Sdtsdt_response_authorize_Response() {
        if (this.f16937n == null) {
            this.f16937n = new Sdtsdt_response_authorize_response(this.remoteHandle, this.context);
        }
        this.f16926c = (byte) 0;
        this.f16925b = (byte) 0;
        return this.f16937n;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_Response_IsNull() {
        return this.f16937n == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_Response_N() {
        return this.f16926c;
    }

    public String getgxTv_Sdtsdt_response_authorize_Result() {
        return this.f16934k;
    }

    public Sdtsdt_response_authorize_sourceOfFunds getgxTv_Sdtsdt_response_authorize_Sourceoffunds() {
        if (this.f16938o == null) {
            this.f16938o = new Sdtsdt_response_authorize_sourceOfFunds(this.remoteHandle, this.context);
        }
        this.f16927d = (byte) 0;
        this.f16925b = (byte) 0;
        return this.f16938o;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_Sourceoffunds_IsNull() {
        return this.f16938o == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_Sourceoffunds_N() {
        return this.f16927d;
    }

    public Sdtsdt_response_authorize_transaction getgxTv_Sdtsdt_response_authorize_Transaction() {
        if (this.f16939p == null) {
            this.f16939p = new Sdtsdt_response_authorize_transaction(this.remoteHandle, this.context);
        }
        this.f16928e = (byte) 0;
        this.f16925b = (byte) 0;
        return this.f16939p;
    }

    public boolean getgxTv_Sdtsdt_response_authorize_Transaction_IsNull() {
        return this.f16939p == null;
    }

    public byte getgxTv_Sdtsdt_response_authorize_Transaction_N() {
        return this.f16928e;
    }

    public String getgxTv_Sdtsdt_response_authorize_Version() {
        return this.f16935l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16924a = (byte) 1;
        this.f16925b = (byte) 1;
        this.f16926c = (byte) 1;
        this.f16934k = "";
        this.f16927d = (byte) 1;
        this.f16928e = (byte) 1;
        this.f16935l = "";
        this.f16931h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16933j = false;
        this.f16931h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16930g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16931h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16929f = (short) 0;
                this.f16932i = false;
                if (d0.strcmp2(jVar.h0(), "order")) {
                    if (this.f16936m == null) {
                        this.f16936m = new Sdtsdt_response_authorize_order(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16936m.readxml(jVar, "order");
                    this.f16932i = true;
                    if (readxml > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "response")) {
                    if (this.f16937n == null) {
                        this.f16937n = new Sdtsdt_response_authorize_response(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f16937n.readxml(jVar, "response");
                    this.f16932i = true;
                    if (readxml2 > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "result")) {
                    this.f16934k = jVar.m0();
                    this.f16932i = true;
                    if (t02 > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sourceOfFunds")) {
                    if (this.f16938o == null) {
                        this.f16938o = new Sdtsdt_response_authorize_sourceOfFunds(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f16938o.readxml(jVar, "sourceOfFunds");
                    this.f16932i = true;
                    if (readxml3 > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transaction")) {
                    if (this.f16939p == null) {
                        this.f16939p = new Sdtsdt_response_authorize_transaction(this.remoteHandle, this.context);
                    }
                    short readxml4 = this.f16939p.readxml(jVar, "transaction");
                    this.f16932i = true;
                    if (readxml4 > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "version")) {
                    this.f16935l = jVar.m0();
                    this.f16932i = true;
                    if (t02 > 0) {
                        this.f16929f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16932i) {
                    this.f16929f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16930g = (short) (this.f16930g + 1);
                if (this.f16929f == 0 || this.f16933j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16931h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16930g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize.order", dVar);
        Sdtsdt_response_authorize_order sdtsdt_response_authorize_order = this.f16936m;
        if (sdtsdt_response_authorize_order != null) {
            sdtsdt_response_authorize_order.sdttoentity(j10);
        }
        dVar.b("order", j10);
        b2.d j11 = b2.a.f5233a.j("", "sdt_response_authorize.response", dVar);
        Sdtsdt_response_authorize_response sdtsdt_response_authorize_response = this.f16937n;
        if (sdtsdt_response_authorize_response != null) {
            sdtsdt_response_authorize_response.sdttoentity(j11);
        }
        dVar.b("response", j11);
        dVar.b("result", d0.trim(this.f16934k));
        b2.d j12 = b2.a.f5233a.j("", "sdt_response_authorize.sourceOfFunds", dVar);
        Sdtsdt_response_authorize_sourceOfFunds sdtsdt_response_authorize_sourceOfFunds = this.f16938o;
        if (sdtsdt_response_authorize_sourceOfFunds != null) {
            sdtsdt_response_authorize_sourceOfFunds.sdttoentity(j12);
        }
        dVar.b("sourceOfFunds", j12);
        b2.d j13 = b2.a.f5233a.j("", "sdt_response_authorize.transaction", dVar);
        Sdtsdt_response_authorize_transaction sdtsdt_response_authorize_transaction = this.f16939p;
        if (sdtsdt_response_authorize_transaction != null) {
            sdtsdt_response_authorize_transaction.sdttoentity(j13);
        }
        dVar.b("transaction", j13);
        dVar.b("version", d0.trim(this.f16935l));
    }

    public void setgxTv_Sdtsdt_response_authorize_Order(Sdtsdt_response_authorize_order sdtsdt_response_authorize_order) {
        this.f16924a = (byte) 0;
        this.f16925b = (byte) 0;
        this.f16936m = sdtsdt_response_authorize_order;
    }

    public void setgxTv_Sdtsdt_response_authorize_Order_SetNull() {
        this.f16924a = (byte) 1;
        this.f16936m = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_Response(Sdtsdt_response_authorize_response sdtsdt_response_authorize_response) {
        this.f16926c = (byte) 0;
        this.f16925b = (byte) 0;
        this.f16937n = sdtsdt_response_authorize_response;
    }

    public void setgxTv_Sdtsdt_response_authorize_Response_SetNull() {
        this.f16926c = (byte) 1;
        this.f16937n = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_Result(String str) {
        this.f16925b = (byte) 0;
        this.f16934k = str;
    }

    public void setgxTv_Sdtsdt_response_authorize_Sourceoffunds(Sdtsdt_response_authorize_sourceOfFunds sdtsdt_response_authorize_sourceOfFunds) {
        this.f16927d = (byte) 0;
        this.f16925b = (byte) 0;
        this.f16938o = sdtsdt_response_authorize_sourceOfFunds;
    }

    public void setgxTv_Sdtsdt_response_authorize_Sourceoffunds_SetNull() {
        this.f16927d = (byte) 1;
        this.f16938o = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_Transaction(Sdtsdt_response_authorize_transaction sdtsdt_response_authorize_transaction) {
        this.f16928e = (byte) 0;
        this.f16925b = (byte) 0;
        this.f16939p = sdtsdt_response_authorize_transaction;
    }

    public void setgxTv_Sdtsdt_response_authorize_Transaction_SetNull() {
        this.f16928e = (byte) 1;
        this.f16939p = null;
    }

    public void setgxTv_Sdtsdt_response_authorize_Version(String str) {
        this.f16925b = (byte) 0;
        this.f16935l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_response_authorize";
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
        if (this.f16936m != null) {
            this.f16936m.writexml(kVar, "order", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16937n != null) {
            this.f16937n.writexml(kVar, "response", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("result", this.f16934k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16938o != null) {
            this.f16938o.writexml(kVar, "sourceOfFunds", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f16939p != null) {
            this.f16939p.writexml(kVar, "transaction", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.s("version", this.f16935l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_response_authorize(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_response_authorize");
        this.f16936m = null;
        this.f16937n = null;
        this.f16938o = null;
        this.f16939p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_response_authorize(u0 u0Var) {
        super(u0Var, "Sdtsdt_response_authorize");
        this.f16936m = null;
        this.f16937n = null;
        this.f16938o = null;
        this.f16939p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_response_authorize_order sdtsdt_response_authorize_order = this.f16936m;
        if (sdtsdt_response_authorize_order != null) {
            AddObjectProperty("order", sdtsdt_response_authorize_order, false, false);
        }
        Sdtsdt_response_authorize_response sdtsdt_response_authorize_response = this.f16937n;
        if (sdtsdt_response_authorize_response != null) {
            AddObjectProperty("response", sdtsdt_response_authorize_response, false, false);
        }
        AddObjectProperty("result", this.f16934k, false, false);
        Sdtsdt_response_authorize_sourceOfFunds sdtsdt_response_authorize_sourceOfFunds = this.f16938o;
        if (sdtsdt_response_authorize_sourceOfFunds != null) {
            AddObjectProperty("sourceOfFunds", sdtsdt_response_authorize_sourceOfFunds, false, false);
        }
        Sdtsdt_response_authorize_transaction sdtsdt_response_authorize_transaction = this.f16939p;
        if (sdtsdt_response_authorize_transaction != null) {
            AddObjectProperty("transaction", sdtsdt_response_authorize_transaction, false, false);
        }
        AddObjectProperty("version", this.f16935l, false, false);
    }
}
