package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDirPref extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f12720p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12721a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12722b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12723c;

    /* renamed from: d, reason: collision with root package name */
    protected long f12724d;

    /* renamed from: e, reason: collision with root package name */
    protected long f12725e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12726f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12727g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f12728h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12729i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12730j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f12731k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12732l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12733m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12734n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12735o;

    public SdtSDTDirPref() {
        this(new u0(SdtSDTDirPref.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12720p.get(str);
    }

    public String getgxTv_SdtSDTDirPref_Codigopostal() {
        return this.f12729i;
    }

    public long getgxTv_SdtSDTDirPref_Dircid() {
        return this.f12727g;
    }

    public BigDecimal getgxTv_SdtSDTDirPref_Distancia() {
        return this.f12728h;
    }

    public String getgxTv_SdtSDTDirPref_Imagen() {
        return this.f12735o;
    }

    public String getgxTv_SdtSDTDirPref_Succdes() {
        return this.f12733m;
    }

    public String getgxTv_SdtSDTDirPref_Succdir() {
        return this.f12734n;
    }

    public long getgxTv_SdtSDTDirPref_Succid() {
        return this.f12724d;
    }

    public long getgxTv_SdtSDTDirPref_Succidvirtual() {
        return this.f12725e;
    }

    public long getgxTv_SdtSDTDirPref_Tipdir() {
        return this.f12726f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12732l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12721a = (byte) 1;
        this.f12733m = "";
        this.f12734n = "";
        this.f12728h = h2.k.f28513a;
        this.f12735o = "";
        this.f12729i = "";
        this.f12730j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12732l = false;
        this.f12730j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12723c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12730j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12722b = (short) 0;
                this.f12731k = false;
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f12724d = getnumericvalue(jVar.m0());
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f12725e = getnumericvalue(jVar.m0());
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f12733m = jVar.m0();
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDir")) {
                    this.f12734n = jVar.m0();
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipDir")) {
                    this.f12726f = getnumericvalue(jVar.m0());
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "distancia")) {
                    this.f12728h = h2.k.f(jVar.m0());
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imagen")) {
                    this.f12735o = jVar.m0();
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dircId")) {
                    this.f12727g = getnumericvalue(jVar.m0());
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CodigoPostal")) {
                    this.f12729i = jVar.m0();
                    this.f12731k = true;
                    if (t02 > 0) {
                        this.f12722b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12731k) {
                    this.f12722b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12723c = (short) (this.f12723c + 1);
                if (this.f12722b == 0 || this.f12732l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12730j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12723c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTDirPref_Codigopostal(String str) {
        this.f12721a = (byte) 0;
        this.f12729i = str;
    }

    public void setgxTv_SdtSDTDirPref_Dircid(long j10) {
        this.f12721a = (byte) 0;
        this.f12727g = j10;
    }

    public void setgxTv_SdtSDTDirPref_Distancia(BigDecimal bigDecimal) {
        this.f12721a = (byte) 0;
        this.f12728h = bigDecimal;
    }

    public void setgxTv_SdtSDTDirPref_Imagen(String str) {
        this.f12721a = (byte) 0;
        this.f12735o = str;
    }

    public void setgxTv_SdtSDTDirPref_Succdes(String str) {
        this.f12721a = (byte) 0;
        this.f12733m = str;
    }

    public void setgxTv_SdtSDTDirPref_Succdir(String str) {
        this.f12721a = (byte) 0;
        this.f12734n = str;
    }

    public void setgxTv_SdtSDTDirPref_Succid(long j10) {
        this.f12721a = (byte) 0;
        this.f12724d = j10;
    }

    public void setgxTv_SdtSDTDirPref_Succidvirtual(long j10) {
        this.f12721a = (byte) 0;
        this.f12725e = j10;
    }

    public void setgxTv_SdtSDTDirPref_Tipdir(long j10) {
        this.f12721a = (byte) 0;
        this.f12726f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDirPref";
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
        kVar.s("succId", d0.trim(d0.str(this.f12724d, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f12725e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", this.f12733m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDir", this.f12734n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipDir", d0.trim(d0.str(this.f12726f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("distancia", d0.trim(d0.strNoRound(this.f12728h, 12, 4)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imagen", this.f12735o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dircId", d0.trim(d0.str(this.f12727g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CodigoPostal", this.f12729i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDirPref(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDirPref");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDirPref(u0 u0Var) {
        super(u0Var, "SdtSDTDirPref");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("succId", Long.valueOf(this.f12724d), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f12725e), false, false);
        AddObjectProperty("succDes", this.f12733m, false, false);
        AddObjectProperty("succDir", this.f12734n, false, false);
        AddObjectProperty("tipDir", Long.valueOf(this.f12726f), false, false);
        AddObjectProperty("distancia", this.f12728h, false, false);
        AddObjectProperty("imagen", this.f12735o, false, false);
        AddObjectProperty("dircId", Long.valueOf(this.f12727g), false, false);
        AddObjectProperty("CodigoPostal", this.f12729i, false, false);
    }
}
