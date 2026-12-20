package com.genexuscore.genexus.sd.notifications;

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
public final class SdtLocalNotificationsInfo_Item extends c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f8384o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8385a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8386b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8387c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8388d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8389e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8390f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8391g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8392h;

    /* renamed from: i, reason: collision with root package name */
    protected Date f8393i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f8394j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f8395k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f8396l;

    /* renamed from: m, reason: collision with root package name */
    protected String f8397m;

    /* renamed from: n, reason: collision with root package name */
    protected SdtLocalNotificationsInfo_Item_Event f8398n;

    public SdtLocalNotificationsInfo_Item() {
        this(new u0(SdtLocalNotificationsInfo_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8384o.get(str);
    }

    public Date getgxTv_SdtLocalNotificationsInfo_Item_Datetime() {
        return this.f8393i;
    }

    public SdtLocalNotificationsInfo_Item_Event getgxTv_SdtLocalNotificationsInfo_Item_Event() {
        if (this.f8398n == null) {
            this.f8398n = new SdtLocalNotificationsInfo_Item_Event(this.remoteHandle, this.context);
        }
        this.f8387c = (byte) 0;
        this.f8386b = (byte) 0;
        return this.f8398n;
    }

    public boolean getgxTv_SdtLocalNotificationsInfo_Item_Event_IsNull() {
        return this.f8398n == null;
    }

    public byte getgxTv_SdtLocalNotificationsInfo_Item_Event_N() {
        return this.f8387c;
    }

    public String getgxTv_SdtLocalNotificationsInfo_Item_Text() {
        return this.f8397m;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8393i = d0.resetTime(d0.nullDate());
        this.f8385a = (byte) 1;
        this.f8386b = (byte) 1;
        this.f8397m = "";
        this.f8387c = (byte) 1;
        this.f8390f = "";
        this.f8391g = "";
        this.f8392h = "";
        this.f8394j = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8396l = false;
        this.f8390f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8389e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8390f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8388d = (short) 0;
                this.f8395k = false;
                if (d0.strcmp2(jVar.h0(), "DateTime")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8393i = d0.resetTime(d0.nullDate());
                        this.f8385a = (byte) 1;
                    } else {
                        this.f8385a = (byte) 0;
                        this.f8393i = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8395k = true;
                    if (t02 > 0) {
                        this.f8388d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Text")) {
                    this.f8397m = jVar.m0();
                    this.f8395k = true;
                    if (t02 > 0) {
                        this.f8388d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Event")) {
                    if (this.f8398n == null) {
                        this.f8398n = new SdtLocalNotificationsInfo_Item_Event(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8398n.readxml(jVar, "Event");
                    this.f8395k = true;
                    if (readxml > 0) {
                        this.f8388d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8395k) {
                    this.f8388d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8389e = (short) (this.f8389e + 1);
                if (this.f8388d == 0 || this.f8396l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8390f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8389e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Datetime(Date date) {
        this.f8385a = (byte) 0;
        this.f8386b = (byte) 0;
        this.f8393i = date;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event(SdtLocalNotificationsInfo_Item_Event sdtLocalNotificationsInfo_Item_Event) {
        this.f8387c = (byte) 0;
        this.f8386b = (byte) 0;
        this.f8398n = sdtLocalNotificationsInfo_Item_Event;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_SetNull() {
        this.f8387c = (byte) 1;
        this.f8398n = null;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Text(String str) {
        this.f8386b = (byte) 0;
        this.f8397m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r11.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01fe, code lost:
    
        if (h2.d0.strcmp(r13, "GeneXus") != 0) goto L15;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocalNotificationsInfo.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (d0.dateCompare(d0.nullDate(), this.f8393i) && this.f8385a == 1) {
            kVar.s("DateTime", "");
        } else {
            this.f8391g = "";
            this.f8392h = d0.trim(d0.str(d0.year(this.f8393i), 10, 0));
            this.f8391g += d0.substring("0000", 1, 4 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g += "-";
            this.f8392h = d0.trim(d0.str(d0.month(this.f8393i), 10, 0));
            this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g += "-";
            this.f8392h = d0.trim(d0.str(d0.day(this.f8393i), 10, 0));
            this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g += "T";
            this.f8392h = d0.trim(d0.str(d0.hour(this.f8393i), 10, 0));
            this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g += ":";
            this.f8392h = d0.trim(d0.str(d0.minute(this.f8393i), 10, 0));
            this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g += ":";
            this.f8392h = d0.trim(d0.str(d0.second(this.f8393i), 10, 0));
            String str3 = this.f8391g + d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
            this.f8391g = str3;
            kVar.s("DateTime", str3);
        }
        kVar.s("Text", this.f8397m);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8398n != null) {
            this.f8398n.writexml(kVar, "Event", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.t();
    }

    public SdtLocalNotificationsInfo_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocalNotificationsInfo_Item");
        this.f8398n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocalNotificationsInfo_Item(u0 u0Var) {
        super(u0Var, "SdtLocalNotificationsInfo_Item");
        this.f8398n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        this.f8394j = this.f8393i;
        this.f8391g = "";
        this.f8392h = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8391g += d0.substring("0000", 1, 4 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g += "-";
        this.f8392h = d0.trim(d0.str(d0.month(this.f8394j), 10, 0));
        this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g += "-";
        this.f8392h = d0.trim(d0.str(d0.day(this.f8394j), 10, 0));
        this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g += "T";
        this.f8392h = d0.trim(d0.str(d0.hour(this.f8394j), 10, 0));
        this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g += ":";
        this.f8392h = d0.trim(d0.str(d0.minute(this.f8394j), 10, 0));
        this.f8391g += d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g += ":";
        this.f8392h = d0.trim(d0.str(d0.second(this.f8394j), 10, 0));
        String str = this.f8391g + d0.substring("00", 1, 2 - d0.len(this.f8392h)) + this.f8392h;
        this.f8391g = str;
        AddObjectProperty("DateTime", str, false, false);
        AddObjectProperty("Text", this.f8397m, false, false);
        Object obj = this.f8398n;
        if (obj != null) {
            AddObjectProperty("Event", obj, false, false);
        }
    }
}
