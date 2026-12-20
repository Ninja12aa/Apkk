package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRequestSafeKeyAuthorize_authentication extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f13567h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13568a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13569b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13570c;

    /* renamed from: d, reason: collision with root package name */
    protected String f13571d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f13572e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f13573f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13574g;

    public SdtSDTRequestSafeKeyAuthorize_authentication() {
        this(new u0(SdtSDTRequestSafeKeyAuthorize_authentication.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13567h.get(str);
    }

    public String getgxTv_SdtSDTRequestSafeKeyAuthorize_authentication_Transactionid() {
        return this.f13574g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13574g = "";
        this.f13568a = (byte) 1;
        this.f13571d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13573f = false;
        this.f13571d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13570c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13571d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13569b = (short) 0;
                this.f13572e = false;
                if (d0.strcmp2(jVar.h0(), "transactionId")) {
                    this.f13574g = jVar.m0();
                    this.f13572e = true;
                    if (t02 > 0) {
                        this.f13569b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13572e) {
                    this.f13569b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13570c = (short) (this.f13570c + 1);
                if (this.f13569b == 0 || this.f13573f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13571d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13570c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRequestSafeKeyAuthorize_authentication_Transactionid(String str) {
        this.f13568a = (byte) 0;
        this.f13574g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTRequestSafeKeyAuthorize_authentication(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRequestSafeKeyAuthorize_authentication");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRequestSafeKeyAuthorize.authentication";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("transactionId", this.f13574g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRequestSafeKeyAuthorize_authentication(u0 u0Var) {
        super(u0Var, "SdtSDTRequestSafeKeyAuthorize_authentication");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("transactionId", this.f13574g, false, false);
    }
}
