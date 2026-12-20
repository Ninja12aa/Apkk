package com.lacomerapp;

import com.google.android.gms.common.Scopes;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_ConsultaDatos extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f14305x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14306a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14307b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14308c;

    /* renamed from: d, reason: collision with root package name */
    protected short f14309d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14310e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14311f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14312g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14313h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14314i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14315j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14316k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14317l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14318m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14319n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14320o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14321p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14322q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14323r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14324s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14325t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14326u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14327v;

    /* renamed from: w, reason: collision with root package name */
    protected SdtSDT_Mone_Response_ConsultaDatos_coloniaVO f14328w;

    public SdtSDT_Mone_Response_ConsultaDatos() {
        this(new u0(SdtSDT_Mone_Response_ConsultaDatos.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14305x.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidomaterno() {
        return this.f14326u;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidopaterno() {
        return this.f14318m;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Calle() {
        return this.f14327v;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Callenumero() {
        return this.f14316k;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Cliente() {
        return this.f14324s;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Clietarjeta() {
        return this.f14323r;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Codigopostal() {
        return this.f14315j;
    }

    public SdtSDT_Mone_Response_ConsultaDatos_coloniaVO getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo() {
        if (this.f14328w == null) {
            this.f14328w = new SdtSDT_Mone_Response_ConsultaDatos_coloniaVO(this.remoteHandle, this.context);
        }
        this.f14307b = (byte) 0;
        this.f14306a = (byte) 0;
        return this.f14328w;
    }

    public boolean getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo_IsNull() {
        return this.f14328w == null;
    }

    public byte getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo_N() {
        return this.f14307b;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Email() {
        return this.f14325t;
    }

    public long getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Fechanacimiento() {
        return this.f14311f;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Mensaje() {
        return this.f14320o;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Nombre() {
        return this.f14322q;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Sexo() {
        return this.f14319n;
    }

    public long getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Status() {
        return this.f14310e;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefono() {
        return this.f14317l;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefonocel() {
        return this.f14321p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14314i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14315j = "";
        this.f14306a = (byte) 1;
        this.f14316k = "";
        this.f14317l = "";
        this.f14318m = "";
        this.f14319n = "";
        this.f14320o = "";
        this.f14321p = "";
        this.f14322q = "";
        this.f14323r = "";
        this.f14324s = "";
        this.f14325t = "";
        this.f14326u = "";
        this.f14307b = (byte) 1;
        this.f14327v = "";
        this.f14312g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14314i = false;
        this.f14312g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14309d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14312g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14308c = (short) 0;
                this.f14313h = false;
                if (d0.strcmp2(jVar.h0(), "codigoPostal")) {
                    this.f14315j = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "calleNumero")) {
                    this.f14316k = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "status")) {
                    this.f14310e = getnumericvalue(jVar.m0());
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefono")) {
                    this.f14317l = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apellidoPaterno")) {
                    this.f14318m = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "sexo")) {
                    this.f14319n = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f14320o = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "fechaNacimiento")) {
                    this.f14311f = getnumericvalue(jVar.m0());
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "telefonoCel")) {
                    this.f14321p = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f14322q = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieTarjeta")) {
                    this.f14323r = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cliente")) {
                    this.f14324s = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), Scopes.EMAIL)) {
                    this.f14325t = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "apellidoMaterno")) {
                    this.f14326u = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "coloniaVO")) {
                    if (this.f14328w == null) {
                        this.f14328w = new SdtSDT_Mone_Response_ConsultaDatos_coloniaVO(this.remoteHandle, this.context);
                    }
                    short readxml = this.f14328w.readxml(jVar, "coloniaVO");
                    this.f14313h = true;
                    if (readxml > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "calle")) {
                    this.f14327v = jVar.m0();
                    this.f14313h = true;
                    if (t02 > 0) {
                        this.f14308c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14313h) {
                    this.f14308c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14309d = (short) (this.f14309d + 1);
                if (this.f14308c == 0 || this.f14314i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14312g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14309d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidomaterno(String str) {
        this.f14306a = (byte) 0;
        this.f14326u = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidopaterno(String str) {
        this.f14306a = (byte) 0;
        this.f14318m = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Calle(String str) {
        this.f14306a = (byte) 0;
        this.f14327v = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Callenumero(String str) {
        this.f14306a = (byte) 0;
        this.f14316k = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Cliente(String str) {
        this.f14306a = (byte) 0;
        this.f14324s = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Clietarjeta(String str) {
        this.f14306a = (byte) 0;
        this.f14323r = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Codigopostal(String str) {
        this.f14306a = (byte) 0;
        this.f14315j = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo(SdtSDT_Mone_Response_ConsultaDatos_coloniaVO sdtSDT_Mone_Response_ConsultaDatos_coloniaVO) {
        this.f14307b = (byte) 0;
        this.f14306a = (byte) 0;
        this.f14328w = sdtSDT_Mone_Response_ConsultaDatos_coloniaVO;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo_SetNull() {
        this.f14307b = (byte) 1;
        this.f14328w = null;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Email(String str) {
        this.f14306a = (byte) 0;
        this.f14325t = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Fechanacimiento(long j10) {
        this.f14306a = (byte) 0;
        this.f14311f = j10;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Mensaje(String str) {
        this.f14306a = (byte) 0;
        this.f14320o = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Nombre(String str) {
        this.f14306a = (byte) 0;
        this.f14322q = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Sexo(String str) {
        this.f14306a = (byte) 0;
        this.f14319n = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Status(long j10) {
        this.f14306a = (byte) 0;
        this.f14310e = j10;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefono(String str) {
        this.f14306a = (byte) 0;
        this.f14317l = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefonocel(String str) {
        this.f14306a = (byte) 0;
        this.f14321p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_ConsultaDatos";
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
        kVar.s("codigoPostal", this.f14315j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("calleNumero", this.f14316k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("status", d0.trim(d0.str(this.f14310e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefono", this.f14317l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apellidoPaterno", this.f14318m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("sexo", this.f14319n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f14320o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("fechaNacimiento", d0.trim(d0.str(this.f14311f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("telefonoCel", this.f14321p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f14322q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieTarjeta", this.f14323r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cliente", this.f14324s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(Scopes.EMAIL, this.f14325t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("apellidoMaterno", this.f14326u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f14328w != null) {
            this.f14328w.writexml(kVar, "coloniaVO", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario");
        }
        kVar.s("calle", this.f14327v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_ConsultaDatos(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_ConsultaDatos");
        this.f14328w = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_Response_ConsultaDatos(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_ConsultaDatos");
        this.f14328w = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("codigoPostal", this.f14315j, false, false);
        AddObjectProperty("calleNumero", this.f14316k, false, false);
        AddObjectProperty("status", Long.valueOf(this.f14310e), false, false);
        AddObjectProperty("telefono", this.f14317l, false, false);
        AddObjectProperty("apellidoPaterno", this.f14318m, false, false);
        AddObjectProperty("sexo", this.f14319n, false, false);
        AddObjectProperty("mensaje", this.f14320o, false, false);
        AddObjectProperty("fechaNacimiento", Long.valueOf(this.f14311f), false, false);
        AddObjectProperty("telefonoCel", this.f14321p, false, false);
        AddObjectProperty("nombre", this.f14322q, false, false);
        AddObjectProperty("clieTarjeta", this.f14323r, false, false);
        AddObjectProperty("cliente", this.f14324s, false, false);
        AddObjectProperty(Scopes.EMAIL, this.f14325t, false, false);
        AddObjectProperty("apellidoMaterno", this.f14326u, false, false);
        SdtSDT_Mone_Response_ConsultaDatos_coloniaVO sdtSDT_Mone_Response_ConsultaDatos_coloniaVO = this.f14328w;
        if (sdtSDT_Mone_Response_ConsultaDatos_coloniaVO != null) {
            AddObjectProperty("coloniaVO", sdtSDT_Mone_Response_ConsultaDatos_coloniaVO, false, false);
        }
        AddObjectProperty("calle", this.f14327v, false, false);
    }
}
