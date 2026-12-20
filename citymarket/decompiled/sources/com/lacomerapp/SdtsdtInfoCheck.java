package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtInfoCheck extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f16012p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16013a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16014b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16015c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16016d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16017e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f16018f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f16019g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f16020h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16021i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f16022j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16023k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16024l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16025m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16026n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16027o;

    public SdtsdtInfoCheck() {
        this(new u0(SdtsdtInfoCheck.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16012p.get(str);
    }

    public String getgxTv_SdtsdtInfoCheck_Ahorro() {
        return this.f16025m;
    }

    public short getgxTv_SdtsdtInfoCheck_Articulos() {
        return this.f16015c;
    }

    public String getgxTv_SdtsdtInfoCheck_Monedero() {
        return this.f16024l;
    }

    public String getgxTv_SdtsdtInfoCheck_Monederotitulo() {
        return this.f16026n;
    }

    public String getgxTv_SdtsdtInfoCheck_Monederotituloaux() {
        return this.f16027o;
    }

    public BigDecimal getgxTv_SdtsdtInfoCheck_Pesos() {
        return this.f16018f;
    }

    public BigDecimal getgxTv_SdtsdtInfoCheck_Subtotal() {
        return this.f16019g;
    }

    public short getgxTv_SdtsdtInfoCheck_Timbres() {
        return this.f16014b;
    }

    public BigDecimal getgxTv_SdtsdtInfoCheck_Total() {
        return this.f16020h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16023k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16024l = "";
        this.f16013a = (byte) 1;
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f16018f = bigDecimal;
        this.f16019g = bigDecimal;
        this.f16025m = "";
        this.f16020h = bigDecimal;
        this.f16026n = "";
        this.f16027o = "";
        this.f16021i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16023k = false;
        this.f16021i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16017e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16021i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16016d = (short) 0;
                this.f16022j = false;
                if (d0.strcmp2(jVar.h0(), "Monedero")) {
                    this.f16024l = jVar.m0();
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f16014b = (short) getnumericvalue(jVar.m0());
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pesos")) {
                    this.f16018f = h2.k.f(jVar.m0());
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulos")) {
                    this.f16015c = (short) getnumericvalue(jVar.m0());
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SubTotal")) {
                    this.f16019g = h2.k.f(jVar.m0());
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ahorro")) {
                    this.f16025m = jVar.m0();
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f16020h = h2.k.f(jVar.m0());
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MonederoTitulo")) {
                    this.f16026n = jVar.m0();
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MonederoTituloAux")) {
                    this.f16027o = jVar.m0();
                    this.f16022j = true;
                    if (t02 > 0) {
                        this.f16016d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16022j) {
                    this.f16016d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16017e = (short) (this.f16017e + 1);
                if (this.f16016d == 0 || this.f16023k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16021i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16017e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtInfoCheck_Ahorro(String str) {
        this.f16013a = (byte) 0;
        this.f16025m = str;
    }

    public void setgxTv_SdtsdtInfoCheck_Articulos(short s10) {
        this.f16013a = (byte) 0;
        this.f16015c = s10;
    }

    public void setgxTv_SdtsdtInfoCheck_Monedero(String str) {
        this.f16013a = (byte) 0;
        this.f16024l = str;
    }

    public void setgxTv_SdtsdtInfoCheck_Monederotitulo(String str) {
        this.f16013a = (byte) 0;
        this.f16026n = str;
    }

    public void setgxTv_SdtsdtInfoCheck_Monederotituloaux(String str) {
        this.f16013a = (byte) 0;
        this.f16027o = str;
    }

    public void setgxTv_SdtsdtInfoCheck_Pesos(BigDecimal bigDecimal) {
        this.f16013a = (byte) 0;
        this.f16018f = bigDecimal;
    }

    public void setgxTv_SdtsdtInfoCheck_Subtotal(BigDecimal bigDecimal) {
        this.f16013a = (byte) 0;
        this.f16019g = bigDecimal;
    }

    public void setgxTv_SdtsdtInfoCheck_Timbres(short s10) {
        this.f16013a = (byte) 0;
        this.f16014b = s10;
    }

    public void setgxTv_SdtsdtInfoCheck_Total(BigDecimal bigDecimal) {
        this.f16013a = (byte) 0;
        this.f16020h = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtInfoCheck";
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
        kVar.s("Monedero", this.f16024l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Timbres", d0.trim(d0.str(this.f16014b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Pesos", d0.trim(d0.strNoRound(this.f16018f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Articulos", d0.trim(d0.str(this.f16015c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SubTotal", d0.trim(d0.strNoRound(this.f16019g, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Ahorro", this.f16025m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f16020h, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MonederoTitulo", this.f16026n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MonederoTituloAux", this.f16027o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtInfoCheck(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtInfoCheck");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtInfoCheck(u0 u0Var) {
        super(u0Var, "SdtsdtInfoCheck");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Monedero", this.f16024l, false, false);
        AddObjectProperty("Timbres", Short.valueOf(this.f16014b), false, false);
        AddObjectProperty("Pesos", d0.ltrim(d0.strNoRound(this.f16018f, 18, 2)), false, false);
        AddObjectProperty("Articulos", Short.valueOf(this.f16015c), false, false);
        AddObjectProperty("SubTotal", d0.ltrim(d0.strNoRound(this.f16019g, 18, 2)), false, false);
        AddObjectProperty("Ahorro", this.f16025m, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f16020h, 18, 2)), false, false);
        AddObjectProperty("MonederoTitulo", this.f16026n, false, false);
        AddObjectProperty("MonederoTituloAux", this.f16027o, false, false);
    }
}
