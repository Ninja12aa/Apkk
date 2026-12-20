package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTResponseCanje extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f13644m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13645a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13646b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13647c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13648d;

    /* renamed from: e, reason: collision with root package name */
    protected long f13649e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13650f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13651g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13652h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13653i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f13654j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13655k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13656l;

    public SdtSDTResponseCanje() {
        this(new u0(SdtSDTResponseCanje.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13644m.get(str);
    }

    public String getgxTv_SdtSDTResponseCanje_Error() {
        return this.f13655k;
    }

    public boolean getgxTv_SdtSDTResponseCanje_Errorabono() {
        return this.f13651g;
    }

    public boolean getgxTv_SdtSDTResponseCanje_Errorcargo() {
        return this.f13652h;
    }

    public String getgxTv_SdtSDTResponseCanje_Message() {
        return this.f13656l;
    }

    public short getgxTv_SdtSDTResponseCanje_Status() {
        return this.f13646b;
    }

    public long getgxTv_SdtSDTResponseCanje_Timestamp() {
        return this.f13649e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13654j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13645a = (byte) 1;
        this.f13655k = "";
        this.f13656l = "";
        this.f13650f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13654j = false;
        this.f13650f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13648d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13650f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13647c = (short) 0;
                this.f13653i = false;
                if (d0.strcmp2(jVar.h0(), "errorAbono")) {
                    this.f13651g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "errorCargo")) {
                    this.f13652h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    this.f13655k = jVar.m0();
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f13656l = jVar.m0();
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "timestamp")) {
                    this.f13649e = getnumericvalue(jVar.m0());
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f13646b = (short) getnumericvalue(jVar.m0());
                    this.f13653i = true;
                    if (t02 > 0) {
                        this.f13647c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13653i) {
                    this.f13647c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13648d = (short) (this.f13648d + 1);
                if (this.f13647c == 0 || this.f13654j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13650f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13648d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTResponseCanje_Error(String str) {
        this.f13645a = (byte) 0;
        this.f13655k = str;
    }

    public void setgxTv_SdtSDTResponseCanje_Errorabono(boolean z10) {
        this.f13645a = (byte) 0;
        this.f13651g = z10;
    }

    public void setgxTv_SdtSDTResponseCanje_Errorcargo(boolean z10) {
        this.f13645a = (byte) 0;
        this.f13652h = z10;
    }

    public void setgxTv_SdtSDTResponseCanje_Message(String str) {
        this.f13645a = (byte) 0;
        this.f13656l = str;
    }

    public void setgxTv_SdtSDTResponseCanje_Status(short s10) {
        this.f13645a = (byte) 0;
        this.f13646b = s10;
    }

    public void setgxTv_SdtSDTResponseCanje_Timestamp(long j10) {
        this.f13645a = (byte) 0;
        this.f13649e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTResponseCanje";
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
        kVar.s("errorAbono", d0.booltostr(this.f13651g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("errorCargo", d0.booltostr(this.f13652h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.f13655k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("message", this.f13656l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("timestamp", d0.trim(d0.str(this.f13649e, 13, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f13646b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTResponseCanje(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTResponseCanje");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTResponseCanje(u0 u0Var) {
        super(u0Var, "SdtSDTResponseCanje");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("errorAbono", Boolean.valueOf(this.f13651g), false, false);
        AddObjectProperty("errorCargo", Boolean.valueOf(this.f13652h), false, false);
        AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.f13655k, false, false);
        AddObjectProperty("message", this.f13656l, false, false);
        AddObjectProperty("timestamp", Long.valueOf(this.f13649e), false, false);
        AddObjectProperty("status", Short.valueOf(this.f13646b), false, false);
    }
}
