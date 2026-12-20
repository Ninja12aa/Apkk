package com.genexuscore.genexus.common;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.k;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtAnalyticsPurchase_Item extends c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f7919m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f7920a;

    /* renamed from: b, reason: collision with root package name */
    protected short f7921b;

    /* renamed from: c, reason: collision with root package name */
    protected short f7922c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f7923d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f7924e;

    /* renamed from: f, reason: collision with root package name */
    protected String f7925f;

    /* renamed from: g, reason: collision with root package name */
    protected String f7926g;

    /* renamed from: h, reason: collision with root package name */
    protected String f7927h;

    /* renamed from: i, reason: collision with root package name */
    protected String f7928i;

    /* renamed from: j, reason: collision with root package name */
    protected String f7929j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f7930k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f7931l;

    public SdtAnalyticsPurchase_Item() {
        this(new u0(SdtAnalyticsPurchase_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7919m.get(str);
    }

    public String getgxTv_SdtAnalyticsPurchase_Item_Category() {
        return this.f7927h;
    }

    public String getgxTv_SdtAnalyticsPurchase_Item_Currencycode() {
        return this.f7928i;
    }

    public String getgxTv_SdtAnalyticsPurchase_Item_Id() {
        return this.f7925f;
    }

    public String getgxTv_SdtAnalyticsPurchase_Item_Name() {
        return this.f7926g;
    }

    public BigDecimal getgxTv_SdtAnalyticsPurchase_Item_Price() {
        return this.f7923d;
    }

    public BigDecimal getgxTv_SdtAnalyticsPurchase_Item_Quantity() {
        return this.f7924e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7925f = "";
        this.f7920a = (byte) 1;
        this.f7926g = "";
        this.f7927h = "";
        BigDecimal bigDecimal = k.f28513a;
        this.f7923d = bigDecimal;
        this.f7924e = bigDecimal;
        this.f7928i = "";
        this.f7929j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f7931l = false;
        this.f7929j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7922c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7929j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7921b = (short) 0;
                this.f7930k = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f7925f = jVar.m0();
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f7926g = jVar.m0();
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Category")) {
                    this.f7927h = jVar.m0();
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Price")) {
                    this.f7923d = k.f(jVar.m0());
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Quantity")) {
                    this.f7924e = k.f(jVar.m0());
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CurrencyCode")) {
                    this.f7928i = jVar.m0();
                    this.f7930k = true;
                    if (t02 > 0) {
                        this.f7921b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f7930k) {
                    this.f7921b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7922c = (short) (this.f7922c + 1);
                if (this.f7921b == 0 || this.f7931l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7929j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7922c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Category(String str) {
        this.f7920a = (byte) 0;
        this.f7927h = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Currencycode(String str) {
        this.f7920a = (byte) 0;
        this.f7928i = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Id(String str) {
        this.f7920a = (byte) 0;
        this.f7925f = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Name(String str) {
        this.f7920a = (byte) 0;
        this.f7926g = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Price(BigDecimal bigDecimal) {
        this.f7920a = (byte) 0;
        this.f7923d = bigDecimal;
    }

    public void setgxTv_SdtAnalyticsPurchase_Item_Quantity(BigDecimal bigDecimal) {
        this.f7920a = (byte) 0;
        this.f7924e = bigDecimal;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "AnalyticsPurchase.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Id", this.f7925f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Name", this.f7926g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Category", this.f7927h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Price", d0.trim(d0.strNoRound(this.f7923d, 18, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Quantity", d0.trim(d0.strNoRound(this.f7924e, 18, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CurrencyCode", this.f7928i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtAnalyticsPurchase_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAnalyticsPurchase_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAnalyticsPurchase_Item(u0 u0Var) {
        super(u0Var, "SdtAnalyticsPurchase_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f7925f, false, false);
        AddObjectProperty("Name", this.f7926g, false, false);
        AddObjectProperty("Category", this.f7927h, false, false);
        AddObjectProperty("Price", d0.ltrim(d0.strNoRound(this.f7923d, 18, 2)), false, false);
        AddObjectProperty("Quantity", d0.ltrim(d0.strNoRound(this.f7924e, 18, 2)), false, false);
        AddObjectProperty("CurrencyCode", this.f7928i, false, false);
    }
}
