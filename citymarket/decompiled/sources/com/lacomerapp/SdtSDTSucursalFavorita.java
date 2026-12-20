package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSucursalFavorita extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f14011n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14012a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14013b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14014c;

    /* renamed from: d, reason: collision with root package name */
    protected long f14015d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14016e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14017f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14018g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14019h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14020i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14021j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14022k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14023l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14024m;

    public SdtSDTSucursalFavorita() {
        this(new u0(SdtSDTSucursalFavorita.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14011n.get(str);
    }

    public String getgxTv_SdtSDTSucursalFavorita_Calle() {
        return this.f14022k;
    }

    public long getgxTv_SdtSDTSucursalFavorita_Clieid() {
        return this.f14017f;
    }

    public String getgxTv_SdtSDTSucursalFavorita_Cp() {
        return this.f14018g;
    }

    public String getgxTv_SdtSDTSucursalFavorita_Numext() {
        return this.f14023l;
    }

    public String getgxTv_SdtSDTSucursalFavorita_Numint() {
        return this.f14024m;
    }

    public long getgxTv_SdtSDTSucursalFavorita_Succid() {
        return this.f14015d;
    }

    public long getgxTv_SdtSDTSucursalFavorita_Succidvirtual() {
        return this.f14016e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14021j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14012a = (byte) 1;
        this.f14022k = "";
        this.f14023l = "";
        this.f14024m = "";
        this.f14018g = "";
        this.f14019h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14021j = false;
        this.f14019h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14014c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14019h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14013b = (short) 0;
                this.f14020i = false;
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14015d = getnumericvalue(jVar.m0());
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f14016e = getnumericvalue(jVar.m0());
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f14017f = getnumericvalue(jVar.m0());
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "calle")) {
                    this.f14022k = jVar.m0();
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numExt")) {
                    this.f14023l = jVar.m0();
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numInt")) {
                    this.f14024m = jVar.m0();
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cp")) {
                    this.f14018g = jVar.m0();
                    this.f14020i = true;
                    if (t02 > 0) {
                        this.f14013b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14020i) {
                    this.f14013b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14014c = (short) (this.f14014c + 1);
                if (this.f14013b == 0 || this.f14021j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14019h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14014c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Calle(String str) {
        this.f14012a = (byte) 0;
        this.f14022k = str;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Clieid(long j10) {
        this.f14012a = (byte) 0;
        this.f14017f = j10;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Cp(String str) {
        this.f14012a = (byte) 0;
        this.f14018g = str;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Numext(String str) {
        this.f14012a = (byte) 0;
        this.f14023l = str;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Numint(String str) {
        this.f14012a = (byte) 0;
        this.f14024m = str;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Succid(long j10) {
        this.f14012a = (byte) 0;
        this.f14015d = j10;
    }

    public void setgxTv_SdtSDTSucursalFavorita_Succidvirtual(long j10) {
        this.f14012a = (byte) 0;
        this.f14016e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSucursalFavorita";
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
        kVar.s("succId", d0.trim(d0.str(this.f14015d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f14016e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f14017f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("calle", this.f14022k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numExt", this.f14023l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numInt", this.f14024m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cp", this.f14018g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSucursalFavorita(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSucursalFavorita");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSucursalFavorita(u0 u0Var) {
        super(u0Var, "SdtSDTSucursalFavorita");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("succId", Long.valueOf(this.f14015d), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f14016e), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f14017f), false, false);
        AddObjectProperty("calle", this.f14022k, false, false);
        AddObjectProperty("numExt", this.f14023l, false, false);
        AddObjectProperty("numInt", this.f14024m, false, false);
        AddObjectProperty("cp", this.f14018g, false, false);
    }
}
