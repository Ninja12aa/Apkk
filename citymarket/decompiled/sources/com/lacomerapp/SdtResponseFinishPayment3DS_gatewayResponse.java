package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse extends com.genexus.xml.c {
    private static HashMap B = new HashMap();
    protected SdtResponseFinishPayment3DS_gatewayResponse_transaction A;

    /* renamed from: a, reason: collision with root package name */
    protected byte f10295a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10296b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10297c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f10298d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f10299e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f10300f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f10301g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f10302h;

    /* renamed from: i, reason: collision with root package name */
    protected short f10303i;

    /* renamed from: j, reason: collision with root package name */
    protected short f10304j;

    /* renamed from: k, reason: collision with root package name */
    protected short f10305k;

    /* renamed from: l, reason: collision with root package name */
    protected String f10306l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f10307m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f10308n;

    /* renamed from: o, reason: collision with root package name */
    protected String f10309o;

    /* renamed from: p, reason: collision with root package name */
    protected String f10310p;

    /* renamed from: q, reason: collision with root package name */
    protected String f10311q;

    /* renamed from: r, reason: collision with root package name */
    protected String f10312r;

    /* renamed from: s, reason: collision with root package name */
    protected String f10313s;

    /* renamed from: t, reason: collision with root package name */
    protected String f10314t;

    /* renamed from: u, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_Secure3D f10315u;

    /* renamed from: v, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_customer f10316v;

    /* renamed from: w, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_order f10317w;

    /* renamed from: x, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_response f10318x;

    /* renamed from: y, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_risk f10319y;

    /* renamed from: z, reason: collision with root package name */
    protected SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds f10320z;

    public SdtResponseFinishPayment3DS_gatewayResponse() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) B.get(str);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_customer getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Customer() {
        if (this.f10316v == null) {
            this.f10316v = new SdtResponseFinishPayment3DS_gatewayResponse_customer(this.remoteHandle, this.context);
        }
        this.f10297c = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10316v;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Customer_IsNull() {
        return this.f10316v == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Customer_N() {
        return this.f10297c;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Gatewayentrypoint() {
        return this.f10309o;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Merchant() {
        return this.f10310p;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_order getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Order() {
        if (this.f10317w == null) {
            this.f10317w = new SdtResponseFinishPayment3DS_gatewayResponse_order(this.remoteHandle, this.context);
        }
        this.f10298d = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10317w;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Order_IsNull() {
        return this.f10317w == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Order_N() {
        return this.f10298d;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_response getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Response() {
        if (this.f10318x == null) {
            this.f10318x = new SdtResponseFinishPayment3DS_gatewayResponse_response(this.remoteHandle, this.context);
        }
        this.f10299e = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10318x;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Response_IsNull() {
        return this.f10318x == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Response_N() {
        return this.f10299e;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Result() {
        return this.f10311q;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_risk getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Risk() {
        if (this.f10319y == null) {
            this.f10319y = new SdtResponseFinishPayment3DS_gatewayResponse_risk(this.remoteHandle, this.context);
        }
        this.f10300f = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10319y;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Risk_IsNull() {
        return this.f10319y == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Risk_N() {
        return this.f10300f;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_Secure3D getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3d() {
        if (this.f10315u == null) {
            this.f10315u = new SdtResponseFinishPayment3DS_gatewayResponse_Secure3D(this.remoteHandle, this.context);
        }
        this.f10295a = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10315u;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3d_IsNull() {
        return this.f10315u == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3d_N() {
        return this.f10295a;
    }

    public short getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secureid3d() {
        return this.f10303i;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Sourceoffunds() {
        if (this.f10320z == null) {
            this.f10320z = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds(this.remoteHandle, this.context);
        }
        this.f10301g = (byte) 0;
        this.f10296b = (byte) 0;
        return this.f10320z;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Sourceoffunds_IsNull() {
        return this.f10320z == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Sourceoffunds_N() {
        return this.f10301g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Timeoflastupdate() {
        return this.f10312r;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Timeofrecord() {
        return this.f10313s;
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_transaction getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Transaction() {
        if (this.A == null) {
            this.A = new SdtResponseFinishPayment3DS_gatewayResponse_transaction(this.remoteHandle, this.context);
        }
        this.f10302h = (byte) 0;
        this.f10296b = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Transaction_IsNull() {
        return this.A == null;
    }

    public byte getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Transaction_N() {
        return this.f10302h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Version() {
        return this.f10314t;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10308n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10295a = (byte) 1;
        this.f10296b = (byte) 1;
        this.f10297c = (byte) 1;
        this.f10309o = "";
        this.f10310p = "";
        this.f10298d = (byte) 1;
        this.f10299e = (byte) 1;
        this.f10311q = "";
        this.f10300f = (byte) 1;
        this.f10301g = (byte) 1;
        this.f10312r = "";
        this.f10313s = "";
        this.f10302h = (byte) 1;
        this.f10314t = "";
        this.f10306l = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10308n = false;
        this.f10306l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10305k = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10306l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10304j = (short) 0;
                this.f10307m = false;
                if (d0.strcmp2(jVar.h0(), "Secure3D")) {
                    if (this.f10315u == null) {
                        this.f10315u = new SdtResponseFinishPayment3DS_gatewayResponse_Secure3D(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10315u.readxml(jVar, "Secure3D");
                    this.f10307m = true;
                    if (readxml > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SecureId3d")) {
                    this.f10303i = (short) getnumericvalue(jVar.m0());
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "customer")) {
                    if (this.f10316v == null) {
                        this.f10316v = new SdtResponseFinishPayment3DS_gatewayResponse_customer(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f10316v.readxml(jVar, "customer");
                    this.f10307m = true;
                    if (readxml2 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "gatewayEntryPoint")) {
                    this.f10309o = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchant")) {
                    this.f10310p = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "order")) {
                    if (this.f10317w == null) {
                        this.f10317w = new SdtResponseFinishPayment3DS_gatewayResponse_order(this.remoteHandle, this.context);
                    }
                    short readxml3 = this.f10317w.readxml(jVar, "order");
                    this.f10307m = true;
                    if (readxml3 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "response")) {
                    if (this.f10318x == null) {
                        this.f10318x = new SdtResponseFinishPayment3DS_gatewayResponse_response(this.remoteHandle, this.context);
                    }
                    short readxml4 = this.f10318x.readxml(jVar, "response");
                    this.f10307m = true;
                    if (readxml4 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "result")) {
                    this.f10311q = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "risk")) {
                    if (this.f10319y == null) {
                        this.f10319y = new SdtResponseFinishPayment3DS_gatewayResponse_risk(this.remoteHandle, this.context);
                    }
                    short readxml5 = this.f10319y.readxml(jVar, "risk");
                    this.f10307m = true;
                    if (readxml5 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sourceOfFunds")) {
                    if (this.f10320z == null) {
                        this.f10320z = new SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds(this.remoteHandle, this.context);
                    }
                    short readxml6 = this.f10320z.readxml(jVar, "sourceOfFunds");
                    this.f10307m = true;
                    if (readxml6 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "timeOfLastUpdate")) {
                    this.f10312r = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "timeOfRecord")) {
                    this.f10313s = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "transaction")) {
                    if (this.A == null) {
                        this.A = new SdtResponseFinishPayment3DS_gatewayResponse_transaction(this.remoteHandle, this.context);
                    }
                    short readxml7 = this.A.readxml(jVar, "transaction");
                    this.f10307m = true;
                    if (readxml7 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "version")) {
                    this.f10314t = jVar.m0();
                    this.f10307m = true;
                    if (t02 > 0) {
                        this.f10304j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10307m) {
                    this.f10304j = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10305k = (short) (this.f10305k + 1);
                if (this.f10304j == 0 || this.f10308n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10306l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10305k * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Customer(SdtResponseFinishPayment3DS_gatewayResponse_customer sdtResponseFinishPayment3DS_gatewayResponse_customer) {
        this.f10297c = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10316v = sdtResponseFinishPayment3DS_gatewayResponse_customer;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Customer_SetNull() {
        this.f10297c = (byte) 1;
        this.f10316v = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Gatewayentrypoint(String str) {
        this.f10296b = (byte) 0;
        this.f10309o = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Merchant(String str) {
        this.f10296b = (byte) 0;
        this.f10310p = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Order(SdtResponseFinishPayment3DS_gatewayResponse_order sdtResponseFinishPayment3DS_gatewayResponse_order) {
        this.f10298d = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10317w = sdtResponseFinishPayment3DS_gatewayResponse_order;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Order_SetNull() {
        this.f10298d = (byte) 1;
        this.f10317w = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Response(SdtResponseFinishPayment3DS_gatewayResponse_response sdtResponseFinishPayment3DS_gatewayResponse_response) {
        this.f10299e = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10318x = sdtResponseFinishPayment3DS_gatewayResponse_response;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Response_SetNull() {
        this.f10299e = (byte) 1;
        this.f10318x = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Result(String str) {
        this.f10296b = (byte) 0;
        this.f10311q = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Risk(SdtResponseFinishPayment3DS_gatewayResponse_risk sdtResponseFinishPayment3DS_gatewayResponse_risk) {
        this.f10300f = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10319y = sdtResponseFinishPayment3DS_gatewayResponse_risk;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Risk_SetNull() {
        this.f10300f = (byte) 1;
        this.f10319y = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3d(SdtResponseFinishPayment3DS_gatewayResponse_Secure3D sdtResponseFinishPayment3DS_gatewayResponse_Secure3D) {
        this.f10295a = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10315u = sdtResponseFinishPayment3DS_gatewayResponse_Secure3D;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3d_SetNull() {
        this.f10295a = (byte) 1;
        this.f10315u = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secureid3d(short s10) {
        this.f10296b = (byte) 0;
        this.f10303i = s10;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Sourceoffunds(SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds) {
        this.f10301g = (byte) 0;
        this.f10296b = (byte) 0;
        this.f10320z = sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Sourceoffunds_SetNull() {
        this.f10301g = (byte) 1;
        this.f10320z = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Timeoflastupdate(String str) {
        this.f10296b = (byte) 0;
        this.f10312r = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Timeofrecord(String str) {
        this.f10296b = (byte) 0;
        this.f10313s = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Transaction(SdtResponseFinishPayment3DS_gatewayResponse_transaction sdtResponseFinishPayment3DS_gatewayResponse_transaction) {
        this.f10302h = (byte) 0;
        this.f10296b = (byte) 0;
        this.A = sdtResponseFinishPayment3DS_gatewayResponse_transaction;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Transaction_SetNull() {
        this.f10302h = (byte) 1;
        this.A = null;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Version(String str) {
        this.f10296b = (byte) 0;
        this.f10314t = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse");
        this.f10315u = null;
        this.f10316v = null;
        this.f10317w = null;
        this.f10318x = null;
        this.f10319y = null;
        this.f10320z = null;
        this.A = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10315u != null) {
            this.f10315u.writexml(kVar, "Secure3D", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("SecureId3d", d0.trim(d0.str(this.f10303i, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10316v != null) {
            this.f10316v.writexml(kVar, "customer", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("gatewayEntryPoint", this.f10309o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchant", this.f10310p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10317w != null) {
            this.f10317w.writexml(kVar, "order", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f10318x != null) {
            this.f10318x.writexml(kVar, "response", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("result", this.f10311q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10319y != null) {
            this.f10319y.writexml(kVar, "risk", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f10320z != null) {
            this.f10320z.writexml(kVar, "sourceOfFunds", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("timeOfLastUpdate", this.f10312r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("timeOfRecord", this.f10313s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.A != null) {
            this.A.writexml(kVar, "transaction", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.s("version", this.f10314t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse");
        this.f10315u = null;
        this.f10316v = null;
        this.f10317w = null;
        this.f10318x = null;
        this.f10319y = null;
        this.f10320z = null;
        this.A = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseFinishPayment3DS_gatewayResponse_Secure3D sdtResponseFinishPayment3DS_gatewayResponse_Secure3D = this.f10315u;
        if (sdtResponseFinishPayment3DS_gatewayResponse_Secure3D != null) {
            AddObjectProperty("Secure3D", sdtResponseFinishPayment3DS_gatewayResponse_Secure3D, false, false);
        }
        AddObjectProperty("SecureId3d", Short.valueOf(this.f10303i), false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_customer sdtResponseFinishPayment3DS_gatewayResponse_customer = this.f10316v;
        if (sdtResponseFinishPayment3DS_gatewayResponse_customer != null) {
            AddObjectProperty("customer", sdtResponseFinishPayment3DS_gatewayResponse_customer, false, false);
        }
        AddObjectProperty("gatewayEntryPoint", this.f10309o, false, false);
        AddObjectProperty("merchant", this.f10310p, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_order sdtResponseFinishPayment3DS_gatewayResponse_order = this.f10317w;
        if (sdtResponseFinishPayment3DS_gatewayResponse_order != null) {
            AddObjectProperty("order", sdtResponseFinishPayment3DS_gatewayResponse_order, false, false);
        }
        SdtResponseFinishPayment3DS_gatewayResponse_response sdtResponseFinishPayment3DS_gatewayResponse_response = this.f10318x;
        if (sdtResponseFinishPayment3DS_gatewayResponse_response != null) {
            AddObjectProperty("response", sdtResponseFinishPayment3DS_gatewayResponse_response, false, false);
        }
        AddObjectProperty("result", this.f10311q, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_risk sdtResponseFinishPayment3DS_gatewayResponse_risk = this.f10319y;
        if (sdtResponseFinishPayment3DS_gatewayResponse_risk != null) {
            AddObjectProperty("risk", sdtResponseFinishPayment3DS_gatewayResponse_risk, false, false);
        }
        SdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds = this.f10320z;
        if (sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds != null) {
            AddObjectProperty("sourceOfFunds", sdtResponseFinishPayment3DS_gatewayResponse_sourceOfFunds, false, false);
        }
        AddObjectProperty("timeOfLastUpdate", this.f10312r, false, false);
        AddObjectProperty("timeOfRecord", this.f10313s, false, false);
        SdtResponseFinishPayment3DS_gatewayResponse_transaction sdtResponseFinishPayment3DS_gatewayResponse_transaction = this.A;
        if (sdtResponseFinishPayment3DS_gatewayResponse_transaction != null) {
            AddObjectProperty("transaction", sdtResponseFinishPayment3DS_gatewayResponse_transaction, false, false);
        }
        AddObjectProperty("version", this.f10314t, false, false);
    }
}
