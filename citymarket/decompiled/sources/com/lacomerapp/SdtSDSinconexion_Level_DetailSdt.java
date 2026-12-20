package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDSinconexion_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12172m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12173a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12174b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12175c;

    /* renamed from: d, reason: collision with root package name */
    protected int f12176d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12177e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12178f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12179g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12180h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12181i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12182j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12183k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12184l;

    public SdtSDSinconexion_Level_DetailSdt() {
        this(new u0(SdtSDSinconexion_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12172m.get(str);
    }

    public String getgxTv_SdtSDSinconexion_Level_DetailSdt_Gxdynprop() {
        return this.f12178f;
    }

    @k0
    public String getgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion() {
        return this.f12184l;
    }

    public String getgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion_gxi() {
        return this.f12183k;
    }

    public String getgxTv_SdtSDSinconexion_Level_DetailSdt_Pgmname() {
        return this.f12177e;
    }

    public String getgxTv_SdtSDSinconexion_Level_DetailSdt_Sucursalnombre() {
        return this.f12182j;
    }

    public int getgxTv_SdtSDSinconexion_Level_DetailSdt_Totalarticulos() {
        return this.f12176d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12181i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12173a = (byte) 1;
        this.f12182j = "";
        this.f12184l = "";
        this.f12183k = "";
        this.f12177e = "";
        this.f12178f = "";
        this.f12179g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12181i = false;
        this.f12179g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12175c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12179g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12174b = (short) 0;
                this.f12180h = false;
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f12176d = (int) getnumericvalue(jVar.m0());
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f12182j = jVar.m0();
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgconexion")) {
                    this.f12184l = jVar.m0();
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgconexion_GXI")) {
                    this.f12183k = jVar.m0();
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f12177e = jVar.m0();
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f12178f = jVar.m0();
                    this.f12180h = true;
                    if (t02 > 0) {
                        this.f12174b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12180h) {
                    this.f12174b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12175c = (short) (this.f12175c + 1);
                if (this.f12174b == 0 || this.f12181i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12179g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12175c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f12176d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f12182j));
        String str = this.f12184l;
        dVar.b("Imgconexion", (str == null || str.length() != 0) ? d0.trim(this.f12184l) : h2.r.b(this.f12183k));
        dVar.b("Pgmname", d0.trim(this.f12177e));
        dVar.b("Gxdynprop", d0.trim(this.f12178f));
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Gxdynprop(String str) {
        this.f12173a = (byte) 0;
        this.f12178f = str;
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion(String str) {
        this.f12173a = (byte) 0;
        this.f12184l = str;
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Imgconexion_gxi(String str) {
        this.f12173a = (byte) 0;
        this.f12183k = str;
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Pgmname(String str) {
        this.f12173a = (byte) 0;
        this.f12177e = str;
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Sucursalnombre(String str) {
        this.f12173a = (byte) 0;
        this.f12182j = str;
    }

    public void setgxTv_SdtSDSinconexion_Level_DetailSdt_Totalarticulos(int i10) {
        this.f12173a = (byte) 0;
        this.f12176d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDSinconexion_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f12176d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f12182j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgconexion", this.f12184l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgconexion_GXI", this.f12183k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f12177e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f12178f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDSinconexion_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDSinconexion_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDSinconexion_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDSinconexion_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f12176d), false, false);
        AddObjectProperty("Sucursalnombre", this.f12182j, false, false);
        AddObjectProperty("Imgconexion", this.f12184l, false, false);
        AddObjectProperty("Imgconexion_GXI", this.f12183k, false, false);
        AddObjectProperty("Pgmname", this.f12177e, false, false);
        AddObjectProperty("Gxdynprop", this.f12178f, false, false);
    }
}
