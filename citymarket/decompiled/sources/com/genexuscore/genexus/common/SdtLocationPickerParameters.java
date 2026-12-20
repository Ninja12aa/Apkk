package com.genexuscore.genexus.common;

import com.genexus.android.websockets.WebSocketClient;
import com.genexus.xml.c;
import com.genexus.xml.j;
import com.genexus.xml.k;
import h2.d0;
import h2.f0;
import h2.s;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SdtLocationPickerParameters extends c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f8038j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f8039a;

    /* renamed from: b, reason: collision with root package name */
    protected short f8040b;

    /* renamed from: c, reason: collision with root package name */
    protected short f8041c;

    /* renamed from: d, reason: collision with root package name */
    protected short f8042d;

    /* renamed from: e, reason: collision with root package name */
    protected String f8043e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f8044f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f8045g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8046h;

    /* renamed from: i, reason: collision with root package name */
    protected s f8047i;

    public SdtLocationPickerParameters() {
        this(new u0(SdtLocationPickerParameters.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f8038j.get(str);
    }

    public s getgxTv_SdtLocationPickerParameters_Initiallocation() {
        return this.f8047i;
    }

    public short getgxTv_SdtLocationPickerParameters_Maptype() {
        return this.f8040b;
    }

    public boolean getgxTv_SdtLocationPickerParameters_Showmylocation() {
        return this.f8044f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f8046h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f8047i = new s();
        this.f8039a = (byte) 1;
        this.f8043e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f8046h = false;
        this.f8043e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f8042d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f8043e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f8041c = (short) 0;
                this.f8045g = false;
                if (d0.strcmp2(jVar.h0(), "InitialLocation")) {
                    this.f8047i = new s(jVar.m0());
                    this.f8045g = true;
                    if (t02 > 0) {
                        this.f8041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MapType")) {
                    this.f8040b = (short) getnumericvalue(jVar.m0());
                    this.f8045g = true;
                    if (t02 > 0) {
                        this.f8041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ShowMyLocation")) {
                    this.f8044f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f8045g = true;
                    if (t02 > 0) {
                        this.f8041c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f8045g) {
                    this.f8041c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f8042d = (short) (this.f8042d + 1);
                if (this.f8041c == 0 || this.f8046h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f8043e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f8042d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtLocationPickerParameters_Initiallocation(s sVar) {
        this.f8039a = (byte) 0;
        this.f8047i = sVar;
    }

    public void setgxTv_SdtLocationPickerParameters_Maptype(short s10) {
        this.f8039a = (byte) 0;
        this.f8040b = s10;
    }

    public void setgxTv_SdtLocationPickerParameters_Showmylocation(boolean z10) {
        this.f8039a = (byte) 0;
        this.f8044f = z10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "LocationPickerParameters";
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
        kVar.s("InitialLocation", this.f8047i.j());
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("MapType", d0.trim(d0.str(this.f8040b, 4, 0)));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.s("ShowMyLocation", d0.booltostr(this.f8044f));
        if (d0.strcmp(str2, "GeneXus") != 0) {
            kVar.p("xmlns", "GeneXus");
        }
        kVar.t();
    }

    public SdtLocationPickerParameters(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtLocationPickerParameters");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtLocationPickerParameters(u0 u0Var) {
        super(u0Var, "SdtLocationPickerParameters");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("InitialLocation", this.f8047i, false, false);
        AddObjectProperty("MapType", Short.valueOf(this.f8040b), false, false);
        AddObjectProperty("ShowMyLocation", Boolean.valueOf(this.f8044f), false, false);
    }
}
