package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_ConsultarDatos extends com.genexus.xml.c {
    private static HashMap M = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14254a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14255b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f14256c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f14257d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f14258e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f14259f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f14260g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f14261h;

    /* renamed from: i, reason: collision with root package name */
    protected byte f14262i;

    /* renamed from: j, reason: collision with root package name */
    protected byte f14263j;

    /* renamed from: k, reason: collision with root package name */
    protected byte f14264k;

    /* renamed from: l, reason: collision with root package name */
    protected byte f14265l;

    /* renamed from: m, reason: collision with root package name */
    protected byte f14266m;

    /* renamed from: n, reason: collision with root package name */
    protected byte f14267n;

    /* renamed from: o, reason: collision with root package name */
    protected byte f14268o;

    /* renamed from: p, reason: collision with root package name */
    protected byte f14269p;

    /* renamed from: q, reason: collision with root package name */
    protected byte f14270q;

    /* renamed from: r, reason: collision with root package name */
    protected byte f14271r;

    /* renamed from: s, reason: collision with root package name */
    protected short f14272s;

    /* renamed from: t, reason: collision with root package name */
    protected short f14273t;

    /* renamed from: u, reason: collision with root package name */
    protected short f14274u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14275v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f14276w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f14277x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14278y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14279z;

    public SdtSDT_Mone_ConsultarDatos() {
        this(new u0(SdtSDT_Mone_ConsultarDatos.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_Mone_ConsultarDatos_Nombrec(dVar.k("NombreC"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Nombre(dVar.k("Nombre"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno(dVar.k("apPaterno"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno(dVar.k("apMaterno"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Direccion(dVar.k("Direccion"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Numero(dVar.k("Numero"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Codigopostal(dVar.k("CodigoPostal"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Colonia(dVar.k("Colonia"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Coloniaid(dVar.k("ColoniaId"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Correoelectronico(dVar.k("CorreoElectronico"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Telefono(dVar.k("Telefono"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Celular(dVar.k("Celular"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacdia((byte) d0.lval(dVar.k("FechaNacDia")));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacmes((byte) d0.lval(dVar.k("FechaNacMes")));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacanio((short) d0.lval(dVar.k("FechaNacAnio")));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Sexo((byte) d0.lval(dVar.k("Sexo")));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Nota1(dVar.k("Nota1"));
        setgxTv_SdtSDT_Mone_ConsultarDatos_Nota2(dVar.k("Nota2"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) M.get(str);
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno() {
        return this.B;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno() {
        return this.A;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Celular() {
        return this.J;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Codigopostal() {
        return this.E;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Colonia() {
        return this.F;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Coloniaid() {
        return this.G;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Correoelectronico() {
        return this.H;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Direccion() {
        return this.C;
    }

    public short getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacanio() {
        return this.f14272s;
    }

    public byte getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacdia() {
        return this.f14263j;
    }

    public byte getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacmes() {
        return this.f14265l;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Nombre() {
        return this.f14279z;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Nombrec() {
        return this.f14278y;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Nota1() {
        return this.K;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Nota2() {
        return this.L;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Numero() {
        return this.D;
    }

    public byte getgxTv_SdtSDT_Mone_ConsultarDatos_Sexo() {
        return this.f14268o;
    }

    public String getgxTv_SdtSDT_Mone_ConsultarDatos_Telefono() {
        return this.I;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14277x = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14278y = "";
        this.f14254a = (byte) 1;
        this.f14279z = "";
        this.f14255b = (byte) 1;
        this.A = "";
        this.B = "";
        this.C = "";
        this.f14256c = (byte) 1;
        this.D = "";
        this.f14257d = (byte) 1;
        this.E = "";
        this.f14258e = (byte) 1;
        this.F = "";
        this.f14259f = (byte) 1;
        this.G = "";
        this.H = "";
        this.f14260g = (byte) 1;
        this.I = "";
        this.f14261h = (byte) 1;
        this.J = "";
        this.f14262i = (byte) 1;
        this.f14264k = (byte) 1;
        this.f14266m = (byte) 1;
        this.f14267n = (byte) 1;
        this.f14269p = (byte) 1;
        this.K = "";
        this.f14270q = (byte) 1;
        this.L = "";
        this.f14271r = (byte) 1;
        this.f14275v = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14277x = false;
        this.f14275v = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14274u = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14275v) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14273t = (short) 0;
                this.f14276w = false;
                if (d0.strcmp2(jVar.h0(), "NombreC")) {
                    this.f14278y = jVar.m0();
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nombre")) {
                    this.f14279z = jVar.m0();
                    this.f14255b = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apPaterno")) {
                    this.A = jVar.m0();
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apMaterno")) {
                    this.B = jVar.m0();
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Direccion")) {
                    this.C = jVar.m0();
                    this.f14256c = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Numero")) {
                    this.D = jVar.m0();
                    this.f14257d = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CodigoPostal")) {
                    this.E = jVar.m0();
                    this.f14258e = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Colonia")) {
                    this.F = jVar.m0();
                    this.f14259f = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ColoniaId")) {
                    this.G = jVar.m0();
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CorreoElectronico")) {
                    this.H = jVar.m0();
                    this.f14260g = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Telefono")) {
                    this.I = jVar.m0();
                    this.f14261h = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Celular")) {
                    this.J = jVar.m0();
                    this.f14262i = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacDia")) {
                    this.f14263j = (byte) getnumericvalue(jVar.m0());
                    this.f14264k = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacMes")) {
                    this.f14265l = (byte) getnumericvalue(jVar.m0());
                    this.f14266m = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaNacAnio")) {
                    this.f14272s = (short) getnumericvalue(jVar.m0());
                    this.f14267n = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sexo")) {
                    this.f14268o = (byte) getnumericvalue(jVar.m0());
                    this.f14269p = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nota1")) {
                    this.K = jVar.m0();
                    this.f14270q = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nota2")) {
                    this.L = jVar.m0();
                    this.f14271r = (byte) 0;
                    this.f14276w = true;
                    if (t02 > 0) {
                        this.f14273t = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14276w) {
                    this.f14273t = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14274u = (short) (this.f14274u + 1);
                if (this.f14273t == 0 || this.f14277x) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14275v);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14274u * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("NombreC", d0.trim(this.f14278y));
        dVar.b("Nombre", d0.trim(this.f14279z));
        dVar.b("apPaterno", d0.trim(this.A));
        dVar.b("apMaterno", d0.trim(this.B));
        dVar.b("Direccion", d0.trim(this.C));
        dVar.b("Numero", d0.trim(this.D));
        dVar.b("CodigoPostal", d0.trim(this.E));
        dVar.b("Colonia", d0.trim(this.F));
        dVar.b("ColoniaId", d0.trim(this.G));
        dVar.b("CorreoElectronico", d0.trim(this.H));
        dVar.b("Telefono", d0.trim(this.I));
        dVar.b("Celular", d0.trim(this.J));
        dVar.b("FechaNacDia", d0.trim(d0.str(this.f14263j, 2, 0)));
        dVar.b("FechaNacMes", d0.trim(d0.str(this.f14265l, 2, 0)));
        dVar.b("FechaNacAnio", d0.trim(d0.str(this.f14272s, 4, 0)));
        dVar.b("Sexo", d0.trim(d0.str(this.f14268o, 1, 0)));
        dVar.b("Nota1", d0.trim(this.K));
        dVar.b("Nota2", d0.trim(this.L));
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno(String str) {
        this.f14254a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno(String str) {
        this.f14254a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Celular(String str) {
        this.f14262i = (byte) 0;
        this.f14254a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Codigopostal(String str) {
        this.f14258e = (byte) 0;
        this.f14254a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Colonia(String str) {
        this.f14259f = (byte) 0;
        this.f14254a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Coloniaid(String str) {
        this.f14254a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Correoelectronico(String str) {
        this.f14260g = (byte) 0;
        this.f14254a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Direccion(String str) {
        this.f14256c = (byte) 0;
        this.f14254a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacanio(short s10) {
        this.f14267n = (byte) 0;
        this.f14254a = (byte) 0;
        this.f14272s = s10;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacdia(byte b10) {
        this.f14264k = (byte) 0;
        this.f14254a = (byte) 0;
        this.f14263j = b10;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacmes(byte b10) {
        this.f14266m = (byte) 0;
        this.f14254a = (byte) 0;
        this.f14265l = b10;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Nombre(String str) {
        this.f14255b = (byte) 0;
        this.f14254a = (byte) 0;
        this.f14279z = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Nombrec(String str) {
        this.f14254a = (byte) 0;
        this.f14278y = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Nota1(String str) {
        this.f14270q = (byte) 0;
        this.f14254a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Nota2(String str) {
        this.f14271r = (byte) 0;
        this.f14254a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Numero(String str) {
        this.f14257d = (byte) 0;
        this.f14254a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Sexo(byte b10) {
        this.f14269p = (byte) 0;
        this.f14254a = (byte) 0;
        this.f14268o = b10;
    }

    public void setgxTv_SdtSDT_Mone_ConsultarDatos_Telefono(String str) {
        this.f14261h = (byte) 0;
        this.f14254a = (byte) 0;
        this.I = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDT_Mone_ConsultarDatos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_ConsultarDatos");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_ConsultarDatos";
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
        kVar.s("NombreC", this.f14278y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.f14279z) != 0 || this.f14255b != 1) {
            kVar.s("Nombre", this.f14279z);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("apPaterno", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apMaterno", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.C) != 0 || this.f14256c != 1) {
            kVar.s("Direccion", this.C);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.D) != 0 || this.f14257d != 1) {
            kVar.s("Numero", this.D);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.E) != 0 || this.f14258e != 1) {
            kVar.s("CodigoPostal", this.E);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.F) != 0 || this.f14259f != 1) {
            kVar.s("Colonia", this.F);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("ColoniaId", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.H) != 0 || this.f14260g != 1) {
            kVar.s("CorreoElectronico", this.H);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.I) != 0 || this.f14261h != 1) {
            kVar.s("Telefono", this.I);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.J) != 0 || this.f14262i != 1) {
            kVar.s("Celular", this.J);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        byte b10 = this.f14263j;
        if (b10 != 0 || this.f14264k != 1) {
            kVar.s("FechaNacDia", d0.trim(d0.str(b10, 2, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        byte b11 = this.f14265l;
        if (b11 != 0 || this.f14266m != 1) {
            kVar.s("FechaNacMes", d0.trim(d0.str(b11, 2, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        short s10 = this.f14272s;
        if (s10 != 0 || this.f14267n != 1) {
            kVar.s("FechaNacAnio", d0.trim(d0.str(s10, 4, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        byte b12 = this.f14268o;
        if (b12 != 0 || this.f14269p != 1) {
            kVar.s("Sexo", d0.trim(d0.str(b12, 1, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.K) != 0 || this.f14270q != 1) {
            kVar.s("Nota1", this.K);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.L) != 0 || this.f14271r != 1) {
            kVar.s("Nota2", this.L);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.t();
    }

    public SdtSDT_Mone_ConsultarDatos(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_ConsultarDatos");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("NombreC", this.f14278y, false, false);
        AddObjectProperty("Nombre", this.f14279z, false, false);
        AddObjectProperty("apPaterno", this.A, false, false);
        AddObjectProperty("apMaterno", this.B, false, false);
        AddObjectProperty("Direccion", this.C, false, false);
        AddObjectProperty("Numero", this.D, false, false);
        AddObjectProperty("CodigoPostal", this.E, false, false);
        AddObjectProperty("Colonia", this.F, false, false);
        AddObjectProperty("ColoniaId", this.G, false, false);
        AddObjectProperty("CorreoElectronico", this.H, false, false);
        AddObjectProperty("Telefono", this.I, false, false);
        AddObjectProperty("Celular", this.J, false, false);
        AddObjectProperty("FechaNacDia", Byte.valueOf(this.f14263j), false, false);
        AddObjectProperty("FechaNacMes", Byte.valueOf(this.f14265l), false, false);
        AddObjectProperty("FechaNacAnio", Short.valueOf(this.f14272s), false, false);
        AddObjectProperty("Sexo", Byte.valueOf(this.f14268o), false, false);
        AddObjectProperty("Nota1", this.K, false, false);
        AddObjectProperty("Nota2", this.L, false, false);
    }
}
