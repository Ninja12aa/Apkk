package com.genexuscore.genexus.sd.synchronization;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8573j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8574a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8575b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8576c;

    /* renamed from: d, reason: collision with root package name */
    protected String f8577d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8578e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8579f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8580g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8581h;

    /* renamed from: i, reason: collision with root package name */
    protected String f8582i;

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem() {
        this(new u0(SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8573j.get(str);
    }

    public String getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Conditions() {
        return this.f8581h;
    }

    public String getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Table() {
        return this.f8582i;
    }

    public String getgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Updates() {
        return this.f8580g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8582i = "";
        this.f8574a = (byte) 1;
        this.f8580g = "";
        this.f8581h = "";
        this.f8577d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8579f = false;
        this.f8577d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8576c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8577d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8575b = (short) 0;
                this.f8578e = false;
                if (d0.strcmp2(jVar.h0(), "Table")) {
                    this.f8582i = jVar.m0();
                    this.f8578e = true;
                    if (t02 > 0) {
                        this.f8575b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Updates")) {
                    this.f8580g = jVar.m0();
                    this.f8578e = true;
                    if (t02 > 0) {
                        this.f8575b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Conditions")) {
                    this.f8581h = jVar.m0();
                    this.f8578e = true;
                    if (t02 > 0) {
                        this.f8575b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8578e) {
                    this.f8575b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8576c = (short) (this.f8576c + 1);
                if (this.f8575b == 0 || this.f8579f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8577d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8576c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Conditions(String str) {
        this.f8574a = (byte) 0;
        this.f8581h = str;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Table(String str) {
        this.f8574a = (byte) 0;
        this.f8582i = str;
    }

    public void setgxTv_SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem_Updates(String str) {
        this.f8574a = (byte) 0;
        this.f8580g = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SynchronizationEventResultList.SynchronizationEventResultListItem.MappingsItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Table", this.f8582i);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Updates", this.f8580g);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Conditions", this.f8581h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem(u0 u0Var) {
        super(u0Var, "SdtSynchronizationEventResultList_SynchronizationEventResultListItem_MappingsItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Table", this.f8582i, false, false);
        AddObjectProperty("Updates", this.f8580g, false, false);
        AddObjectProperty("Conditions", this.f8581h, false, false);
    }
}
