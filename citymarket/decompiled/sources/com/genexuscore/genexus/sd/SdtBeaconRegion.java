package com.genexuscore.genexus.sd;

import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtBeaconRegion extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8167j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8168a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8169b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8170c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8171d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8172e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8173f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8174g;

    /* renamed from: h, reason: collision with root package name */
    protected String f8175h;

    /* renamed from: i, reason: collision with root package name */
    protected SdtBeaconInfo f8176i;

    public SdtBeaconRegion() {
        this(new u0(SdtBeaconRegion.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8167j.get(str);
    }

    public SdtBeaconInfo getgxTv_SdtBeaconRegion_Beaconmatch() {
        if (this.f8176i == null) {
            this.f8176i = new SdtBeaconInfo(this.remoteHandle, this.context);
        }
        this.f8169b = (byte) 0;
        this.f8168a = (byte) 0;
        return this.f8176i;
    }

    public boolean getgxTv_SdtBeaconRegion_Beaconmatch_IsNull() {
        return this.f8176i == null;
    }

    public byte getgxTv_SdtBeaconRegion_Beaconmatch_N() {
        return this.f8169b;
    }

    public String getgxTv_SdtBeaconRegion_Identifier() {
        return this.f8175h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8175h = "";
        this.f8168a = (byte) 1;
        this.f8169b = (byte) 1;
        this.f8172e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8174g = false;
        this.f8172e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8171d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8172e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8170c = (short) 0;
                this.f8173f = false;
                if (d0.strcmp2(jVar.h0(), "Identifier")) {
                    this.f8175h = jVar.m0();
                    this.f8173f = true;
                    if (t02 > 0) {
                        this.f8170c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "BeaconMatch")) {
                    if (this.f8176i == null) {
                        this.f8176i = new SdtBeaconInfo(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8176i.readxml(jVar, "BeaconMatch");
                    this.f8173f = true;
                    if (readxml > 0) {
                        this.f8170c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8173f) {
                    this.f8170c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8171d = (short) (this.f8171d + 1);
                if (this.f8170c == 0 || this.f8174g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8172e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8171d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtBeaconRegion_Beaconmatch(SdtBeaconInfo sdtBeaconInfo) {
        this.f8169b = (byte) 0;
        this.f8168a = (byte) 0;
        this.f8176i = sdtBeaconInfo;
    }

    public void setgxTv_SdtBeaconRegion_Beaconmatch_SetNull() {
        this.f8169b = (byte) 1;
        this.f8176i = null;
    }

    public void setgxTv_SdtBeaconRegion_Identifier(String str) {
        this.f8168a = (byte) 0;
        this.f8175h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtBeaconRegion(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtBeaconRegion");
        this.f8176i = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "BeaconRegion";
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
        kVar.s("Identifier", this.f8175h);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        if (this.f8176i != null) {
            this.f8176i.writexml(kVar, "BeaconMatch", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.t();
    }

    public SdtBeaconRegion(u0 u0Var) {
        super(u0Var, "SdtBeaconRegion");
        this.f8176i = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Identifier", this.f8175h, false, false);
        SdtBeaconInfo sdtBeaconInfo = this.f8176i;
        if (sdtBeaconInfo != null) {
            AddObjectProperty("BeaconMatch", sdtBeaconInfo, false, false);
        }
    }
}
