package com.artech.base.synchronization.dps;

import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SdtGxSynchroEventSDT_GxSynchroEventSDTItem extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f6290o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected short f6291a;

    /* renamed from: b, reason: collision with root package name */
    protected short f6292b;

    /* renamed from: c, reason: collision with root package name */
    protected short f6293c;

    /* renamed from: d, reason: collision with root package name */
    protected short f6294d;

    /* renamed from: e, reason: collision with root package name */
    protected String f6295e;

    /* renamed from: f, reason: collision with root package name */
    protected String f6296f;

    /* renamed from: g, reason: collision with root package name */
    protected String f6297g;

    /* renamed from: h, reason: collision with root package name */
    protected Date f6298h;

    /* renamed from: i, reason: collision with root package name */
    protected Date f6299i;

    /* renamed from: j, reason: collision with root package name */
    protected String f6300j;

    /* renamed from: k, reason: collision with root package name */
    protected String f6301k;

    /* renamed from: l, reason: collision with root package name */
    protected String f6302l;

    /* renamed from: m, reason: collision with root package name */
    protected String f6303m;

    /* renamed from: n, reason: collision with root package name */
    protected UUID f6304n;

    public SdtGxSynchroEventSDT_GxSynchroEventSDTItem() {
        this(new u0(SdtGxSynchroEventSDT_GxSynchroEventSDTItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f6290o.get(str);
    }

    public short getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventaction() {
        return this.f6291a;
    }

    public String getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventbc() {
        return this.f6303m;
    }

    public String getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventdata() {
        return this.f6300j;
    }

    public String getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventerrors() {
        return this.f6301k;
    }

    public String getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventfiles() {
        return this.f6302l;
    }

    public UUID getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventid() {
        return this.f6304n;
    }

    public short getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventstatus() {
        return this.f6292b;
    }

    public Date getgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventtimestamp() {
        return this.f6298h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f6304n = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f6298h = d0.resetTime(d0.nullDate());
        this.f6303m = "";
        this.f6300j = "";
        this.f6301k = "";
        this.f6302l = "";
        this.f6295e = "";
        this.f6296f = "";
        this.f6297g = "";
        this.f6299i = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f6295e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f6294d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f6295e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f6293c = (short) 0;
                if (d0.strcmp2(jVar.h0(), "EventId")) {
                    this.f6304n = d0.strToGuid(jVar.m0());
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventTimestamp")) {
                    this.f6298h = (d0.strcmp(jVar.m0(), "0000-00-00T00:00:00") == 0 || jVar.J("xsi:nil") == 1) ? d0.resetTime(d0.nullDate()) : com.genexus.xml.c.localUtil.ymdhmsToT((short) d0.val(d0.substring(jVar.m0(), 1, 4), "."), (byte) d0.val(d0.substring(jVar.m0(), 6, 2), "."), (byte) d0.val(d0.substring(jVar.m0(), 9, 2), "."), (byte) d0.val(d0.substring(jVar.m0(), 12, 2), "."), (byte) d0.val(d0.substring(jVar.m0(), 15, 2), "."), (byte) d0.val(d0.substring(jVar.m0(), 18, 2), "."));
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventBC")) {
                    this.f6303m = jVar.m0();
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventAction")) {
                    this.f6291a = (short) d0.lval(jVar.m0());
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventData")) {
                    this.f6300j = jVar.m0();
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventStatus")) {
                    this.f6292b = (short) d0.lval(jVar.m0());
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventErrors")) {
                    this.f6301k = jVar.m0();
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventFiles")) {
                    this.f6302l = jVar.m0();
                    if (t02 > 0) {
                        this.f6293c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                this.f6294d = (short) (this.f6294d + 1);
                if (this.f6293c == 0) {
                    this.context.v(this.context.s() + "Error reading " + this.f6295e + d0.newLine());
                    this.context.v(this.context.s() + "Message: " + jVar.v0());
                    t02 = (short) (this.f6294d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("EventId", d0.trim(this.f6304n.toString()));
        dVar.b("EventTimestamp", d0.timeToCharREST(this.f6298h));
        dVar.b("EventBC", d0.trim(this.f6303m));
        dVar.b("EventAction", d0.trim(d0.str(this.f6291a, 4, 0)));
        dVar.b("EventData", d0.trim(this.f6300j));
        dVar.b("EventStatus", d0.trim(d0.str(this.f6292b, 4, 0)));
        dVar.b("EventErrors", d0.trim(this.f6301k));
        dVar.b("EventFiles", d0.trim(this.f6302l));
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventaction(short s10) {
        this.f6291a = s10;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventbc(String str) {
        this.f6303m = str;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventdata(String str) {
        this.f6300j = str;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventerrors(String str) {
        this.f6301k = str;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventfiles(String str) {
        this.f6302l = str;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventid(UUID uuid) {
        this.f6304n = uuid;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventstatus(short s10) {
        this.f6292b = s10;
    }

    public void setgxTv_SdtGxSynchroEventSDT_GxSynchroEventSDTItem_Eventtimestamp(Date date) {
        this.f6298h = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GxSynchroEventSDT.GxSynchroEventSDTItem";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "PendingEvents";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("EventId", d0.rtrim(this.f6304n.toString()));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        if (d0.nullDate().equals(this.f6298h)) {
            kVar.y("EventTimestamp");
            kVar.p("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
            kVar.p("xsi:nil", "true");
            kVar.t();
        } else {
            this.f6296f = "";
            this.f6297g = d0.trim(d0.str(d0.year(this.f6298h), 10, 0));
            this.f6296f += d0.substring("0000", 1, 4 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f += "-";
            this.f6297g = d0.trim(d0.str(d0.month(this.f6298h), 10, 0));
            this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f += "-";
            this.f6297g = d0.trim(d0.str(d0.day(this.f6298h), 10, 0));
            this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f += "T";
            this.f6297g = d0.trim(d0.str(d0.hour(this.f6298h), 10, 0));
            this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f += ":";
            this.f6297g = d0.trim(d0.str(d0.minute(this.f6298h), 10, 0));
            this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f += ":";
            this.f6297g = d0.trim(d0.str(d0.second(this.f6298h), 10, 0));
            String str3 = this.f6296f + d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
            this.f6296f = str3;
            kVar.s("EventTimestamp", str3);
            if (d0.strcmp(str2, "PendingEvents") != 0) {
                kVar.p("xmlns", "PendingEvents");
            }
        }
        kVar.s("EventBC", d0.rtrim(this.f6303m));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.s("EventAction", d0.trim(d0.str(this.f6291a, 4, 0)));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.s("EventData", d0.rtrim(this.f6300j));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.s("EventStatus", d0.trim(d0.str(this.f6292b, 4, 0)));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.s("EventErrors", d0.rtrim(this.f6301k));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.s("EventFiles", d0.rtrim(this.f6302l));
        if (d0.strcmp(str2, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        kVar.t();
    }

    public SdtGxSynchroEventSDT_GxSynchroEventSDTItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGxSynchroEventSDT_GxSynchroEventSDTItem");
    }

    public void tojson(boolean z10) {
        AddObjectProperty("EventId", this.f6304n, false);
        this.f6299i = this.f6298h;
        this.f6296f = "";
        this.f6297g = d0.trim(d0.str(d0.year(r9), 10, 0));
        this.f6296f += d0.substring("0000", 1, 4 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f += "-";
        this.f6297g = d0.trim(d0.str(d0.month(this.f6299i), 10, 0));
        this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f += "-";
        this.f6297g = d0.trim(d0.str(d0.day(this.f6299i), 10, 0));
        this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f += "T";
        this.f6297g = d0.trim(d0.str(d0.hour(this.f6299i), 10, 0));
        this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f += ":";
        this.f6297g = d0.trim(d0.str(d0.minute(this.f6299i), 10, 0));
        this.f6296f += d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f += ":";
        this.f6297g = d0.trim(d0.str(d0.second(this.f6299i), 10, 0));
        String str = this.f6296f + d0.substring("00", 1, 2 - d0.len(this.f6297g)) + this.f6297g;
        this.f6296f = str;
        AddObjectProperty("EventTimestamp", (Object) str, false);
        AddObjectProperty("EventBC", this.f6303m, false);
        AddObjectProperty("EventAction", this.f6291a, false);
        AddObjectProperty("EventData", this.f6300j, false);
        AddObjectProperty("EventStatus", this.f6292b, false);
        AddObjectProperty("EventErrors", this.f6301k, false);
        AddObjectProperty("EventFiles", this.f6302l, false);
    }

    public SdtGxSynchroEventSDT_GxSynchroEventSDTItem(u0 u0Var) {
        super(u0Var, "SdtGxSynchroEventSDT_GxSynchroEventSDTItem");
    }
}
