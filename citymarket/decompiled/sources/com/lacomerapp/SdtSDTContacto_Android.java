package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTContacto_Android extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12504j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12505a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12506b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12507c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12508d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12509e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12510f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12511g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12512h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12513i;

    public SdtSDTContacto_Android() {
        this(new u0(SdtSDTContacto_Android.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTContacto_Android_Android_facebookurl(dVar.k("Android_facebookUrl"));
        setgxTv_SdtSDTContacto_Android_Android_twitterurl(dVar.k("Android_twitterUrl"));
        setgxTv_SdtSDTContacto_Android_Android_youtubeurl(dVar.k("Android_youtubeUrl"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12504j.get(str);
    }

    public String getgxTv_SdtSDTContacto_Android_Android_facebookurl() {
        return this.f12511g;
    }

    public String getgxTv_SdtSDTContacto_Android_Android_twitterurl() {
        return this.f12512h;
    }

    public String getgxTv_SdtSDTContacto_Android_Android_youtubeurl() {
        return this.f12513i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12511g = "";
        this.f12505a = (byte) 1;
        this.f12512h = "";
        this.f12513i = "";
        this.f12508d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12510f = false;
        this.f12508d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12507c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12508d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12506b = (short) 0;
                this.f12509e = false;
                if (d0.strcmp2(jVar.h0(), "Android_facebookUrl")) {
                    this.f12511g = jVar.m0();
                    this.f12509e = true;
                    if (t02 > 0) {
                        this.f12506b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Android_twitterUrl")) {
                    this.f12512h = jVar.m0();
                    this.f12509e = true;
                    if (t02 > 0) {
                        this.f12506b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Android_youtubeUrl")) {
                    this.f12513i = jVar.m0();
                    this.f12509e = true;
                    if (t02 > 0) {
                        this.f12506b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12509e) {
                    this.f12506b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12507c = (short) (this.f12507c + 1);
                if (this.f12506b == 0 || this.f12510f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12508d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12507c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Android_facebookUrl", d0.trim(this.f12511g));
        dVar.b("Android_twitterUrl", d0.trim(this.f12512h));
        dVar.b("Android_youtubeUrl", d0.trim(this.f12513i));
    }

    public void setgxTv_SdtSDTContacto_Android_Android_facebookurl(String str) {
        this.f12505a = (byte) 0;
        this.f12511g = str;
    }

    public void setgxTv_SdtSDTContacto_Android_Android_twitterurl(String str) {
        this.f12505a = (byte) 0;
        this.f12512h = str;
    }

    public void setgxTv_SdtSDTContacto_Android_Android_youtubeurl(String str) {
        this.f12505a = (byte) 0;
        this.f12513i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTContacto_Android(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTContacto_Android");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTContacto.Android";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Android_facebookUrl", this.f12511g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Android_twitterUrl", this.f12512h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Android_youtubeUrl", this.f12513i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTContacto_Android(u0 u0Var) {
        super(u0Var, "SdtSDTContacto_Android");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Android_facebookUrl", this.f12511g, false, false);
        AddObjectProperty("Android_twitterUrl", this.f12512h, false, false);
        AddObjectProperty("Android_youtubeUrl", this.f12513i, false, false);
    }
}
