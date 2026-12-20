package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtLog extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f16082l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16083a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16084b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16085c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16086d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16087e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16088f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16089g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16090h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16091i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16092j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16093k;

    public SdtsdtLog() {
        this(new u0(SdtsdtLog.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16082l.get(str);
    }

    public String getgxTv_SdtsdtLog_Autbinw() {
        return this.f16093k;
    }

    public String getgxTv_SdtsdtLog_Filename() {
        return this.f16091i;
    }

    public short getgxTv_SdtsdtLog_Loglevel() {
        return this.f16084b;
    }

    public String getgxTv_SdtsdtLog_Logtexto() {
        return this.f16090h;
    }

    public String getgxTv_SdtsdtLog_Objectname() {
        return this.f16092j;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16089g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16091i = "";
        this.f16083a = (byte) 1;
        this.f16092j = "";
        this.f16090h = "";
        this.f16093k = "";
        this.f16087e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16089g = false;
        this.f16087e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16086d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16087e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16085c = (short) 0;
                this.f16088f = false;
                if (d0.strcmp2(jVar.h0(), "FileName")) {
                    this.f16091i = jVar.m0();
                    this.f16088f = true;
                    if (t02 > 0) {
                        this.f16085c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ObjectName")) {
                    this.f16092j = jVar.m0();
                    this.f16088f = true;
                    if (t02 > 0) {
                        this.f16085c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LogLevel")) {
                    this.f16084b = (short) getnumericvalue(jVar.m0());
                    this.f16088f = true;
                    if (t02 > 0) {
                        this.f16085c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LogTexto")) {
                    this.f16090h = jVar.m0();
                    this.f16088f = true;
                    if (t02 > 0) {
                        this.f16085c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AutBinW")) {
                    this.f16093k = jVar.m0();
                    this.f16088f = true;
                    if (t02 > 0) {
                        this.f16085c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16088f) {
                    this.f16085c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16086d = (short) (this.f16086d + 1);
                if (this.f16085c == 0 || this.f16089g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16087e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16086d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtLog_Autbinw(String str) {
        this.f16083a = (byte) 0;
        this.f16093k = str;
    }

    public void setgxTv_SdtsdtLog_Filename(String str) {
        this.f16083a = (byte) 0;
        this.f16091i = str;
    }

    public void setgxTv_SdtsdtLog_Loglevel(short s10) {
        this.f16083a = (byte) 0;
        this.f16084b = s10;
    }

    public void setgxTv_SdtsdtLog_Logtexto(String str) {
        this.f16083a = (byte) 0;
        this.f16090h = str;
    }

    public void setgxTv_SdtsdtLog_Objectname(String str) {
        this.f16083a = (byte) 0;
        this.f16092j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtLog";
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
        kVar.s("FileName", this.f16091i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ObjectName", this.f16092j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LogLevel", d0.trim(d0.str(this.f16084b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("LogTexto", this.f16090h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AutBinW", this.f16093k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtLog(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtLog");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtLog(u0 u0Var) {
        super(u0Var, "SdtsdtLog");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("FileName", this.f16091i, false, false);
        AddObjectProperty("ObjectName", this.f16092j, false, false);
        AddObjectProperty("LogLevel", Short.valueOf(this.f16084b), false, false);
        AddObjectProperty("LogTexto", this.f16090h, false, false);
        AddObjectProperty("AutBinW", this.f16093k, false, false);
    }
}
