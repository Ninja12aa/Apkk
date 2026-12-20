package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseFinishPayment3DS_gatewayResponse_Secure3D extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10321l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10322a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10323b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10324c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10325d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10326e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10327f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10328g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10329h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10330i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10331j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10332k;

    public SdtResponseFinishPayment3DS_gatewayResponse_Secure3D() {
        this(new u0(SdtResponseFinishPayment3DS_gatewayResponse_Secure3D.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10321l.get(str);
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Acseci() {
        return this.f10328g;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Authenticationtoken() {
        return this.f10329h;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Paresstatus() {
        return this.f10330i;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Veresenrolled() {
        return this.f10331j;
    }

    public String getgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Xid() {
        return this.f10332k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10328g = "";
        this.f10322a = (byte) 1;
        this.f10329h = "";
        this.f10330i = "";
        this.f10331j = "";
        this.f10332k = "";
        this.f10325d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10327f = false;
        this.f10325d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10324c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10325d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10323b = (short) 0;
                this.f10326e = false;
                if (d0.strcmp2(jVar.h0(), "acsEci")) {
                    this.f10328g = jVar.m0();
                    this.f10326e = true;
                    if (t02 > 0) {
                        this.f10323b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "authenticationToken")) {
                    this.f10329h = jVar.m0();
                    this.f10326e = true;
                    if (t02 > 0) {
                        this.f10323b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "paResStatus")) {
                    this.f10330i = jVar.m0();
                    this.f10326e = true;
                    if (t02 > 0) {
                        this.f10323b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "veResEnrolled")) {
                    this.f10331j = jVar.m0();
                    this.f10326e = true;
                    if (t02 > 0) {
                        this.f10323b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "xid")) {
                    this.f10332k = jVar.m0();
                    this.f10326e = true;
                    if (t02 > 0) {
                        this.f10323b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10326e) {
                    this.f10323b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10324c = (short) (this.f10324c + 1);
                if (this.f10323b == 0 || this.f10327f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10325d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10324c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Acseci(String str) {
        this.f10322a = (byte) 0;
        this.f10328g = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Authenticationtoken(String str) {
        this.f10322a = (byte) 0;
        this.f10329h = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Paresstatus(String str) {
        this.f10322a = (byte) 0;
        this.f10330i = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Veresenrolled(String str) {
        this.f10322a = (byte) 0;
        this.f10331j = str;
    }

    public void setgxTv_SdtResponseFinishPayment3DS_gatewayResponse_Secure3D_Xid(String str) {
        this.f10322a = (byte) 0;
        this.f10332k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_Secure3D(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_Secure3D");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseFinishPayment3DS.gatewayResponse.Secure3D";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("acsEci", this.f10328g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("authenticationToken", this.f10329h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("paResStatus", this.f10330i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("veResEnrolled", this.f10331j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("xid", this.f10332k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseFinishPayment3DS_gatewayResponse_Secure3D(u0 u0Var) {
        super(u0Var, "SdtResponseFinishPayment3DS_gatewayResponse_Secure3D");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("acsEci", this.f10328g, false, false);
        AddObjectProperty("authenticationToken", this.f10329h, false, false);
        AddObjectProperty("paResStatus", this.f10330i, false, false);
        AddObjectProperty("veResEnrolled", this.f10331j, false, false);
        AddObjectProperty("xid", this.f10332k, false, false);
    }
}
