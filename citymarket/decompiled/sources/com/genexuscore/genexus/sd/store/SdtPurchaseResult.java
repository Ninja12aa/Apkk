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
public final class SdtPurchaseResult extends c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f8440l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8441a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8442b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8443c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8444d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8445e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8446f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8447g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8448h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8449i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8450j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8451k;

    public SdtPurchaseResult() {
        this(new u0(SdtPurchaseResult.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8440l.get(str);
    }

    public String getgxTv_SdtPurchaseResult_Productidentifier() {
        return this.f8451k;
    }

    public String getgxTv_SdtPurchaseResult_Purchaseid() {
        return this.f8450j;
    }

    public short getgxTv_SdtPurchaseResult_Purchaseplatform() {
        return this.f8442b;
    }

    public boolean getgxTv_SdtPurchaseResult_Success() {
        return this.f8446f;
    }

    public String getgxTv_SdtPurchaseResult_Transactiondata() {
        return this.f8449i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8448h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8441a = (byte) 1;
        this.f8450j = "";
        this.f8451k = "";
        this.f8449i = "";
        this.f8445e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8448h = false;
        this.f8445e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8444d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8445e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8443c = (short) 0;
                this.f8447g = false;
                if (d0.strcmp2(jVar.h0(), "Success")) {
                    this.f8446f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8447g = true;
                    if (t02 > 0) {
                        this.f8443c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PurchaseId")) {
                    this.f8450j = jVar.m0();
                    this.f8447g = true;
                    if (t02 > 0) {
                        this.f8443c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PurchasePlatform")) {
                    this.f8442b = (short) getnumericvalue(jVar.m0());
                    this.f8447g = true;
                    if (t02 > 0) {
                        this.f8443c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductIdentifier")) {
                    this.f8451k = jVar.m0();
                    this.f8447g = true;
                    if (t02 > 0) {
                        this.f8443c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TransactionData")) {
                    this.f8449i = jVar.m0();
                    this.f8447g = true;
                    if (t02 > 0) {
                        this.f8443c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8447g) {
                    this.f8443c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8444d = (short) (this.f8444d + 1);
                if (this.f8443c == 0 || this.f8448h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8445e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8444d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPurchaseResult_Productidentifier(String str) {
        this.f8441a = (byte) 0;
        this.f8451k = str;
    }

    public void setgxTv_SdtPurchaseResult_Purchaseid(String str) {
        this.f8441a = (byte) 0;
        this.f8450j = str;
    }

    public void setgxTv_SdtPurchaseResult_Purchaseplatform(short s10) {
        this.f8441a = (byte) 0;
        this.f8442b = s10;
    }

    public void setgxTv_SdtPurchaseResult_Success(boolean z10) {
        this.f8441a = (byte) 0;
        this.f8446f = z10;
    }

    public void setgxTv_SdtPurchaseResult_Transactiondata(String str) {
        this.f8441a = (byte) 0;
        this.f8449i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtPurchaseResult(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPurchaseResult");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "PurchaseResult";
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
        kVar.s("Success", d0.booltostr(this.f8446f));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("PurchaseId", this.f8450j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("PurchasePlatform", d0.trim(d0.str(this.f8442b, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ProductIdentifier", this.f8451k);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TransactionData", this.f8449i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtPurchaseResult(u0 u0Var) {
        super(u0Var, "SdtPurchaseResult");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Success", Boolean.valueOf(this.f8446f), false, false);
        AddObjectProperty("PurchaseId", this.f8450j, false, false);
        AddObjectProperty("PurchasePlatform", Short.valueOf(this.f8442b), false, false);
        AddObjectProperty("ProductIdentifier", this.f8451k, false, false);
        AddObjectProperty("TransactionData", this.f8449i, false, false);
    }
}
