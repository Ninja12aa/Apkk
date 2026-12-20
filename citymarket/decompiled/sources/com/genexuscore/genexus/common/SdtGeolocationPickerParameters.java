package com.genexuscore.genexus.common;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtGeolocationPickerParameters extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f7993j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f7994a;

    /* renamed from: b, reason: collision with root package name */
    protected short f7995b;

    /* renamed from: c, reason: collision with root package name */
    protected short f7996c;

    /* renamed from: d, reason: collision with root package name */
    protected short f7997d;

    /* renamed from: e, reason: collision with root package name */
    protected String f7998e;

    /* renamed from: f, reason: collision with root package name */
    protected String f7999f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8000g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8001h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f8002i;

    public SdtGeolocationPickerParameters() {
        this(new u0(SdtGeolocationPickerParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f7993j.get(str);
    }

    public String getgxTv_SdtGeolocationPickerParameters_Initiallocation() {
        return this.f7998e;
    }

    public short getgxTv_SdtGeolocationPickerParameters_Maptype() {
        return this.f7995b;
    }

    public boolean getgxTv_SdtGeolocationPickerParameters_Showmylocation() {
        return this.f8000g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8002i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f7998e = "";
        this.f7994a = (byte) 1;
        this.f7999f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8002i = false;
        this.f7999f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f7997d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f7999f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f7996c = (short) 0;
                this.f8001h = false;
                if (d0.strcmp2(jVar.h0(), "InitialLocation")) {
                    this.f7998e = jVar.m0();
                    this.f8001h = true;
                    if (t02 > 0) {
                        this.f7996c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MapType")) {
                    this.f7995b = (short) getnumericvalue(jVar.m0());
                    this.f8001h = true;
                    if (t02 > 0) {
                        this.f7996c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ShowMyLocation")) {
                    this.f8000g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8001h = true;
                    if (t02 > 0) {
                        this.f7996c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8001h) {
                    this.f7996c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f7997d = (short) (this.f7997d + 1);
                if (this.f7996c == 0 || this.f8002i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f7999f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f7997d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtGeolocationPickerParameters_Initiallocation(String str) {
        this.f7994a = (byte) 0;
        this.f7998e = str;
    }

    public void setgxTv_SdtGeolocationPickerParameters_Maptype(short s10) {
        this.f7994a = (byte) 0;
        this.f7995b = s10;
    }

    public void setgxTv_SdtGeolocationPickerParameters_Showmylocation(boolean z10) {
        this.f7994a = (byte) 0;
        this.f8000g = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "GeolocationPickerParameters";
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
        kVar.s("InitialLocation", this.f7998e);
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("MapType", d0.trim(d0.str(this.f7995b, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ShowMyLocation", d0.booltostr(this.f8000g));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtGeolocationPickerParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtGeolocationPickerParameters");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtGeolocationPickerParameters(u0 u0Var) {
        super(u0Var, "SdtGeolocationPickerParameters");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("InitialLocation", this.f7998e, false, false);
        AddObjectProperty("MapType", Short.valueOf(this.f7995b), false, false);
        AddObjectProperty("ShowMyLocation", Boolean.valueOf(this.f8000g), false, false);
    }
}
