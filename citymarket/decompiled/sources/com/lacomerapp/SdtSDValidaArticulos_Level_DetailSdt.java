package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDValidaArticulos_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f14636o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14637a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14638b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14639c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14640d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14641e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14642f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14643g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14644h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14645i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14646j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14647k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14648l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14649m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f14650n;

    public SdtSDValidaArticulos_Level_DetailSdt() {
        this(new u0(SdtSDValidaArticulos_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14636o.get(str);
    }

    public String getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Autbinw() {
        return this.f14649m;
    }

    public long getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Carritoid() {
        return this.f14642f;
    }

    public String getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Gxdynprop() {
        return this.f14644h;
    }

    public int getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalid() {
        return this.f14640d;
    }

    public long getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalidvirtual() {
        return this.f14641e;
    }

    public String getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Origen() {
        return this.f14648l;
    }

    public String getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Pgmname() {
        return this.f14643g;
    }

    public h2.p getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Sdtartnodisp() {
        if (this.f14650n == null) {
            this.f14650n = new h2.p(SdtSDTArtNoDisp_SDTArtNoDispItem.class, "SDTArtNoDispItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14637a = (byte) 0;
        return this.f14650n;
    }

    public boolean getgxTv_SdtSDValidaArticulos_Level_DetailSdt_Sdtartnodisp_IsNull() {
        return this.f14650n == null;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14647k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14637a = (byte) 1;
        this.f14648l = "";
        this.f14643g = "";
        this.f14649m = "";
        this.f14644h = "";
        this.f14645i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14647k = false;
        this.f14645i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14639c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14645i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14638b = (short) 0;
                this.f14646j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtartnodisp")) {
                    if (this.f14650n == null) {
                        this.f14650n = new h2.p(SdtSDTArtNoDisp_SDTArtNoDispItem.class, "SDTArtNoDispItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f14650n.S(jVar, "Sdtartnodisp");
                    }
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtartnodisp")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Origen")) {
                    this.f14648l = jVar.m0();
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14643g = jVar.m0();
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f14649m = jVar.m0();
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nuevasucursalid")) {
                    this.f14640d = (int) getnumericvalue(jVar.m0());
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nuevasucursalidvirtual")) {
                    this.f14641e = getnumericvalue(jVar.m0());
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f14642f = getnumericvalue(jVar.m0());
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f14644h = jVar.m0();
                    this.f14646j = true;
                    if (t02 > 0) {
                        this.f14638b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14646j) {
                    this.f14638b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14639c = (short) (this.f14639c + 1);
                if (this.f14638b == 0 || this.f14647k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14645i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14639c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.f14650n != null) {
            for (int i10 = 0; i10 < this.f14650n.size(); i10++) {
                SdtSDTArtNoDisp_SDTArtNoDispItem sdtSDTArtNoDisp_SDTArtNoDispItem = (SdtSDTArtNoDisp_SDTArtNoDispItem) this.f14650n.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTArtNoDisp.SDTArtNoDispItem", dVar, f10);
                sdtSDTArtNoDisp_SDTArtNoDispItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtartnodisp", f10);
        dVar.b("Origen", d0.trim(this.f14648l));
        dVar.b("Pgmname", d0.trim(this.f14643g));
        dVar.b("Autbinw", d0.trim(this.f14649m));
        dVar.b("Nuevasucursalid", d0.trim(d0.str(this.f14640d, 8, 0)));
        dVar.b("Nuevasucursalidvirtual", d0.trim(d0.str(this.f14641e, 10, 0)));
        dVar.b("Carritoid", d0.trim(d0.str(this.f14642f, 14, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f14644h));
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Autbinw(String str) {
        this.f14637a = (byte) 0;
        this.f14649m = str;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Carritoid(long j10) {
        this.f14637a = (byte) 0;
        this.f14642f = j10;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Gxdynprop(String str) {
        this.f14637a = (byte) 0;
        this.f14644h = str;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalid(int i10) {
        this.f14637a = (byte) 0;
        this.f14640d = i10;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Nuevasucursalidvirtual(long j10) {
        this.f14637a = (byte) 0;
        this.f14641e = j10;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Origen(String str) {
        this.f14637a = (byte) 0;
        this.f14648l = str;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Pgmname(String str) {
        this.f14637a = (byte) 0;
        this.f14643g = str;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Sdtartnodisp(h2.p pVar) {
        this.f14637a = (byte) 0;
        this.f14650n = pVar;
    }

    public void setgxTv_SdtSDValidaArticulos_Level_DetailSdt_Sdtartnodisp_SetNull() {
        this.f14650n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDValidaArticulos_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f14650n != null) {
            this.f14650n.e0(kVar, "Sdtartnodisp", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Origen", this.f14648l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14643g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f14649m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nuevasucursalid", d0.trim(d0.str(this.f14640d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Nuevasucursalidvirtual", d0.trim(d0.str(this.f14641e, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f14642f, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f14644h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDValidaArticulos_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDValidaArticulos_Level_DetailSdt");
        this.f14650n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDValidaArticulos_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDValidaArticulos_Level_DetailSdt");
        this.f14650n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f14650n;
        if (pVar != null) {
            AddObjectProperty("Sdtartnodisp", pVar, false, false);
        }
        AddObjectProperty("Origen", this.f14648l, false, false);
        AddObjectProperty("Pgmname", this.f14643g, false, false);
        AddObjectProperty("Autbinw", this.f14649m, false, false);
        AddObjectProperty("Nuevasucursalid", Integer.valueOf(this.f14640d), false, false);
        AddObjectProperty("Nuevasucursalidvirtual", Long.valueOf(this.f14641e), false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f14642f), false, false);
        AddObjectProperty("Gxdynprop", this.f14644h, false, false);
    }
}
