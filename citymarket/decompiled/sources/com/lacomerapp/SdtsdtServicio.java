package com.lacomerapp;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtServicio extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f16327u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16328a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16329b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f16330c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f16331d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f16332e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f16333f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f16334g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f16335h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f16336i;

    /* renamed from: j, reason: collision with root package name */
    protected short f16337j;

    /* renamed from: k, reason: collision with root package name */
    protected short f16338k;

    /* renamed from: l, reason: collision with root package name */
    protected short f16339l;

    /* renamed from: m, reason: collision with root package name */
    protected int f16340m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16341n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f16342o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f16343p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16344q;

    /* renamed from: r, reason: collision with root package name */
    protected String f16345r;

    /* renamed from: s, reason: collision with root package name */
    protected String f16346s;

    /* renamed from: t, reason: collision with root package name */
    protected String f16347t;

    public SdtsdtServicio() {
        this(new u0(SdtsdtServicio.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16327u.get(str);
    }

    public String getgxTv_SdtsdtServicio_Baseurl() {
        return this.f16346s;
    }

    public byte getgxTv_SdtsdtServicio_Baseurl_N() {
        return this.f16332e;
    }

    public String getgxTv_SdtsdtServicio_Host() {
        return this.f16345r;
    }

    public byte getgxTv_SdtsdtServicio_Host_N() {
        return this.f16330c;
    }

    public String getgxTv_SdtsdtServicio_Id() {
        return this.f16344q;
    }

    public byte getgxTv_SdtsdtServicio_Id_N() {
        return this.f16328a;
    }

    public String getgxTv_SdtsdtServicio_Name() {
        return this.f16347t;
    }

    public byte getgxTv_SdtsdtServicio_Name_N() {
        return this.f16333f;
    }

    public int getgxTv_SdtsdtServicio_Port() {
        return this.f16340m;
    }

    public byte getgxTv_SdtsdtServicio_Port_N() {
        return this.f16331d;
    }

    public byte getgxTv_SdtsdtServicio_Secure() {
        return this.f16335h;
    }

    public byte getgxTv_SdtsdtServicio_Secure_N() {
        return this.f16336i;
    }

    public short getgxTv_SdtsdtServicio_Timeout() {
        return this.f16337j;
    }

    public byte getgxTv_SdtsdtServicio_Timeout_N() {
        return this.f16334g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16343p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16344q = "";
        this.f16328a = (byte) 1;
        this.f16329b = (byte) 1;
        this.f16345r = "";
        this.f16330c = (byte) 1;
        this.f16331d = (byte) 1;
        this.f16346s = "";
        this.f16332e = (byte) 1;
        this.f16347t = "";
        this.f16333f = (byte) 1;
        this.f16334g = (byte) 1;
        this.f16336i = (byte) 1;
        this.f16341n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16343p = false;
        this.f16341n = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16339l = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16341n) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16338k = (short) 0;
                this.f16342o = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f16344q = jVar.m0();
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "host")) {
                    this.f16345r = jVar.m0();
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "port")) {
                    this.f16340m = (int) getnumericvalue(jVar.m0());
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "baseUrl")) {
                    this.f16346s = jVar.m0();
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    this.f16347t = jVar.m0();
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "timeOut")) {
                    this.f16337j = (short) getnumericvalue(jVar.m0());
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "secure")) {
                    this.f16335h = (byte) getnumericvalue(jVar.m0());
                    this.f16342o = true;
                    if (t02 > 0) {
                        this.f16338k = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16342o) {
                    this.f16338k = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16339l = (short) (this.f16339l + 1);
                if (this.f16338k == 0 || this.f16343p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16341n);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16339l * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtServicio_Baseurl(String str) {
        this.f16332e = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16346s = str;
    }

    public void setgxTv_SdtsdtServicio_Host(String str) {
        this.f16330c = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16345r = str;
    }

    public void setgxTv_SdtsdtServicio_Id(String str) {
        this.f16328a = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16344q = str;
    }

    public void setgxTv_SdtsdtServicio_Name(String str) {
        this.f16333f = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16347t = str;
    }

    public void setgxTv_SdtsdtServicio_Port(int i10) {
        this.f16331d = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16340m = i10;
    }

    public void setgxTv_SdtsdtServicio_Secure(byte b10) {
        this.f16336i = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16335h = b10;
    }

    public void setgxTv_SdtsdtServicio_Timeout(short s10) {
        this.f16334g = (byte) 0;
        this.f16329b = (byte) 0;
        this.f16337j = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtServicio";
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
        kVar.s("id", this.f16344q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("host", this.f16345r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("port", d0.trim(d0.str(this.f16340m, 5, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("baseUrl", this.f16346s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f16347t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("timeOut", d0.trim(d0.str(this.f16337j, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("secure", d0.trim(d0.str(this.f16335h, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtServicio(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtServicio");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtServicio(u0 u0Var) {
        super(u0Var, "SdtsdtServicio");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        if (this.f16328a != 1) {
            AddObjectProperty("id", this.f16344q, false, false);
        }
        if (this.f16330c != 1) {
            AddObjectProperty("host", this.f16345r, false, false);
        }
        if (this.f16331d != 1) {
            AddObjectProperty("port", Integer.valueOf(this.f16340m), false, false);
        }
        if (this.f16332e != 1) {
            AddObjectProperty("baseUrl", this.f16346s, false, false);
        }
        if (this.f16333f != 1) {
            AddObjectProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f16347t, false, false);
        }
        if (this.f16334g != 1) {
            AddObjectProperty("timeOut", Short.valueOf(this.f16337j), false, false);
        }
        if (this.f16336i != 1) {
            AddObjectProperty("secure", Byte.valueOf(this.f16335h), false, false);
        }
    }
}
