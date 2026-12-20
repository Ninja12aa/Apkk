package com.genexuscore.genexus.sd;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtBeaconProximityAlert extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8156k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8157a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8158b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8159c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8160d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8161e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8162f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8163g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8164h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8165i;

    /* renamed from: j, reason: collision with root package name */
    protected SdtBeaconRegion f8166j;

    public SdtBeaconProximityAlert() {
        this(new u0(SdtBeaconProximityAlert.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8156k.get(str);
    }

    public SdtBeaconRegion getgxTv_SdtBeaconProximityAlert_Beaconregion() {
        if (this.f8166j == null) {
            this.f8166j = new SdtBeaconRegion(this.remoteHandle, this.context);
        }
        this.f8157a = (byte) 0;
        this.f8158b = (byte) 0;
        return this.f8166j;
    }

    public boolean getgxTv_SdtBeaconProximityAlert_Beaconregion_IsNull() {
        return this.f8166j == null;
    }

    public byte getgxTv_SdtBeaconProximityAlert_Beaconregion_N() {
        return this.f8157a;
    }

    public boolean getgxTv_SdtBeaconProximityAlert_Notifyonentry() {
        return this.f8162f;
    }

    public boolean getgxTv_SdtBeaconProximityAlert_Notifyonexit() {
        return this.f8163g;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8157a = (byte) 1;
        this.f8158b = (byte) 1;
        this.f8161e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8165i = false;
        this.f8161e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8160d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8161e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8159c = (short) 0;
                this.f8164h = false;
                if (d0.strcmp2(jVar.h0(), "BeaconRegion")) {
                    if (this.f8166j == null) {
                        this.f8166j = new SdtBeaconRegion(this.remoteHandle, this.context);
                    }
                    short readxml = this.f8166j.readxml(jVar, "BeaconRegion");
                    this.f8164h = true;
                    if (readxml > 0) {
                        this.f8159c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NotifyOnEntry")) {
                    this.f8162f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8164h = true;
                    if (t02 > 0) {
                        this.f8159c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NotifyOnExit")) {
                    this.f8163g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8164h = true;
                    if (t02 > 0) {
                        this.f8159c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8164h) {
                    this.f8159c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8160d = (short) (this.f8160d + 1);
                if (this.f8159c == 0 || this.f8165i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8161e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8160d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtBeaconProximityAlert_Beaconregion(SdtBeaconRegion sdtBeaconRegion) {
        this.f8157a = (byte) 0;
        this.f8158b = (byte) 0;
        this.f8166j = sdtBeaconRegion;
    }

    public void setgxTv_SdtBeaconProximityAlert_Beaconregion_SetNull() {
        this.f8157a = (byte) 1;
        this.f8166j = null;
    }

    public void setgxTv_SdtBeaconProximityAlert_Notifyonentry(boolean z10) {
        this.f8158b = (byte) 0;
        this.f8162f = z10;
    }

    public void setgxTv_SdtBeaconProximityAlert_Notifyonexit(boolean z10) {
        this.f8158b = (byte) 0;
        this.f8163g = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "BeaconProximityAlert";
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
        if (this.f8166j != null) {
            this.f8166j.writexml(kVar, "BeaconRegion", d0.strcmp(str2, "GeneXus") == 0 ? "[*:nosend]GeneXus" : "GeneXus");
        }
        kVar.s("NotifyOnEntry", d0.booltostr(this.f8162f));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("NotifyOnExit", d0.booltostr(this.f8163g));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtBeaconProximityAlert(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtBeaconProximityAlert");
        this.f8166j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtBeaconProximityAlert(u0 u0Var) {
        super(u0Var, "SdtBeaconProximityAlert");
        this.f8166j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        SdtBeaconRegion sdtBeaconRegion = this.f8166j;
        if (sdtBeaconRegion != null) {
            AddObjectProperty("BeaconRegion", sdtBeaconRegion, false, false);
        }
        AddObjectProperty("NotifyOnEntry", Boolean.valueOf(this.f8162f), false, false);
        AddObjectProperty("NotifyOnExit", Boolean.valueOf(this.f8163g), false, false);
    }
}
