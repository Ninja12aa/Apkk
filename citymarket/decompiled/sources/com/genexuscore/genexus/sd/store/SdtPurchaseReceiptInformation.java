package com.genexuscore.genexus.sd.store;

import com.genexus.android.websockets.WebSocketClient;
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
public final class SdtPurchaseReceiptInformation extends c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f8420t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8421a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8422b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8423c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8424d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8425e;

    /* renamed from: f, reason: collision with root package name */
    protected int f8426f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8427g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8428h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8429i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f8430j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f8431k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f8432l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f8433m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f8434n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8435o;

    /* renamed from: p, reason: collision with root package name */
    protected String f8436p;

    /* renamed from: q, reason: collision with root package name */
    protected String f8437q;

    /* renamed from: r, reason: collision with root package name */
    protected String f8438r;

    /* renamed from: s, reason: collision with root package name */
    protected String f8439s;

    public SdtPurchaseReceiptInformation() {
        this(new u0(SdtPurchaseReceiptInformation.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8420t.get(str);
    }

    public String getgxTv_SdtPurchaseReceiptInformation_Applicationitemsid() {
        return this.f8439s;
    }

    public Date getgxTv_SdtPurchaseReceiptInformation_Originalpurchasedate() {
        return this.f8431k;
    }

    public String getgxTv_SdtPurchaseReceiptInformation_Originaltransactionid() {
        return this.f8438r;
    }

    public String getgxTv_SdtPurchaseReceiptInformation_Productid() {
        return this.f8436p;
    }

    public Date getgxTv_SdtPurchaseReceiptInformation_Purchasedate() {
        return this.f8430j;
    }

    public int getgxTv_SdtPurchaseReceiptInformation_Quantity() {
        return this.f8426f;
    }

    public String getgxTv_SdtPurchaseReceiptInformation_Transactionid() {
        return this.f8437q;
    }

    public boolean getgxTv_SdtPurchaseReceiptInformation_Valid() {
        return this.f8433m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8435o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8421a = (byte) 1;
        this.f8436p = "";
        this.f8437q = "";
        this.f8430j = d0.resetTime(d0.nullDate());
        this.f8422b = (byte) 1;
        this.f8438r = "";
        this.f8431k = d0.resetTime(d0.nullDate());
        this.f8423c = (byte) 1;
        this.f8439s = "";
        this.f8427g = "";
        this.f8428h = "";
        this.f8429i = "";
        this.f8432l = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        String str2;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f8435o = false;
        this.f8427g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8425e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8427g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8424d = r22;
                this.f8434n = r22;
                if (d0.strcmp2(jVar.h0(), "Valid")) {
                    this.f8433m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Quantity")) {
                    this.f8426f = (int) getnumericvalue(jVar.m0());
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ProductId")) {
                    this.f8436p = jVar.m0();
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TransactionId")) {
                    this.f8437q = jVar.m0();
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PurchaseDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        this.f8430j = d0.resetTime(d0.nullDate());
                        this.f8422b = (byte) 1;
                    } else {
                        this.f8422b = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        this.f8430j = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8434n = true;
                    if (s10 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "OriginalTransactionId")) {
                    this.f8438r = jVar.m0();
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OriginalPurchaseDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f8431k = d0.resetTime(d0.nullDate());
                        this.f8423c = (byte) 1;
                    } else {
                        z10 = false;
                        this.f8423c = (byte) 0;
                        this.f8431k = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (d0.strcmp2(jVar.h0(), "ApplicationItemsId")) {
                    this.f8439s = jVar.m0();
                    this.f8434n = true;
                    if (t02 > 0) {
                        this.f8424d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8434n) {
                    this.f8424d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8425e = (short) (this.f8425e + 1);
                if (this.f8424d == 0 || this.f8435o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8427g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8425e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Applicationitemsid(String str) {
        this.f8421a = (byte) 0;
        this.f8439s = str;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Originalpurchasedate(Date date) {
        this.f8423c = (byte) 0;
        this.f8421a = (byte) 0;
        this.f8431k = date;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Originaltransactionid(String str) {
        this.f8421a = (byte) 0;
        this.f8438r = str;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Productid(String str) {
        this.f8421a = (byte) 0;
        this.f8436p = str;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Purchasedate(Date date) {
        this.f8422b = (byte) 0;
        this.f8421a = (byte) 0;
        this.f8430j = date;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Quantity(int i10) {
        this.f8421a = (byte) 0;
        this.f8426f = i10;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Transactionid(String str) {
        this.f8421a = (byte) 0;
        this.f8437q = str;
    }

    public void setgxTv_SdtPurchaseReceiptInformation_Valid(boolean z10) {
        this.f8421a = (byte) 0;
        this.f8433m = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00af, code lost:
    
        if (h2.d0.strcmp(r4, "GeneXus") != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
    
        r17.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x028d, code lost:
    
        if (h2.d0.strcmp(r4, "GeneXus") != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x028f, code lost:
    
        r17.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x043e, code lost:
    
        if (h2.d0.strcmp(r4, "GeneXus") != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0260, code lost:
    
        if (h2.d0.strcmp(r4, "GeneXus") != 0) goto L30;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3 = str;
        if (d0.strcmp("", str3) == 0) {
            str3 = "PurchaseReceiptInformation";
        }
        String str4 = str2;
        if (d0.strcmp("", str4) == 0) {
            str4 = "GeneXus";
        }
        kVar.y(str3);
        if (d0.strcmp(d0.left(str4, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str4);
        } else {
            str4 = d0.right(str4, d0.len(str4) - 10);
        }
        kVar.s("Valid", d0.booltostr(this.f8433m));
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Quantity", d0.trim(d0.str(this.f8426f, 8, 0)));
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ProductId", this.f8436p);
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TransactionId", this.f8437q);
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8430j) && this.f8422b == 1) {
            kVar.s("PurchaseDate", "");
        } else {
            this.f8428h = "";
            String str5 = str4;
            this.f8429i = d0.trim(d0.str(d0.year(this.f8430j), 10, 0));
            this.f8428h += d0.substring("0000", 1, 4 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "-";
            this.f8429i = d0.trim(d0.str(d0.month(this.f8430j), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "-";
            this.f8429i = d0.trim(d0.str(d0.day(this.f8430j), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "T";
            this.f8429i = d0.trim(d0.str(d0.hour(this.f8430j), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += ":";
            this.f8429i = d0.trim(d0.str(d0.minute(this.f8430j), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += ":";
            this.f8429i = d0.trim(d0.str(d0.second(this.f8430j), 10, 0));
            String str6 = this.f8428h + d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h = str6;
            kVar.s("PurchaseDate", str6);
            str4 = str5;
        }
        kVar.s("OriginalTransactionId", this.f8438r);
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8431k) && this.f8423c == 1) {
            kVar.s("OriginalPurchaseDate", "");
        } else {
            this.f8428h = "";
            this.f8429i = d0.trim(d0.str(d0.year(this.f8431k), 10, 0));
            this.f8428h += d0.substring("0000", 1, 4 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "-";
            this.f8429i = d0.trim(d0.str(d0.month(this.f8431k), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "-";
            this.f8429i = d0.trim(d0.str(d0.day(this.f8431k), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += "T";
            this.f8429i = d0.trim(d0.str(d0.hour(this.f8431k), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += ":";
            this.f8429i = d0.trim(d0.str(d0.minute(this.f8431k), 10, 0));
            this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h += ":";
            this.f8429i = d0.trim(d0.str(d0.second(this.f8431k), 10, 0));
            String str7 = this.f8428h + d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
            this.f8428h = str7;
            kVar.s("OriginalPurchaseDate", str7);
            str4 = str4;
        }
        kVar.s("ApplicationItemsId", this.f8439s);
        if (d0.strcmp(str4, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtPurchaseReceiptInformation(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtPurchaseReceiptInformation");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtPurchaseReceiptInformation(u0 u0Var) {
        super(u0Var, "SdtPurchaseReceiptInformation");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Valid", Boolean.valueOf(this.f8433m), false, false);
        AddObjectProperty("Quantity", Integer.valueOf(this.f8426f), false, false);
        AddObjectProperty("ProductId", this.f8436p, false, false);
        AddObjectProperty("TransactionId", this.f8437q, false, false);
        this.f8432l = this.f8430j;
        this.f8428h = "";
        this.f8429i = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f8428h += d0.substring("0000", 1, 4 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "-";
        this.f8429i = d0.trim(d0.str(d0.month(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "-";
        this.f8429i = d0.trim(d0.str(d0.day(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "T";
        this.f8429i = d0.trim(d0.str(d0.hour(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += ":";
        this.f8429i = d0.trim(d0.str(d0.minute(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += ":";
        this.f8429i = d0.trim(d0.str(d0.second(this.f8432l), 10, 0));
        String str = this.f8428h + d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h = str;
        AddObjectProperty("PurchaseDate", str, false, false);
        AddObjectProperty("OriginalTransactionId", this.f8438r, false, false);
        this.f8432l = this.f8431k;
        this.f8428h = "";
        this.f8429i = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f8428h += d0.substring("0000", 1, 4 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "-";
        this.f8429i = d0.trim(d0.str(d0.month(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "-";
        this.f8429i = d0.trim(d0.str(d0.day(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += "T";
        this.f8429i = d0.trim(d0.str(d0.hour(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += ":";
        this.f8429i = d0.trim(d0.str(d0.minute(this.f8432l), 10, 0));
        this.f8428h += d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h += ":";
        this.f8429i = d0.trim(d0.str(d0.second(this.f8432l), 10, 0));
        String str2 = this.f8428h + d0.substring("00", 1, 2 - d0.len(this.f8429i)) + this.f8429i;
        this.f8428h = str2;
        AddObjectProperty("OriginalPurchaseDate", str2, false, false);
        AddObjectProperty("ApplicationItemsId", this.f8439s, false, false);
    }
}
