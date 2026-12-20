package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTrespuesta extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f14612x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14613a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14614b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14615c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14616d;

    /* renamed from: e, reason: collision with root package name */
    protected String f14617e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14618f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14619g;

    /* renamed from: h, reason: collision with root package name */
    protected Date f14620h;

    /* renamed from: i, reason: collision with root package name */
    protected Date f14621i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14622j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14623k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14624l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f14625m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14626n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14627o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14628p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14629q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14630r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14631s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14632t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14633u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14634v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14635w;

    public SdtSDTrespuesta() {
        this(new u0(SdtSDTrespuesta.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14612x.get(str);
    }

    public boolean getgxTv_SdtSDTrespuesta_Allows_charges() {
        return this.f14622j;
    }

    public boolean getgxTv_SdtSDTrespuesta_Allows_payouts() {
        return this.f14623k;
    }

    public String getgxTv_SdtSDTrespuesta_Bank_code() {
        return this.f14635w;
    }

    public String getgxTv_SdtSDTrespuesta_Bank_name() {
        return this.f14633u;
    }

    public String getgxTv_SdtSDTrespuesta_Brand() {
        return this.f14628p;
    }

    public String getgxTv_SdtSDTrespuesta_Card_number() {
        return this.f14629q;
    }

    public Date getgxTv_SdtSDTrespuesta_Creation_date() {
        return this.f14620h;
    }

    public String getgxTv_SdtSDTrespuesta_Customer_id() {
        return this.f14634v;
    }

    public String getgxTv_SdtSDTrespuesta_Expiration_month() {
        return this.f14632t;
    }

    public String getgxTv_SdtSDTrespuesta_Expiration_year() {
        return this.f14631s;
    }

    public String getgxTv_SdtSDTrespuesta_Holder_name() {
        return this.f14630r;
    }

    public String getgxTv_SdtSDTrespuesta_Id() {
        return this.f14626n;
    }

    public String getgxTv_SdtSDTrespuesta_Type() {
        return this.f14627o;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14626n = "";
        this.f14613a = (byte) 1;
        this.f14627o = "";
        this.f14628p = "";
        this.f14629q = "";
        this.f14630r = "";
        this.f14631s = "";
        this.f14632t = "";
        this.f14620h = d0.resetTime(d0.nullDate());
        this.f14614b = (byte) 1;
        this.f14633u = "";
        this.f14634v = "";
        this.f14635w = "";
        this.f14617e = "";
        this.f14618f = "";
        this.f14619g = "";
        this.f14621i = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14625m = false;
        this.f14617e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14616d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14617e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14615c = (short) 0;
                this.f14624l = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f14626n = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "type")) {
                    this.f14627o = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "brand")) {
                    this.f14628p = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "card_number")) {
                    this.f14629q = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "holder_name")) {
                    this.f14630r = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expiration_year")) {
                    this.f14631s = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "expiration_month")) {
                    this.f14632t = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "allows_charges")) {
                    this.f14622j = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "allows_payouts")) {
                    this.f14623k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "creation_date")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f14620h = d0.resetTime(d0.nullDate());
                        this.f14614b = (byte) 1;
                    } else {
                        this.f14614b = (byte) 0;
                        this.f14620h = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "bank_name")) {
                    this.f14633u = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "customer_id")) {
                    this.f14634v = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "bank_code")) {
                    this.f14635w = jVar.m0();
                    this.f14624l = true;
                    if (t02 > 0) {
                        this.f14615c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14624l) {
                    this.f14615c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14616d = (short) (this.f14616d + 1);
                if (this.f14615c == 0 || this.f14625m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14617e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14616d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTrespuesta_Allows_charges(boolean z10) {
        this.f14613a = (byte) 0;
        this.f14622j = z10;
    }

    public void setgxTv_SdtSDTrespuesta_Allows_payouts(boolean z10) {
        this.f14613a = (byte) 0;
        this.f14623k = z10;
    }

    public void setgxTv_SdtSDTrespuesta_Bank_code(String str) {
        this.f14613a = (byte) 0;
        this.f14635w = str;
    }

    public void setgxTv_SdtSDTrespuesta_Bank_name(String str) {
        this.f14613a = (byte) 0;
        this.f14633u = str;
    }

    public void setgxTv_SdtSDTrespuesta_Brand(String str) {
        this.f14613a = (byte) 0;
        this.f14628p = str;
    }

    public void setgxTv_SdtSDTrespuesta_Card_number(String str) {
        this.f14613a = (byte) 0;
        this.f14629q = str;
    }

    public void setgxTv_SdtSDTrespuesta_Creation_date(Date date) {
        this.f14614b = (byte) 0;
        this.f14613a = (byte) 0;
        this.f14620h = date;
    }

    public void setgxTv_SdtSDTrespuesta_Customer_id(String str) {
        this.f14613a = (byte) 0;
        this.f14634v = str;
    }

    public void setgxTv_SdtSDTrespuesta_Expiration_month(String str) {
        this.f14613a = (byte) 0;
        this.f14632t = str;
    }

    public void setgxTv_SdtSDTrespuesta_Expiration_year(String str) {
        this.f14613a = (byte) 0;
        this.f14631s = str;
    }

    public void setgxTv_SdtSDTrespuesta_Holder_name(String str) {
        this.f14613a = (byte) 0;
        this.f14630r = str;
    }

    public void setgxTv_SdtSDTrespuesta_Id(String str) {
        this.f14613a = (byte) 0;
        this.f14626n = str;
    }

    public void setgxTv_SdtSDTrespuesta_Type(String str) {
        this.f14613a = (byte) 0;
        this.f14627o = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e5, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
    
        r11.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x029d, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L45;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTrespuesta";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("id", this.f14626n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("type", this.f14627o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("brand", this.f14628p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("card_number", this.f14629q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("holder_name", this.f14630r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("expiration_year", this.f14631s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("expiration_month", this.f14632t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("allows_charges", d0.booltostr(this.f14622j));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("allows_payouts", d0.booltostr(this.f14623k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f14620h) && this.f14614b == 1) {
            kVar.s("creation_date", "");
        } else {
            this.f14618f = "";
            this.f14619g = d0.trim(d0.str(d0.year(this.f14620h), 10, 0));
            this.f14618f += d0.substring("0000", 1, 4 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f += "-";
            this.f14619g = d0.trim(d0.str(d0.month(this.f14620h), 10, 0));
            this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f += "-";
            this.f14619g = d0.trim(d0.str(d0.day(this.f14620h), 10, 0));
            this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f += "T";
            this.f14619g = d0.trim(d0.str(d0.hour(this.f14620h), 10, 0));
            this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f += ":";
            this.f14619g = d0.trim(d0.str(d0.minute(this.f14620h), 10, 0));
            this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f += ":";
            this.f14619g = d0.trim(d0.str(d0.second(this.f14620h), 10, 0));
            String str3 = this.f14618f + d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
            this.f14618f = str3;
            kVar.s("creation_date", str3);
        }
        kVar.s("bank_name", this.f14633u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("customer_id", this.f14634v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("bank_code", this.f14635w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTrespuesta(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTrespuesta");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTrespuesta(u0 u0Var) {
        super(u0Var, "SdtSDTrespuesta");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("id", this.f14626n, false, false);
        AddObjectProperty("type", this.f14627o, false, false);
        AddObjectProperty("brand", this.f14628p, false, false);
        AddObjectProperty("card_number", this.f14629q, false, false);
        AddObjectProperty("holder_name", this.f14630r, false, false);
        AddObjectProperty("expiration_year", this.f14631s, false, false);
        AddObjectProperty("expiration_month", this.f14632t, false, false);
        AddObjectProperty("allows_charges", Boolean.valueOf(this.f14622j), false, false);
        AddObjectProperty("allows_payouts", Boolean.valueOf(this.f14623k), false, false);
        this.f14621i = this.f14620h;
        this.f14618f = "";
        this.f14619g = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f14618f += d0.substring("0000", 1, 4 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f += "-";
        this.f14619g = d0.trim(d0.str(d0.month(this.f14621i), 10, 0));
        this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f += "-";
        this.f14619g = d0.trim(d0.str(d0.day(this.f14621i), 10, 0));
        this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f += "T";
        this.f14619g = d0.trim(d0.str(d0.hour(this.f14621i), 10, 0));
        this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f += ":";
        this.f14619g = d0.trim(d0.str(d0.minute(this.f14621i), 10, 0));
        this.f14618f += d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f += ":";
        this.f14619g = d0.trim(d0.str(d0.second(this.f14621i), 10, 0));
        String str = this.f14618f + d0.substring("00", 1, 2 - d0.len(this.f14619g)) + this.f14619g;
        this.f14618f = str;
        AddObjectProperty("creation_date", str, false, false);
        AddObjectProperty("bank_name", this.f14633u, false, false);
        AddObjectProperty("customer_id", this.f14634v, false, false);
        AddObjectProperty("bank_code", this.f14635w, false, false);
    }
}
