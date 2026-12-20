package com.artech.base.synchronization.bc;

import b2.d;
import b2.f;
import c2.b;
import com.genexus.GxSilentTrnSdt;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.g;
import h2.u0;
import java.util.Date;
import java.util.UUID;
import s6.l;

/* loaded from: classes.dex */
public final class SdtGxPendingEvent extends GxSilentTrnSdt implements f {

    /* renamed from: e, reason: collision with root package name */
    protected short f6267e;

    /* renamed from: f, reason: collision with root package name */
    protected short f6268f;

    /* renamed from: g, reason: collision with root package name */
    protected short f6269g;

    /* renamed from: h, reason: collision with root package name */
    protected short f6270h;

    /* renamed from: i, reason: collision with root package name */
    protected short f6271i;

    /* renamed from: j, reason: collision with root package name */
    protected short f6272j;

    /* renamed from: k, reason: collision with root package name */
    protected short f6273k;

    /* renamed from: l, reason: collision with root package name */
    protected String f6274l;

    /* renamed from: m, reason: collision with root package name */
    protected String f6275m;

    /* renamed from: n, reason: collision with root package name */
    protected String f6276n;

    /* renamed from: o, reason: collision with root package name */
    protected String f6277o;

    /* renamed from: p, reason: collision with root package name */
    protected Date f6278p;

    /* renamed from: q, reason: collision with root package name */
    protected Date f6279q;

    /* renamed from: r, reason: collision with root package name */
    protected Date f6280r;

    /* renamed from: s, reason: collision with root package name */
    protected String f6281s;

    /* renamed from: t, reason: collision with root package name */
    protected String f6282t;

    /* renamed from: u, reason: collision with root package name */
    protected String f6283u;

    /* renamed from: v, reason: collision with root package name */
    protected String f6284v;

    /* renamed from: w, reason: collision with root package name */
    protected String f6285w;

    /* renamed from: x, reason: collision with root package name */
    protected String f6286x;

    /* renamed from: y, reason: collision with root package name */
    protected UUID f6287y;

    /* renamed from: z, reason: collision with root package name */
    protected UUID f6288z;

    public SdtGxPendingEvent(int i10) {
        this(i10, new u0(SdtGxPendingEvent.class));
    }

    @Override // b2.f
    public boolean a() {
        return p();
    }

    @Override // b2.f
    public void b(d dVar) {
        q().d();
        sdttoentity(dVar);
    }

    @Override // b2.f
    public boolean c(d dVar) {
        entitytosdt(dVar);
        n();
        sdttoentity(dVar);
        return p();
    }

    @Override // b2.f
    public l d() {
        return q().a();
    }

    @Override // b2.f
    public boolean delete() {
        k();
        return p();
    }

    @Override // b2.f
    public String e() {
        return "GxPendingEvent";
    }

    public void entitytosdt(d dVar) {
        setgxTv_SdtGxPendingEvent_Pendingeventid(g.r2(dVar.k("PendingEventId")));
        setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(d0.charToTimeREST(dVar.k("PendingEventTimestamp")));
        setgxTv_SdtGxPendingEvent_Pendingeventbc(dVar.k("PendingEventBC"));
        setgxTv_SdtGxPendingEvent_Pendingeventaction((short) g.K2(dVar.k("PendingEventAction"), "."));
        setgxTv_SdtGxPendingEvent_Pendingeventdata(dVar.k("PendingEventData"));
        setgxTv_SdtGxPendingEvent_Pendingeventstatus((short) g.K2(dVar.k("PendingEventStatus"), "."));
        setgxTv_SdtGxPendingEvent_Pendingeventerrors(dVar.k("PendingEventErrors"));
        setgxTv_SdtGxPendingEvent_Pendingeventextras(dVar.k("PendingEventExtras"));
        setgxTv_SdtGxPendingEvent_Pendingeventfiles(dVar.k("PendingEventFiles"));
    }

    @Override // b2.f
    public boolean f(d dVar) {
        x(g.r2(dVar.k("PendingEventId")));
        sdttoentity(dVar);
        return p();
    }

    public short getgxTv_SdtGxPendingEvent_Initialized() {
        return this.f6269g;
    }

    public boolean getgxTv_SdtGxPendingEvent_Initialized_IsNull() {
        return false;
    }

    public String getgxTv_SdtGxPendingEvent_Mode() {
        return this.f6274l;
    }

    public boolean getgxTv_SdtGxPendingEvent_Mode_IsNull() {
        return false;
    }

    public short getgxTv_SdtGxPendingEvent_Pendingeventaction() {
        return this.f6267e;
    }

    public short getgxTv_SdtGxPendingEvent_Pendingeventaction_Z() {
        return this.f6270h;
    }

    public boolean getgxTv_SdtGxPendingEvent_Pendingeventaction_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventbc() {
        return this.f6285w;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventbc_Z() {
        return this.f6286x;
    }

    public boolean getgxTv_SdtGxPendingEvent_Pendingeventbc_Z_IsNull() {
        return false;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventdata() {
        return this.f6281s;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventerrors() {
        return this.f6282t;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventextras() {
        return this.f6283u;
    }

    public String getgxTv_SdtGxPendingEvent_Pendingeventfiles() {
        return this.f6284v;
    }

    public UUID getgxTv_SdtGxPendingEvent_Pendingeventid() {
        return this.f6287y;
    }

    public UUID getgxTv_SdtGxPendingEvent_Pendingeventid_Z() {
        return this.f6288z;
    }

    public boolean getgxTv_SdtGxPendingEvent_Pendingeventid_Z_IsNull() {
        return false;
    }

    public short getgxTv_SdtGxPendingEvent_Pendingeventstatus() {
        return this.f6268f;
    }

    public short getgxTv_SdtGxPendingEvent_Pendingeventstatus_Z() {
        return this.f6271i;
    }

    public boolean getgxTv_SdtGxPendingEvent_Pendingeventstatus_Z_IsNull() {
        return false;
    }

    public Date getgxTv_SdtGxPendingEvent_Pendingeventtimestamp() {
        return this.f6278p;
    }

    public Date getgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z() {
        return this.f6279q;
    }

    public boolean getgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z_IsNull() {
        return false;
    }

    @Override // com.genexus.GxSilentTrnSdt, com.genexus.xml.c
    public void initialize() {
        this.f6287y = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f6278p = g.V1(g.D1());
        this.f6285w = "";
        this.f6281s = "";
        this.f6282t = "";
        this.f6283u = "";
        this.f6284v = "";
        this.f6274l = "";
        this.f6288z = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f6279q = g.V1(g.D1());
        this.f6286x = "";
        this.f6275m = "";
        this.f6276n = "";
        this.f6277o = "";
        this.f6280r = g.V1(g.D1());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f6275m = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        short s10 = 0;
        this.f6273k = (short) 0;
        while (true) {
            if ((g.t2(jVar.i0(), this.f6275m) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f6272j = s10;
                if (g.u2(jVar.h0(), "PendingEventId")) {
                    this.f6287y = g.r2(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventTimestamp")) {
                    this.f6278p = (g.t2(jVar.m0(), "0000-00-00T00:00:00") == 0 || jVar.J("xsi:nil") == 1) ? g.V1(g.D1()) : c.localUtil.ymdhmsToT((short) g.K2(g.x2(jVar.m0(), 1, 4), "."), (byte) g.K2(g.x2(jVar.m0(), 6, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 9, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 12, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 15, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 18, 2), "."));
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventBC")) {
                    this.f6285w = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventAction")) {
                    this.f6267e = (short) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventData")) {
                    this.f6281s = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventStatus")) {
                    this.f6268f = (short) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventErrors")) {
                    this.f6282t = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventExtras")) {
                    this.f6283u = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventFiles")) {
                    this.f6284v = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "Mode")) {
                    this.f6274l = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "Initialized")) {
                    this.f6269g = (short) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventId_Z")) {
                    this.f6288z = g.r2(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventTimestamp_Z")) {
                    this.f6279q = (g.t2(jVar.m0(), "0000-00-00T00:00:00") == 0 || jVar.J("xsi:nil") == 1) ? g.V1(g.D1()) : c.localUtil.ymdhmsToT((short) g.K2(g.x2(jVar.m0(), 1, 4), "."), (byte) g.K2(g.x2(jVar.m0(), 6, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 9, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 12, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 15, 2), "."), (byte) g.K2(g.x2(jVar.m0(), 18, 2), "."));
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventBC_Z")) {
                    this.f6286x = jVar.m0();
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventAction_Z")) {
                    this.f6270h = (short) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (g.u2(jVar.h0(), "PendingEventStatus_Z")) {
                    this.f6271i = (short) g.o1(jVar.m0());
                    if (t02 > 0) {
                        this.f6272j = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                this.f6273k = (short) (this.f6273k + 1);
                if (this.f6272j == 0) {
                    this.context.v(this.context.s() + "Error reading " + this.f6275m + g.v1());
                    this.context.v(this.context.s() + "Message: " + jVar.v0());
                    t02 = (short) (this.f6273k * (-1));
                }
                s10 = 0;
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        dVar.b("PendingEventId", g.E2(this.f6287y.toString()));
        dVar.b("PendingEventTimestamp", d0.timeToCharREST(this.f6278p));
        dVar.b("PendingEventBC", g.E2(this.f6285w));
        dVar.b("PendingEventAction", g.E2(d0.str(this.f6267e, 4, 0)));
        dVar.b("PendingEventData", g.E2(this.f6281s));
        dVar.b("PendingEventStatus", g.E2(d0.str(this.f6268f, 4, 0)));
        dVar.b("PendingEventErrors", g.E2(this.f6282t));
        dVar.b("PendingEventExtras", g.E2(this.f6283u));
        dVar.b("PendingEventFiles", g.E2(this.f6284v));
    }

    public void setgxTv_SdtGxPendingEvent_Initialized(short s10) {
        o("Initialized");
        this.f6269g = s10;
    }

    public void setgxTv_SdtGxPendingEvent_Initialized_SetNull() {
        this.f6269g = (short) 0;
    }

    public void setgxTv_SdtGxPendingEvent_Mode(String str) {
        o("Mode");
        this.f6274l = str;
    }

    public void setgxTv_SdtGxPendingEvent_Mode_SetNull() {
        this.f6274l = "";
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventaction(short s10) {
        o("Pendingeventaction");
        this.f6267e = s10;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventaction_Z(short s10) {
        o("Pendingeventaction_Z");
        this.f6270h = s10;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventaction_Z_SetNull() {
        this.f6270h = (short) 0;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventbc(String str) {
        o("Pendingeventbc");
        this.f6285w = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventbc_Z(String str) {
        o("Pendingeventbc_Z");
        this.f6286x = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventbc_Z_SetNull() {
        this.f6286x = "";
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventdata(String str) {
        o("Pendingeventdata");
        this.f6281s = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventerrors(String str) {
        o("Pendingeventerrors");
        this.f6282t = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventextras(String str) {
        o("Pendingeventextras");
        this.f6283u = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventfiles(String str) {
        o("Pendingeventfiles");
        this.f6284v = str;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventid(UUID uuid) {
        if (!this.f6287y.equals(uuid)) {
            this.f6274l = "INS";
            setgxTv_SdtGxPendingEvent_Pendingeventid_Z_SetNull();
            setgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z_SetNull();
            setgxTv_SdtGxPendingEvent_Pendingeventbc_Z_SetNull();
            setgxTv_SdtGxPendingEvent_Pendingeventaction_Z_SetNull();
            setgxTv_SdtGxPendingEvent_Pendingeventstatus_Z_SetNull();
        }
        o("Pendingeventid");
        this.f6287y = uuid;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventid_Z(UUID uuid) {
        o("Pendingeventid_Z");
        this.f6288z = uuid;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventid_Z_SetNull() {
        this.f6288z = UUID.fromString("00000000-0000-0000-0000-000000000000");
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventstatus(short s10) {
        o("Pendingeventstatus");
        this.f6268f = s10;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventstatus_Z(short s10) {
        o("Pendingeventstatus_Z");
        this.f6271i = s10;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventstatus_Z_SetNull() {
        this.f6271i = (short) 0;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(Date date) {
        o("Pendingeventtimestamp");
        this.f6278p = date;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z(Date date) {
        o("Pendingeventtimestamp_Z");
        this.f6279q = date;
    }

    public void setgxTv_SdtGxPendingEvent_Pendingeventtimestamp_Z_SetNull() {
        this.f6279q = g.V1(g.D1());
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02f0  */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(k kVar, String str, String str2, boolean z10) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = str;
        if (g.t2("", str7) == 0) {
            str7 = "GxPendingEvent";
        }
        String str8 = str2;
        if (g.t2("", str8) == 0) {
            str8 = "PendingEvents";
        }
        kVar.y(str7);
        if (g.t2(g.e1(str8, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str8);
        } else {
            str8 = g.W1(str8, g.f1(str8) - 10);
        }
        kVar.s("PendingEventId", g.d2(this.f6287y.toString()));
        if (g.t2(str8, "PendingEvents") != 0) {
            kVar.p("xmlns", "PendingEvents");
        }
        String str9 = str8;
        if (g.D1().equals(this.f6278p)) {
            kVar.y("PendingEventTimestamp");
            kVar.p("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
            kVar.p("xsi:nil", "true");
            kVar.t();
            str3 = "true";
            str4 = "xsi:nil";
            str5 = str9;
        } else {
            this.f6276n = "";
            str3 = "true";
            str4 = "xsi:nil";
            this.f6277o = g.E2(d0.str(g.P2(this.f6278p), 10, 0));
            this.f6276n += g.x2("0000", 1, 4 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "-";
            this.f6277o = g.E2(d0.str(g.t1(this.f6278p), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "-";
            this.f6277o = g.E2(d0.str(g.Y(this.f6278p), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "T";
            this.f6277o = g.E2(d0.str(g.X0(this.f6278p), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += ":";
            this.f6277o = g.E2(d0.str(g.r1(this.f6278p), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += ":";
            this.f6277o = g.E2(d0.str(g.e2(this.f6278p), 10, 0));
            String str10 = this.f6276n + g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n = str10;
            kVar.s("PendingEventTimestamp", str10);
            str5 = str9;
            if (g.t2(str5, "PendingEvents") != 0) {
                str6 = "xmlns";
                kVar.p(str6, "PendingEvents");
                kVar.s("PendingEventBC", g.d2(this.f6285w));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventAction", g.E2(d0.str(this.f6267e, 4, 0)));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventData", g.d2(this.f6281s));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventStatus", g.E2(d0.str(this.f6268f, 4, 0)));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventErrors", g.d2(this.f6282t));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventExtras", g.d2(this.f6283u));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                kVar.s("PendingEventFiles", g.d2(this.f6284v));
                if (g.t2(str5, "PendingEvents") != 0) {
                    kVar.p(str6, "PendingEvents");
                }
                if (z10) {
                    kVar.s("Mode", g.d2(this.f6274l));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                    kVar.s("Initialized", g.E2(d0.str(this.f6269g, 4, 0)));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                    kVar.s("PendingEventId_Z", g.d2(this.f6288z.toString()));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                    if (g.D1().equals(this.f6279q)) {
                        kVar.y("PendingEventTimestamp_Z");
                        kVar.p("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
                        kVar.p(str4, str3);
                        kVar.t();
                    } else {
                        this.f6276n = "";
                        this.f6277o = g.E2(d0.str(g.P2(this.f6279q), 10, 0));
                        this.f6276n += g.x2("0000", 1, 4 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n += "-";
                        this.f6277o = g.E2(d0.str(g.t1(this.f6279q), 10, 0));
                        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n += "-";
                        this.f6277o = g.E2(d0.str(g.Y(this.f6279q), 10, 0));
                        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n += "T";
                        this.f6277o = g.E2(d0.str(g.X0(this.f6279q), 10, 0));
                        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n += ":";
                        this.f6277o = g.E2(d0.str(g.r1(this.f6279q), 10, 0));
                        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n += ":";
                        this.f6277o = g.E2(d0.str(g.e2(this.f6279q), 10, 0));
                        String str11 = this.f6276n + g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
                        this.f6276n = str11;
                        kVar.s("PendingEventTimestamp_Z", str11);
                        if (g.t2(str5, "PendingEvents") != 0) {
                            kVar.p(str6, "PendingEvents");
                        }
                    }
                    kVar.s("PendingEventBC_Z", g.d2(this.f6286x));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                    kVar.s("PendingEventAction_Z", g.E2(d0.str(this.f6270h, 4, 0)));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                    kVar.s("PendingEventStatus_Z", g.E2(d0.str(this.f6271i, 4, 0)));
                    if (g.t2(str5, "PendingEvents") != 0) {
                        kVar.p(str6, "PendingEvents");
                    }
                }
                kVar.t();
            }
        }
        str6 = "xmlns";
        kVar.s("PendingEventBC", g.d2(this.f6285w));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventAction", g.E2(d0.str(this.f6267e, 4, 0)));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventData", g.d2(this.f6281s));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventStatus", g.E2(d0.str(this.f6268f, 4, 0)));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventErrors", g.d2(this.f6282t));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventExtras", g.d2(this.f6283u));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        kVar.s("PendingEventFiles", g.d2(this.f6284v));
        if (g.t2(str5, "PendingEvents") != 0) {
        }
        if (z10) {
        }
        kVar.t();
    }

    public void x(UUID uuid) {
        q().c(new Object[]{uuid});
    }

    public SdtGxPendingEvent(int i10, u0 u0Var) {
        super(u0Var, "SdtGxPendingEvent");
        initialize(i10);
    }

    public void initialize(int i10) {
        initialize();
        b bVar = new b(i10, this.context);
        bVar.F();
        bVar.n(this, (byte) 1);
        t(bVar);
        bVar.j("INS");
    }

    public void tojson(boolean z10) {
        AddObjectProperty("PendingEventId", this.f6287y, false);
        this.f6280r = this.f6278p;
        this.f6276n = "";
        this.f6277o = g.E2(d0.str(g.P2(r0), 10, 0));
        this.f6276n += g.x2("0000", 1, 4 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n += "-";
        this.f6277o = g.E2(d0.str(g.t1(this.f6280r), 10, 0));
        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n += "-";
        this.f6277o = g.E2(d0.str(g.Y(this.f6280r), 10, 0));
        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n += "T";
        this.f6277o = g.E2(d0.str(g.X0(this.f6280r), 10, 0));
        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n += ":";
        this.f6277o = g.E2(d0.str(g.r1(this.f6280r), 10, 0));
        this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n += ":";
        this.f6277o = g.E2(d0.str(g.e2(this.f6280r), 10, 0));
        String str = this.f6276n + g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
        this.f6276n = str;
        AddObjectProperty("PendingEventTimestamp", (Object) str, false);
        AddObjectProperty("PendingEventBC", this.f6285w, false);
        AddObjectProperty("PendingEventAction", this.f6267e, false);
        AddObjectProperty("PendingEventData", this.f6281s, false);
        AddObjectProperty("PendingEventStatus", this.f6268f, false);
        AddObjectProperty("PendingEventErrors", this.f6282t, false);
        AddObjectProperty("PendingEventExtras", this.f6283u, false);
        AddObjectProperty("PendingEventFiles", this.f6284v, false);
        if (z10) {
            AddObjectProperty("Mode", this.f6274l, false);
            AddObjectProperty("Initialized", this.f6269g, false);
            AddObjectProperty("PendingEventId_Z", this.f6288z, false);
            this.f6280r = this.f6279q;
            this.f6276n = "";
            this.f6277o = g.E2(d0.str(g.P2(r13), 10, 0));
            this.f6276n += g.x2("0000", 1, 4 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "-";
            this.f6277o = g.E2(d0.str(g.t1(this.f6280r), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "-";
            this.f6277o = g.E2(d0.str(g.Y(this.f6280r), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += "T";
            this.f6277o = g.E2(d0.str(g.X0(this.f6280r), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += ":";
            this.f6277o = g.E2(d0.str(g.r1(this.f6280r), 10, 0));
            this.f6276n += g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n += ":";
            this.f6277o = g.E2(d0.str(g.e2(this.f6280r), 10, 0));
            String str2 = this.f6276n + g.x2("00", 1, 2 - g.f1(this.f6277o)) + this.f6277o;
            this.f6276n = str2;
            AddObjectProperty("PendingEventTimestamp_Z", (Object) str2, false);
            AddObjectProperty("PendingEventBC_Z", this.f6286x, false);
            AddObjectProperty("PendingEventAction_Z", this.f6270h, false);
            AddObjectProperty("PendingEventStatus_Z", this.f6271i, false);
        }
    }
}
