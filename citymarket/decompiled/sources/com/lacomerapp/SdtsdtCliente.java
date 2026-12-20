package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtCliente extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f15901u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15902a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15903b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15904c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f15905d;

    /* renamed from: e, reason: collision with root package name */
    protected short f15906e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15907f;

    /* renamed from: g, reason: collision with root package name */
    protected long f15908g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15909h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15910i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15911j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15912k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15913l;

    /* renamed from: m, reason: collision with root package name */
    protected String f15914m;

    /* renamed from: n, reason: collision with root package name */
    protected String f15915n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15916o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15917p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15918q;

    /* renamed from: r, reason: collision with root package name */
    protected String f15919r;

    /* renamed from: s, reason: collision with root package name */
    protected String f15920s;

    /* renamed from: t, reason: collision with root package name */
    protected String f15921t;

    public SdtsdtCliente() {
        this(new u0(SdtsdtCliente.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15901u.get(str);
    }

    public String getgxTv_SdtsdtCliente_Apemat() {
        return this.f15915n;
    }

    public String getgxTv_SdtsdtCliente_Apepat() {
        return this.f15914m;
    }

    public String getgxTv_SdtsdtCliente_Contrasenia() {
        return this.f15917p;
    }

    public String getgxTv_SdtsdtCliente_Contraseniatarjeta() {
        return this.f15921t;
    }

    public String getgxTv_SdtsdtCliente_Correo() {
        return this.f15916o;
    }

    public String getgxTv_SdtsdtCliente_Credencialinapam() {
        return this.f15919r;
    }

    public long getgxTv_SdtsdtCliente_Id() {
        return this.f15908g;
    }

    public byte getgxTv_SdtsdtCliente_Infoart() {
        return this.f15904c;
    }

    public byte getgxTv_SdtsdtCliente_Infopromo() {
        return this.f15905d;
    }

    public String getgxTv_SdtsdtCliente_Monedero() {
        return this.f15918q;
    }

    public String getgxTv_SdtsdtCliente_Nom() {
        return this.f15913l;
    }

    public String getgxTv_SdtsdtCliente_Numerobonificacion() {
        return this.f15920s;
    }

    public byte getgxTv_SdtsdtCliente_Sexo() {
        return this.f15903b;
    }

    public String getgxTv_SdtsdtCliente_Telefono() {
        return this.f15909h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15912k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15902a = (byte) 1;
        this.f15913l = "";
        this.f15914m = "";
        this.f15915n = "";
        this.f15916o = "";
        this.f15909h = "";
        this.f15917p = "";
        this.f15918q = "";
        this.f15919r = "";
        this.f15920s = "";
        this.f15921t = "";
        this.f15910i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15912k = false;
        this.f15910i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15907f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15910i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15906e = (short) 0;
                this.f15911j = false;
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f15908g = getnumericvalue(jVar.m0());
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nom")) {
                    this.f15913l = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apePat")) {
                    this.f15914m = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apeMat")) {
                    this.f15915n = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "correo")) {
                    this.f15916o = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f15909h = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "contrasenia")) {
                    this.f15917p = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f15903b = (byte) getnumericvalue(jVar.m0());
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "monedero")) {
                    this.f15918q = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "infoArt")) {
                    this.f15904c = (byte) getnumericvalue(jVar.m0());
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "infoPromo")) {
                    this.f15905d = (byte) getnumericvalue(jVar.m0());
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "credencialInapam")) {
                    this.f15919r = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "numeroBonificacion")) {
                    this.f15920s = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "contraseniaTarjeta")) {
                    this.f15921t = jVar.m0();
                    this.f15911j = true;
                    if (t02 > 0) {
                        this.f15906e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15911j) {
                    this.f15906e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15907f = (short) (this.f15907f + 1);
                if (this.f15906e == 0 || this.f15912k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15910i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15907f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtCliente_Apemat(String str) {
        this.f15902a = (byte) 0;
        this.f15915n = str;
    }

    public void setgxTv_SdtsdtCliente_Apepat(String str) {
        this.f15902a = (byte) 0;
        this.f15914m = str;
    }

    public void setgxTv_SdtsdtCliente_Contrasenia(String str) {
        this.f15902a = (byte) 0;
        this.f15917p = str;
    }

    public void setgxTv_SdtsdtCliente_Contraseniatarjeta(String str) {
        this.f15902a = (byte) 0;
        this.f15921t = str;
    }

    public void setgxTv_SdtsdtCliente_Correo(String str) {
        this.f15902a = (byte) 0;
        this.f15916o = str;
    }

    public void setgxTv_SdtsdtCliente_Credencialinapam(String str) {
        this.f15902a = (byte) 0;
        this.f15919r = str;
    }

    public void setgxTv_SdtsdtCliente_Id(long j10) {
        this.f15902a = (byte) 0;
        this.f15908g = j10;
    }

    public void setgxTv_SdtsdtCliente_Infoart(byte b10) {
        this.f15902a = (byte) 0;
        this.f15904c = b10;
    }

    public void setgxTv_SdtsdtCliente_Infopromo(byte b10) {
        this.f15902a = (byte) 0;
        this.f15905d = b10;
    }

    public void setgxTv_SdtsdtCliente_Monedero(String str) {
        this.f15902a = (byte) 0;
        this.f15918q = str;
    }

    public void setgxTv_SdtsdtCliente_Nom(String str) {
        this.f15902a = (byte) 0;
        this.f15913l = str;
    }

    public void setgxTv_SdtsdtCliente_Numerobonificacion(String str) {
        this.f15902a = (byte) 0;
        this.f15920s = str;
    }

    public void setgxTv_SdtsdtCliente_Sexo(byte b10) {
        this.f15902a = (byte) 0;
        this.f15903b = b10;
    }

    public void setgxTv_SdtsdtCliente_Telefono(String str) {
        this.f15902a = (byte) 0;
        this.f15909h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtCliente";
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
        kVar.s("id", d0.trim(d0.str(this.f15908g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nom", this.f15913l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apePat", this.f15914m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apeMat", this.f15915n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("correo", this.f15916o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f15909h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("contrasenia", this.f15917p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", d0.trim(d0.str(this.f15903b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("monedero", this.f15918q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("infoArt", d0.trim(d0.str(this.f15904c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("infoPromo", d0.trim(d0.str(this.f15905d, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("credencialInapam", this.f15919r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("numeroBonificacion", this.f15920s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("contraseniaTarjeta", this.f15921t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtCliente(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtCliente");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtCliente(u0 u0Var) {
        super(u0Var, "SdtsdtCliente");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("id", Long.valueOf(this.f15908g), false, false);
        AddObjectProperty("nom", this.f15913l, false, false);
        AddObjectProperty("apePat", this.f15914m, false, false);
        AddObjectProperty("apeMat", this.f15915n, false, false);
        AddObjectProperty("correo", this.f15916o, false, false);
        AddObjectProperty("telefono", this.f15909h, false, false);
        AddObjectProperty("contrasenia", this.f15917p, false, false);
        AddObjectProperty("sexo", Byte.valueOf(this.f15903b), false, false);
        AddObjectProperty("monedero", this.f15918q, false, false);
        AddObjectProperty("infoArt", Byte.valueOf(this.f15904c), false, false);
        AddObjectProperty("infoPromo", Byte.valueOf(this.f15905d), false, false);
        AddObjectProperty("credencialInapam", this.f15919r, false, false);
        AddObjectProperty("numeroBonificacion", this.f15920s, false, false);
        AddObjectProperty("contraseniaTarjeta", this.f15921t, false, false);
    }
}
