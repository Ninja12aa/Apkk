package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRangoDePrecios extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f13448j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13449a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13450b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13451c;

    /* renamed from: d, reason: collision with root package name */
    protected int f13452d;

    /* renamed from: e, reason: collision with root package name */
    protected int f13453e;

    /* renamed from: f, reason: collision with root package name */
    protected int f13454f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13455g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13456h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13457i;

    public SdtSDTRangoDePrecios() {
        this(new u0(SdtSDTRangoDePrecios.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13448j.get(str);
    }

    public int getgxTv_SdtSDTRangoDePrecios_Maxvalue() {
        return this.f13453e;
    }

    public int getgxTv_SdtSDTRangoDePrecios_Minvalue() {
        return this.f13452d;
    }

    public int getgxTv_SdtSDTRangoDePrecios_Step() {
        return this.f13454f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13457i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13449a = (byte) 1;
        this.f13455g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13457i = false;
        this.f13455g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13451c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13455g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13450b = (short) 0;
                this.f13456h = false;
                if (d0.strcmp2(jVar.h0(), "MinValue")) {
                    this.f13452d = (int) getnumericvalue(jVar.m0());
                    this.f13456h = true;
                    if (t02 > 0) {
                        this.f13450b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MaxValue")) {
                    this.f13453e = (int) getnumericvalue(jVar.m0());
                    this.f13456h = true;
                    if (t02 > 0) {
                        this.f13450b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Step")) {
                    this.f13454f = (int) getnumericvalue(jVar.m0());
                    this.f13456h = true;
                    if (t02 > 0) {
                        this.f13450b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13456h) {
                    this.f13450b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13451c = (short) (this.f13451c + 1);
                if (this.f13450b == 0 || this.f13457i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13455g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13451c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("MinValue", d0.trim(d0.str(this.f13452d, 7, 0)));
        dVar.b("MaxValue", d0.trim(d0.str(this.f13453e, 7, 0)));
        dVar.b("Step", d0.trim(d0.str(this.f13454f, 7, 0)));
    }

    public void setgxTv_SdtSDTRangoDePrecios_Maxvalue(int i10) {
        this.f13449a = (byte) 0;
        this.f13453e = i10;
    }

    public void setgxTv_SdtSDTRangoDePrecios_Minvalue(int i10) {
        this.f13449a = (byte) 0;
        this.f13452d = i10;
    }

    public void setgxTv_SdtSDTRangoDePrecios_Step(int i10) {
        this.f13449a = (byte) 0;
        this.f13454f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRangoDePrecios";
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
        kVar.s("MinValue", d0.trim(d0.str(this.f13452d, 7, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MaxValue", d0.trim(d0.str(this.f13453e, 7, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Step", d0.trim(d0.str(this.f13454f, 7, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRangoDePrecios(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRangoDePrecios");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRangoDePrecios(u0 u0Var) {
        super(u0Var, "SdtSDTRangoDePrecios");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("MinValue", Integer.valueOf(this.f13452d), false, false);
        AddObjectProperty("MaxValue", Integer.valueOf(this.f13453e), false, false);
        AddObjectProperty("Step", Integer.valueOf(this.f13454f), false, false);
    }
}
