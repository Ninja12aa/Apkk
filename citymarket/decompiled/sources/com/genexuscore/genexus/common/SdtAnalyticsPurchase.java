package com.genexuscore.genexus.common;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.k;
import h2.p;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtAnalyticsPurchase extends c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f7904o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f7905a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f7906b;

    /* renamed from: c, reason: collision with root package name */
    protected short f7907c;

    /* renamed from: d, reason: collision with root package name */
    protected short f7908d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f7909e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f7910f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f7911g;

    /* renamed from: h, reason: collision with root package name */
    protected String f7912h;

    /* renamed from: i, reason: collision with root package name */
    protected String f7913i;

    /* renamed from: j, reason: collision with root package name */
    protected String f7914j;

    /* renamed from: k, reason: collision with root package name */
    protected String f7915k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f7916l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f7917m;

    /* renamed from: n, reason: collision with root package name */
    protected p f7918n;

    public SdtAnalyticsPurchase() {
        this(new u0(SdtAnalyticsPurchase.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7904o.get(str);
    }

    public String getgxTv_SdtAnalyticsPurchase_Affiliation() {
        return this.f7913i;
    }

    public String getgxTv_SdtAnalyticsPurchase_Currencycode() {
        return this.f7914j;
    }

    public p getgxTv_SdtAnalyticsPurchase_Items() {
        if (this.f7918n == null) {
            this.f7918n = new p(SdtAnalyticsPurchase_Item.class, "AnalyticsPurchase.Item", "GeneXus", this.remoteHandle);
        }
        this.f7906b = (byte) 0;
        this.f7905a = (byte) 0;
        return this.f7918n;
    }

    public boolean getgxTv_SdtAnalyticsPurchase_Items_IsNull() {
        return this.f7918n == null;
    }

    public byte getgxTv_SdtAnalyticsPurchase_Items_N() {
        return this.f7906b;
    }

    public BigDecimal getgxTv_SdtAnalyticsPurchase_Revenue() {
        return this.f7909e;
    }

    public BigDecimal getgxTv_SdtAnalyticsPurchase_Shipping() {
        return this.f7911g;
    }

    public BigDecimal getgxTv_SdtAnalyticsPurchase_Tax() {
        return this.f7910f;
    }

    public String getgxTv_SdtAnalyticsPurchase_Transactionid() {
        return this.f7912h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7912h = "";
        this.f7905a = (byte) 1;
        this.f7913i = "";
        BigDecimal bigDecimal = k.f28513a;
        this.f7909e = bigDecimal;
        this.f7910f = bigDecimal;
        this.f7911g = bigDecimal;
        this.f7914j = "";
        this.f7906b = (byte) 1;
        this.f7915k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f7917m = false;
        this.f7915k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7908d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7915k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7907c = (short) 0;
                this.f7916l = false;
                if (d0.strcmp2(jVar.h0(), "TransactionId")) {
                    this.f7912h = jVar.m0();
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Affiliation")) {
                    this.f7913i = jVar.m0();
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Revenue")) {
                    this.f7909e = k.f(jVar.m0());
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tax")) {
                    this.f7910f = k.f(jVar.m0());
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Shipping")) {
                    this.f7911g = k.f(jVar.m0());
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CurrencyCode")) {
                    this.f7914j = jVar.m0();
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Items")) {
                    if (this.f7918n == null) {
                        this.f7918n = new p(SdtAnalyticsPurchase_Item.class, "AnalyticsPurchase.Item", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f7918n.T(jVar, "Items", "Item");
                    }
                    this.f7916l = true;
                    if (t02 > 0) {
                        this.f7907c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Items")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f7916l) {
                    this.f7907c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7908d = (short) (this.f7908d + 1);
                if (this.f7907c == 0 || this.f7917m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7915k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7908d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtAnalyticsPurchase_Affiliation(String str) {
        this.f7905a = (byte) 0;
        this.f7913i = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Currencycode(String str) {
        this.f7905a = (byte) 0;
        this.f7914j = str;
    }

    public void setgxTv_SdtAnalyticsPurchase_Items(p pVar) {
        this.f7906b = (byte) 0;
        this.f7905a = (byte) 0;
        this.f7918n = pVar;
    }

    public void setgxTv_SdtAnalyticsPurchase_Items_SetNull() {
        this.f7906b = (byte) 1;
        this.f7918n = null;
    }

    public void setgxTv_SdtAnalyticsPurchase_Revenue(BigDecimal bigDecimal) {
        this.f7905a = (byte) 0;
        this.f7909e = bigDecimal;
    }

    public void setgxTv_SdtAnalyticsPurchase_Shipping(BigDecimal bigDecimal) {
        this.f7905a = (byte) 0;
        this.f7911g = bigDecimal;
    }

    public void setgxTv_SdtAnalyticsPurchase_Tax(BigDecimal bigDecimal) {
        this.f7905a = (byte) 0;
        this.f7910f = bigDecimal;
    }

    public void setgxTv_SdtAnalyticsPurchase_Transactionid(String str) {
        this.f7905a = (byte) 0;
        this.f7912h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "AnalyticsPurchase";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "GeneXus";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("TransactionId", this.f7912h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Affiliation", this.f7913i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Revenue", d0.trim(d0.strNoRound(this.f7909e, 18, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Tax", d0.trim(d0.strNoRound(this.f7910f, 18, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Shipping", d0.trim(d0.strNoRound(this.f7911g, 18, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("CurrencyCode", this.f7914j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f7918n != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f7918n.f0(kVar, "Items", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtAnalyticsPurchase(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtAnalyticsPurchase");
        this.f7918n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtAnalyticsPurchase(u0 u0Var) {
        super(u0Var, "SdtAnalyticsPurchase");
        this.f7918n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("TransactionId", this.f7912h, false, false);
        AddObjectProperty("Affiliation", this.f7913i, false, false);
        AddObjectProperty("Revenue", d0.ltrim(d0.strNoRound(this.f7909e, 18, 2)), false, false);
        AddObjectProperty("Tax", d0.ltrim(d0.strNoRound(this.f7910f, 18, 2)), false, false);
        AddObjectProperty("Shipping", d0.ltrim(d0.strNoRound(this.f7911g, 18, 2)), false, false);
        AddObjectProperty("CurrencyCode", this.f7914j, false, false);
        p pVar = this.f7918n;
        if (pVar != null) {
            AddObjectProperty("Items", pVar, false, false);
        }
    }
}
