package com.genexuscore.genexus.sd.notifications;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocalNotificationsInfo_Item_Event extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8399j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8400a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8401b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8402c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8403d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8404e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8405f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8406g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8407h;

    /* renamed from: i, reason: collision with root package name */
    protected p f8408i;

    public SdtLocalNotificationsInfo_Item_Event() {
        this(new u0(SdtLocalNotificationsInfo_Item_Event.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8399j.get(str);
    }

    public String getgxTv_SdtLocalNotificationsInfo_Item_Event_Name() {
        return this.f8407h;
    }

    public p getgxTv_SdtLocalNotificationsInfo_Item_Event_Parameters() {
        if (this.f8408i == null) {
            this.f8408i = new p(SdtLocalNotificationsInfo_Item_Event_Item.class, "LocalNotificationsInfo.Item.Event.Item", "GeneXus", this.remoteHandle);
        }
        this.f8401b = (byte) 0;
        this.f8400a = (byte) 0;
        return this.f8408i;
    }

    public boolean getgxTv_SdtLocalNotificationsInfo_Item_Event_Parameters_IsNull() {
        return this.f8408i == null;
    }

    public byte getgxTv_SdtLocalNotificationsInfo_Item_Event_Parameters_N() {
        return this.f8401b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8407h = "";
        this.f8400a = (byte) 1;
        this.f8401b = (byte) 1;
        this.f8404e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8406g = false;
        this.f8404e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8403d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8404e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8402c = (short) 0;
                this.f8405f = false;
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f8407h = jVar.m0();
                    this.f8405f = true;
                    if (t02 > 0) {
                        this.f8402c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Parameters")) {
                    if (this.f8408i == null) {
                        this.f8408i = new p(SdtLocalNotificationsInfo_Item_Event_Item.class, "LocalNotificationsInfo.Item.Event.Item", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8408i.T(jVar, "Parameters", "Item");
                    }
                    this.f8405f = true;
                    if (t02 > 0) {
                        this.f8402c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Parameters")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8405f) {
                    this.f8402c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8403d = (short) (this.f8403d + 1);
                if (this.f8402c == 0 || this.f8406g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8404e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8403d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_Name(String str) {
        this.f8400a = (byte) 0;
        this.f8407h = str;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_Parameters(p pVar) {
        this.f8401b = (byte) 0;
        this.f8400a = (byte) 0;
        this.f8408i = pVar;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_Parameters_SetNull() {
        this.f8401b = (byte) 1;
        this.f8408i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtLocalNotificationsInfo_Item_Event(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocalNotificationsInfo_Item_Event");
        this.f8408i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocalNotificationsInfo.Item.Event";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Name", this.f8407h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8408i != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8408i.f0(kVar, "Parameters", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtLocalNotificationsInfo_Item_Event(u0 u0Var) {
        super(u0Var, "SdtLocalNotificationsInfo_Item_Event");
        this.f8408i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Name", this.f8407h, false, false);
        p pVar = this.f8408i;
        if (pVar != null) {
            AddObjectProperty("Parameters", pVar, false, false);
        }
    }
}
