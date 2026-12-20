package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3d_gatewayResponse_Secure3D extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f10218k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10219a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10220b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10221c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10222d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10223e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10224f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10225g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10226h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10227i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect f10228j;

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D() {
        this(new u0(SdtResponseEnrollment3d_gatewayResponse_Secure3D.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10218k.get(str);
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Authenticationredirect() {
        if (this.f10228j == null) {
            this.f10228j = new SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect(this.remoteHandle, this.context);
        }
        this.f10219a = (byte) 0;
        this.f10220b = (byte) 0;
        return this.f10228j;
    }

    public boolean getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Authenticationredirect_IsNull() {
        return this.f10228j == null;
    }

    public byte getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Authenticationredirect_N() {
        return this.f10219a;
    }

    public String getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Veresenrolled() {
        return this.f10226h;
    }

    public String getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Xid() {
        return this.f10227i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10219a = (byte) 1;
        this.f10220b = (byte) 1;
        this.f10226h = "";
        this.f10227i = "";
        this.f10223e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10225g = false;
        this.f10223e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10222d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10223e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10221c = (short) 0;
                this.f10224f = false;
                if (d0.strcmp2(jVar.h0(), "authenticationRedirect")) {
                    if (this.f10228j == null) {
                        this.f10228j = new SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10228j.readxml(jVar, "authenticationRedirect");
                    this.f10224f = true;
                    if (readxml > 0) {
                        this.f10221c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "veResEnrolled")) {
                    this.f10226h = jVar.m0();
                    this.f10224f = true;
                    if (t02 > 0) {
                        this.f10221c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "xid")) {
                    this.f10227i = jVar.m0();
                    this.f10224f = true;
                    if (t02 > 0) {
                        this.f10221c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10224f) {
                    this.f10221c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10222d = (short) (this.f10222d + 1);
                if (this.f10221c == 0 || this.f10225g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10223e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10222d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Authenticationredirect(SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect) {
        this.f10219a = (byte) 0;
        this.f10220b = (byte) 0;
        this.f10228j = sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Authenticationredirect_SetNull() {
        this.f10219a = (byte) 1;
        this.f10228j = null;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Veresenrolled(String str) {
        this.f10220b = (byte) 0;
        this.f10226h = str;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_Xid(String str) {
        this.f10220b = (byte) 0;
        this.f10227i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D");
        this.f10228j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3d.gatewayResponse.Secure3D";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10228j != null) {
            this.f10228j.writexml(kVar, "authenticationRedirect", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("veResEnrolled", this.f10226h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("xid", this.f10227i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D");
        this.f10228j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect = this.f10228j;
        if (sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect != null) {
            AddObjectProperty("authenticationRedirect", sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect, false, false);
        }
        AddObjectProperty("veResEnrolled", this.f10226h, false, false);
        AddObjectProperty("xid", this.f10227i, false, false);
    }
}
