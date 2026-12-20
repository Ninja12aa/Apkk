package com.genexuscore.genexus.common;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtGeolocationInfo extends c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f7975r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f7976a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f7977b;

    /* renamed from: c, reason: collision with root package name */
    protected short f7978c;

    /* renamed from: d, reason: collision with root package name */
    protected short f7979d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f7980e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f7981f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f7982g;

    /* renamed from: h, reason: collision with root package name */
    protected String f7983h;

    /* renamed from: i, reason: collision with root package name */
    protected String f7984i;

    /* renamed from: j, reason: collision with root package name */
    protected String f7985j;

    /* renamed from: k, reason: collision with root package name */
    protected String f7986k;

    /* renamed from: l, reason: collision with root package name */
    protected String f7987l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f7988m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f7989n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f7990o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f7991p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f7992q;

    public SdtGeolocationInfo() {
        this(new u0(SdtGeolocationInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7975r.get(str);
    }

    public String getgxTv_SdtGeolocationInfo_Description() {
        return this.f7984i;
    }

    public BigDecimal getgxTv_SdtGeolocationInfo_Heading() {
        return this.f7981f;
    }

    public String getgxTv_SdtGeolocationInfo_Location() {
        return this.f7983h;
    }

    public BigDecimal getgxTv_SdtGeolocationInfo_Precision() {
        return this.f7980e;
    }

    public boolean getgxTv_SdtGeolocationInfo_Restrictedaccuracy() {
        return this.f7990o;
    }

    public BigDecimal getgxTv_SdtGeolocationInfo_Speed() {
        return this.f7982g;
    }

    public Date getgxTv_SdtGeolocationInfo_Time() {
        return this.f7988m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7983h = "";
        this.f7976a = (byte) 1;
        this.f7984i = "";
        this.f7988m = d0.resetTime(d0.nullDate());
        this.f7977b = (byte) 1;
        BigDecimal bigDecimal = k.f28513a;
        this.f7980e = bigDecimal;
        this.f7981f = bigDecimal;
        this.f7982g = bigDecimal;
        this.f7985j = "";
        this.f7986k = "";
        this.f7987l = "";
        this.f7989n = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f7992q = false;
        this.f7985j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7979d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7985j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7978c = (short) 0;
                this.f7991p = false;
                if (d0.strcmp2(jVar.h0(), HttpHeaders.LOCATION)) {
                    this.f7983h = jVar.m0();
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Description")) {
                    this.f7984i = jVar.m0();
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f7988m = d0.resetTime(d0.nullDate());
                        this.f7977b = (byte) 1;
                    } else {
                        this.f7977b = (byte) 0;
                        this.f7988m = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Precision")) {
                    this.f7980e = k.f(jVar.m0());
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RestrictedAccuracy")) {
                    this.f7990o = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Heading")) {
                    this.f7981f = k.f(jVar.m0());
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Speed")) {
                    this.f7982g = k.f(jVar.m0());
                    this.f7991p = true;
                    if (t02 > 0) {
                        this.f7978c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f7991p) {
                    this.f7978c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7979d = (short) (this.f7979d + 1);
                if (this.f7978c == 0 || this.f7992q) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7985j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7979d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtGeolocationInfo_Description(String str) {
        this.f7976a = (byte) 0;
        this.f7984i = str;
    }

    public void setgxTv_SdtGeolocationInfo_Heading(BigDecimal bigDecimal) {
        this.f7976a = (byte) 0;
        this.f7981f = bigDecimal;
    }

    public void setgxTv_SdtGeolocationInfo_Location(String str) {
        this.f7976a = (byte) 0;
        this.f7983h = str;
    }

    public void setgxTv_SdtGeolocationInfo_Precision(BigDecimal bigDecimal) {
        this.f7976a = (byte) 0;
        this.f7980e = bigDecimal;
    }

    public void setgxTv_SdtGeolocationInfo_Restrictedaccuracy(boolean z10) {
        this.f7976a = (byte) 0;
        this.f7990o = z10;
    }

    public void setgxTv_SdtGeolocationInfo_Speed(BigDecimal bigDecimal) {
        this.f7976a = (byte) 0;
        this.f7982g = bigDecimal;
    }

    public void setgxTv_SdtGeolocationInfo_Time(Date date) {
        this.f7977b = (byte) 0;
        this.f7976a = (byte) 0;
        this.f7988m = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        r12.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0226, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GeolocationInfo";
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
        kVar.s(HttpHeaders.LOCATION, this.f7983h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", this.f7984i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f7988m) && this.f7977b == 1) {
            kVar.s("Time", "");
        } else {
            this.f7986k = "";
            this.f7987l = d0.trim(d0.str(d0.year(this.f7988m), 10, 0));
            this.f7986k += d0.substring("0000", 1, 4 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k += "-";
            this.f7987l = d0.trim(d0.str(d0.month(this.f7988m), 10, 0));
            this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k += "-";
            this.f7987l = d0.trim(d0.str(d0.day(this.f7988m), 10, 0));
            this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k += "T";
            this.f7987l = d0.trim(d0.str(d0.hour(this.f7988m), 10, 0));
            this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k += ":";
            this.f7987l = d0.trim(d0.str(d0.minute(this.f7988m), 10, 0));
            this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k += ":";
            this.f7987l = d0.trim(d0.str(d0.second(this.f7988m), 10, 0));
            String str3 = this.f7986k + d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
            this.f7986k = str3;
            kVar.s("Time", str3);
        }
        kVar.s("Precision", d0.trim(d0.strNoRound(this.f7980e, 8, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("RestrictedAccuracy", d0.booltostr(this.f7990o));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Heading", d0.trim(d0.strNoRound(this.f7981f, 6, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Speed", d0.trim(d0.strNoRound(this.f7982g, 8, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtGeolocationInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGeolocationInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGeolocationInfo(u0 u0Var) {
        super(u0Var, "SdtGeolocationInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(HttpHeaders.LOCATION, this.f7983h, false, false);
        AddObjectProperty("Description", this.f7984i, false, false);
        this.f7989n = this.f7988m;
        this.f7986k = "";
        this.f7987l = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f7986k += d0.substring("0000", 1, 4 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k += "-";
        this.f7987l = d0.trim(d0.str(d0.month(this.f7989n), 10, 0));
        this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k += "-";
        this.f7987l = d0.trim(d0.str(d0.day(this.f7989n), 10, 0));
        this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k += "T";
        this.f7987l = d0.trim(d0.str(d0.hour(this.f7989n), 10, 0));
        this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k += ":";
        this.f7987l = d0.trim(d0.str(d0.minute(this.f7989n), 10, 0));
        this.f7986k += d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k += ":";
        this.f7987l = d0.trim(d0.str(d0.second(this.f7989n), 10, 0));
        String str = this.f7986k + d0.substring("00", 1, 2 - d0.len(this.f7987l)) + this.f7987l;
        this.f7986k = str;
        AddObjectProperty("Time", str, false, false);
        AddObjectProperty("Precision", this.f7980e, false, false);
        AddObjectProperty("RestrictedAccuracy", Boolean.valueOf(this.f7990o), false, false);
        AddObjectProperty("Heading", this.f7981f, false, false);
        AddObjectProperty("Speed", this.f7982g, false, false);
    }
}
