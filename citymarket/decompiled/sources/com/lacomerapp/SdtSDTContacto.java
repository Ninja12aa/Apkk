package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTContacto extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f12487q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12488a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12489b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12490c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12491d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12492e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12493f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12494g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12495h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12496i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12497j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12498k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12499l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12500m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12501n;

    /* renamed from: o, reason: collision with root package name */
    protected SdtSDTContacto_IOs f12502o;

    /* renamed from: p, reason: collision with root package name */
    protected SdtSDTContacto_Android f12503p;

    public SdtSDTContacto() {
        this(new u0(SdtSDTContacto.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTContacto_Phone(dVar.k("phone"));
        setgxTv_SdtSDTContacto_Email(dVar.k(Scopes.EMAIL));
        setgxTv_SdtSDTContacto_Chaturl(dVar.k("chatUrl"));
        setgxTv_SdtSDTContacto_Facebookurl(dVar.k("facebookUrl"));
        setgxTv_SdtSDTContacto_Twitterurl(dVar.k("twitterUrl"));
        setgxTv_SdtSDTContacto_Youtubeurl(dVar.k("youtubeUrl"));
        b2.d dVar2 = (b2.d) dVar.a("IOs");
        if (dVar2 != null) {
            if (this.f12502o == null) {
                this.f12502o = new SdtSDTContacto_IOs(this.remoteHandle, this.context);
            }
            this.f12502o.entitytosdt(dVar2);
        }
        b2.d dVar3 = (b2.d) dVar.a("Android");
        if (dVar3 != null) {
            if (this.f12503p == null) {
                this.f12503p = new SdtSDTContacto_Android(this.remoteHandle, this.context);
            }
            this.f12503p.entitytosdt(dVar3);
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12487q.get(str);
    }

    public SdtSDTContacto_Android getgxTv_SdtSDTContacto_Android() {
        if (this.f12503p == null) {
            this.f12503p = new SdtSDTContacto_Android(this.remoteHandle, this.context);
        }
        this.f12490c = (byte) 0;
        this.f12488a = (byte) 0;
        return this.f12503p;
    }

    public boolean getgxTv_SdtSDTContacto_Android_IsNull() {
        return this.f12503p == null;
    }

    public byte getgxTv_SdtSDTContacto_Android_N() {
        return this.f12490c;
    }

    public String getgxTv_SdtSDTContacto_Chaturl() {
        return this.f12498k;
    }

    public String getgxTv_SdtSDTContacto_Email() {
        return this.f12497j;
    }

    public String getgxTv_SdtSDTContacto_Facebookurl() {
        return this.f12499l;
    }

    public SdtSDTContacto_IOs getgxTv_SdtSDTContacto_Ios() {
        if (this.f12502o == null) {
            this.f12502o = new SdtSDTContacto_IOs(this.remoteHandle, this.context);
        }
        this.f12489b = (byte) 0;
        this.f12488a = (byte) 0;
        return this.f12502o;
    }

    public boolean getgxTv_SdtSDTContacto_Ios_IsNull() {
        return this.f12502o == null;
    }

    public byte getgxTv_SdtSDTContacto_Ios_N() {
        return this.f12489b;
    }

    public String getgxTv_SdtSDTContacto_Phone() {
        return this.f12493f;
    }

    public String getgxTv_SdtSDTContacto_Twitterurl() {
        return this.f12500m;
    }

    public String getgxTv_SdtSDTContacto_Youtubeurl() {
        return this.f12501n;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12493f = "";
        this.f12488a = (byte) 1;
        this.f12497j = "";
        this.f12498k = "";
        this.f12499l = "";
        this.f12500m = "";
        this.f12501n = "";
        this.f12489b = (byte) 1;
        this.f12490c = (byte) 1;
        this.f12494g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12496i = false;
        this.f12494g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12492e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12494g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12491d = (short) 0;
                this.f12495h = false;
                if (d0.strcmp2(jVar.h0(), "phone")) {
                    this.f12493f = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f12497j = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "chatUrl")) {
                    this.f12498k = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "facebookUrl")) {
                    this.f12499l = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "twitterUrl")) {
                    this.f12500m = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "youtubeUrl")) {
                    this.f12501n = jVar.m0();
                    this.f12495h = true;
                    if (t02 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IOs")) {
                    if (this.f12502o == null) {
                        this.f12502o = new SdtSDTContacto_IOs(this.remoteHandle, this.context);
                    }
                    short readxml = this.f12502o.readxml(jVar, "IOs");
                    this.f12495h = true;
                    if (readxml > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Android")) {
                    if (this.f12503p == null) {
                        this.f12503p = new SdtSDTContacto_Android(this.remoteHandle, this.context);
                    }
                    short readxml2 = this.f12503p.readxml(jVar, "Android");
                    this.f12495h = true;
                    if (readxml2 > 0) {
                        this.f12491d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12495h) {
                    this.f12491d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12492e = (short) (this.f12492e + 1);
                if (this.f12491d == 0 || this.f12496i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12494g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12492e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("phone", d0.trim(this.f12493f));
        dVar.b(Scopes.EMAIL, d0.trim(this.f12497j));
        dVar.b("chatUrl", d0.trim(this.f12498k));
        dVar.b("facebookUrl", d0.trim(this.f12499l));
        dVar.b("twitterUrl", d0.trim(this.f12500m));
        dVar.b("youtubeUrl", d0.trim(this.f12501n));
        b2.d j10 = b2.a.f5233a.j("", "SDTContacto.IOs", dVar);
        SdtSDTContacto_IOs sdtSDTContacto_IOs = this.f12502o;
        if (sdtSDTContacto_IOs != null) {
            sdtSDTContacto_IOs.sdttoentity(j10);
        }
        dVar.b("IOs", j10);
        b2.d j11 = b2.a.f5233a.j("", "SDTContacto.Android", dVar);
        SdtSDTContacto_Android sdtSDTContacto_Android = this.f12503p;
        if (sdtSDTContacto_Android != null) {
            sdtSDTContacto_Android.sdttoentity(j11);
        }
        dVar.b("Android", j11);
    }

    public void setgxTv_SdtSDTContacto_Android(SdtSDTContacto_Android sdtSDTContacto_Android) {
        this.f12490c = (byte) 0;
        this.f12488a = (byte) 0;
        this.f12503p = sdtSDTContacto_Android;
    }

    public void setgxTv_SdtSDTContacto_Android_SetNull() {
        this.f12490c = (byte) 1;
        this.f12503p = null;
    }

    public void setgxTv_SdtSDTContacto_Chaturl(String str) {
        this.f12488a = (byte) 0;
        this.f12498k = str;
    }

    public void setgxTv_SdtSDTContacto_Email(String str) {
        this.f12488a = (byte) 0;
        this.f12497j = str;
    }

    public void setgxTv_SdtSDTContacto_Facebookurl(String str) {
        this.f12488a = (byte) 0;
        this.f12499l = str;
    }

    public void setgxTv_SdtSDTContacto_Ios(SdtSDTContacto_IOs sdtSDTContacto_IOs) {
        this.f12489b = (byte) 0;
        this.f12488a = (byte) 0;
        this.f12502o = sdtSDTContacto_IOs;
    }

    public void setgxTv_SdtSDTContacto_Ios_SetNull() {
        this.f12489b = (byte) 1;
        this.f12502o = null;
    }

    public void setgxTv_SdtSDTContacto_Phone(String str) {
        this.f12488a = (byte) 0;
        this.f12493f = str;
    }

    public void setgxTv_SdtSDTContacto_Twitterurl(String str) {
        this.f12488a = (byte) 0;
        this.f12500m = str;
    }

    public void setgxTv_SdtSDTContacto_Youtubeurl(String str) {
        this.f12488a = (byte) 0;
        this.f12501n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTContacto(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTContacto");
        this.f12502o = null;
        this.f12503p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTContacto";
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
        kVar.s("phone", this.f12493f);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Scopes.EMAIL, this.f12497j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("chatUrl", this.f12498k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("facebookUrl", this.f12499l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("twitterUrl", this.f12500m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("youtubeUrl", this.f12501n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12502o != null) {
            this.f12502o.writexml(kVar, "IOs", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        if (this.f12503p != null) {
            this.f12503p.writexml(kVar, "Android", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTContacto(u0 u0Var) {
        super(u0Var, "SdtSDTContacto");
        this.f12502o = null;
        this.f12503p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("phone", this.f12493f, false, false);
        AddObjectProperty(Scopes.EMAIL, this.f12497j, false, false);
        AddObjectProperty("chatUrl", this.f12498k, false, false);
        AddObjectProperty("facebookUrl", this.f12499l, false, false);
        AddObjectProperty("twitterUrl", this.f12500m, false, false);
        AddObjectProperty("youtubeUrl", this.f12501n, false, false);
        SdtSDTContacto_IOs sdtSDTContacto_IOs = this.f12502o;
        if (sdtSDTContacto_IOs != null) {
            AddObjectProperty("IOs", sdtSDTContacto_IOs, false, false);
        }
        SdtSDTContacto_Android sdtSDTContacto_Android = this.f12503p;
        if (sdtSDTContacto_Android != null) {
            AddObjectProperty("Android", sdtSDTContacto_Android, false, false);
        }
    }
}
