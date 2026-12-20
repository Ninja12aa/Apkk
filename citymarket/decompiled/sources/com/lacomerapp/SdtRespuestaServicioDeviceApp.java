package com.lacomerapp;

import com.google.firebase.analytics.FirebaseAnalytics;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtRespuestaServicioDeviceApp extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f10657l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f10658a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f10659b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f10660c;

    /* renamed from: d, reason: collision with root package name */
    protected short f10661d;

    /* renamed from: e, reason: collision with root package name */
    protected short f10662e;

    /* renamed from: f, reason: collision with root package name */
    protected String f10663f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f10664g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f10665h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10666i;

    /* renamed from: j, reason: collision with root package name */
    protected String f10667j;

    /* renamed from: k, reason: collision with root package name */
    protected String f10668k;

    public SdtRespuestaServicioDeviceApp() {
        this(new u0(SdtRespuestaServicioDeviceApp.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f10657l.get(str);
    }

    public String getgxTv_SdtRespuestaServicioDeviceApp_Deviceid() {
        return this.f10667j;
    }

    public byte getgxTv_SdtRespuestaServicioDeviceApp_Login() {
        return this.f10659b;
    }

    public String getgxTv_SdtRespuestaServicioDeviceApp_Message() {
        return this.f10668k;
    }

    public byte getgxTv_SdtRespuestaServicioDeviceApp_Operacion() {
        return this.f10660c;
    }

    public String getgxTv_SdtRespuestaServicioDeviceApp_Status() {
        return this.f10666i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f10665h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f10666i = "";
        this.f10658a = (byte) 1;
        this.f10667j = "";
        this.f10668k = "";
        this.f10663f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f10665h = false;
        this.f10663f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f10662e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f10663f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f10661d = (short) 0;
                this.f10664g = false;
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f10666i = jVar.m0();
                    this.f10664g = true;
                    if (t02 > 0) {
                        this.f10661d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "deviceId")) {
                    this.f10667j = jVar.m0();
                    this.f10664g = true;
                    if (t02 > 0) {
                        this.f10661d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), FirebaseAnalytics.Event.LOGIN)) {
                    this.f10659b = (byte) getnumericvalue(jVar.m0());
                    this.f10664g = true;
                    if (t02 > 0) {
                        this.f10661d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "operacion")) {
                    this.f10660c = (byte) getnumericvalue(jVar.m0());
                    this.f10664g = true;
                    if (t02 > 0) {
                        this.f10661d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f10668k = jVar.m0();
                    this.f10664g = true;
                    if (t02 > 0) {
                        this.f10661d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f10664g) {
                    this.f10661d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f10662e = (short) (this.f10662e + 1);
                if (this.f10661d == 0 || this.f10665h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f10663f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f10662e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtRespuestaServicioDeviceApp_Deviceid(String str) {
        this.f10658a = (byte) 0;
        this.f10667j = str;
    }

    public void setgxTv_SdtRespuestaServicioDeviceApp_Login(byte b10) {
        this.f10658a = (byte) 0;
        this.f10659b = b10;
    }

    public void setgxTv_SdtRespuestaServicioDeviceApp_Message(String str) {
        this.f10658a = (byte) 0;
        this.f10668k = str;
    }

    public void setgxTv_SdtRespuestaServicioDeviceApp_Operacion(byte b10) {
        this.f10658a = (byte) 0;
        this.f10660c = b10;
    }

    public void setgxTv_SdtRespuestaServicioDeviceApp_Status(String str) {
        this.f10658a = (byte) 0;
        this.f10666i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "RespuestaServicioDeviceApp";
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
        kVar.s("status", this.f10666i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("deviceId", this.f10667j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(FirebaseAnalytics.Event.LOGIN, d0.trim(d0.str(this.f10659b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("operacion", d0.trim(d0.str(this.f10660c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("message", this.f10668k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtRespuestaServicioDeviceApp(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtRespuestaServicioDeviceApp");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtRespuestaServicioDeviceApp(u0 u0Var) {
        super(u0Var, "SdtRespuestaServicioDeviceApp");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("status", this.f10666i, false, false);
        AddObjectProperty("deviceId", this.f10667j, false, false);
        AddObjectProperty(FirebaseAnalytics.Event.LOGIN, Byte.valueOf(this.f10659b), false, false);
        AddObjectProperty("operacion", Byte.valueOf(this.f10660c), false, false);
        AddObjectProperty("message", this.f10668k, false, false);
    }
}
