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
public final class SdtStorePurchase_Subscription extends c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f8511n;

    /* renamed from: a, reason: collision with root package name */
    protected byte f8512a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8513b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8514c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8515d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8516e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8517f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8518g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8519h;

    /* renamed from: i, reason: collision with root package name */
    protected Date f8520i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f8521j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f8522k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f8523l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f8524m;

    static {
        HashMap hashMap = new HashMap();
        f8511n = hashMap;
        hashMap.put("expiration", "Expirationdate");
        f8511n.put("purchaseDate", "Firstpurchasedate");
    }

    public SdtStorePurchase_Subscription() {
        this(new u0(SdtStorePurchase_Subscription.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8511n.get(str);
    }

    public Date getgxTv_SdtStorePurchase_Subscription_Expirationdate() {
        return this.f8520i;
    }

    public Date getgxTv_SdtStorePurchase_Subscription_Firstpurchasedate() {
        return this.f8521j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8520i = d0.resetTime(d0.nullDate());
        this.f8512a = (byte) 1;
        this.f8513b = (byte) 1;
        this.f8521j = d0.resetTime(d0.nullDate());
        this.f8514c = (byte) 1;
        this.f8517f = "";
        this.f8518g = "";
        this.f8519h = "";
        this.f8522k = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        String str2;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f8524m = false;
        this.f8517f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8516e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8517f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8515d = r22;
                this.f8523l = r22;
                if (d0.strcmp2(jVar.h0(), "ExpirationDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        this.f8520i = d0.resetTime(d0.nullDate());
                        this.f8512a = (byte) 1;
                    } else {
                        this.f8512a = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        this.f8520i = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8523l = true;
                    if (s10 > 0) {
                        this.f8515d = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "FirstPurchaseDate")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f8521j = d0.resetTime(d0.nullDate());
                        this.f8514c = (byte) 1;
                    } else {
                        z10 = false;
                        this.f8514c = (byte) 0;
                        this.f8521j = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8523l = true;
                    if (t02 > 0) {
                        this.f8515d = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (!this.f8523l) {
                    this.f8515d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8516e = (short) (this.f8516e + 1);
                if (this.f8515d == 0 || this.f8524m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8517f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8516e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtStorePurchase_Subscription_Expirationdate(Date date) {
        this.f8512a = (byte) 0;
        this.f8513b = (byte) 0;
        this.f8520i = date;
    }

    public void setgxTv_SdtStorePurchase_Subscription_Firstpurchasedate(Date date) {
        this.f8514c = (byte) 0;
        this.f8513b = (byte) 0;
        this.f8521j = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtStorePurchase_Subscription(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtStorePurchase_Subscription");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4 = str2;
        String str5 = str;
        if (d0.strcmp("", str5) == 0) {
            str5 = "StorePurchase.Subscription";
        }
        kVar.y(str5);
        if (d0.strcmp(d0.left(str4, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str4);
        } else {
            str4 = d0.right(str4, d0.len(str2) - 10);
        }
        if (d0.dateCompare(d0.nullDate(), this.f8520i) && this.f8512a == 1) {
            kVar.s("ExpirationDate", "");
            if (d0.strcmp(str4, "GeneXus") != 0) {
                kVar.p("xmlns", "GeneXus");
            }
            str3 = "xmlns";
        } else {
            this.f8518g = "";
            this.f8519h = d0.trim(d0.str(d0.year(this.f8520i), 10, 0));
            this.f8518g += d0.substring("0000", 1, 4 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "-";
            this.f8519h = d0.trim(d0.str(d0.month(this.f8520i), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "-";
            this.f8519h = d0.trim(d0.str(d0.day(this.f8520i), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "T";
            this.f8519h = d0.trim(d0.str(d0.hour(this.f8520i), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += ":";
            this.f8519h = d0.trim(d0.str(d0.minute(this.f8520i), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += ":";
            this.f8519h = d0.trim(d0.str(d0.second(this.f8520i), 10, 0));
            String str6 = this.f8518g + d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g = str6;
            kVar.s("ExpirationDate", str6);
            if (d0.strcmp(str4, "GeneXus") != 0) {
                str3 = "xmlns";
                kVar.p(str3, "GeneXus");
            } else {
                str3 = "xmlns";
            }
        }
        if (d0.dateCompare(d0.nullDate(), this.f8521j) && this.f8514c == 1) {
            kVar.s("FirstPurchaseDate", "");
            if (d0.strcmp(str4, "GeneXus") != 0) {
                kVar.p(str3, "GeneXus");
            }
        } else {
            this.f8518g = "";
            String str7 = str3;
            this.f8519h = d0.trim(d0.str(d0.year(this.f8521j), 10, 0));
            this.f8518g += d0.substring("0000", 1, 4 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "-";
            this.f8519h = d0.trim(d0.str(d0.month(this.f8521j), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "-";
            this.f8519h = d0.trim(d0.str(d0.day(this.f8521j), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += "T";
            this.f8519h = d0.trim(d0.str(d0.hour(this.f8521j), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += ":";
            this.f8519h = d0.trim(d0.str(d0.minute(this.f8521j), 10, 0));
            this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g += ":";
            this.f8519h = d0.trim(d0.str(d0.second(this.f8521j), 10, 0));
            String str8 = this.f8518g + d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
            this.f8518g = str8;
            kVar.s("FirstPurchaseDate", str8);
            if (d0.strcmp(str4, "GeneXus") != 0) {
                kVar.p(str7, "GeneXus");
            }
        }
        kVar.t();
    }

    public SdtStorePurchase_Subscription(u0 u0Var) {
        super(u0Var, "SdtStorePurchase_Subscription");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        this.f8522k = this.f8520i;
        this.f8518g = "";
        this.f8519h = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f8518g += d0.substring("0000", 1, 4 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "-";
        this.f8519h = d0.trim(d0.str(d0.month(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "-";
        this.f8519h = d0.trim(d0.str(d0.day(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "T";
        this.f8519h = d0.trim(d0.str(d0.hour(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += ":";
        this.f8519h = d0.trim(d0.str(d0.minute(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += ":";
        this.f8519h = d0.trim(d0.str(d0.second(this.f8522k), 10, 0));
        String str = this.f8518g + d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g = str;
        AddObjectProperty("expiration", str, false, false);
        this.f8522k = this.f8521j;
        this.f8518g = "";
        this.f8519h = d0.trim(d0.str(d0.year(r0), 10, 0));
        this.f8518g += d0.substring("0000", 1, 4 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "-";
        this.f8519h = d0.trim(d0.str(d0.month(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "-";
        this.f8519h = d0.trim(d0.str(d0.day(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += "T";
        this.f8519h = d0.trim(d0.str(d0.hour(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += ":";
        this.f8519h = d0.trim(d0.str(d0.minute(this.f8522k), 10, 0));
        this.f8518g += d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g += ":";
        this.f8519h = d0.trim(d0.str(d0.second(this.f8522k), 10, 0));
        String str2 = this.f8518g + d0.substring("00", 1, 2 - d0.len(this.f8519h)) + this.f8519h;
        this.f8518g = str2;
        AddObjectProperty("purchaseDate", str2, false, false);
    }
}
