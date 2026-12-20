package com.genexuscore.genexus.sd.media;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtVideoConversionParameters extends c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f8371k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8372a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f8373b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8374c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8375d;

    /* renamed from: e, reason: collision with root package name */
    protected short f8376e;

    /* renamed from: f, reason: collision with root package name */
    protected String f8377f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8378g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8379h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8380i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f8381j;

    public SdtVideoConversionParameters() {
        this(new u0(SdtVideoConversionParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8371k.get(str);
    }

    public boolean getgxTv_SdtVideoConversionParameters_Convertformat() {
        return this.f8378g;
    }

    public boolean getgxTv_SdtVideoConversionParameters_Reducequality() {
        return this.f8379h;
    }

    public short getgxTv_SdtVideoConversionParameters_Targetformat() {
        return this.f8374c;
    }

    public byte getgxTv_SdtVideoConversionParameters_Targetquality() {
        return this.f8373b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8381j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8372a = (byte) 1;
        this.f8377f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8381j = false;
        this.f8377f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8376e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8377f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8375d = (short) 0;
                this.f8380i = false;
                if (d0.strcmp2(jVar.h0(), "ConvertFormat")) {
                    this.f8378g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8380i = true;
                    if (t02 > 0) {
                        this.f8375d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TargetFormat")) {
                    this.f8374c = (short) getnumericvalue(jVar.m0());
                    this.f8380i = true;
                    if (t02 > 0) {
                        this.f8375d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ReduceQuality")) {
                    this.f8379h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8380i = true;
                    if (t02 > 0) {
                        this.f8375d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TargetQuality")) {
                    this.f8373b = (byte) getnumericvalue(jVar.m0());
                    this.f8380i = true;
                    if (t02 > 0) {
                        this.f8375d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8380i) {
                    this.f8375d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8376e = (short) (this.f8376e + 1);
                if (this.f8375d == 0 || this.f8381j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8377f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8376e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtVideoConversionParameters_Convertformat(boolean z10) {
        this.f8372a = (byte) 0;
        this.f8378g = z10;
    }

    public void setgxTv_SdtVideoConversionParameters_Reducequality(boolean z10) {
        this.f8372a = (byte) 0;
        this.f8379h = z10;
    }

    public void setgxTv_SdtVideoConversionParameters_Targetformat(short s10) {
        this.f8372a = (byte) 0;
        this.f8374c = s10;
    }

    public void setgxTv_SdtVideoConversionParameters_Targetquality(byte b10) {
        this.f8372a = (byte) 0;
        this.f8373b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "VideoConversionParameters";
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
        kVar.s("ConvertFormat", d0.booltostr(this.f8378g));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TargetFormat", d0.trim(d0.str(this.f8374c, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ReduceQuality", d0.booltostr(this.f8379h));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("TargetQuality", d0.trim(d0.str(this.f8373b, 1, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtVideoConversionParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtVideoConversionParameters");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtVideoConversionParameters(u0 u0Var) {
        super(u0Var, "SdtVideoConversionParameters");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ConvertFormat", Boolean.valueOf(this.f8378g), false, false);
        AddObjectProperty("TargetFormat", Short.valueOf(this.f8374c), false, false);
        AddObjectProperty("ReduceQuality", Boolean.valueOf(this.f8379h), false, false);
        AddObjectProperty("TargetQuality", Byte.valueOf(this.f8373b), false, false);
    }
}
