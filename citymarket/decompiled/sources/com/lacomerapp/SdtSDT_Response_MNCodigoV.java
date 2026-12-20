package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Response_MNCodigoV extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f14506j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14507a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14508b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14509c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14510d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14511e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14512f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14513g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14514h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14515i;

    public SdtSDT_Response_MNCodigoV() {
        this(new u0(SdtSDT_Response_MNCodigoV.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14506j.get(str);
    }

    public String getgxTv_SdtSDT_Response_MNCodigoV_Correo() {
        return this.f14515i;
    }

    public boolean getgxTv_SdtSDT_Response_MNCodigoV_Error() {
        return this.f14511e;
    }

    public String getgxTv_SdtSDT_Response_MNCodigoV_Mensaje() {
        return this.f14514h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14514h = "";
        this.f14507a = (byte) 1;
        this.f14515i = "";
        this.f14510d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14513g = false;
        this.f14510d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14509c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14510d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14508b = (short) 0;
                this.f14512f = false;
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14514h = jVar.m0();
                    this.f14512f = true;
                    if (t02 > 0) {
                        this.f14508b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    this.f14511e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14512f = true;
                    if (t02 > 0) {
                        this.f14508b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f14515i = jVar.m0();
                    this.f14512f = true;
                    if (t02 > 0) {
                        this.f14508b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14512f) {
                    this.f14508b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14509c = (short) (this.f14509c + 1);
                if (this.f14508b == 0 || this.f14513g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14510d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14509c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Response_MNCodigoV_Correo(String str) {
        this.f14507a = (byte) 0;
        this.f14515i = str;
    }

    public void setgxTv_SdtSDT_Response_MNCodigoV_Error(boolean z10) {
        this.f14507a = (byte) 0;
        this.f14511e = z10;
    }

    public void setgxTv_SdtSDT_Response_MNCodigoV_Mensaje(String str) {
        this.f14507a = (byte) 0;
        this.f14514h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Response_MNCodigoV";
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
        kVar.s("mensaje", this.f14514h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.booltostr(this.f14511e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("correo", this.f14515i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Response_MNCodigoV(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Response_MNCodigoV");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Response_MNCodigoV(u0 u0Var) {
        super(u0Var, "SdtSDT_Response_MNCodigoV");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("mensaje", this.f14514h, false, false);
        AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, Boolean.valueOf(this.f14511e), false, false);
        AddObjectProperty("correo", this.f14515i, false, false);
    }
}
