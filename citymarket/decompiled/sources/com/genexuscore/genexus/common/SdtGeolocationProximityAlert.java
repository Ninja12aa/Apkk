package com.genexuscore.genexus.common;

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
public final class SdtGeolocationProximityAlert extends c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f8003q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8004a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8005b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8006c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8007d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8008e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8009f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8010g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8011h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8012i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8013j;

    /* renamed from: k, reason: collision with root package name */
    protected String f8014k;

    /* renamed from: l, reason: collision with root package name */
    protected String f8015l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f8016m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f8017n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8018o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f8019p;

    public SdtGeolocationProximityAlert() {
        this(new u0(SdtGeolocationProximityAlert.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8003q.get(str);
    }

    public String getgxTv_SdtGeolocationProximityAlert_Actionname() {
        return this.f8012i;
    }

    public String getgxTv_SdtGeolocationProximityAlert_Description() {
        return this.f8010g;
    }

    public Date getgxTv_SdtGeolocationProximityAlert_Expirationtime() {
        return this.f8016m;
    }

    public String getgxTv_SdtGeolocationProximityAlert_Geolocation() {
        return this.f8011h;
    }

    public String getgxTv_SdtGeolocationProximityAlert_Name() {
        return this.f8009f;
    }

    public short getgxTv_SdtGeolocationProximityAlert_Radius() {
        return this.f8006c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8019p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8009f = "";
        this.f8004a = (byte) 1;
        this.f8010g = "";
        this.f8011h = "";
        this.f8016m = d0.resetTime(d0.nullDate());
        this.f8005b = (byte) 1;
        this.f8012i = "";
        this.f8013j = "";
        this.f8014k = "";
        this.f8015l = "";
        this.f8017n = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8019p = false;
        this.f8013j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8008e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8013j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8007d = (short) 0;
                this.f8018o = false;
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f8009f = jVar.m0();
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Description")) {
                    this.f8010g = jVar.m0();
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "GeoLocation")) {
                    this.f8011h = jVar.m0();
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Radius")) {
                    this.f8006c = (short) getnumericvalue(jVar.m0());
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ExpirationTime")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8016m = d0.resetTime(d0.nullDate());
                        this.f8005b = (byte) 1;
                    } else {
                        this.f8005b = (byte) 0;
                        this.f8016m = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ActionName")) {
                    this.f8012i = jVar.m0();
                    this.f8018o = true;
                    if (t02 > 0) {
                        this.f8007d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8018o) {
                    this.f8007d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8008e = (short) (this.f8008e + 1);
                if (this.f8007d == 0 || this.f8019p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8013j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8008e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Actionname(String str) {
        this.f8004a = (byte) 0;
        this.f8012i = str;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Description(String str) {
        this.f8004a = (byte) 0;
        this.f8010g = str;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Expirationtime(Date date) {
        this.f8005b = (byte) 0;
        this.f8004a = (byte) 0;
        this.f8016m = date;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Geolocation(String str) {
        this.f8004a = (byte) 0;
        this.f8011h = str;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Name(String str) {
        this.f8004a = (byte) 0;
        this.f8009f = str;
    }

    public void setgxTv_SdtGeolocationProximityAlert_Radius(short s10) {
        this.f8004a = (byte) 0;
        this.f8006c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
    
        r11.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x024e, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L30;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GeolocationProximityAlert";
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
        kVar.s("Name", this.f8009f);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Description", this.f8010g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("GeoLocation", this.f8011h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Radius", d0.trim(d0.str(this.f8006c, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8016m) && this.f8005b == 1) {
            kVar.s("ExpirationTime", "");
        } else {
            this.f8014k = "";
            this.f8015l = d0.trim(d0.str(d0.year(this.f8016m), 10, 0));
            this.f8014k += d0.substring("0000", 1, 4 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k += "-";
            this.f8015l = d0.trim(d0.str(d0.month(this.f8016m), 10, 0));
            this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k += "-";
            this.f8015l = d0.trim(d0.str(d0.day(this.f8016m), 10, 0));
            this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k += "T";
            this.f8015l = d0.trim(d0.str(d0.hour(this.f8016m), 10, 0));
            this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k += ":";
            this.f8015l = d0.trim(d0.str(d0.minute(this.f8016m), 10, 0));
            this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k += ":";
            this.f8015l = d0.trim(d0.str(d0.second(this.f8016m), 10, 0));
            String str3 = this.f8014k + d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
            this.f8014k = str3;
            kVar.s("ExpirationTime", str3);
        }
        kVar.s("ActionName", this.f8012i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtGeolocationProximityAlert(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGeolocationProximityAlert");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGeolocationProximityAlert(u0 u0Var) {
        super(u0Var, "SdtGeolocationProximityAlert");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Name", this.f8009f, false, false);
        AddObjectProperty("Description", this.f8010g, false, false);
        AddObjectProperty("GeoLocation", this.f8011h, false, false);
        AddObjectProperty("Radius", Short.valueOf(this.f8006c), false, false);
        this.f8017n = this.f8016m;
        this.f8014k = "";
        this.f8015l = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8014k += d0.substring("0000", 1, 4 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k += "-";
        this.f8015l = d0.trim(d0.str(d0.month(this.f8017n), 10, 0));
        this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k += "-";
        this.f8015l = d0.trim(d0.str(d0.day(this.f8017n), 10, 0));
        this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k += "T";
        this.f8015l = d0.trim(d0.str(d0.hour(this.f8017n), 10, 0));
        this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k += ":";
        this.f8015l = d0.trim(d0.str(d0.minute(this.f8017n), 10, 0));
        this.f8014k += d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k += ":";
        this.f8015l = d0.trim(d0.str(d0.second(this.f8017n), 10, 0));
        String str = this.f8014k + d0.substring("00", 1, 2 - d0.len(this.f8015l)) + this.f8015l;
        this.f8014k = str;
        AddObjectProperty("ExpirationTime", str, false, false);
        AddObjectProperty("ActionName", this.f8012i, false, false);
    }
}
