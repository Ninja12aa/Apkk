package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_Suscripcion extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f16653n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16654a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16655b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16656c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16657d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16658e;

    /* renamed from: f, reason: collision with root package name */
    protected String f16659f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16660g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16661h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16662i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16663j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16664k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16665l;

    /* renamed from: m, reason: collision with root package name */
    protected Sdtsdt_Suscripcion_actual f16666m;

    public Sdtsdt_Suscripcion() {
        this(new u0(Sdtsdt_Suscripcion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16653n.get(str);
    }

    public Sdtsdt_Suscripcion_actual getgxTv_Sdtsdt_Suscripcion_Actual() {
        if (this.f16666m == null) {
            this.f16666m = new Sdtsdt_Suscripcion_actual(this.remoteHandle, this.context);
        }
        this.f16654a = (byte) 0;
        this.f16655b = (byte) 0;
        return this.f16666m;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_Actual_IsNull() {
        return this.f16666m == null;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_Actual_N() {
        return this.f16654a;
    }

    public boolean getgxTv_Sdtsdt_Suscripcion_Error() {
        return this.f16660g;
    }

    public String getgxTv_Sdtsdt_Suscripcion_Mensaje() {
        return this.f16664k;
    }

    public String getgxTv_Sdtsdt_Suscripcion_Message() {
        return this.f16665l;
    }

    public String getgxTv_Sdtsdt_Suscripcion_Renovada() {
        return this.f16663j;
    }

    public byte getgxTv_Sdtsdt_Suscripcion_Status() {
        return this.f16656c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16662i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16654a = (byte) 1;
        this.f16655b = (byte) 1;
        this.f16663j = "";
        this.f16664k = "";
        this.f16665l = "";
        this.f16659f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16662i = false;
        this.f16659f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16658e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16659f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16657d = (short) 0;
                this.f16661h = false;
                if (d0.strcmp2(jVar.h0(), "actual")) {
                    if (this.f16666m == null) {
                        this.f16666m = new Sdtsdt_Suscripcion_actual(this.remoteHandle, this.context);
                    }
                    short readxml = this.f16666m.readxml(jVar, "actual");
                    this.f16661h = true;
                    if (readxml > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "renovada")) {
                    this.f16663j = jVar.m0();
                    this.f16661h = true;
                    if (t02 > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f16656c = (byte) getnumericvalue(jVar.m0());
                    this.f16661h = true;
                    if (t02 > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f16664k = jVar.m0();
                    this.f16661h = true;
                    if (t02 > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    this.f16660g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f16661h = true;
                    if (t02 > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f16665l = jVar.m0();
                    this.f16661h = true;
                    if (t02 > 0) {
                        this.f16657d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16661h) {
                    this.f16657d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16658e = (short) (this.f16658e + 1);
                if (this.f16657d == 0 || this.f16662i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16659f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16658e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.d j10 = b2.a.f5233a.j("", "sdt_Suscripcion.actual", dVar);
        Sdtsdt_Suscripcion_actual sdtsdt_Suscripcion_actual = this.f16666m;
        if (sdtsdt_Suscripcion_actual != null) {
            sdtsdt_Suscripcion_actual.sdttoentity(j10);
        }
        dVar.b("actual", j10);
        dVar.b("renovada", d0.trim(this.f16663j));
        dVar.b("status", d0.trim(d0.str(this.f16656c, 1, 0)));
        dVar.b("mensaje", d0.trim(this.f16664k));
        dVar.b(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.trim(d0.booltostr(this.f16660g)));
        dVar.b("message", d0.trim(this.f16665l));
    }

    public void setgxTv_Sdtsdt_Suscripcion_Actual(Sdtsdt_Suscripcion_actual sdtsdt_Suscripcion_actual) {
        this.f16654a = (byte) 0;
        this.f16655b = (byte) 0;
        this.f16666m = sdtsdt_Suscripcion_actual;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Actual_SetNull() {
        this.f16654a = (byte) 1;
        this.f16666m = null;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Error(boolean z10) {
        this.f16655b = (byte) 0;
        this.f16660g = z10;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Mensaje(String str) {
        this.f16655b = (byte) 0;
        this.f16664k = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Message(String str) {
        this.f16655b = (byte) 0;
        this.f16665l = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Renovada(String str) {
        this.f16655b = (byte) 0;
        this.f16663j = str;
    }

    public void setgxTv_Sdtsdt_Suscripcion_Status(byte b10) {
        this.f16655b = (byte) 0;
        this.f16656c = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public Sdtsdt_Suscripcion(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_Suscripcion");
        this.f16666m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_Suscripcion";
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
        if (this.f16666m != null) {
            this.f16666m.writexml(kVar, "actual", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("renovada", this.f16663j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f16656c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f16664k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Constants.IPC_BUNDLE_KEY_SEND_ERROR, d0.booltostr(this.f16660g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("message", this.f16665l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_Suscripcion(u0 u0Var) {
        super(u0Var, "Sdtsdt_Suscripcion");
        this.f16666m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        Sdtsdt_Suscripcion_actual sdtsdt_Suscripcion_actual = this.f16666m;
        if (sdtsdt_Suscripcion_actual != null) {
            AddObjectProperty("actual", sdtsdt_Suscripcion_actual, false, false);
        }
        AddObjectProperty("renovada", this.f16663j, false, false);
        AddObjectProperty("status", Byte.valueOf(this.f16656c), false, false);
        AddObjectProperty("mensaje", this.f16664k, false, false);
        AddObjectProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, Boolean.valueOf(this.f16660g), false, false);
        AddObjectProperty("message", this.f16665l, false, false);
    }
}
