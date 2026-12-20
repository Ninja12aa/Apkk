package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect extends com.genexus.xml.c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f10229i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10230a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10231b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10232c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10233d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10234e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10235f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10236g;

    /* renamed from: h, reason: collision with root package name */
    protected SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple f10237h;

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect() {
        this(new u0(SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10229i.get(str);
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_Simple() {
        if (this.f10237h == null) {
            this.f10237h = new SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple(this.remoteHandle, this.context);
        }
        this.f10230a = (byte) 0;
        this.f10231b = (byte) 0;
        return this.f10237h;
    }

    public boolean getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_Simple_IsNull() {
        return this.f10237h == null;
    }

    public byte getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_Simple_N() {
        return this.f10230a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10230a = (byte) 1;
        this.f10231b = (byte) 1;
        this.f10234e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10236g = false;
        this.f10234e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10233d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10234e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10232c = (short) 0;
                this.f10235f = false;
                if (d0.strcmp2(jVar.h0(), "simple")) {
                    if (this.f10237h == null) {
                        this.f10237h = new SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10237h.readxml(jVar, "simple");
                    this.f10235f = true;
                    if (readxml > 0) {
                        this.f10232c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10235f) {
                    this.f10232c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10233d = (short) (this.f10233d + 1);
                if (this.f10232c == 0 || this.f10236g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10234e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10233d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_Simple(SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple) {
        this.f10230a = (byte) 0;
        this.f10231b = (byte) 0;
        this.f10237h = sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_Simple_SetNull() {
        this.f10230a = (byte) 1;
        this.f10237h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect");
        this.f10237h = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3d.gatewayResponse.Secure3D.authenticationRedirect";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10237h != null) {
            this.f10237h.writexml(kVar, "simple", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect");
        this.f10237h = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple = this.f10237h;
        if (sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple != null) {
            AddObjectProperty("simple", sdtResponseEnrollment3d_gatewayResponse_Secure3D_authenticationRedirect_simple, false, false);
        }
    }
}
