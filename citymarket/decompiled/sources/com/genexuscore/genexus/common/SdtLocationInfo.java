package com.genexuscore.genexus.common;

import b2.d;
import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.s;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocationInfo extends c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f8020r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8021a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8022b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8023c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8024d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f8025e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f8026f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f8027g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8028h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8029i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8030j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8031k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f8032l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f8033m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f8034n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8035o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f8036p;

    /* renamed from: q, reason: collision with root package name */
    protected s f8037q;

    public SdtLocationInfo() {
        this(new u0(SdtLocationInfo.class));
    }

    public void entitytosdt(d dVar) {
        setgxTv_SdtLocationInfo_Location(new s(dVar.k(HttpHeaders.LOCATION)));
        setgxTv_SdtLocationInfo_Description(dVar.k("Description"));
        setgxTv_SdtLocationInfo_Time(d0.charToTimeREST(dVar.k("Time")));
        setgxTv_SdtLocationInfo_Precision(k.f(dVar.k("Precision")));
        setgxTv_SdtLocationInfo_Restrictedaccuracy(d0.boolval(dVar.k("RestrictedAccuracy")));
        setgxTv_SdtLocationInfo_Heading(k.f(dVar.k("Heading")));
        setgxTv_SdtLocationInfo_Speed(k.f(dVar.k("Speed")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8020r.get(str);
    }

    public String getgxTv_SdtLocationInfo_Description() {
        return this.f8028h;
    }

    public BigDecimal getgxTv_SdtLocationInfo_Heading() {
        return this.f8026f;
    }

    public s getgxTv_SdtLocationInfo_Location() {
        return this.f8037q;
    }

    public BigDecimal getgxTv_SdtLocationInfo_Precision() {
        return this.f8025e;
    }

    public boolean getgxTv_SdtLocationInfo_Restrictedaccuracy() {
        return this.f8034n;
    }

    public BigDecimal getgxTv_SdtLocationInfo_Speed() {
        return this.f8027g;
    }

    public Date getgxTv_SdtLocationInfo_Time() {
        return this.f8032l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8037q = new s();
        this.f8021a = (byte) 1;
        this.f8028h = "";
        this.f8032l = d0.resetTime(d0.nullDate());
        this.f8022b = (byte) 1;
        BigDecimal bigDecimal = k.f28513a;
        this.f8025e = bigDecimal;
        this.f8026f = bigDecimal;
        this.f8027g = bigDecimal;
        this.f8029i = "";
        this.f8030j = "";
        this.f8031k = "";
        this.f8033m = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8036p = false;
        this.f8029i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8024d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8029i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8023c = (short) 0;
                this.f8035o = false;
                if (d0.strcmp2(jVar.h0(), HttpHeaders.LOCATION)) {
                    this.f8037q = new s(jVar.m0());
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Description")) {
                    this.f8028h = jVar.m0();
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8032l = d0.resetTime(d0.nullDate());
                        this.f8022b = (byte) 1;
                    } else {
                        this.f8022b = (byte) 0;
                        this.f8032l = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Precision")) {
                    this.f8025e = k.f(jVar.m0());
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RestrictedAccuracy")) {
                    this.f8034n = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Heading")) {
                    this.f8026f = k.f(jVar.m0());
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Speed")) {
                    this.f8027g = k.f(jVar.m0());
                    this.f8035o = true;
                    if (t02 > 0) {
                        this.f8023c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8035o) {
                    this.f8023c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8024d = (short) (this.f8024d + 1);
                if (this.f8023c == 0 || this.f8036p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8029i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8024d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocationInfo_Description(String str) {
        this.f8021a = (byte) 0;
        this.f8028h = str;
    }

    public void setgxTv_SdtLocationInfo_Heading(BigDecimal bigDecimal) {
        this.f8021a = (byte) 0;
        this.f8026f = bigDecimal;
    }

    public void setgxTv_SdtLocationInfo_Location(s sVar) {
        this.f8021a = (byte) 0;
        this.f8037q = sVar;
    }

    public void setgxTv_SdtLocationInfo_Precision(BigDecimal bigDecimal) {
        this.f8021a = (byte) 0;
        this.f8025e = bigDecimal;
    }

    public void setgxTv_SdtLocationInfo_Restrictedaccuracy(boolean z10) {
        this.f8021a = (byte) 0;
        this.f8034n = z10;
    }

    public void setgxTv_SdtLocationInfo_Speed(BigDecimal bigDecimal) {
        this.f8021a = (byte) 0;
        this.f8027g = bigDecimal;
    }

    public void setgxTv_SdtLocationInfo_Time(Date date) {
        this.f8022b = (byte) 0;
        this.f8021a = (byte) 0;
        this.f8032l = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        r12.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x022a, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L24;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocationInfo";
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
        kVar.s(HttpHeaders.LOCATION, this.f8037q.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", this.f8028h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8032l) && this.f8022b == 1) {
            kVar.s("Time", "");
        } else {
            this.f8030j = "";
            this.f8031k = d0.trim(d0.str(d0.year(this.f8032l), 10, 0));
            this.f8030j += d0.substring("0000", 1, 4 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j += "-";
            this.f8031k = d0.trim(d0.str(d0.month(this.f8032l), 10, 0));
            this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j += "-";
            this.f8031k = d0.trim(d0.str(d0.day(this.f8032l), 10, 0));
            this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j += "T";
            this.f8031k = d0.trim(d0.str(d0.hour(this.f8032l), 10, 0));
            this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j += ":";
            this.f8031k = d0.trim(d0.str(d0.minute(this.f8032l), 10, 0));
            this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j += ":";
            this.f8031k = d0.trim(d0.str(d0.second(this.f8032l), 10, 0));
            String str3 = this.f8030j + d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
            this.f8030j = str3;
            kVar.s("Time", str3);
        }
        kVar.s("Precision", d0.trim(d0.strNoRound(this.f8025e, 8, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("RestrictedAccuracy", d0.booltostr(this.f8034n));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Heading", d0.trim(d0.strNoRound(this.f8026f, 6, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Speed", d0.trim(d0.strNoRound(this.f8027g, 8, 2)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtLocationInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocationInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocationInfo(u0 u0Var) {
        super(u0Var, "SdtLocationInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty(HttpHeaders.LOCATION, this.f8037q, false, false);
        AddObjectProperty("Description", this.f8028h, false, false);
        this.f8033m = this.f8032l;
        this.f8030j = "";
        this.f8031k = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8030j += d0.substring("0000", 1, 4 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j += "-";
        this.f8031k = d0.trim(d0.str(d0.month(this.f8033m), 10, 0));
        this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j += "-";
        this.f8031k = d0.trim(d0.str(d0.day(this.f8033m), 10, 0));
        this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j += "T";
        this.f8031k = d0.trim(d0.str(d0.hour(this.f8033m), 10, 0));
        this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j += ":";
        this.f8031k = d0.trim(d0.str(d0.minute(this.f8033m), 10, 0));
        this.f8030j += d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j += ":";
        this.f8031k = d0.trim(d0.str(d0.second(this.f8033m), 10, 0));
        String str = this.f8030j + d0.substring("00", 1, 2 - d0.len(this.f8031k)) + this.f8031k;
        this.f8030j = str;
        AddObjectProperty("Time", str, false, false);
        AddObjectProperty("Precision", this.f8025e, false, false);
        AddObjectProperty("RestrictedAccuracy", Boolean.valueOf(this.f8034n), false, false);
        AddObjectProperty("Heading", this.f8026f, false, false);
        AddObjectProperty("Speed", this.f8027g, false, false);
    }
}
