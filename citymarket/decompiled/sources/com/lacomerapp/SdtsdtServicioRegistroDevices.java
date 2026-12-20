package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtServicioRegistroDevices extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16348o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16349a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16350b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16351c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16352d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16353e;

    /* renamed from: f, reason: collision with root package name */
    protected short f16354f;

    /* renamed from: g, reason: collision with root package name */
    protected short f16355g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16356h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16357i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16358j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16359k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16360l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f16361m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16362n;

    public SdtsdtServicioRegistroDevices() {
        this(new u0(SdtsdtServicioRegistroDevices.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16348o.get(str);
    }

    public long getgxTv_SdtsdtServicioRegistroDevices_Clieid() {
        return this.f16356h;
    }

    public String getgxTv_SdtsdtServicioRegistroDevices_Deviceid() {
        return this.f16362n;
    }

    public String getgxTv_SdtsdtServicioRegistroDevices_Devicename() {
        return this.f16358j;
    }

    public byte getgxTv_SdtsdtServicioRegistroDevices_Devicesformato() {
        return this.f16352d;
    }

    public String getgxTv_SdtsdtServicioRegistroDevices_Devicetoken() {
        return this.f16357i;
    }

    public byte getgxTv_SdtsdtServicioRegistroDevices_Devicetype() {
        return this.f16351c;
    }

    public byte getgxTv_SdtsdtServicioRegistroDevices_Login() {
        return this.f16353e;
    }

    public byte getgxTv_SdtsdtServicioRegistroDevices_Tipooperacion() {
        return this.f16349a;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16361m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16350b = (byte) 1;
        this.f16362n = "";
        this.f16357i = "";
        this.f16358j = "";
        this.f16359k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16361m = false;
        this.f16359k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16355g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16359k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16354f = (short) 0;
                this.f16360l = false;
                if (d0.strcmp2(jVar.h0(), "TipoOperacion")) {
                    this.f16349a = (byte) getnumericvalue(jVar.m0());
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceType")) {
                    this.f16351c = (byte) getnumericvalue(jVar.m0());
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceID")) {
                    this.f16362n = jVar.m0();
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceToken")) {
                    this.f16357i = jVar.m0();
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DeviceName")) {
                    this.f16358j = jVar.m0();
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DEVICESFORMATO")) {
                    this.f16352d = (byte) getnumericvalue(jVar.m0());
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CLIEID")) {
                    this.f16356h = getnumericvalue(jVar.m0());
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LOGIN")) {
                    this.f16353e = (byte) getnumericvalue(jVar.m0());
                    this.f16360l = true;
                    if (t02 > 0) {
                        this.f16354f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16360l) {
                    this.f16354f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16355g = (short) (this.f16355g + 1);
                if (this.f16354f == 0 || this.f16361m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16359k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16355g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Clieid(long j10) {
        this.f16350b = (byte) 0;
        this.f16356h = j10;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Deviceid(String str) {
        this.f16350b = (byte) 0;
        this.f16362n = str;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Devicename(String str) {
        this.f16350b = (byte) 0;
        this.f16358j = str;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Devicesformato(byte b10) {
        this.f16350b = (byte) 0;
        this.f16352d = b10;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Devicetoken(String str) {
        this.f16350b = (byte) 0;
        this.f16357i = str;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Devicetype(byte b10) {
        this.f16350b = (byte) 0;
        this.f16351c = b10;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Login(byte b10) {
        this.f16350b = (byte) 0;
        this.f16353e = b10;
    }

    public void setgxTv_SdtsdtServicioRegistroDevices_Tipooperacion(byte b10) {
        this.f16350b = (byte) 0;
        this.f16349a = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtServicioRegistroDevices";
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
        kVar.s("TipoOperacion", d0.trim(d0.str(this.f16349a, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceType", d0.trim(d0.str(this.f16351c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceID", this.f16362n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceToken", this.f16357i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DeviceName", this.f16358j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DEVICESFORMATO", d0.trim(d0.str(this.f16352d, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CLIEID", d0.trim(d0.str(this.f16356h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LOGIN", d0.trim(d0.str(this.f16353e, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtServicioRegistroDevices(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtServicioRegistroDevices");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtServicioRegistroDevices(u0 u0Var) {
        super(u0Var, "SdtsdtServicioRegistroDevices");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("TipoOperacion", Byte.valueOf(this.f16349a), false, false);
        AddObjectProperty("DeviceType", Byte.valueOf(this.f16351c), false, false);
        AddObjectProperty("DeviceID", this.f16362n, false, false);
        AddObjectProperty("DeviceToken", this.f16357i, false, false);
        AddObjectProperty("DeviceName", this.f16358j, false, false);
        AddObjectProperty("DEVICESFORMATO", Byte.valueOf(this.f16352d), false, false);
        AddObjectProperty("CLIEID", Long.valueOf(this.f16356h), false, false);
        AddObjectProperty("LOGIN", Byte.valueOf(this.f16353e), false, false);
    }
}
