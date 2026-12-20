package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcCronometroMone_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f15285n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15286a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15287b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15288c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15289d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15290e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15291f;

    /* renamed from: g, reason: collision with root package name */
    protected int f15292g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15293h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15294i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15295j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15296k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15297l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15298m;

    public SdtcCronometroMone_Level_DetailSdt() {
        this(new u0(SdtcCronometroMone_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15285n.get(str);
    }

    public int getgxTv_SdtcCronometroMone_Level_DetailSdt_Contador() {
        return this.f15293h;
    }

    public int getgxTv_SdtcCronometroMone_Level_DetailSdt_Cronometro() {
        return this.f15292g;
    }

    public String getgxTv_SdtcCronometroMone_Level_DetailSdt_Gxdynprop() {
        return this.f15294i;
    }

    public short getgxTv_SdtcCronometroMone_Level_DetailSdt_Minutos() {
        return this.f15289d;
    }

    public short getgxTv_SdtcCronometroMone_Level_DetailSdt_Segundos() {
        return this.f15288c;
    }

    public byte getgxTv_SdtcCronometroMone_Level_DetailSdt_Smartdevicetype() {
        return this.f15287b;
    }

    public String getgxTv_SdtcCronometroMone_Level_DetailSdt_Tiempotexto() {
        return this.f15298m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15297l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15298m = "";
        this.f15286a = (byte) 1;
        this.f15294i = "";
        this.f15295j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15297l = false;
        this.f15295j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15291f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15295j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15290e = (short) 0;
                this.f15296k = false;
                if (d0.strcmp2(jVar.h0(), "Tiempotexto")) {
                    this.f15298m = jVar.m0();
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cronometro")) {
                    this.f15292g = (int) getnumericvalue(jVar.m0());
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Contador")) {
                    this.f15293h = (int) getnumericvalue(jVar.m0());
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Segundos")) {
                    this.f15288c = (short) getnumericvalue(jVar.m0());
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Minutos")) {
                    this.f15289d = (short) getnumericvalue(jVar.m0());
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Smartdevicetype")) {
                    this.f15287b = (byte) getnumericvalue(jVar.m0());
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15294i = jVar.m0();
                    this.f15296k = true;
                    if (t02 > 0) {
                        this.f15290e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15296k) {
                    this.f15290e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15291f = (short) (this.f15291f + 1);
                if (this.f15290e == 0 || this.f15297l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15295j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15291f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Tiempotexto", d0.trim(this.f15298m));
        dVar.b("Cronometro", d0.trim(d0.str(this.f15292g, 6, 0)));
        dVar.b("Contador", d0.trim(d0.str(this.f15293h, 8, 0)));
        dVar.b("Segundos", d0.trim(d0.str(this.f15288c, 4, 0)));
        dVar.b("Minutos", d0.trim(d0.str(this.f15289d, 4, 0)));
        dVar.b("Smartdevicetype", d0.trim(d0.str(this.f15287b, 1, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f15294i));
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Contador(int i10) {
        this.f15286a = (byte) 0;
        this.f15293h = i10;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Cronometro(int i10) {
        this.f15286a = (byte) 0;
        this.f15292g = i10;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Gxdynprop(String str) {
        this.f15286a = (byte) 0;
        this.f15294i = str;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Minutos(short s10) {
        this.f15286a = (byte) 0;
        this.f15289d = s10;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Segundos(short s10) {
        this.f15286a = (byte) 0;
        this.f15288c = s10;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Smartdevicetype(byte b10) {
        this.f15286a = (byte) 0;
        this.f15287b = b10;
    }

    public void setgxTv_SdtcCronometroMone_Level_DetailSdt_Tiempotexto(String str) {
        this.f15286a = (byte) 0;
        this.f15298m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cCronometroMone_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Tiempotexto", this.f15298m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cronometro", d0.trim(d0.str(this.f15292g, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Contador", d0.trim(d0.str(this.f15293h, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Segundos", d0.trim(d0.str(this.f15288c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Minutos", d0.trim(d0.str(this.f15289d, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Smartdevicetype", d0.trim(d0.str(this.f15287b, 1, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15294i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcCronometroMone_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcCronometroMone_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcCronometroMone_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcCronometroMone_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Tiempotexto", this.f15298m, false, false);
        AddObjectProperty("Cronometro", Integer.valueOf(this.f15292g), false, false);
        AddObjectProperty("Contador", Integer.valueOf(this.f15293h), false, false);
        AddObjectProperty("Segundos", Short.valueOf(this.f15288c), false, false);
        AddObjectProperty("Minutos", Short.valueOf(this.f15289d), false, false);
        AddObjectProperty("Smartdevicetype", Byte.valueOf(this.f15287b), false, false);
        AddObjectProperty("Gxdynprop", this.f15294i, false, false);
    }
}
