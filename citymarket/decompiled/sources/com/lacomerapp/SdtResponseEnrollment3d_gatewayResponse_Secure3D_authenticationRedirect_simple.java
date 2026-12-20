package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple extends com.genexus.xml.c {

    /* renamed from: h, reason: collision with root package name */
    private static HashMap f10238h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10239a;

    /* renamed from: b, reason: collision with root package name */
    protected short f10240b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10241c;

    /* renamed from: d, reason: collision with root package name */
    protected String f10242d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f10243e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10244f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10245g;

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple() {
        this(new u0(SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10238h.get(str);
    }

    public String getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple_Htmlbodycontent() {
        return this.f10245g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10245g = "";
        this.f10239a = (byte) 1;
        this.f10242d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10244f = false;
        this.f10242d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10241c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10242d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10240b = (short) 0;
                this.f10243e = false;
                if (d0.strcmp2(jVar.h0(), "htmlBodyContent")) {
                    this.f10245g = jVar.m0();
                    this.f10243e = true;
                    if (t02 > 0) {
                        this.f10240b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10243e) {
                    this.f10240b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10241c = (short) (this.f10241c + 1);
                if (this.f10240b == 0 || this.f10244f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10242d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10241c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple_Htmlbodycontent(String str) {
        this.f10239a = (byte) 0;
        this.f10245g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3d.gatewayResponse.Secure3D.authenticationRedirect.simple";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("htmlBodyContent", this.f10245g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("htmlBodyContent", this.f10245g, false, false);
    }
}
