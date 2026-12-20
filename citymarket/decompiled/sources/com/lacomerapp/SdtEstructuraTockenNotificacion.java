package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtEstructuraTockenNotificacion extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f9587m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9588a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9589b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9590c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9591d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9592e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9593f;

    /* renamed from: g, reason: collision with root package name */
    protected String f9594g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9595h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9596i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f9597j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9598k;

    /* renamed from: l, reason: collision with root package name */
    protected String f9599l;

    public SdtEstructuraTockenNotificacion() {
        this(new u0(SdtEstructuraTockenNotificacion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9587m.get(str);
    }

    public String getgxTv_SdtEstructuraTockenNotificacion_Deviceid() {
        return this.f9599l;
    }

    public String getgxTv_SdtEstructuraTockenNotificacion_Devicename() {
        return this.f9593f;
    }

    public String getgxTv_SdtEstructuraTockenNotificacion_Devicetoken() {
        return this.f9592e;
    }

    public byte getgxTv_SdtEstructuraTockenNotificacion_Devicetype() {
        return this.f9588a;
    }

    public String getgxTv_SdtEstructuraTockenNotificacion_Notificationplatform() {
        return this.f9594g;
    }

    public String getgxTv_SdtEstructuraTockenNotificacion_Notificationplatformid() {
        return this.f9595h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9598k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9589b = (byte) 1;
        this.f9599l = "";
        this.f9592e = "";
        this.f9593f = "";
        this.f9594g = "";
        this.f9595h = "";
        this.f9596i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9598k = false;
        this.f9596i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9591d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9596i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9590c = (short) 0;
                this.f9597j = false;
                if (d0.strcmp2(jVar.h0(), "DeviceType")) {
                    this.f9588a = (byte) getnumericvalue(jVar.m0());
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceId")) {
                    this.f9599l = jVar.m0();
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceToken")) {
                    this.f9592e = jVar.m0();
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceName")) {
                    this.f9593f = jVar.m0();
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NotificationPlatform")) {
                    this.f9594g = jVar.m0();
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NotificationPlatformId")) {
                    this.f9595h = jVar.m0();
                    this.f9597j = true;
                    if (t02 > 0) {
                        this.f9590c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9597j) {
                    this.f9590c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9591d = (short) (this.f9591d + 1);
                if (this.f9590c == 0 || this.f9598k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9596i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9591d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Deviceid(String str) {
        this.f9589b = (byte) 0;
        this.f9599l = str;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Devicename(String str) {
        this.f9589b = (byte) 0;
        this.f9593f = str;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Devicetoken(String str) {
        this.f9589b = (byte) 0;
        this.f9592e = str;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Devicetype(byte b10) {
        this.f9589b = (byte) 0;
        this.f9588a = b10;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Notificationplatform(String str) {
        this.f9589b = (byte) 0;
        this.f9594g = str;
    }

    public void setgxTv_SdtEstructuraTockenNotificacion_Notificationplatformid(String str) {
        this.f9589b = (byte) 0;
        this.f9595h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "EstructuraTockenNotificacion";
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
        kVar.s("DeviceType", d0.trim(d0.str(this.f9588a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceId", this.f9599l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceToken", this.f9592e);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceName", this.f9593f);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NotificationPlatform", this.f9594g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("NotificationPlatformId", this.f9595h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtEstructuraTockenNotificacion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtEstructuraTockenNotificacion");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtEstructuraTockenNotificacion(u0 u0Var) {
        super(u0Var, "SdtEstructuraTockenNotificacion");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("DeviceType", Byte.valueOf(this.f9588a), false, false);
        AddObjectProperty("DeviceId", this.f9599l, false, false);
        AddObjectProperty("DeviceToken", this.f9592e, false, false);
        AddObjectProperty("DeviceName", this.f9593f, false, false);
        AddObjectProperty("NotificationPlatform", this.f9594g, false, false);
        AddObjectProperty("NotificationPlatformId", this.f9595h, false, false);
    }
}
