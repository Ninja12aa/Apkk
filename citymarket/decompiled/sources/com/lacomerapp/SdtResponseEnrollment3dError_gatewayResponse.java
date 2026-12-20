package com.lacomerapp;

import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtResponseEnrollment3dError_gatewayResponse extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f10186j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10187a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10188b;

    /* renamed from: c, reason: collision with root package name */
    protected short f10189c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10190d;

    /* renamed from: e, reason: collision with root package name */
    protected String f10191e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f10192f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10193g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10194h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtResponseEnrollment3dError_gatewayResponse_error f10195i;

    public SdtResponseEnrollment3dError_gatewayResponse() {
        this(new u0(SdtResponseEnrollment3dError_gatewayResponse.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10186j.get(str);
    }

    public SdtResponseEnrollment3dError_gatewayResponse_error getgxTv_SdtResponseEnrollment3dError_gatewayResponse_Error() {
        if (this.f10195i == null) {
            this.f10195i = new SdtResponseEnrollment3dError_gatewayResponse_error(this.remoteHandle, this.context);
        }
        this.f10187a = (byte) 0;
        this.f10188b = (byte) 0;
        return this.f10195i;
    }

    public boolean getgxTv_SdtResponseEnrollment3dError_gatewayResponse_Error_IsNull() {
        return this.f10195i == null;
    }

    public byte getgxTv_SdtResponseEnrollment3dError_gatewayResponse_Error_N() {
        return this.f10187a;
    }

    public String getgxTv_SdtResponseEnrollment3dError_gatewayResponse_Result() {
        return this.f10194h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10187a = (byte) 1;
        this.f10188b = (byte) 1;
        this.f10194h = "";
        this.f10191e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10193g = false;
        this.f10191e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10190d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10191e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10189c = (short) 0;
                this.f10192f = false;
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    if (this.f10195i == null) {
                        this.f10195i = new SdtResponseEnrollment3dError_gatewayResponse_error(this.remoteHandle, this.context);
                    }
                    short readxml = this.f10195i.readxml(jVar, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                    this.f10192f = true;
                    if (readxml > 0) {
                        this.f10189c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "result")) {
                    this.f10194h = jVar.m0();
                    this.f10192f = true;
                    if (t02 > 0) {
                        this.f10189c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10192f) {
                    this.f10189c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10190d = (short) (this.f10190d + 1);
                if (this.f10189c == 0 || this.f10193g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10191e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10190d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtResponseEnrollment3dError_gatewayResponse_Error(SdtResponseEnrollment3dError_gatewayResponse_error sdtResponseEnrollment3dError_gatewayResponse_error) {
        this.f10187a = (byte) 0;
        this.f10188b = (byte) 0;
        this.f10195i = sdtResponseEnrollment3dError_gatewayResponse_error;
    }

    public void setgxTv_SdtResponseEnrollment3dError_gatewayResponse_Error_SetNull() {
        this.f10187a = (byte) 1;
        this.f10195i = null;
    }

    public void setgxTv_SdtResponseEnrollment3dError_gatewayResponse_Result(String str) {
        this.f10188b = (byte) 0;
        this.f10194h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtResponseEnrollment3dError_gatewayResponse(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtResponseEnrollment3dError_gatewayResponse");
        this.f10195i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ResponseEnrollment3dError.gatewayResponse";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f10195i != null) {
            this.f10195i.writexml(kVar, Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("result", this.f10194h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtResponseEnrollment3dError_gatewayResponse(u0 u0Var) {
        super(u0Var, "SdtResponseEnrollment3dError_gatewayResponse");
        this.f10195i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtResponseEnrollment3dError_gatewayResponse_error sdtResponseEnrollment3dError_gatewayResponse_error = this.f10195i;
        if (sdtResponseEnrollment3dError_gatewayResponse_error != null) {
            AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, sdtResponseEnrollment3dError_gatewayResponse_error, false, false);
        }
        AddObjectProperty("result", this.f10194h, false, false);
    }
}
