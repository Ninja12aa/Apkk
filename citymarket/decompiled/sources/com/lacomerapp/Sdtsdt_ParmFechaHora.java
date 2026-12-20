package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_ParmFechaHora extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f16624s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16625a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16626b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16627c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16628d;

    /* renamed from: e, reason: collision with root package name */
    protected short f16629e;

    /* renamed from: f, reason: collision with root package name */
    protected long f16630f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16631g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16632h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16633i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f16634j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16635k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16636l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f16637m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16638n;

    /* renamed from: o, reason: collision with root package name */
    protected String f16639o;

    /* renamed from: p, reason: collision with root package name */
    protected String f16640p;

    /* renamed from: q, reason: collision with root package name */
    protected String f16641q;

    /* renamed from: r, reason: collision with root package name */
    protected h2.p f16642r;

    public Sdtsdt_ParmFechaHora() {
        this(new u0(Sdtsdt_ParmFechaHora.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16624s.get(str);
    }

    public long getgxTv_Sdtsdt_ParmFechaHora_Carritoid() {
        return this.f16631g;
    }

    public long getgxTv_Sdtsdt_ParmFechaHora_Clienteid() {
        return this.f16633i;
    }

    public BigDecimal getgxTv_Sdtsdt_ParmFechaHora_Distancia() {
        return this.f16634j;
    }

    public long getgxTv_Sdtsdt_ParmFechaHora_Idsucursal() {
        return this.f16630f;
    }

    public long getgxTv_Sdtsdt_ParmFechaHora_Pedidoid() {
        return this.f16632h;
    }

    public String getgxTv_Sdtsdt_ParmFechaHora_Respuestaenviojson() {
        return this.f16638n;
    }

    public h2.p getgxTv_Sdtsdt_ParmFechaHora_Sdtfechasenv() {
        if (this.f16642r == null) {
            this.f16642r = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f16626b = (byte) 0;
        this.f16625a = (byte) 0;
        return this.f16642r;
    }

    public boolean getgxTv_Sdtsdt_ParmFechaHora_Sdtfechasenv_IsNull() {
        return this.f16642r == null;
    }

    public byte getgxTv_Sdtsdt_ParmFechaHora_Sdtfechasenv_N() {
        return this.f16626b;
    }

    public String getgxTv_Sdtsdt_ParmFechaHora_Securetknjson() {
        return this.f16641q;
    }

    public String getgxTv_Sdtsdt_ParmFechaHora_Servicioseguridadjson() {
        return this.f16639o;
    }

    public short getgxTv_Sdtsdt_ParmFechaHora_Tipoentrega() {
        return this.f16627c;
    }

    public String getgxTv_Sdtsdt_ParmFechaHora_Usuariosjson() {
        return this.f16640p;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16637m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16625a = (byte) 1;
        this.f16634j = h2.k.f28513a;
        this.f16626b = (byte) 1;
        this.f16638n = "";
        this.f16639o = "";
        this.f16640p = "";
        this.f16641q = "";
        this.f16635k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16637m = false;
        this.f16635k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16629e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16635k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16628d = (short) 0;
                this.f16636l = false;
                if (d0.strcmp2(jVar.h0(), "TipoEntrega")) {
                    this.f16627c = (short) getnumericvalue(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idSucursal")) {
                    this.f16630f = getnumericvalue(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "distancia")) {
                    this.f16634j = h2.k.f(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f16631g = getnumericvalue(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SdtFechasEnv")) {
                    if (this.f16642r == null) {
                        this.f16642r = new h2.p(SdtSDTFechasEnv_SDTFechasEnvItem.class, "SDTFechasEnvItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f16642r.S(jVar, "SdtFechasEnv");
                    }
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "SdtFechasEnv")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "pedidoId")) {
                    this.f16632h = getnumericvalue(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "RespuestaEnvioJson")) {
                    this.f16638n = jVar.m0();
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f16633i = getnumericvalue(jVar.m0());
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ServicioSeguridadJSON")) {
                    this.f16639o = jVar.m0();
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "UsuariosJSON")) {
                    this.f16640p = jVar.m0();
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SecureTknJSON")) {
                    this.f16641q = jVar.m0();
                    this.f16636l = true;
                    if (t02 > 0) {
                        this.f16628d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16636l) {
                    this.f16628d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16629e = (short) (this.f16629e + 1);
                if (this.f16628d == 0 || this.f16637m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16635k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16629e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Carritoid(long j10) {
        this.f16625a = (byte) 0;
        this.f16631g = j10;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Clienteid(long j10) {
        this.f16625a = (byte) 0;
        this.f16633i = j10;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Distancia(BigDecimal bigDecimal) {
        this.f16625a = (byte) 0;
        this.f16634j = bigDecimal;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Idsucursal(long j10) {
        this.f16625a = (byte) 0;
        this.f16630f = j10;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Pedidoid(long j10) {
        this.f16625a = (byte) 0;
        this.f16632h = j10;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Respuestaenviojson(String str) {
        this.f16625a = (byte) 0;
        this.f16638n = str;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Sdtfechasenv(h2.p pVar) {
        this.f16626b = (byte) 0;
        this.f16625a = (byte) 0;
        this.f16642r = pVar;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Sdtfechasenv_SetNull() {
        this.f16626b = (byte) 1;
        this.f16642r = null;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Securetknjson(String str) {
        this.f16625a = (byte) 0;
        this.f16641q = str;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Servicioseguridadjson(String str) {
        this.f16625a = (byte) 0;
        this.f16639o = str;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Tipoentrega(short s10) {
        this.f16625a = (byte) 0;
        this.f16627c = s10;
    }

    public void setgxTv_Sdtsdt_ParmFechaHora_Usuariosjson(String str) {
        this.f16625a = (byte) 0;
        this.f16640p = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_ParmFechaHora";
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
        kVar.s("TipoEntrega", d0.trim(d0.str(this.f16627c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idSucursal", d0.trim(d0.str(this.f16630f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("distancia", d0.trim(d0.strNoRound(this.f16634j, 10, 4)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f16631g, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f16642r != null) {
            this.f16642r.e0(kVar, "SdtFechasEnv", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.s("pedidoId", d0.trim(d0.str(this.f16632h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("RespuestaEnvioJson", this.f16638n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteId", d0.trim(d0.str(this.f16633i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ServicioSeguridadJSON", this.f16639o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("UsuariosJSON", this.f16640p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SecureTknJSON", this.f16641q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_ParmFechaHora(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_ParmFechaHora");
        this.f16642r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_ParmFechaHora(u0 u0Var) {
        super(u0Var, "Sdtsdt_ParmFechaHora");
        this.f16642r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("TipoEntrega", Short.valueOf(this.f16627c), false, false);
        AddObjectProperty("idSucursal", Long.valueOf(this.f16630f), false, false);
        AddObjectProperty("distancia", this.f16634j, false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f16631g), false, false);
        h2.p pVar = this.f16642r;
        if (pVar != null) {
            AddObjectProperty("SdtFechasEnv", pVar, false, false);
        }
        AddObjectProperty("pedidoId", Long.valueOf(this.f16632h), false, false);
        AddObjectProperty("RespuestaEnvioJson", this.f16638n, false, false);
        AddObjectProperty("ClienteId", Long.valueOf(this.f16633i), false, false);
        AddObjectProperty("ServicioSeguridadJSON", this.f16639o, false, false);
        AddObjectProperty("UsuariosJSON", this.f16640p, false, false);
        AddObjectProperty("SecureTknJSON", this.f16641q, false, false);
    }
}
