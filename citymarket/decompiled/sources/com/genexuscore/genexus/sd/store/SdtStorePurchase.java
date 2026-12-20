package com.genexuscore.genexus.sd.store;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtStorePurchase extends c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f8475t;

    /* renamed from: a, reason: collision with root package name */
    protected byte f8476a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8477b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8478c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f8479d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8480e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8481f;

    /* renamed from: g, reason: collision with root package name */
    protected short f8482g;

    /* renamed from: h, reason: collision with root package name */
    protected short f8483h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8484i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8485j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8486k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f8487l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f8488m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f8489n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8490o;

    /* renamed from: p, reason: collision with root package name */
    protected String f8491p;

    /* renamed from: q, reason: collision with root package name */
    protected String f8492q;

    /* renamed from: r, reason: collision with root package name */
    protected SdtStorePurchase_Subscription f8493r;

    /* renamed from: s, reason: collision with root package name */
    protected SdtStorePurchase_Advanced f8494s;

    static {
        HashMap hashMap = new HashMap();
        f8475t = hashMap;
        hashMap.put("purchaseId", "Purchaseid");
        f8475t.put("productId", "Productidentifier");
        f8475t.put("purchaseDate", "Purchasedate");
        f8475t.put("productType", "Producttype");
        f8475t.put("status", "Status");
        f8475t.put("subscription", "Subscription");
        f8475t.put("advanced", "Advanced");
    }

    public SdtStorePurchase() {
        this(new u0(SdtStorePurchase.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8475t.get(str);
    }

    public SdtStorePurchase_Advanced getgxTv_SdtStorePurchase_Advanced() {
        if (this.f8494s == null) {
            this.f8494s = new SdtStorePurchase_Advanced(this.remoteHandle, this.context);
        }
        this.f8479d = (byte) 0;
        this.f8476a = (byte) 0;
        return this.f8494s;
    }

    public boolean getgxTv_SdtStorePurchase_Advanced_IsNull() {
        return this.f8494s == null;
    }

    public byte getgxTv_SdtStorePurchase_Advanced_N() {
        return this.f8479d;
    }

    public String getgxTv_SdtStorePurchase_Productidentifier() {
        return this.f8492q;
    }

    public short getgxTv_SdtStorePurchase_Producttype() {
        return this.f8480e;
    }

    public Date getgxTv_SdtStorePurchase_Purchasedate() {
        return this.f8487l;
    }

    public String getgxTv_SdtStorePurchase_Purchaseid() {
        return this.f8491p;
    }

    public short getgxTv_SdtStorePurchase_Status() {
        return this.f8481f;
    }

    public SdtStorePurchase_Subscription getgxTv_SdtStorePurchase_Subscription() {
        if (this.f8493r == null) {
            this.f8493r = new SdtStorePurchase_Subscription(this.remoteHandle, this.context);
        }
        this.f8478c = (byte) 0;
        this.f8476a = (byte) 0;
        return this.f8493r;
    }

    public boolean getgxTv_SdtStorePurchase_Subscription_IsNull() {
        return this.f8493r == null;
    }

    public byte getgxTv_SdtStorePurchase_Subscription_N() {
        return this.f8478c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8490o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8491p = "";
        this.f8476a = (byte) 1;
        this.f8492q = "";
        this.f8487l = d0.resetTime(d0.nullDate());
        this.f8477b = (byte) 1;
        this.f8478c = (byte) 1;
        this.f8479d = (byte) 1;
        this.f8484i = "";
        this.f8485j = "";
        this.f8486k = "";
        this.f8488m = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8490o = false;
        this.f8484i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8483h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8484i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8482g = (short) 0;
                this.f8489n = false;
                if (d0.strcmp2(jVar.h0(), "PurchaseId")) {
                    this.f8491p = jVar.m0();
                    this.f8489n = true;
                    if (t02 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductIdentifier")) {
                    this.f8492q = jVar.m0();
                    this.f8489n = true;
                    if (t02 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PurchaseDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8487l = d0.resetTime(d0.nullDate());
                        this.f8477b = (byte) 1;
                    } else {
                        this.f8477b = (byte) 0;
                        this.f8487l = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8489n = true;
                    if (t02 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductType")) {
                    this.f8480e = (short) getnumericvalue(jVar.m0());
                    this.f8489n = true;
                    if (t02 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Status")) {
                    this.f8481f = (short) getnumericvalue(jVar.m0());
                    this.f8489n = true;
                    if (t02 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Subscription")) {
                    if (this.f8493r == null) {
                        this.f8493r = new SdtStorePurchase_Subscription(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8493r.readxml(jVar, "Subscription");
                    this.f8489n = true;
                    if (readxml > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Advanced")) {
                    if (this.f8494s == null) {
                        this.f8494s = new SdtStorePurchase_Advanced(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f8494s.readxml(jVar, "Advanced");
                    this.f8489n = true;
                    if (readxml2 > 0) {
                        this.f8482g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8489n) {
                    this.f8482g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8483h = (short) (this.f8483h + 1);
                if (this.f8482g == 0 || this.f8490o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8484i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8483h * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtStorePurchase_Advanced(SdtStorePurchase_Advanced sdtStorePurchase_Advanced) {
        this.f8479d = (byte) 0;
        this.f8476a = (byte) 0;
        this.f8494s = sdtStorePurchase_Advanced;
    }

    public void setgxTv_SdtStorePurchase_Advanced_SetNull() {
        this.f8479d = (byte) 1;
        this.f8494s = null;
    }

    public void setgxTv_SdtStorePurchase_Productidentifier(String str) {
        this.f8476a = (byte) 0;
        this.f8492q = str;
    }

    public void setgxTv_SdtStorePurchase_Producttype(short s10) {
        this.f8476a = (byte) 0;
        this.f8480e = s10;
    }

    public void setgxTv_SdtStorePurchase_Purchasedate(Date date) {
        this.f8477b = (byte) 0;
        this.f8476a = (byte) 0;
        this.f8487l = date;
    }

    public void setgxTv_SdtStorePurchase_Purchaseid(String str) {
        this.f8476a = (byte) 0;
        this.f8491p = str;
    }

    public void setgxTv_SdtStorePurchase_Status(short s10) {
        this.f8476a = (byte) 0;
        this.f8481f = s10;
    }

    public void setgxTv_SdtStorePurchase_Subscription(SdtStorePurchase_Subscription sdtStorePurchase_Subscription) {
        this.f8478c = (byte) 0;
        this.f8476a = (byte) 0;
        this.f8493r = sdtStorePurchase_Subscription;
    }

    public void setgxTv_SdtStorePurchase_Subscription_SetNull() {
        this.f8478c = (byte) 1;
        this.f8493r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        r12.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0226, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "StorePurchase";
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
        kVar.s("PurchaseId", this.f8491p);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ProductIdentifier", this.f8492q);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8487l) && this.f8477b == 1) {
            kVar.s("PurchaseDate", "");
        } else {
            this.f8485j = "";
            this.f8486k = d0.trim(d0.str(d0.year(this.f8487l), 10, 0));
            this.f8485j += d0.substring("0000", 1, 4 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j += "-";
            this.f8486k = d0.trim(d0.str(d0.month(this.f8487l), 10, 0));
            this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j += "-";
            this.f8486k = d0.trim(d0.str(d0.day(this.f8487l), 10, 0));
            this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j += "T";
            this.f8486k = d0.trim(d0.str(d0.hour(this.f8487l), 10, 0));
            this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j += ":";
            this.f8486k = d0.trim(d0.str(d0.minute(this.f8487l), 10, 0));
            this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j += ":";
            this.f8486k = d0.trim(d0.str(d0.second(this.f8487l), 10, 0));
            String str3 = this.f8485j + d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
            this.f8485j = str3;
            kVar.s("PurchaseDate", str3);
        }
        kVar.s("ProductType", d0.trim(d0.str(this.f8480e, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Status", d0.trim(d0.str(this.f8481f, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8493r != null) {
            this.f8493r.writexml(kVar, "Subscription", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        if (this.f8494s != null) {
            this.f8494s.writexml(kVar, "Advanced", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.t();
    }

    public SdtStorePurchase(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtStorePurchase");
        this.f8493r = null;
        this.f8494s = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtStorePurchase(u0 u0Var) {
        super(u0Var, "SdtStorePurchase");
        this.f8493r = null;
        this.f8494s = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("purchaseId", this.f8491p, false, false);
        AddObjectProperty("productId", this.f8492q, false, false);
        this.f8488m = this.f8487l;
        this.f8485j = "";
        this.f8486k = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8485j += d0.substring("0000", 1, 4 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j += "-";
        this.f8486k = d0.trim(d0.str(d0.month(this.f8488m), 10, 0));
        this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j += "-";
        this.f8486k = d0.trim(d0.str(d0.day(this.f8488m), 10, 0));
        this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j += "T";
        this.f8486k = d0.trim(d0.str(d0.hour(this.f8488m), 10, 0));
        this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j += ":";
        this.f8486k = d0.trim(d0.str(d0.minute(this.f8488m), 10, 0));
        this.f8485j += d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j += ":";
        this.f8486k = d0.trim(d0.str(d0.second(this.f8488m), 10, 0));
        String str = this.f8485j + d0.substring("00", 1, 2 - d0.len(this.f8486k)) + this.f8486k;
        this.f8485j = str;
        AddObjectProperty("purchaseDate", str, false, false);
        AddObjectProperty("productType", Short.valueOf(this.f8480e), false, false);
        AddObjectProperty("status", Short.valueOf(this.f8481f), false, false);
        Object obj = this.f8493r;
        if (obj != null) {
            AddObjectProperty("subscription", obj, false, false);
        }
        Object obj2 = this.f8494s;
        if (obj2 != null) {
            AddObjectProperty("advanced", obj2, false, false);
        }
    }
}
