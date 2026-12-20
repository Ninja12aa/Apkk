package com.genexuscore.genexus.sd.store;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtStoreProduct extends c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f8463l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8464a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8465b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8466c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8467d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8468e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8469f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8470g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8471h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8472i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8473j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8474k;

    public SdtStoreProduct() {
        this(new u0(SdtStoreProduct.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8463l.get(str);
    }

    public String getgxTv_SdtStoreProduct_Identifier() {
        return this.f8474k;
    }

    public String getgxTv_SdtStoreProduct_Localizeddescription() {
        return this.f8471h;
    }

    public String getgxTv_SdtStoreProduct_Localizedpriceasstring() {
        return this.f8473j;
    }

    public String getgxTv_SdtStoreProduct_Localizedtitle() {
        return this.f8472i;
    }

    public boolean getgxTv_SdtStoreProduct_Purchased() {
        return this.f8468e;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8471h = "";
        this.f8464a = (byte) 1;
        this.f8472i = "";
        this.f8473j = "";
        this.f8474k = "";
        this.f8467d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8470g = false;
        this.f8467d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8466c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8467d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8465b = (short) 0;
                this.f8469f = false;
                if (d0.strcmp2(jVar.h0(), "LocalizedDescription")) {
                    this.f8471h = jVar.m0();
                    this.f8469f = true;
                    if (t02 > 0) {
                        this.f8465b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LocalizedTitle")) {
                    this.f8472i = jVar.m0();
                    this.f8469f = true;
                    if (t02 > 0) {
                        this.f8465b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "LocalizedPriceAsString")) {
                    this.f8473j = jVar.m0();
                    this.f8469f = true;
                    if (t02 > 0) {
                        this.f8465b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Identifier")) {
                    this.f8474k = jVar.m0();
                    this.f8469f = true;
                    if (t02 > 0) {
                        this.f8465b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Purchased")) {
                    this.f8468e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8469f = true;
                    if (t02 > 0) {
                        this.f8465b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8469f) {
                    this.f8465b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8466c = (short) (this.f8466c + 1);
                if (this.f8465b == 0 || this.f8470g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8467d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8466c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtStoreProduct_Identifier(String str) {
        this.f8464a = (byte) 0;
        this.f8474k = str;
    }

    public void setgxTv_SdtStoreProduct_Localizeddescription(String str) {
        this.f8464a = (byte) 0;
        this.f8471h = str;
    }

    public void setgxTv_SdtStoreProduct_Localizedpriceasstring(String str) {
        this.f8464a = (byte) 0;
        this.f8473j = str;
    }

    public void setgxTv_SdtStoreProduct_Localizedtitle(String str) {
        this.f8464a = (byte) 0;
        this.f8472i = str;
    }

    public void setgxTv_SdtStoreProduct_Purchased(boolean z10) {
        this.f8464a = (byte) 0;
        this.f8468e = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "StoreProduct";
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
        kVar.s("LocalizedDescription", this.f8471h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("LocalizedTitle", this.f8472i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("LocalizedPriceAsString", this.f8473j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Identifier", this.f8474k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Purchased", d0.booltostr(this.f8468e));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtStoreProduct(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtStoreProduct");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtStoreProduct(u0 u0Var) {
        super(u0Var, "SdtStoreProduct");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("LocalizedDescription", this.f8471h, false, false);
        AddObjectProperty("LocalizedTitle", this.f8472i, false, false);
        AddObjectProperty("LocalizedPriceAsString", this.f8473j, false, false);
        AddObjectProperty("Identifier", this.f8474k, false, false);
        AddObjectProperty("Purchased", Boolean.valueOf(this.f8468e), false, false);
    }
}
