package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDCuerpoAltaTarjeta_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f11076q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11077a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f11078b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f11079c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f11080d;

    /* renamed from: e, reason: collision with root package name */
    protected short f11081e;

    /* renamed from: f, reason: collision with root package name */
    protected short f11082f;

    /* renamed from: g, reason: collision with root package name */
    protected short f11083g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11084h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11085i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11086j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11087k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11088l;

    /* renamed from: m, reason: collision with root package name */
    protected String f11089m;

    /* renamed from: n, reason: collision with root package name */
    protected String f11090n;

    /* renamed from: o, reason: collision with root package name */
    protected String f11091o;

    /* renamed from: p, reason: collision with root package name */
    protected String f11092p;

    public SdtSDCuerpoAltaTarjeta_Level_DetailSdt() {
        this(new u0(SdtSDCuerpoAltaTarjeta_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11076q.get(str);
    }

    public byte getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Anio() {
        return this.f11079c;
    }

    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Cvv() {
        return this.f11091o;
    }

    @k0
    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta() {
        return this.f11092p;
    }

    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta_gxi() {
        return this.f11090n;
    }

    public byte getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Mes() {
        return this.f11078b;
    }

    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Nombre() {
        return this.f11088l;
    }

    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Numerotarjeta() {
        return this.f11089m;
    }

    public String getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Time() {
        return this.f11084h;
    }

    public short getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Timer() {
        return this.f11081e;
    }

    public byte getgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Tipotarjeta() {
        return this.f11080d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11087k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11088l = "";
        this.f11077a = (byte) 1;
        this.f11089m = "";
        this.f11092p = "";
        this.f11090n = "";
        this.f11091o = "";
        this.f11084h = "";
        this.f11085i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11087k = false;
        this.f11085i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11083g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11085i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11082f = (short) 0;
                this.f11086j = false;
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f11088l = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Numerotarjeta")) {
                    this.f11089m = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagentarjeta")) {
                    this.f11092p = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagentarjeta_GXI")) {
                    this.f11090n = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mes")) {
                    this.f11078b = (byte) getnumericvalue(jVar.m0());
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Anio")) {
                    this.f11079c = (byte) getnumericvalue(jVar.m0());
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cvv")) {
                    this.f11091o = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timer")) {
                    this.f11081e = (short) getnumericvalue(jVar.m0());
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tipotarjeta")) {
                    this.f11080d = (byte) getnumericvalue(jVar.m0());
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Time")) {
                    this.f11084h = jVar.m0();
                    this.f11086j = true;
                    if (t02 > 0) {
                        this.f11082f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11086j) {
                    this.f11082f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11083g = (short) (this.f11083g + 1);
                if (this.f11082f == 0 || this.f11087k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11085i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11083g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Nombre", d0.trim(this.f11088l));
        dVar.b("Numerotarjeta", d0.trim(this.f11089m));
        String str = this.f11092p;
        dVar.b("Imagentarjeta", (str == null || str.length() != 0) ? d0.trim(this.f11092p) : h2.r.b(this.f11090n));
        dVar.b("Mes", d0.trim(d0.str(this.f11078b, 2, 0)));
        dVar.b("Anio", d0.trim(d0.str(this.f11079c, 2, 0)));
        dVar.b("Cvv", d0.trim(this.f11091o));
        dVar.b("Timer", d0.trim(d0.str(this.f11081e, 3, 0)));
        dVar.b("Tipotarjeta", d0.trim(d0.str(this.f11080d, 2, 0)));
        dVar.b("Time", d0.trim(this.f11084h));
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Anio(byte b10) {
        this.f11077a = (byte) 0;
        this.f11079c = b10;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Cvv(String str) {
        this.f11077a = (byte) 0;
        this.f11091o = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta(String str) {
        this.f11077a = (byte) 0;
        this.f11092p = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Imagentarjeta_gxi(String str) {
        this.f11077a = (byte) 0;
        this.f11090n = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Mes(byte b10) {
        this.f11077a = (byte) 0;
        this.f11078b = b10;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Nombre(String str) {
        this.f11077a = (byte) 0;
        this.f11088l = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Numerotarjeta(String str) {
        this.f11077a = (byte) 0;
        this.f11089m = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Time(String str) {
        this.f11077a = (byte) 0;
        this.f11084h = str;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Timer(short s10) {
        this.f11077a = (byte) 0;
        this.f11081e = s10;
    }

    public void setgxTv_SdtSDCuerpoAltaTarjeta_Level_DetailSdt_Tipotarjeta(byte b10) {
        this.f11077a = (byte) 0;
        this.f11080d = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDCuerpoAltaTarjeta_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Nombre", this.f11088l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Numerotarjeta", this.f11089m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagentarjeta", this.f11092p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imagentarjeta_GXI", this.f11090n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Mes", d0.trim(d0.str(this.f11078b, 2, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Anio", d0.trim(d0.str(this.f11079c, 2, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cvv", this.f11091o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timer", d0.trim(d0.str(this.f11081e, 3, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tipotarjeta", d0.trim(d0.str(this.f11080d, 2, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Time", this.f11084h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDCuerpoAltaTarjeta_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDCuerpoAltaTarjeta_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDCuerpoAltaTarjeta_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDCuerpoAltaTarjeta_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Nombre", this.f11088l, false, false);
        AddObjectProperty("Numerotarjeta", this.f11089m, false, false);
        AddObjectProperty("Imagentarjeta", this.f11092p, false, false);
        AddObjectProperty("Imagentarjeta_GXI", this.f11090n, false, false);
        AddObjectProperty("Mes", Byte.valueOf(this.f11078b), false, false);
        AddObjectProperty("Anio", Byte.valueOf(this.f11079c), false, false);
        AddObjectProperty("Cvv", this.f11091o, false, false);
        AddObjectProperty("Timer", Short.valueOf(this.f11081e), false, false);
        AddObjectProperty("Tipotarjeta", Byte.valueOf(this.f11080d), false, false);
        AddObjectProperty("Time", this.f11084h, false, false);
    }
}
