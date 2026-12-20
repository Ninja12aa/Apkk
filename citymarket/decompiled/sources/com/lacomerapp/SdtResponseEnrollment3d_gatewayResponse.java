package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3d_gatewayResponse extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f10205m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10206a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10207b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10208c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10209d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10210e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10211f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10212g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10213h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10214i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10215j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtResponseEnrollment3d_gatewayResponse_Secure3D f10216k;

    /* renamed from: l, reason: collision with root package name */
    protected SdtResponseEnrollment3d_gatewayResponse_response f10217l;

    public SdtResponseEnrollment3d_gatewayResponse() {
        this(new u0(SdtResponseEnrollment3d_gatewayResponse.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10205m.get(str);
    }

    public String getgxTv_SdtResponseEnrollment3d_gatewayResponse_Merchant() {
        return this.f10215j;
    }

    public SdtResponseEnrollment3d_gatewayResponse_response getgxTv_SdtResponseEnrollment3d_gatewayResponse_Response() {
        if (this.f10217l == null) {
            this.f10217l = new SdtResponseEnrollment3d_gatewayResponse_response(this.remoteHandle, this.context);
        }
        this.f10208c = (byte) 0;
        this.f10207b = (byte) 0;
        return this.f10217l;
    }

    public boolean getgxTv_SdtResponseEnrollment3d_gatewayResponse_Response_IsNull() {
        return this.f10217l == null;
    }

    public byte getgxTv_SdtResponseEnrollment3d_gatewayResponse_Response_N() {
        return this.f10208c;
    }

    public SdtResponseEnrollment3d_gatewayResponse_Secure3D getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3d() {
        if (this.f10216k == null) {
            this.f10216k = new SdtResponseEnrollment3d_gatewayResponse_Secure3D(this.remoteHandle, this.context);
        }
        this.f10206a = (byte) 0;
        this.f10207b = (byte) 0;
        return this.f10216k;
    }

    public boolean getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3d_IsNull() {
        return this.f10216k == null;
    }

    public byte getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3d_N() {
        return this.f10206a;
    }

    public String getgxTv_SdtResponseEnrollment3d_gatewayResponse_Secureid3d() {
        return this.f10214i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10206a = (byte) 1;
        this.f10207b = (byte) 1;
        this.f10214i = "";
        this.f10215j = "";
        this.f10208c = (byte) 1;
        this.f10211f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10213h = false;
        this.f10211f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10210e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10211f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10209d = (short) 0;
                this.f10212g = false;
                if (d0.strcmp2(jVar.h0(), "Secure3D")) {
                    if (this.f10216k == null) {
                        this.f10216k = new SdtResponseEnrollment3d_gatewayResponse_Secure3D(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10216k.readxml(jVar, "Secure3D");
                    this.f10212g = true;
                    if (readxml > 0) {
                        this.f10209d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SecureId3D")) {
                    this.f10214i = jVar.m0();
                    this.f10212g = true;
                    if (t02 > 0) {
                        this.f10209d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "merchant")) {
                    this.f10215j = jVar.m0();
                    this.f10212g = true;
                    if (t02 > 0) {
                        this.f10209d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "response")) {
                    if (this.f10217l == null) {
                        this.f10217l = new SdtResponseEnrollment3d_gatewayResponse_response(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f10217l.readxml(jVar, "response");
                    this.f10212g = true;
                    if (readxml2 > 0) {
                        this.f10209d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10212g) {
                    this.f10209d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10210e = (short) (this.f10210e + 1);
                if (this.f10209d == 0 || this.f10213h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10211f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10210e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Merchant(String str) {
        this.f10207b = (byte) 0;
        this.f10215j = str;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Response(SdtResponseEnrollment3d_gatewayResponse_response sdtResponseEnrollment3d_gatewayResponse_response) {
        this.f10208c = (byte) 0;
        this.f10207b = (byte) 0;
        this.f10217l = sdtResponseEnrollment3d_gatewayResponse_response;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Response_SetNull() {
        this.f10208c = (byte) 1;
        this.f10217l = null;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3d(SdtResponseEnrollment3d_gatewayResponse_Secure3D sdtResponseEnrollment3d_gatewayResponse_Secure3D) {
        this.f10206a = (byte) 0;
        this.f10207b = (byte) 0;
        this.f10216k = sdtResponseEnrollment3d_gatewayResponse_Secure3D;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secure3d_SetNull() {
        this.f10206a = (byte) 1;
        this.f10216k = null;
    }

    public void setgxTv_SdtResponseEnrollment3d_gatewayResponse_Secureid3d(String str) {
        this.f10207b = (byte) 0;
        this.f10214i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3d_gatewayResponse(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3d_gatewayResponse");
        this.f10216k = null;
        this.f10217l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3d.gatewayResponse";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10216k != null) {
            this.f10216k.writexml(kVar, "Secure3D", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("SecureId3D", this.f10214i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("merchant", this.f10215j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f10217l != null) {
            this.f10217l.writexml(kVar, "response", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3d_gatewayResponse(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3d_gatewayResponse");
        this.f10216k = null;
        this.f10217l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseEnrollment3d_gatewayResponse_Secure3D sdtResponseEnrollment3d_gatewayResponse_Secure3D = this.f10216k;
        if (sdtResponseEnrollment3d_gatewayResponse_Secure3D != null) {
            AddObjectProperty("Secure3D", sdtResponseEnrollment3d_gatewayResponse_Secure3D, false, false);
        }
        AddObjectProperty("SecureId3D", this.f10214i, false, false);
        AddObjectProperty("merchant", this.f10215j, false, false);
        SdtResponseEnrollment3d_gatewayResponse_response sdtResponseEnrollment3d_gatewayResponse_response = this.f10217l;
        if (sdtResponseEnrollment3d_gatewayResponse_response != null) {
            AddObjectProperty("response", sdtResponseEnrollment3d_gatewayResponse_response, false, false);
        }
    }
}
