package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_DatosClienteSuccPedi extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f16538o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16539a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f16540b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16541c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16542d;

    /* renamed from: e, reason: collision with root package name */
    protected int f16543e;

    /* renamed from: f, reason: collision with root package name */
    protected int f16544f;

    /* renamed from: g, reason: collision with root package name */
    protected long f16545g;

    /* renamed from: h, reason: collision with root package name */
    protected long f16546h;

    /* renamed from: i, reason: collision with root package name */
    protected long f16547i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16548j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f16549k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f16550l;

    /* renamed from: m, reason: collision with root package name */
    protected String f16551m;

    /* renamed from: n, reason: collision with root package name */
    protected String f16552n;

    public Sdtsdt_DatosClienteSuccPedi() {
        this(new u0(Sdtsdt_DatosClienteSuccPedi.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16538o.get(str);
    }

    public long getgxTv_Sdtsdt_DatosClienteSuccPedi_Carritoid() {
        return this.f16546h;
    }

    public long getgxTv_Sdtsdt_DatosClienteSuccPedi_Clienteid() {
        return this.f16547i;
    }

    public String getgxTv_Sdtsdt_DatosClienteSuccPedi_Formato() {
        return this.f16552n;
    }

    public long getgxTv_Sdtsdt_DatosClienteSuccPedi_Pedidoid() {
        return this.f16545g;
    }

    public int getgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalid() {
        return this.f16543e;
    }

    public String getgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalnombre() {
        return this.f16551m;
    }

    public int getgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalvirtual() {
        return this.f16544f;
    }

    public byte getgxTv_Sdtsdt_DatosClienteSuccPedi_Tipodispositivo() {
        return this.f16540b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16550l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16539a = (byte) 1;
        this.f16551m = "";
        this.f16552n = "";
        this.f16548j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16550l = false;
        this.f16548j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16542d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16548j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16541c = (short) 0;
                this.f16549k = false;
                if (d0.strcmp2(jVar.h0(), "SucursalId")) {
                    this.f16543e = (int) getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalNombre")) {
                    this.f16551m = jVar.m0();
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PedidoId")) {
                    this.f16545g = getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CarritoId")) {
                    this.f16546h = getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f16552n = jVar.m0();
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ClienteId")) {
                    this.f16547i = getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TipoDispositivo")) {
                    this.f16540b = (byte) getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SucursalVirtual")) {
                    this.f16544f = (int) getnumericvalue(jVar.m0());
                    this.f16549k = true;
                    if (t02 > 0) {
                        this.f16541c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16549k) {
                    this.f16541c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16542d = (short) (this.f16542d + 1);
                if (this.f16541c == 0 || this.f16550l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16548j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16542d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Carritoid(long j10) {
        this.f16539a = (byte) 0;
        this.f16546h = j10;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Clienteid(long j10) {
        this.f16539a = (byte) 0;
        this.f16547i = j10;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Formato(String str) {
        this.f16539a = (byte) 0;
        this.f16552n = str;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Pedidoid(long j10) {
        this.f16539a = (byte) 0;
        this.f16545g = j10;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalid(int i10) {
        this.f16539a = (byte) 0;
        this.f16543e = i10;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalnombre(String str) {
        this.f16539a = (byte) 0;
        this.f16551m = str;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Sucursalvirtual(int i10) {
        this.f16539a = (byte) 0;
        this.f16544f = i10;
    }

    public void setgxTv_Sdtsdt_DatosClienteSuccPedi_Tipodispositivo(byte b10) {
        this.f16539a = (byte) 0;
        this.f16540b = b10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_DatosClienteSuccPedi";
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
        kVar.s("SucursalId", d0.trim(d0.str(this.f16543e, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalNombre", this.f16551m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PedidoId", d0.trim(d0.str(this.f16545g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CarritoId", d0.trim(d0.str(this.f16546h, 14, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Formato", this.f16552n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ClienteId", d0.trim(d0.str(this.f16547i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TipoDispositivo", d0.trim(d0.str(this.f16540b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SucursalVirtual", d0.trim(d0.str(this.f16544f, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_DatosClienteSuccPedi(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_DatosClienteSuccPedi");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_DatosClienteSuccPedi(u0 u0Var) {
        super(u0Var, "Sdtsdt_DatosClienteSuccPedi");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("SucursalId", Integer.valueOf(this.f16543e), false, false);
        AddObjectProperty("SucursalNombre", this.f16551m, false, false);
        AddObjectProperty("PedidoId", Long.valueOf(this.f16545g), false, false);
        AddObjectProperty("CarritoId", Long.valueOf(this.f16546h), false, false);
        AddObjectProperty("Formato", this.f16552n, false, false);
        AddObjectProperty("ClienteId", Long.valueOf(this.f16547i), false, false);
        AddObjectProperty("TipoDispositivo", Byte.valueOf(this.f16540b), false, false);
        AddObjectProperty("SucursalVirtual", Integer.valueOf(this.f16544f), false, false);
    }
}
