package com.genexuscore.genexus.sd.synchronization;

import b2.d;
import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.u0;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SdtSynchronizationEventList_SynchronizationEventListItem extends c {
    private static HashMap mapper = new HashMap();
    protected Date datetime_STZ;
    protected boolean formatError;
    protected short gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction;
    protected String gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc;
    protected String gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata;
    protected String gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors;
    protected UUID gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid;
    protected short gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus;
    protected Date gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp;
    protected byte gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N;
    protected short nOutParmCount;
    protected boolean readElement;
    protected short readOk;
    protected String sDateCnv;
    protected String sNumToPad;
    protected String sTagName;
    protected byte sdtIsNull;

    public SdtSynchronizationEventList_SynchronizationEventListItem() {
        this(new u0(SdtSynchronizationEventList_SynchronizationEventListItem.class));
    }

    public SdtSynchronizationEventList_SynchronizationEventListItem Clone() {
        return (SdtSynchronizationEventList_SynchronizationEventListItem) clone();
    }

    public void entitytosdt(d dVar) {
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid(d0.strToGuid(dVar.k("EventId")));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp(d0.charToTimeREST(dVar.k("EventTimestamp")));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc(dVar.k("EventBC"));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction((short) d0.lval(dVar.k("EventAction")));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata(dVar.k("EventData"));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus((short) d0.lval(dVar.k("EventStatus")));
        setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors(dVar.k("EventErrors"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) mapper.get(str);
    }

    public short getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction;
    }

    public String getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc;
    }

    public String getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata;
    }

    public String getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors;
    }

    public UUID getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid;
    }

    public short getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus;
    }

    public Date getgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp() {
        return this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.formatError = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.sdtIsNull = (byte) 1;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp = d0.resetTime(d0.nullDate());
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N = (byte) 1;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc = "";
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata = "";
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors = "";
        this.sTagName = "";
        this.sDateCnv = "";
        this.sNumToPad = "";
        this.datetime_STZ = d0.resetTime(d0.nullDate());
    }

    public byte isNull() {
        return this.sdtIsNull;
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.formatError = false;
        this.sTagName = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.nOutParmCount = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.sTagName) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.readOk = (short) 0;
                this.readElement = false;
                if (d0.strcmp2(jVar.h0(), "EventId")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid = d0.strToGuid(jVar.m0());
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventTimestamp")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp = d0.resetTime(d0.nullDate());
                        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N = (byte) 1;
                    } else {
                        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N = (byte) 0;
                        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventBC")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc = jVar.m0();
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventAction")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction = (short) getnumericvalue(jVar.m0());
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventData")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata = jVar.m0();
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventStatus")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus = (short) getnumericvalue(jVar.m0());
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventErrors")) {
                    this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors = jVar.m0();
                    this.readElement = true;
                    if (t02 > 0) {
                        this.readOk = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.readElement) {
                    this.readOk = (short) 1;
                    t02 = jVar.t0();
                }
                this.nOutParmCount = (short) (this.nOutParmCount + 1);
                if (this.readOk == 0 || this.formatError) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.sTagName);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.nOutParmCount * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        dVar.b("EventId", d0.trim(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid.toString()));
        dVar.b("EventTimestamp", d0.timeToCharREST(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp));
        dVar.b("EventBC", d0.trim(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc));
        dVar.b("EventAction", d0.trim(d0.str(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction, 4, 0)));
        dVar.b("EventData", d0.trim(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata));
        dVar.b("EventStatus", d0.trim(d0.str(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus, 4, 0)));
        dVar.b("EventErrors", d0.trim(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors));
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction(short s10) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction = s10;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc(String str) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc = str;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata(String str) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata = str;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors(String str) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors = str;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid(UUID uuid) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid = uuid;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus(short s10) {
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus = s10;
    }

    public void setgxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp(Date date) {
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N = (byte) 0;
        this.sdtIsNull = (byte) 0;
        this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp = date;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSynchronizationEventList_SynchronizationEventListItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSynchronizationEventList_SynchronizationEventListItem");
    }

    public void initialize(int i10) {
        initialize();
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        r12.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0213, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L18;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SynchronizationEventList.SynchronizationEventListItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("EventId", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid.toString());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp) && this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp_N == 1) {
            kVar.s("EventTimestamp", "");
        } else {
            this.sDateCnv = "";
            this.sNumToPad = d0.trim(d0.str(d0.year(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            this.sDateCnv += d0.substring("0000", 1, 4 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv += "-";
            this.sNumToPad = d0.trim(d0.str(d0.month(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv += "-";
            this.sNumToPad = d0.trim(d0.str(d0.day(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv += "T";
            this.sNumToPad = d0.trim(d0.str(d0.hour(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv += ":";
            this.sNumToPad = d0.trim(d0.str(d0.minute(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv += ":";
            this.sNumToPad = d0.trim(d0.str(d0.second(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp), 10, 0));
            String str3 = this.sDateCnv + d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
            this.sDateCnv = str3;
            kVar.s("EventTimestamp", str3);
        }
        kVar.s("EventBC", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EventAction", d0.trim(d0.str(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EventData", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EventStatus", d0.trim(d0.str(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EventErrors", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtSynchronizationEventList_SynchronizationEventListItem(u0 u0Var) {
        super(u0Var, "SdtSynchronizationEventList_SynchronizationEventListItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("EventId", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventid, false, false);
        this.datetime_STZ = this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventtimestamp;
        this.sDateCnv = "";
        this.sNumToPad = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.sDateCnv += d0.substring("0000", 1, 4 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv += "-";
        this.sNumToPad = d0.trim(d0.str(d0.month(this.datetime_STZ), 10, 0));
        this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv += "-";
        this.sNumToPad = d0.trim(d0.str(d0.day(this.datetime_STZ), 10, 0));
        this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv += "T";
        this.sNumToPad = d0.trim(d0.str(d0.hour(this.datetime_STZ), 10, 0));
        this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv += ":";
        this.sNumToPad = d0.trim(d0.str(d0.minute(this.datetime_STZ), 10, 0));
        this.sDateCnv += d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv += ":";
        this.sNumToPad = d0.trim(d0.str(d0.second(this.datetime_STZ), 10, 0));
        String str = this.sDateCnv + d0.substring("00", 1, 2 - d0.len(this.sNumToPad)) + this.sNumToPad;
        this.sDateCnv = str;
        AddObjectProperty("EventTimestamp", str, false, false);
        AddObjectProperty("EventBC", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventbc, false, false);
        AddObjectProperty("EventAction", Short.valueOf(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventaction), false, false);
        AddObjectProperty("EventData", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventdata, false, false);
        AddObjectProperty("EventStatus", Short.valueOf(this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventstatus), false, false);
        AddObjectProperty("EventErrors", this.gxTv_SdtSynchronizationEventList_SynchronizationEventListItem_Eventerrors, false, false);
    }
}
