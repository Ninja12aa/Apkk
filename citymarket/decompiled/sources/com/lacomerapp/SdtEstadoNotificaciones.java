package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtEstadoNotificaciones extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f9574m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9575a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9576b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f9577c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9578d;

    /* renamed from: e, reason: collision with root package name */
    protected short f9579e;

    /* renamed from: f, reason: collision with root package name */
    protected long f9580f;

    /* renamed from: g, reason: collision with root package name */
    protected long f9581g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9582h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f9583i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9584j;

    /* renamed from: k, reason: collision with root package name */
    protected String f9585k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9586l;

    public SdtEstadoNotificaciones() {
        this(new u0(SdtEstadoNotificaciones.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9574m.get(str);
    }

    public long getgxTv_SdtEstadoNotificaciones_Clieid() {
        return this.f9580f;
    }

    public String getgxTv_SdtEstadoNotificaciones_Deviceid() {
        return this.f9585k;
    }

    public String getgxTv_SdtEstadoNotificaciones_Message() {
        return this.f9586l;
    }

    public byte getgxTv_SdtEstadoNotificaciones_Pushnotiest() {
        return this.f9576b;
    }

    public byte getgxTv_SdtEstadoNotificaciones_Pushnotipromest() {
        return this.f9577c;
    }

    public long getgxTv_SdtEstadoNotificaciones_Status() {
        return this.f9581g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9584j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9575a = (byte) 1;
        this.f9585k = "";
        this.f9586l = "";
        this.f9582h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9584j = false;
        this.f9582h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9579e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9582h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9578d = (short) 0;
                this.f9583i = false;
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f9580f = getnumericvalue(jVar.m0());
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "deviceId")) {
                    this.f9585k = jVar.m0();
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f9581g = getnumericvalue(jVar.m0());
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "message")) {
                    this.f9586l = jVar.m0();
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pushNotiEst")) {
                    this.f9576b = (byte) getnumericvalue(jVar.m0());
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pushNotiPromEst")) {
                    this.f9577c = (byte) getnumericvalue(jVar.m0());
                    this.f9583i = true;
                    if (t02 > 0) {
                        this.f9578d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9583i) {
                    this.f9578d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9579e = (short) (this.f9579e + 1);
                if (this.f9578d == 0 || this.f9584j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9582h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9579e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtEstadoNotificaciones_Clieid(long j10) {
        this.f9575a = (byte) 0;
        this.f9580f = j10;
    }

    public void setgxTv_SdtEstadoNotificaciones_Deviceid(String str) {
        this.f9575a = (byte) 0;
        this.f9585k = str;
    }

    public void setgxTv_SdtEstadoNotificaciones_Message(String str) {
        this.f9575a = (byte) 0;
        this.f9586l = str;
    }

    public void setgxTv_SdtEstadoNotificaciones_Pushnotiest(byte b10) {
        this.f9575a = (byte) 0;
        this.f9576b = b10;
    }

    public void setgxTv_SdtEstadoNotificaciones_Pushnotipromest(byte b10) {
        this.f9575a = (byte) 0;
        this.f9577c = b10;
    }

    public void setgxTv_SdtEstadoNotificaciones_Status(long j10) {
        this.f9575a = (byte) 0;
        this.f9581g = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "EstadoNotificaciones";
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
        kVar.s("clieId", d0.trim(d0.str(this.f9580f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("deviceId", this.f9585k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f9581g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("message", this.f9586l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pushNotiEst", d0.trim(d0.str(this.f9576b, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pushNotiPromEst", d0.trim(d0.str(this.f9577c, 2, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtEstadoNotificaciones(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtEstadoNotificaciones");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtEstadoNotificaciones(u0 u0Var) {
        super(u0Var, "SdtEstadoNotificaciones");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("clieId", Long.valueOf(this.f9580f), false, false);
        AddObjectProperty("deviceId", this.f9585k, false, false);
        AddObjectProperty("status", Long.valueOf(this.f9581g), false, false);
        AddObjectProperty("message", this.f9586l, false, false);
        AddObjectProperty("pushNotiEst", Byte.valueOf(this.f9576b), false, false);
        AddObjectProperty("pushNotiPromEst", Byte.valueOf(this.f9577c), false, false);
    }
}
