package com.genexuscore.genexus.sd.notifications;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocalNotificationsInfo_Item_Event_Item extends c {

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f8409i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8410a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8411b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8412c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8413d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8414e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8415f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8416g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8417h;

    public SdtLocalNotificationsInfo_Item_Event_Item() {
        this(new u0(SdtLocalNotificationsInfo_Item_Event_Item.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8409i.get(str);
    }

    public String getgxTv_SdtLocalNotificationsInfo_Item_Event_Item_Name() {
        return this.f8416g;
    }

    public String getgxTv_SdtLocalNotificationsInfo_Item_Event_Item_Value() {
        return this.f8417h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8416g = "";
        this.f8410a = (byte) 1;
        this.f8417h = "";
        this.f8413d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8415f = false;
        this.f8413d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8412c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8413d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8411b = (short) 0;
                this.f8414e = false;
                if (d0.strcmp2(jVar.h0(), "Name")) {
                    this.f8416g = jVar.m0();
                    this.f8414e = true;
                    if (t02 > 0) {
                        this.f8411b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), PropertyTypeAPI.PROPERTY_VALUE)) {
                    this.f8417h = jVar.m0();
                    this.f8414e = true;
                    if (t02 > 0) {
                        this.f8411b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8414e) {
                    this.f8411b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8412c = (short) (this.f8412c + 1);
                if (this.f8411b == 0 || this.f8415f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8413d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8412c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_Item_Name(String str) {
        this.f8410a = (byte) 0;
        this.f8416g = str;
    }

    public void setgxTv_SdtLocalNotificationsInfo_Item_Event_Item_Value(String str) {
        this.f8410a = (byte) 0;
        this.f8417h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocalNotificationsInfo.Item.Event.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Name", this.f8416g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s(PropertyTypeAPI.PROPERTY_VALUE, this.f8417h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtLocalNotificationsInfo_Item_Event_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocalNotificationsInfo_Item_Event_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocalNotificationsInfo_Item_Event_Item(u0 u0Var) {
        super(u0Var, "SdtLocalNotificationsInfo_Item_Event_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Name", this.f8416g, false, false);
        AddObjectProperty(PropertyTypeAPI.PROPERTY_VALUE, this.f8417h, false, false);
    }
}
