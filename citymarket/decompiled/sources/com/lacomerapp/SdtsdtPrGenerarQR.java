package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtPrGenerarQR extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f16224k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16225a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16226b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16227c;

    /* renamed from: d, reason: collision with root package name */
    protected long f16228d;

    /* renamed from: e, reason: collision with root package name */
    protected long f16229e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16230f;

    /* renamed from: g, reason: collision with root package name */
    protected String f16231g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f16232h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f16233i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16234j;

    public SdtsdtPrGenerarQR() {
        this(new u0(SdtsdtPrGenerarQR.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16224k.get(str);
    }

    public long getgxTv_SdtsdtPrGenerarQR_Clienteid() {
        return this.f16228d;
    }

    public long getgxTv_SdtsdtPrGenerarQR_Height() {
        return this.f16230f;
    }

    public String getgxTv_SdtsdtPrGenerarQR_Strcadena() {
        return this.f16234j;
    }

    public long getgxTv_SdtsdtPrGenerarQR_Width() {
        return this.f16229e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16233i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16225a = (byte) 1;
        this.f16234j = "";
        this.f16231g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16233i = false;
        this.f16231g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16227c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16231g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16226b = (short) 0;
                this.f16232h = false;
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f16228d = getnumericvalue(jVar.m0());
                    this.f16232h = true;
                    if (t02 > 0) {
                        this.f16226b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "StrCadena")) {
                    this.f16234j = jVar.m0();
                    this.f16232h = true;
                    if (t02 > 0) {
                        this.f16226b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "width")) {
                    this.f16229e = getnumericvalue(jVar.m0());
                    this.f16232h = true;
                    if (t02 > 0) {
                        this.f16226b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "height")) {
                    this.f16230f = getnumericvalue(jVar.m0());
                    this.f16232h = true;
                    if (t02 > 0) {
                        this.f16226b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16232h) {
                    this.f16226b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16227c = (short) (this.f16227c + 1);
                if (this.f16226b == 0 || this.f16233i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16231g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16227c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtPrGenerarQR_Clienteid(long j10) {
        this.f16225a = (byte) 0;
        this.f16228d = j10;
    }

    public void setgxTv_SdtsdtPrGenerarQR_Height(long j10) {
        this.f16225a = (byte) 0;
        this.f16230f = j10;
    }

    public void setgxTv_SdtsdtPrGenerarQR_Strcadena(String str) {
        this.f16225a = (byte) 0;
        this.f16234j = str;
    }

    public void setgxTv_SdtsdtPrGenerarQR_Width(long j10) {
        this.f16225a = (byte) 0;
        this.f16229e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtPrGenerarQR";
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
        kVar.s("ClienteId", d0.trim(d0.str(this.f16228d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("StrCadena", this.f16234j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("width", d0.trim(d0.str(this.f16229e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("height", d0.trim(d0.str(this.f16230f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtPrGenerarQR(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtPrGenerarQR");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtPrGenerarQR(u0 u0Var) {
        super(u0Var, "SdtsdtPrGenerarQR");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteId", Long.valueOf(this.f16228d), false, false);
        AddObjectProperty("StrCadena", this.f16234j, false, false);
        AddObjectProperty("width", Long.valueOf(this.f16229e), false, false);
        AddObjectProperty("height", Long.valueOf(this.f16230f), false, false);
    }
}
