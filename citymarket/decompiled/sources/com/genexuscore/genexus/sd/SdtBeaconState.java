package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.k;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtBeaconState extends c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f8177l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8178a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8179b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f8180c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8181d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8182e;

    /* renamed from: f, reason: collision with root package name */
    protected int f8183f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f8184g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8185h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8186i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8187j;

    /* renamed from: k, reason: collision with root package name */
    protected SdtBeaconInfo f8188k;

    public SdtBeaconState() {
        this(new u0(SdtBeaconState.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8177l.get(str);
    }

    public SdtBeaconInfo getgxTv_SdtBeaconState_Beacon() {
        if (this.f8188k == null) {
            this.f8188k = new SdtBeaconInfo(this.remoteHandle, this.context);
        }
        this.f8178a = (byte) 0;
        this.f8179b = (byte) 0;
        return this.f8188k;
    }

    public boolean getgxTv_SdtBeaconState_Beacon_IsNull() {
        return this.f8188k == null;
    }

    public byte getgxTv_SdtBeaconState_Beacon_N() {
        return this.f8178a;
    }

    public BigDecimal getgxTv_SdtBeaconState_Distance() {
        return this.f8184g;
    }

    public byte getgxTv_SdtBeaconState_Proximity() {
        return this.f8180c;
    }

    public int getgxTv_SdtBeaconState_Signal() {
        return this.f8183f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8187j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8178a = (byte) 1;
        this.f8179b = (byte) 1;
        this.f8184g = k.f28513a;
        this.f8185h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8187j = false;
        this.f8185h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8182e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8185h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8181d = (short) 0;
                this.f8186i = false;
                if (d0.strcmp2(jVar.h0(), "Beacon")) {
                    if (this.f8188k == null) {
                        this.f8188k = new SdtBeaconInfo(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8188k.readxml(jVar, "Beacon");
                    this.f8186i = true;
                    if (readxml > 0) {
                        this.f8181d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Proximity")) {
                    this.f8180c = (byte) getnumericvalue(jVar.m0());
                    this.f8186i = true;
                    if (t02 > 0) {
                        this.f8181d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distance")) {
                    this.f8184g = k.f(jVar.m0());
                    this.f8186i = true;
                    if (t02 > 0) {
                        this.f8181d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Signal")) {
                    this.f8183f = (int) getnumericvalue(jVar.m0());
                    this.f8186i = true;
                    if (t02 > 0) {
                        this.f8181d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8186i) {
                    this.f8181d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8182e = (short) (this.f8182e + 1);
                if (this.f8181d == 0 || this.f8187j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8185h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8182e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtBeaconState_Beacon(SdtBeaconInfo sdtBeaconInfo) {
        this.f8178a = (byte) 0;
        this.f8179b = (byte) 0;
        this.f8188k = sdtBeaconInfo;
    }

    public void setgxTv_SdtBeaconState_Beacon_SetNull() {
        this.f8178a = (byte) 1;
        this.f8188k = null;
    }

    public void setgxTv_SdtBeaconState_Distance(BigDecimal bigDecimal) {
        this.f8179b = (byte) 0;
        this.f8184g = bigDecimal;
    }

    public void setgxTv_SdtBeaconState_Proximity(byte b10) {
        this.f8179b = (byte) 0;
        this.f8180c = b10;
    }

    public void setgxTv_SdtBeaconState_Signal(int i10) {
        this.f8179b = (byte) 0;
        this.f8183f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "BeaconState";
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
        if (this.f8188k != null) {
            this.f8188k.writexml(kVar, "Beacon", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.s("Proximity", d0.trim(d0.str(this.f8180c, 1, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Distance", d0.trim(d0.strNoRound(this.f8184g, 8, 3)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("Signal", d0.trim(d0.str(this.f8183f, 8, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtBeaconState(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtBeaconState");
        this.f8188k = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtBeaconState(u0 u0Var) {
        super(u0Var, "SdtBeaconState");
        this.f8188k = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtBeaconInfo sdtBeaconInfo = this.f8188k;
        if (sdtBeaconInfo != null) {
            AddObjectProperty("Beacon", sdtBeaconInfo, false, false);
        }
        AddObjectProperty("Proximity", Byte.valueOf(this.f8180c), false, false);
        AddObjectProperty("Distance", this.f8184g, false, false);
        AddObjectProperty("Signal", Integer.valueOf(this.f8183f), false, false);
    }
}
