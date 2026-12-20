package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcompCronometro_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f15389o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15390a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15391b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15392c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15393d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15394e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15395f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15396g;

    /* renamed from: h, reason: collision with root package name */
    protected int f15397h;

    /* renamed from: i, reason: collision with root package name */
    protected int f15398i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15399j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15400k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15401l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15402m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15403n;

    public SdtcompCronometro_Level_DetailSdt() {
        this(new u0(SdtcompCronometro_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15389o.get(str);
    }

    public int getgxTv_SdtcompCronometro_Level_DetailSdt_Contador() {
        return this.f15398i;
    }

    public int getgxTv_SdtcompCronometro_Level_DetailSdt_Cronometro() {
        return this.f15397h;
    }

    public String getgxTv_SdtcompCronometro_Level_DetailSdt_Gxdynprop() {
        return this.f15399j;
    }

    public short getgxTv_SdtcompCronometro_Level_DetailSdt_Minutos() {
        return this.f15393d;
    }

    public short getgxTv_SdtcompCronometro_Level_DetailSdt_Segundos() {
        return this.f15392c;
    }

    public byte getgxTv_SdtcompCronometro_Level_DetailSdt_Smartdevicetype() {
        return this.f15391b;
    }

    public short getgxTv_SdtcompCronometro_Level_DetailSdt_Tiempoedicion() {
        return this.f15394e;
    }

    public String getgxTv_SdtcompCronometro_Level_DetailSdt_Tiempotexto() {
        return this.f15403n;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15402m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15403n = "";
        this.f15390a = (byte) 1;
        this.f15399j = "";
        this.f15400k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15402m = false;
        this.f15400k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15396g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15400k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15395f = (short) 0;
                this.f15401l = false;
                if (d0.strcmp2(jVar.h0(), "Tiempotexto")) {
                    this.f15403n = jVar.m0();
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cronometro")) {
                    this.f15397h = (int) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Contador")) {
                    this.f15398i = (int) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Segundos")) {
                    this.f15392c = (short) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Minutos")) {
                    this.f15393d = (short) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Smartdevicetype")) {
                    this.f15391b = (byte) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tiempoedicion")) {
                    this.f15394e = (short) getnumericvalue(jVar.m0());
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f15399j = jVar.m0();
                    this.f15401l = true;
                    if (t02 > 0) {
                        this.f15395f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15401l) {
                    this.f15395f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15396g = (short) (this.f15396g + 1);
                if (this.f15395f == 0 || this.f15402m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15400k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15396g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Tiempotexto", d0.trim(this.f15403n));
        dVar.b("Cronometro", d0.trim(d0.str(this.f15397h, 6, 0)));
        dVar.b("Contador", d0.trim(d0.str(this.f15398i, 8, 0)));
        dVar.b("Segundos", d0.trim(d0.str(this.f15392c, 4, 0)));
        dVar.b("Minutos", d0.trim(d0.str(this.f15393d, 4, 0)));
        dVar.b("Smartdevicetype", d0.trim(d0.str(this.f15391b, 1, 0)));
        dVar.b("Tiempoedicion", d0.trim(d0.str(this.f15394e, 4, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f15399j));
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Contador(int i10) {
        this.f15390a = (byte) 0;
        this.f15398i = i10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Cronometro(int i10) {
        this.f15390a = (byte) 0;
        this.f15397h = i10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Gxdynprop(String str) {
        this.f15390a = (byte) 0;
        this.f15399j = str;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Minutos(short s10) {
        this.f15390a = (byte) 0;
        this.f15393d = s10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Segundos(short s10) {
        this.f15390a = (byte) 0;
        this.f15392c = s10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Smartdevicetype(byte b10) {
        this.f15390a = (byte) 0;
        this.f15391b = b10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Tiempoedicion(short s10) {
        this.f15390a = (byte) 0;
        this.f15394e = s10;
    }

    public void setgxTv_SdtcompCronometro_Level_DetailSdt_Tiempotexto(String str) {
        this.f15390a = (byte) 0;
        this.f15403n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "compCronometro_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Tiempotexto", this.f15403n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cronometro", d0.trim(d0.str(this.f15397h, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Contador", d0.trim(d0.str(this.f15398i, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Segundos", d0.trim(d0.str(this.f15392c, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Minutos", d0.trim(d0.str(this.f15393d, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Smartdevicetype", d0.trim(d0.str(this.f15391b, 1, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tiempoedicion", d0.trim(d0.str(this.f15394e, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f15399j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcompCronometro_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcompCronometro_Level_DetailSdt");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcompCronometro_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcompCronometro_Level_DetailSdt");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Tiempotexto", this.f15403n, false, false);
        AddObjectProperty("Cronometro", Integer.valueOf(this.f15397h), false, false);
        AddObjectProperty("Contador", Integer.valueOf(this.f15398i), false, false);
        AddObjectProperty("Segundos", Short.valueOf(this.f15392c), false, false);
        AddObjectProperty("Minutos", Short.valueOf(this.f15393d), false, false);
        AddObjectProperty("Smartdevicetype", Byte.valueOf(this.f15391b), false, false);
        AddObjectProperty("Tiempoedicion", Short.valueOf(this.f15394e), false, false);
        AddObjectProperty("Gxdynprop", this.f15399j, false, false);
    }
}
