package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSdtProdBuenFin_SdtProdBuenFinItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f15197n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15198a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15199b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15200c;

    /* renamed from: d, reason: collision with root package name */
    protected long f15201d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f15202e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f15203f;

    /* renamed from: g, reason: collision with root package name */
    protected String f15204g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15205h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15206i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15207j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15208k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15209l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15210m;

    public SdtSdtProdBuenFin_SdtProdBuenFinItem() {
        this(new u0(SdtSdtProdBuenFin_SdtProdBuenFinItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15197n.get(str);
    }

    public long getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Artean() {
        return this.f15201d;
    }

    public BigDecimal getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Cantidad() {
        return this.f15202e;
    }

    public String getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Cantxt() {
        return this.f15209l;
    }

    @k0
    public String getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Imagen() {
        return this.f15210m;
    }

    public String getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Imagen_gxi() {
        return this.f15207j;
    }

    public String getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Productodesc() {
        return this.f15208k;
    }

    public BigDecimal getgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Total() {
        return this.f15203f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15206i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15210m = "";
        this.f15198a = (byte) 1;
        this.f15207j = "";
        this.f15208k = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f15202e = bigDecimal;
        this.f15203f = bigDecimal;
        this.f15209l = "";
        this.f15204g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15206i = false;
        this.f15204g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15200c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15204g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15199b = (short) 0;
                this.f15205h = false;
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.f15210m = jVar.m0();
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f15207j = jVar.m0();
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductoDesc")) {
                    this.f15208k = jVar.m0();
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artean")) {
                    this.f15201d = getnumericvalue(jVar.m0());
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cantidad")) {
                    this.f15202e = h2.k.f(jVar.m0());
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Total")) {
                    this.f15203f = h2.k.f(jVar.m0());
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CanTxt")) {
                    this.f15209l = jVar.m0();
                    this.f15205h = true;
                    if (t02 > 0) {
                        this.f15199b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15205h) {
                    this.f15199b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15200c = (short) (this.f15200c + 1);
                if (this.f15199b == 0 || this.f15206i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15204g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15200c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        String str = this.f15210m;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.f15210m) : h2.r.b(this.f15207j));
        dVar.b("ProductoDesc", d0.trim(this.f15208k));
        dVar.b("artean", d0.trim(d0.str(this.f15201d, 14, 0)));
        dVar.b("Cantidad", d0.trim(d0.str(this.f15202e, 8, 3)));
        dVar.b("Total", d0.trim(d0.str(this.f15203f, 18, 2)));
        dVar.b("CanTxt", d0.trim(this.f15209l));
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Artean(long j10) {
        this.f15198a = (byte) 0;
        this.f15201d = j10;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Cantidad(BigDecimal bigDecimal) {
        this.f15198a = (byte) 0;
        this.f15202e = bigDecimal;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Cantxt(String str) {
        this.f15198a = (byte) 0;
        this.f15209l = str;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Imagen(String str) {
        this.f15198a = (byte) 0;
        this.f15210m = str;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Imagen_gxi(String str) {
        this.f15198a = (byte) 0;
        this.f15207j = str;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Productodesc(String str) {
        this.f15198a = (byte) 0;
        this.f15208k = str;
    }

    public void setgxTv_SdtSdtProdBuenFin_SdtProdBuenFinItem_Total(BigDecimal bigDecimal) {
        this.f15198a = (byte) 0;
        this.f15203f = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtProdBuenFin.SdtProdBuenFinItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Imagen", this.f15210m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f15207j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ProductoDesc", this.f15208k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artean", d0.trim(d0.str(this.f15201d, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Cantidad", d0.trim(d0.strNoRound(this.f15202e, 8, 3)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Total", d0.trim(d0.strNoRound(this.f15203f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CanTxt", this.f15209l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSdtProdBuenFin_SdtProdBuenFinItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtProdBuenFin_SdtProdBuenFinItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtProdBuenFin_SdtProdBuenFinItem(u0 u0Var) {
        super(u0Var, "SdtSdtProdBuenFin_SdtProdBuenFinItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Imagen", this.f15210m, false, false);
        AddObjectProperty("Imagen_GXI", this.f15207j, false, false);
        AddObjectProperty("ProductoDesc", this.f15208k, false, false);
        AddObjectProperty("artean", Long.valueOf(this.f15201d), false, false);
        AddObjectProperty("Cantidad", this.f15202e, false, false);
        AddObjectProperty("Total", d0.ltrim(d0.strNoRound(this.f15203f, 18, 2)), false, false);
        AddObjectProperty("CanTxt", this.f15209l, false, false);
    }
}
