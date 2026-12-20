package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_zeroBounce extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f14554j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14555a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14556b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14557c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14558d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14559e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14560f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14561g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14562h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14563i;

    public SdtSDT_Response_zeroBounce() {
        this(new u0(SdtSDT_Response_zeroBounce.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14554j.get(str);
    }

    public boolean getgxTv_SdtSDT_Response_zeroBounce_Error() {
        return this.f14559e;
    }

    public String getgxTv_SdtSDT_Response_zeroBounce_Message() {
        return this.f14563i;
    }

    public boolean getgxTv_SdtSDT_Response_zeroBounce_Valid() {
        return this.f14560f;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14563i = "";
        this.f14555a = (byte) 1;
        this.f14558d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14562h = false;
        this.f14558d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14557c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14558d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14556b = (short) 0;
                this.f14561g = false;
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f14563i = jVar.m0();
                    this.f14561g = true;
                    if (t02 > 0) {
                        this.f14556b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    this.f14559e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14561g = true;
                    if (t02 > 0) {
                        this.f14556b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "valid")) {
                    this.f14560f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14561g = true;
                    if (t02 > 0) {
                        this.f14556b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14561g) {
                    this.f14556b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14557c = (short) (this.f14557c + 1);
                if (this.f14556b == 0 || this.f14562h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14558d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14557c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_zeroBounce_Error(boolean z10) {
        this.f14555a = (byte) 0;
        this.f14559e = z10;
    }

    public void setgxTv_SdtSDT_Response_zeroBounce_Message(String str) {
        this.f14555a = (byte) 0;
        this.f14563i = str;
    }

    public void setgxTv_SdtSDT_Response_zeroBounce_Valid(boolean z10) {
        this.f14555a = (byte) 0;
        this.f14560f = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_zeroBounce";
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
        kVar.s("message", this.f14563i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.booltostr(this.f14559e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("valid", d0.booltostr(this.f14560f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_zeroBounce(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_zeroBounce");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_zeroBounce(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_zeroBounce");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("message", this.f14563i, false, false);
        AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, Boolean.valueOf(this.f14559e), false, false);
        AddObjectProperty("valid", Boolean.valueOf(this.f14560f), false, false);
    }
}
