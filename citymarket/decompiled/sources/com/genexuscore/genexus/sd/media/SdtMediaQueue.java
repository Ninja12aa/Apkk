package com.genexuscore.genexus.sd.media;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMediaQueue extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8350j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8351a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8352b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8353c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8354d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8355e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8356f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8357g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8358h;

    /* renamed from: i, reason: collision with root package name */
    protected p f8359i;

    public SdtMediaQueue() {
        this(new u0(SdtMediaQueue.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8350j.get(str);
    }

    public p getgxTv_SdtMediaQueue_Items() {
        if (this.f8359i == null) {
            this.f8359i = new p(SdtMediaItem.class, "MediaItem", "GeneXus", this.remoteHandle);
        }
        this.f8352b = (byte) 0;
        this.f8351a = (byte) 0;
        return this.f8359i;
    }

    public boolean getgxTv_SdtMediaQueue_Items_IsNull() {
        return this.f8359i == null;
    }

    public byte getgxTv_SdtMediaQueue_Items_N() {
        return this.f8352b;
    }

    public String getgxTv_SdtMediaQueue_Title() {
        return this.f8358h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8358h = "";
        this.f8351a = (byte) 1;
        this.f8352b = (byte) 1;
        this.f8355e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8357g = false;
        this.f8355e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8354d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8355e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8353c = (short) 0;
                this.f8356f = false;
                if (d0.strcmp2(jVar.h0(), "Title")) {
                    this.f8358h = jVar.m0();
                    this.f8356f = true;
                    if (t02 > 0) {
                        this.f8353c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Items")) {
                    if (this.f8359i == null) {
                        this.f8359i = new p(SdtMediaItem.class, "MediaItem", "GeneXus", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f8359i.T(jVar, "Items", "Item");
                    }
                    this.f8356f = true;
                    if (t02 > 0) {
                        this.f8353c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Items")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f8356f) {
                    this.f8353c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8354d = (short) (this.f8354d + 1);
                if (this.f8353c == 0 || this.f8357g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8355e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8354d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMediaQueue_Items(p pVar) {
        this.f8352b = (byte) 0;
        this.f8351a = (byte) 0;
        this.f8359i = pVar;
    }

    public void setgxTv_SdtMediaQueue_Items_SetNull() {
        this.f8352b = (byte) 1;
        this.f8359i = null;
    }

    public void setgxTv_SdtMediaQueue_Title(String str) {
        this.f8351a = (byte) 0;
        this.f8358h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MediaQueue";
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
        kVar.s("Title", this.f8358h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8359i != null) {
            String str3 = d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus";
            this.f8359i.f0(kVar, "Items", str3, "Item", str3);
        }
        kVar.t();
    }

    public SdtMediaQueue(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMediaQueue");
        this.f8359i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMediaQueue(u0 u0Var) {
        super(u0Var, "SdtMediaQueue");
        this.f8359i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Title", this.f8358h, false, false);
        p pVar = this.f8359i;
        if (pVar != null) {
            AddObjectProperty("Items", pVar, false, false);
        }
    }
}
