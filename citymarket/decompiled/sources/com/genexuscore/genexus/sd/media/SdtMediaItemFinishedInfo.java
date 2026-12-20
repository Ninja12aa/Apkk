package com.genexuscore.genexus.sd.media;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMediaItemFinishedInfo extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8330k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8331a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8332b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8333c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8334d;

    /* renamed from: e, reason: collision with root package name */
    protected int f8335e;

    /* renamed from: f, reason: collision with root package name */
    protected long f8336f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8337g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8338h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8339i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8340j;

    public SdtMediaItemFinishedInfo() {
        this(new u0(SdtMediaItemFinishedInfo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8330k.get(str);
    }

    public String getgxTv_SdtMediaItemFinishedInfo_Itemid() {
        return this.f8340j;
    }

    public int getgxTv_SdtMediaItemFinishedInfo_Queueposition() {
        return this.f8335e;
    }

    public short getgxTv_SdtMediaItemFinishedInfo_Reason() {
        return this.f8332b;
    }

    public long getgxTv_SdtMediaItemFinishedInfo_Trackposition() {
        return this.f8336f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8339i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8340j = "";
        this.f8331a = (byte) 1;
        this.f8337g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8339i = false;
        this.f8337g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8334d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8337g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8333c = (short) 0;
                this.f8338h = false;
                if (d0.strcmp2(jVar.h0(), "ItemId")) {
                    this.f8340j = jVar.m0();
                    this.f8338h = true;
                    if (t02 > 0) {
                        this.f8333c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "QueuePosition")) {
                    this.f8335e = (int) getnumericvalue(jVar.m0());
                    this.f8338h = true;
                    if (t02 > 0) {
                        this.f8333c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TrackPosition")) {
                    this.f8336f = getnumericvalue(jVar.m0());
                    this.f8338h = true;
                    if (t02 > 0) {
                        this.f8333c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Reason")) {
                    this.f8332b = (short) getnumericvalue(jVar.m0());
                    this.f8338h = true;
                    if (t02 > 0) {
                        this.f8333c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8338h) {
                    this.f8333c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8334d = (short) (this.f8334d + 1);
                if (this.f8333c == 0 || this.f8339i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8337g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8334d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMediaItemFinishedInfo_Itemid(String str) {
        this.f8331a = (byte) 0;
        this.f8340j = str;
    }

    public void setgxTv_SdtMediaItemFinishedInfo_Queueposition(int i10) {
        this.f8331a = (byte) 0;
        this.f8335e = i10;
    }

    public void setgxTv_SdtMediaItemFinishedInfo_Reason(short s10) {
        this.f8331a = (byte) 0;
        this.f8332b = s10;
    }

    public void setgxTv_SdtMediaItemFinishedInfo_Trackposition(long j10) {
        this.f8331a = (byte) 0;
        this.f8336f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MediaItemFinishedInfo";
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
        kVar.s("ItemId", this.f8340j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("QueuePosition", d0.trim(d0.str(this.f8335e, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TrackPosition", d0.trim(d0.str(this.f8336f, 12, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Reason", d0.trim(d0.str(this.f8332b, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtMediaItemFinishedInfo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMediaItemFinishedInfo");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMediaItemFinishedInfo(u0 u0Var) {
        super(u0Var, "SdtMediaItemFinishedInfo");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ItemId", this.f8340j, false, false);
        AddObjectProperty("QueuePosition", Integer.valueOf(this.f8335e), false, false);
        AddObjectProperty("TrackPosition", Long.valueOf(this.f8336f), false, false);
        AddObjectProperty("Reason", Short.valueOf(this.f8332b), false, false);
    }
}
