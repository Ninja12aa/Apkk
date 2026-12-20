package com.genexuscore.genexus.sd.synchronization;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.p;
import h2.u0;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SdtSynchronizationEventResultList_SynchronizationEventResultListItem extends c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f8556q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8557a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8558b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8559c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8560d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8561e;

    /* renamed from: f, reason: collision with root package name */
    protected short f8562f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8563g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8564h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8565i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f8566j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f8567k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f8568l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f8569m;

    /* renamed from: n, reason: collision with root package name */
    protected String f8570n;

    /* renamed from: o, reason: collision with root package name */
    protected UUID f8571o;

    /* renamed from: p, reason: collision with root package name */
    protected p f8572p;

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem() {
        this(new u0(SdtSynchronizationEventResultList_SynchronizationEventResultListItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8556q.get(str);
    }

    public String getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventerrors() {
        return this.f8570n;
    }

    public UUID getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventid() {
        return this.f8571o;
    }

    public short getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventstatus() {
        return this.f8560d;
    }

    public Date getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventtimestamp() {
        return this.f8566j;
    }

    public p getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Mappings() {
        if (this.f8572p == null) {
            this.f8572p = new p(SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem.class, "SynchronizationEventResultList.SynchronizationEventResultListItem.MappingsItem", "GeneXus", this.remoteHandle);
        }
        this.f8559c = (byte) 0;
        this.f8557a = (byte) 0;
        return this.f8572p;
    }

    public boolean getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Mappings_IsNull() {
        return this.f8572p == null;
    }

    public byte getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Mappings_N() {
        return this.f8559c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8569m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8571o = UUID.fromString("00000000-0000-0000-0000-000000000000");
        this.f8557a = (byte) 1;
        this.f8566j = d0.resetTime(d0.nullDate());
        this.f8558b = (byte) 1;
        this.f8570n = "";
        this.f8559c = (byte) 1;
        this.f8563g = "";
        this.f8564h = "";
        this.f8565i = "";
        this.f8567k = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8569m = false;
        this.f8563g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8562f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8563g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8561e = (short) 0;
                this.f8568l = false;
                if (d0.strcmp2(jVar.h0(), "EventId")) {
                    this.f8571o = d0.strToGuid(jVar.m0());
                    this.f8568l = true;
                    if (t02 > 0) {
                        this.f8561e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventTimestamp")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f8566j = d0.resetTime(d0.nullDate());
                        this.f8558b = (byte) 1;
                    } else {
                        this.f8558b = (byte) 0;
                        this.f8566j = c.localUtil.ymdhmsToT((short) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) k.b(g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f8568l = true;
                    if (t02 > 0) {
                        this.f8561e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventStatus")) {
                    this.f8560d = (short) getnumericvalue(jVar.m0());
                    this.f8568l = true;
                    if (t02 > 0) {
                        this.f8561e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "EventErrors")) {
                    this.f8570n = jVar.m0();
                    this.f8568l = true;
                    if (t02 > 0) {
                        this.f8561e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mappings")) {
                    if (this.f8572p == null) {
                        this.f8572p = new p(SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem.class, "SynchronizationEventResultList.SynchronizationEventResultListItem.MappingsItem", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8572p.T(jVar, "Mappings", "MappingsItem");
                    }
                    this.f8568l = true;
                    if (t02 > 0) {
                        this.f8561e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Mappings")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8568l) {
                    this.f8561e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8562f = (short) (this.f8562f + 1);
                if (this.f8561e == 0 || this.f8569m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8563g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8562f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventerrors(String str) {
        this.f8557a = (byte) 0;
        this.f8570n = str;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventid(UUID uuid) {
        this.f8557a = (byte) 0;
        this.f8571o = uuid;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventstatus(short s10) {
        this.f8557a = (byte) 0;
        this.f8560d = s10;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Eventtimestamp(Date date) {
        this.f8558b = (byte) 0;
        this.f8557a = (byte) 0;
        this.f8566j = date;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Mappings(p pVar) {
        this.f8559c = (byte) 0;
        this.f8557a = (byte) 0;
        this.f8572p = pVar;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_Mappings_SetNull() {
        this.f8559c = (byte) 1;
        this.f8572p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        r12.p("xmlns", "GeneXus");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0213, code lost:
    
        if (h2.d0.strcmp(r14, "GeneXus") != 0) goto L18;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SynchronizationEventResultList.SynchronizationEventResultListItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("EventId", this.f8571o.toString());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (d0.dateCompare(d0.nullDate(), this.f8566j) && this.f8558b == 1) {
            kVar.s("EventTimestamp", "");
        } else {
            this.f8564h = "";
            this.f8565i = d0.trim(d0.str(d0.year(this.f8566j), 10, 0));
            this.f8564h += d0.substring("0000", 1, 4 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h += "-";
            this.f8565i = d0.trim(d0.str(d0.month(this.f8566j), 10, 0));
            this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h += "-";
            this.f8565i = d0.trim(d0.str(d0.day(this.f8566j), 10, 0));
            this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h += "T";
            this.f8565i = d0.trim(d0.str(d0.hour(this.f8566j), 10, 0));
            this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h += ":";
            this.f8565i = d0.trim(d0.str(d0.minute(this.f8566j), 10, 0));
            this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h += ":";
            this.f8565i = d0.trim(d0.str(d0.second(this.f8566j), 10, 0));
            String str3 = this.f8564h + d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
            this.f8564h = str3;
            kVar.s("EventTimestamp", str3);
        }
        kVar.s("EventStatus", d0.trim(d0.str(this.f8560d, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("EventErrors", this.f8570n);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8572p != null) {
            String str4 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8572p.f0(kVar, "Mappings", str4, "MappingsItem", str4);
        }
        kVar.t();
    }

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSynchronizationEventResultList_SynchronizationEventResultListItem");
        this.f8572p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem(u0 u0Var) {
        super(u0Var, "SdtSynchronizationEventResultList_SynchronizationEventResultListItem");
        this.f8572p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("EventId", this.f8571o, false, false);
        this.f8567k = this.f8566j;
        this.f8564h = "";
        this.f8565i = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f8564h += d0.substring("0000", 1, 4 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h += "-";
        this.f8565i = d0.trim(d0.str(d0.month(this.f8567k), 10, 0));
        this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h += "-";
        this.f8565i = d0.trim(d0.str(d0.day(this.f8567k), 10, 0));
        this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h += "T";
        this.f8565i = d0.trim(d0.str(d0.hour(this.f8567k), 10, 0));
        this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h += ":";
        this.f8565i = d0.trim(d0.str(d0.minute(this.f8567k), 10, 0));
        this.f8564h += d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h += ":";
        this.f8565i = d0.trim(d0.str(d0.second(this.f8567k), 10, 0));
        String str = this.f8564h + d0.substring("00", 1, 2 - d0.len(this.f8565i)) + this.f8565i;
        this.f8564h = str;
        AddObjectProperty("EventTimestamp", str, false, false);
        AddObjectProperty("EventStatus", Short.valueOf(this.f8560d), false, false);
        AddObjectProperty("EventErrors", this.f8570n, false, false);
        Object obj = this.f8572p;
        if (obj != null) {
            AddObjectProperty("Mappings", obj, false, false);
        }
    }
}
