package com.genexuscore.genexus.sd.media;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtMediaQueueState extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8360k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8361a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8362b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8363c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8364d;

    /* renamed from: e, reason: collision with root package name */
    protected int f8365e;

    /* renamed from: f, reason: collision with root package name */
    protected long f8366f;

    /* renamed from: g, reason: collision with root package name */
    protected String f8367g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8368h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8369i;

    /* renamed from: j, reason: collision with root package name */
    protected String f8370j;

    public SdtMediaQueueState() {
        this(new u0(SdtMediaQueueState.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8360k.get(str);
    }

    public String getgxTv_SdtMediaQueueState_Mediaid() {
        return this.f8370j;
    }

    public int getgxTv_SdtMediaQueueState_Queueposition() {
        return this.f8365e;
    }

    public short getgxTv_SdtMediaQueueState_State() {
        return this.f8362b;
    }

    public long getgxTv_SdtMediaQueueState_Trackposition() {
        return this.f8366f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8369i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8361a = (byte) 1;
        this.f8370j = "";
        this.f8367g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8369i = false;
        this.f8367g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8364d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8367g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8363c = (short) 0;
                this.f8368h = false;
                if (d0.strcmp2(jVar.h0(), "State")) {
                    this.f8362b = (short) getnumericvalue(jVar.m0());
                    this.f8368h = true;
                    if (t02 > 0) {
                        this.f8363c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MediaId")) {
                    this.f8370j = jVar.m0();
                    this.f8368h = true;
                    if (t02 > 0) {
                        this.f8363c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "QueuePosition")) {
                    this.f8365e = (int) getnumericvalue(jVar.m0());
                    this.f8368h = true;
                    if (t02 > 0) {
                        this.f8363c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TrackPosition")) {
                    this.f8366f = getnumericvalue(jVar.m0());
                    this.f8368h = true;
                    if (t02 > 0) {
                        this.f8363c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8368h) {
                    this.f8363c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8364d = (short) (this.f8364d + 1);
                if (this.f8363c == 0 || this.f8369i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8367g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8364d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtMediaQueueState_Mediaid(String str) {
        this.f8361a = (byte) 0;
        this.f8370j = str;
    }

    public void setgxTv_SdtMediaQueueState_Queueposition(int i10) {
        this.f8361a = (byte) 0;
        this.f8365e = i10;
    }

    public void setgxTv_SdtMediaQueueState_State(short s10) {
        this.f8361a = (byte) 0;
        this.f8362b = s10;
    }

    public void setgxTv_SdtMediaQueueState_Trackposition(long j10) {
        this.f8361a = (byte) 0;
        this.f8366f = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "MediaQueueState";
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
        kVar.s("State", d0.trim(d0.str(this.f8362b, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("MediaId", this.f8370j);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("QueuePosition", d0.trim(d0.str(this.f8365e, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TrackPosition", d0.trim(d0.str(this.f8366f, 12, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtMediaQueueState(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtMediaQueueState");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtMediaQueueState(u0 u0Var) {
        super(u0Var, "SdtMediaQueueState");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("State", Short.valueOf(this.f8362b), false, false);
        AddObjectProperty("MediaId", this.f8370j, false, false);
        AddObjectProperty("QueuePosition", Integer.valueOf(this.f8365e), false, false);
        AddObjectProperty("TrackPosition", Long.valueOf(this.f8366f), false, false);
    }
}
