package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTContacto_IOs extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12514j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12515a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12516b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12517c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12518d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12519e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12520f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12521g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12522h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12523i;

    public SdtSDTContacto_IOs() {
        this(new u0(SdtSDTContacto_IOs.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTContacto_IOs_Ios_facebookurl(dVar.k("IOs_facebookUrl"));
        setgxTv_SdtSDTContacto_IOs_Ios_twitterurl(dVar.k("IOs_twitterUrl"));
        setgxTv_SdtSDTContacto_IOs_Ios_youtubeurl(dVar.k("IOs_youtubeUrl"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12514j.get(str);
    }

    public String getgxTv_SdtSDTContacto_IOs_Ios_facebookurl() {
        return this.f12521g;
    }

    public String getgxTv_SdtSDTContacto_IOs_Ios_twitterurl() {
        return this.f12522h;
    }

    public String getgxTv_SdtSDTContacto_IOs_Ios_youtubeurl() {
        return this.f12523i;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12521g = "";
        this.f12515a = (byte) 1;
        this.f12522h = "";
        this.f12523i = "";
        this.f12518d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12520f = false;
        this.f12518d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12517c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12518d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12516b = (short) 0;
                this.f12519e = false;
                if (d0.strcmp2(jVar.h0(), "IOs_facebookUrl")) {
                    this.f12521g = jVar.m0();
                    this.f12519e = true;
                    if (t02 > 0) {
                        this.f12516b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IOs_twitterUrl")) {
                    this.f12522h = jVar.m0();
                    this.f12519e = true;
                    if (t02 > 0) {
                        this.f12516b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IOs_youtubeUrl")) {
                    this.f12523i = jVar.m0();
                    this.f12519e = true;
                    if (t02 > 0) {
                        this.f12516b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12519e) {
                    this.f12516b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12517c = (short) (this.f12517c + 1);
                if (this.f12516b == 0 || this.f12520f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12518d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12517c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("IOs_facebookUrl", d0.trim(this.f12521g));
        dVar.b("IOs_twitterUrl", d0.trim(this.f12522h));
        dVar.b("IOs_youtubeUrl", d0.trim(this.f12523i));
    }

    public void setgxTv_SdtSDTContacto_IOs_Ios_facebookurl(String str) {
        this.f12515a = (byte) 0;
        this.f12521g = str;
    }

    public void setgxTv_SdtSDTContacto_IOs_Ios_twitterurl(String str) {
        this.f12515a = (byte) 0;
        this.f12522h = str;
    }

    public void setgxTv_SdtSDTContacto_IOs_Ios_youtubeurl(String str) {
        this.f12515a = (byte) 0;
        this.f12523i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTContacto_IOs(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTContacto_IOs");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTContacto.IOs";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("IOs_facebookUrl", this.f12521g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IOs_twitterUrl", this.f12522h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IOs_youtubeUrl", this.f12523i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTContacto_IOs(u0 u0Var) {
        super(u0Var, "SdtSDTContacto_IOs");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("IOs_facebookUrl", this.f12521g, false, false);
        AddObjectProperty("IOs_twitterUrl", this.f12522h, false, false);
        AddObjectProperty("IOs_youtubeUrl", this.f12523i, false, false);
    }
}
