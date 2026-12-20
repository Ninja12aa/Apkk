package com.genexuscore.genexus.sd.store;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtPurchasesInformation extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8452k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8453a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8454b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8455c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8456d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8457e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8458f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8459g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8460h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8461i;

    /* renamed from: j, reason: collision with root package name */
    protected p f8462j;

    public SdtPurchasesInformation() {
        this(new u0(SdtPurchasesInformation.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8452k.get(str);
    }

    public short getgxTv_SdtPurchasesInformation_Purchaseplatform() {
        return this.f8455c;
    }

    public p getgxTv_SdtPurchasesInformation_Purchases() {
        if (this.f8462j == null) {
            this.f8462j = new p(SdtPurchaseResult.class, "PurchaseResult", "GeneXus", this.remoteHandle);
        }
        this.f8453a = (byte) 0;
        this.f8454b = (byte) 0;
        return this.f8462j;
    }

    public boolean getgxTv_SdtPurchasesInformation_Purchases_IsNull() {
        return this.f8462j == null;
    }

    public byte getgxTv_SdtPurchasesInformation_Purchases_N() {
        return this.f8453a;
    }

    public String getgxTv_SdtPurchasesInformation_Receipt() {
        return this.f8461i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8460h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8453a = (byte) 1;
        this.f8454b = (byte) 1;
        this.f8461i = "";
        this.f8458f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8460h = false;
        this.f8458f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8457e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8458f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8456d = (short) 0;
                this.f8459g = false;
                if (d0.strcmp2(jVar.h0(), "Purchases")) {
                    if (this.f8462j == null) {
                        this.f8462j = new p(SdtPurchaseResult.class, "PurchaseResult", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8462j.T(jVar, "Purchases", "Item");
                    }
                    this.f8459g = true;
                    if (t02 > 0) {
                        this.f8456d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Purchases")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Receipt")) {
                    this.f8461i = jVar.m0();
                    this.f8459g = true;
                    if (t02 > 0) {
                        this.f8456d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PurchasePlatform")) {
                    this.f8455c = (short) getnumericvalue(jVar.m0());
                    this.f8459g = true;
                    if (t02 > 0) {
                        this.f8456d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8459g) {
                    this.f8456d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8457e = (short) (this.f8457e + 1);
                if (this.f8456d == 0 || this.f8460h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8458f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8457e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPurchasesInformation_Purchaseplatform(short s10) {
        this.f8454b = (byte) 0;
        this.f8455c = s10;
    }

    public void setgxTv_SdtPurchasesInformation_Purchases(p pVar) {
        this.f8453a = (byte) 0;
        this.f8454b = (byte) 0;
        this.f8462j = pVar;
    }

    public void setgxTv_SdtPurchasesInformation_Purchases_SetNull() {
        this.f8453a = (byte) 1;
        this.f8462j = null;
    }

    public void setgxTv_SdtPurchasesInformation_Receipt(String str) {
        this.f8454b = (byte) 0;
        this.f8461i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PurchasesInformation";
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
        if (this.f8462j != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8462j.f0(kVar, "Purchases", str3, "Item", str3);
        }
        kVar.s("Receipt", this.f8461i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("PurchasePlatform", d0.trim(d0.str(this.f8455c, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtPurchasesInformation(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPurchasesInformation");
        this.f8462j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPurchasesInformation(u0 u0Var) {
        super(u0Var, "SdtPurchasesInformation");
        this.f8462j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f8462j;
        if (pVar != null) {
            AddObjectProperty("Purchases", pVar, false, false);
        }
        AddObjectProperty("Receipt", this.f8461i, false, false);
        AddObjectProperty("PurchasePlatform", Short.valueOf(this.f8455c), false, false);
    }
}
