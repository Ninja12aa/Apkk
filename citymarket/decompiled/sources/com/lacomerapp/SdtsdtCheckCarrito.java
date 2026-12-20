package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCheckCarrito extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f15790q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15791a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15792b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15793c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15794d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f15795e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15796f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15797g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15798h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15799i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15800j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15801k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15802l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15803m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15804n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15805o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15806p;

    public SdtsdtCheckCarrito() {
        this(new u0(SdtsdtCheckCarrito.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15790q.get(str);
    }

    @k0
    public String getgxTv_SdtsdtCheckCarrito_Alwayson() {
        return this.f15806p;
    }

    public String getgxTv_SdtsdtCheckCarrito_Alwayson_gxi() {
        return this.f15803m;
    }

    public String getgxTv_SdtsdtCheckCarrito_Animationloader() {
        return this.f15801k;
    }

    public String getgxTv_SdtsdtCheckCarrito_Clase() {
        return this.f15804n;
    }

    public String getgxTv_SdtsdtCheckCarrito_Formatoapp() {
        return this.f15800j;
    }

    public boolean getgxTv_SdtsdtCheckCarrito_Isloginbio() {
        return this.f15796f;
    }

    public boolean getgxTv_SdtsdtCheckCarrito_Ismsi() {
        return this.f15795e;
    }

    public boolean getgxTv_SdtsdtCheckCarrito_Issuggestedart() {
        return this.f15797g;
    }

    @k0
    public String getgxTv_SdtsdtCheckCarrito_Logo() {
        return this.f15805o;
    }

    public String getgxTv_SdtsdtCheckCarrito_Logo_gxi() {
        return this.f15802l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15800j = "";
        this.f15791a = (byte) 1;
        this.f15801k = "";
        this.f15805o = "";
        this.f15802l = "";
        this.f15806p = "";
        this.f15803m = "";
        this.f15804n = "";
        this.f15794d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15799i = false;
        this.f15794d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15793c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15794d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15792b = (short) 0;
                this.f15798h = false;
                if (d0.strcmp2(jVar.h0(), "FormatoApp")) {
                    this.f15800j = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AnimationLoader")) {
                    this.f15801k = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsMSI")) {
                    this.f15795e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsLoginBio")) {
                    this.f15796f = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSuggestedArt")) {
                    this.f15797g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f15805o = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f15802l = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AlwaysOn")) {
                    this.f15806p = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AlwaysOn_GXI")) {
                    this.f15803m = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clase")) {
                    this.f15804n = jVar.m0();
                    this.f15798h = true;
                    if (t02 > 0) {
                        this.f15792b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15798h) {
                    this.f15792b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15793c = (short) (this.f15793c + 1);
                if (this.f15792b == 0 || this.f15799i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15794d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15793c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCheckCarrito_Alwayson(String str) {
        this.f15791a = (byte) 0;
        this.f15806p = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Alwayson_gxi(String str) {
        this.f15791a = (byte) 0;
        this.f15803m = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Animationloader(String str) {
        this.f15791a = (byte) 0;
        this.f15801k = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Clase(String str) {
        this.f15791a = (byte) 0;
        this.f15804n = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Formatoapp(String str) {
        this.f15791a = (byte) 0;
        this.f15800j = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Isloginbio(boolean z10) {
        this.f15791a = (byte) 0;
        this.f15796f = z10;
    }

    public void setgxTv_SdtsdtCheckCarrito_Ismsi(boolean z10) {
        this.f15791a = (byte) 0;
        this.f15795e = z10;
    }

    public void setgxTv_SdtsdtCheckCarrito_Issuggestedart(boolean z10) {
        this.f15791a = (byte) 0;
        this.f15797g = z10;
    }

    public void setgxTv_SdtsdtCheckCarrito_Logo(String str) {
        this.f15791a = (byte) 0;
        this.f15805o = str;
    }

    public void setgxTv_SdtsdtCheckCarrito_Logo_gxi(String str) {
        this.f15791a = (byte) 0;
        this.f15802l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCheckCarrito";
        }
        if (d0.strcmp("", str2) == 0) {
            str2 = "LaComerApp_PerfHorario";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("FormatoApp", this.f15800j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AnimationLoader", this.f15801k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsMSI", d0.booltostr(this.f15795e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsLoginBio", d0.booltostr(this.f15796f));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSuggestedArt", d0.booltostr(this.f15797g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo", this.f15805o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo_GXI", this.f15802l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AlwaysOn", this.f15806p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AlwaysOn_GXI", this.f15803m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Clase", this.f15804n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCheckCarrito(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCheckCarrito");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCheckCarrito(u0 u0Var) {
        super(u0Var, "SdtsdtCheckCarrito");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("FormatoApp", this.f15800j, false, false);
        AddObjectProperty("AnimationLoader", this.f15801k, false, false);
        AddObjectProperty("IsMSI", Boolean.valueOf(this.f15795e), false, false);
        AddObjectProperty("IsLoginBio", Boolean.valueOf(this.f15796f), false, false);
        AddObjectProperty("IsSuggestedArt", Boolean.valueOf(this.f15797g), false, false);
        AddObjectProperty("Logo", this.f15805o, false, false);
        AddObjectProperty("Logo_GXI", this.f15802l, false, false);
        AddObjectProperty("AlwaysOn", this.f15806p, false, false);
        AddObjectProperty("AlwaysOn_GXI", this.f15803m, false, false);
        AddObjectProperty("Clase", this.f15804n, false, false);
    }
}
