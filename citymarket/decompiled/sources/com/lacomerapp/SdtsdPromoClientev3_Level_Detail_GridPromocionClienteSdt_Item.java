package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f15487p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15488a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15489b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15490c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15491d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15492e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15493f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15494g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15495h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15496i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15497j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15498k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15499l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15500m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15501n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15502o;

    public SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item() {
        this(new u0(SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15487p.get(str);
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop() {
        return this.f15491d;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion() {
        return this.f15502o;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi() {
        return this.f15499l;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal() {
        return this.f15501n;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi() {
        return this.f15498k;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoid() {
        return this.f15495h;
    }

    @k0
    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima() {
        return this.f15500m;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi() {
        return this.f15497j;
    }

    public String getgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promotit() {
        return this.f15496i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15495h = "";
        this.f15488a = (byte) 1;
        this.f15496i = "";
        this.f15500m = "";
        this.f15497j = "";
        this.f15501n = "";
        this.f15498k = "";
        this.f15502o = "";
        this.f15499l = "";
        this.f15491d = "";
        this.f15492e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15494g = false;
        this.f15492e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15490c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15492e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15489b = (short) 0;
                this.f15493f = false;
                if (d0.strcmp2(jVar.h0(), "Promoid")) {
                    this.f15495h = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promotit")) {
                    this.f15496i = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promoima")) {
                    this.f15500m = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promoima_GXI")) {
                    this.f15497j = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgsucursal")) {
                    this.f15501n = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgsucursal_GXI")) {
                    this.f15498k = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpromocion")) {
                    this.f15502o = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgpromocion_GXI")) {
                    this.f15499l = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15491d = jVar.m0();
                    this.f15493f = true;
                    if (t02 > 0) {
                        this.f15489b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15493f) {
                    this.f15489b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15490c = (short) (this.f15490c + 1);
                if (this.f15489b == 0 || this.f15494g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15492e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15490c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Promoid", d0.trim(this.f15495h));
        dVar.b("Promotit", d0.trim(this.f15496i));
        String str = this.f15500m;
        dVar.b("Promoima", (str == null || str.length() != 0) ? d0.trim(this.f15500m) : h2.r.b(this.f15497j));
        String str2 = this.f15501n;
        dVar.b("Imgsucursal", (str2 == null || str2.length() != 0) ? d0.trim(this.f15501n) : h2.r.b(this.f15498k));
        String str3 = this.f15502o;
        dVar.b("Imgpromocion", (str3 == null || str3.length() != 0) ? d0.trim(this.f15502o) : h2.r.b(this.f15499l));
        dVar.b("Gxdynprop", d0.trim(this.f15491d));
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Gxdynprop(String str) {
        this.f15488a = (byte) 0;
        this.f15491d = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion(String str) {
        this.f15488a = (byte) 0;
        this.f15502o = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgpromocion_gxi(String str) {
        this.f15488a = (byte) 0;
        this.f15499l = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal(String str) {
        this.f15488a = (byte) 0;
        this.f15501n = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Imgsucursal_gxi(String str) {
        this.f15488a = (byte) 0;
        this.f15498k = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoid(String str) {
        this.f15488a = (byte) 0;
        this.f15495h = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima(String str) {
        this.f15488a = (byte) 0;
        this.f15500m = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promoima_gxi(String str) {
        this.f15488a = (byte) 0;
        this.f15497j = str;
    }

    public void setgxTv_SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item_Promotit(String str) {
        this.f15488a = (byte) 0;
        this.f15496i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdPromoClientev3_Level_Detail_GridPromocionClienteSdt.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Promoid", this.f15495h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promotit", this.f15496i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promoima", this.f15500m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promoima_GXI", this.f15497j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgsucursal", this.f15501n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgsucursal_GXI", this.f15498k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpromocion", this.f15502o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgpromocion_GXI", this.f15499l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15491d);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item(u0 u0Var) {
        super(u0Var, "SdtsdPromoClientev3_Level_Detail_GridPromocionClienteSdt_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Promoid", this.f15495h, false, false);
        AddObjectProperty("Promotit", this.f15496i, false, false);
        AddObjectProperty("Promoima", this.f15500m, false, false);
        AddObjectProperty("Promoima_GXI", this.f15497j, false, false);
        AddObjectProperty("Imgsucursal", this.f15501n, false, false);
        AddObjectProperty("Imgsucursal_GXI", this.f15498k, false, false);
        AddObjectProperty("Imgpromocion", this.f15502o, false, false);
        AddObjectProperty("Imgpromocion_GXI", this.f15499l, false, false);
        AddObjectProperty("Gxdynprop", this.f15491d, false, false);
    }
}
