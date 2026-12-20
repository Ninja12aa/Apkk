package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f15456p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15457a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15458b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15459c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15460d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15461e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15462f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15463g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15464h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15465i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15466j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15467k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15468l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15469m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15470n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15471o;

    public SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item() {
        this(new u0(SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15456p.get(str);
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop() {
        return this.f15460d;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion() {
        return this.f15471o;
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi() {
        return this.f15468l;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal() {
        return this.f15470n;
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi() {
        return this.f15467k;
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoid() {
        return this.f15464h;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima() {
        return this.f15469m;
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi() {
        return this.f15466j;
    }

    public String getgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promotit() {
        return this.f15465i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15464h = "";
        this.f15457a = (byte) 1;
        this.f15465i = "";
        this.f15469m = "";
        this.f15466j = "";
        this.f15470n = "";
        this.f15467k = "";
        this.f15471o = "";
        this.f15468l = "";
        this.f15460d = "";
        this.f15461e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15463g = false;
        this.f15461e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15459c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15461e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15458b = (short) 0;
                this.f15462f = false;
                if (d0.strcmp2(jVar.h0(), "Promoid")) {
                    this.f15464h = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promotit")) {
                    this.f15465i = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promoima")) {
                    this.f15469m = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promoima_GXI")) {
                    this.f15466j = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgsucursal")) {
                    this.f15470n = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgsucursal_GXI")) {
                    this.f15467k = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpromocion")) {
                    this.f15471o = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpromocion_GXI")) {
                    this.f15468l = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15460d = jVar.m0();
                    this.f15462f = true;
                    if (t02 > 0) {
                        this.f15458b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15462f) {
                    this.f15458b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15459c = (short) (this.f15459c + 1);
                if (this.f15458b == 0 || this.f15463g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15461e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15459c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Promoid", d0.trim(this.f15464h));
        dVar.b("Promotit", d0.trim(this.f15465i));
        String str = this.f15469m;
        dVar.b("Promoima", (str == null || str.length() != 0) ? d0.trim(this.f15469m) : h2.r.b(this.f15466j));
        String str2 = this.f15470n;
        dVar.b("Imgsucursal", (str2 == null || str2.length() != 0) ? d0.trim(this.f15470n) : h2.r.b(this.f15467k));
        String str3 = this.f15471o;
        dVar.b("Imgpromocion", (str3 == null || str3.length() != 0) ? d0.trim(this.f15471o) : h2.r.b(this.f15468l));
        dVar.b("Gxdynprop", d0.trim(this.f15460d));
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop(String str) {
        this.f15457a = (byte) 0;
        this.f15460d = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(String str) {
        this.f15457a = (byte) 0;
        this.f15471o = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(String str) {
        this.f15457a = (byte) 0;
        this.f15468l = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(String str) {
        this.f15457a = (byte) 0;
        this.f15470n = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(String str) {
        this.f15457a = (byte) 0;
        this.f15467k = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoid(String str) {
        this.f15457a = (byte) 0;
        this.f15464h = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima(String str) {
        this.f15457a = (byte) 0;
        this.f15469m = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(String str) {
        this.f15457a = (byte) 0;
        this.f15466j = str;
    }

    public void setgxTv_SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item_Promotit(String str) {
        this.f15457a = (byte) 0;
        this.f15465i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Promoid", this.f15464h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promotit", this.f15465i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promoima", this.f15469m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promoima_GXI", this.f15466j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgsucursal", this.f15470n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgsucursal_GXI", this.f15467k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpromocion", this.f15471o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpromocion_GXI", this.f15468l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15460d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item(u0 u0Var) {
        super(u0Var, "SdtsdPromoClientev3Small_Level_Detail_GridPromocionClienteSdt_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Promoid", this.f15464h, false, false);
        AddObjectProperty("Promotit", this.f15465i, false, false);
        AddObjectProperty("Promoima", this.f15469m, false, false);
        AddObjectProperty("Promoima_GXI", this.f15466j, false, false);
        AddObjectProperty("Imgsucursal", this.f15470n, false, false);
        AddObjectProperty("Imgsucursal_GXI", this.f15467k, false, false);
        AddObjectProperty("Imgpromocion", this.f15471o, false, false);
        AddObjectProperty("Imgpromocion_GXI", this.f15468l, false, false);
        AddObjectProperty("Gxdynprop", this.f15460d, false, false);
    }
}
