package com.genexuscore.genexus.common;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.s;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocationProximityAlert extends c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f8048q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8049a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8050b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8051c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8052d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8053e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8054f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8055g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8056h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8057i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8058j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8059k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f8060l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f8061m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f8062n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8063o;

    /* renamed from: p, reason: collision with root package name */
    protected s f8064p;

    public SdtLocationProximityAlert() {
        this(new u0(SdtLocationProximityAlert.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8048q.get(str);
    }

    public String getgxTv_SdtLocationProximityAlert_Actionname() {
        return this.f8056h;
    }

    public String getgxTv_SdtLocationProximityAlert_Description() {
        return this.f8055g;
    }

    public Date getgxTv_SdtLocationProximityAlert_Expirationtime() {
        return this.f8060l;
    }

    public s getgxTv_SdtLocationProximityAlert_Geolocation() {
        return this.f8064p;
    }

    public String getgxTv_SdtLocationProximityAlert_Name() {
        return this.f8054f;
    }

    public short getgxTv_SdtLocationProximityAlert_Radius() {
        return this.f8051c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8063o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8054f = "";
        this.f8049a = (byte) 1;
        this.f8055g = "";
        this.f8064p = new s();
        this.f8060l = d0.resetTime(d0.nullDate());
        this.f8050b = (byte) 1;
        this.f8056h = "";
        this.f8057i = "";
        this.f8058j = "";
        this.f8059k = "";
        this.f8061m = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8063o = false;
        this.f8057i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8053e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8057i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8052d = (short) 0;
                this.f8062n = false;
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f8054f = jVar.m0();
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Description")) {
                    this.f8055g = jVar.m0();
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "GeoLocation")) {
                    this.f8064p = new s(jVar.m0());
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Radius")) {
                    this.f8051c = (short) getnumericvalue(jVar.m0());
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExpirationTime")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8060l = d0.resetTime(d0.nullDate());
                        this.f8050b = (byte) 1;
                    } else {
                        this.f8050b = (byte) 0;
                        this.f8060l = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ActionName")) {
                    this.f8056h = jVar.m0();
                    this.f8062n = true;
                    if (t02 > 0) {
                        this.f8052d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8062n) {
                    this.f8052d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8053e = (short) (this.f8053e + 1);
                if (this.f8052d == 0 || this.f8063o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8057i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8053e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocationProximityAlert_Actionname(String str) {
        this.f8049a = (byte) 0;
        this.f8056h = str;
    }

    public void setgxTv_SdtLocationProximityAlert_Description(String str) {
        this.f8049a = (byte) 0;
        this.f8055g = str;
    }

    public void setgxTv_SdtLocationProximityAlert_Expirationtime(Date date) {
        this.f8050b = (byte) 0;
        this.f8049a = (byte) 0;
        this.f8060l = date;
    }

    public void setgxTv_SdtLocationProximityAlert_Geolocation(s sVar) {
        this.f8049a = (byte) 0;
        this.f8064p = sVar;
    }

    public void setgxTv_SdtLocationProximityAlert_Name(String str) {
        this.f8049a = (byte) 0;
        this.f8054f = str;
    }

    public void setgxTv_SdtLocationProximityAlert_Radius(short s10) {
        this.f8049a = (byte) 0;
        this.f8051c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009c, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        r11.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0252, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L30;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocationProximityAlert";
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
        kVar.s("Name", this.f8054f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", this.f8055g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("GeoLocation", this.f8064p.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Radius", d0.trim(d0.str(this.f8051c, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8060l) && this.f8050b == 1) {
            kVar.s("ExpirationTime", "");
        } else {
            this.f8058j = "";
            this.f8059k = d0.trim(d0.str(d0.year(this.f8060l), 10, 0));
            this.f8058j += d0.substring("0000", 1, 4 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j += "-";
            this.f8059k = d0.trim(d0.str(d0.month(this.f8060l), 10, 0));
            this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j += "-";
            this.f8059k = d0.trim(d0.str(d0.day(this.f8060l), 10, 0));
            this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j += "T";
            this.f8059k = d0.trim(d0.str(d0.hour(this.f8060l), 10, 0));
            this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j += ":";
            this.f8059k = d0.trim(d0.str(d0.minute(this.f8060l), 10, 0));
            this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j += ":";
            this.f8059k = d0.trim(d0.str(d0.second(this.f8060l), 10, 0));
            String str3 = this.f8058j + d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
            this.f8058j = str3;
            kVar.s("ExpirationTime", str3);
        }
        kVar.s("ActionName", this.f8056h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtLocationProximityAlert(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocationProximityAlert");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocationProximityAlert(u0 u0Var) {
        super(u0Var, "SdtLocationProximityAlert");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Name", this.f8054f, false, false);
        AddObjectProperty("Description", this.f8055g, false, false);
        AddObjectProperty("GeoLocation", this.f8064p, false, false);
        AddObjectProperty("Radius", Short.valueOf(this.f8051c), false, false);
        this.f8061m = this.f8060l;
        this.f8058j = "";
        this.f8059k = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8058j += d0.substring("0000", 1, 4 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j += "-";
        this.f8059k = d0.trim(d0.str(d0.month(this.f8061m), 10, 0));
        this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j += "-";
        this.f8059k = d0.trim(d0.str(d0.day(this.f8061m), 10, 0));
        this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j += "T";
        this.f8059k = d0.trim(d0.str(d0.hour(this.f8061m), 10, 0));
        this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j += ":";
        this.f8059k = d0.trim(d0.str(d0.minute(this.f8061m), 10, 0));
        this.f8058j += d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j += ":";
        this.f8059k = d0.trim(d0.str(d0.second(this.f8061m), 10, 0));
        String str = this.f8058j + d0.substring("00", 1, 2 - d0.len(this.f8059k)) + this.f8059k;
        this.f8058j = str;
        AddObjectProperty("ExpirationTime", str, false, false);
        AddObjectProperty("ActionName", this.f8056h, false, false);
    }
}
