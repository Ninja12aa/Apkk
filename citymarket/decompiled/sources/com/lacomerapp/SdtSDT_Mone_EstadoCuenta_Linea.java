package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_EstadoCuenta_Linea extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f14292m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14293a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14294b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14295c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14296d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14297e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14298f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14299g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14300h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14301i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14302j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14303k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14304l;

    public SdtSDT_Mone_EstadoCuenta_Linea() {
        this(new u0(SdtSDT_Mone_EstadoCuenta_Linea.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fecha(dVar.k("Fecha"));
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Movimiento(dVar.k("Movimiento"));
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Mn(dVar.k("MN"));
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Saldo(dVar.k("Saldo"));
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Sucursal(dVar.k("Sucursal"));
        setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fechadescripcion(dVar.k("FechaDescripcion"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14292m.get(str);
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fecha() {
        return this.f14299g;
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fechadescripcion() {
        return this.f14304l;
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Mn() {
        return this.f14301i;
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Movimiento() {
        return this.f14300h;
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Saldo() {
        return this.f14302j;
    }

    public String getgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Sucursal() {
        return this.f14303k;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14299g = "";
        this.f14293a = (byte) 1;
        this.f14300h = "";
        this.f14301i = "";
        this.f14302j = "";
        this.f14303k = "";
        this.f14304l = "";
        this.f14296d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14298f = false;
        this.f14296d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14295c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14296d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14294b = (short) 0;
                this.f14297e = false;
                if (d0.strcmp2(jVar.h0(), "Fecha")) {
                    this.f14299g = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Movimiento")) {
                    this.f14300h = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "MN")) {
                    this.f14301i = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f14302j = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursal")) {
                    this.f14303k = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaDescripcion")) {
                    this.f14304l = jVar.m0();
                    this.f14297e = true;
                    if (t02 > 0) {
                        this.f14294b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14297e) {
                    this.f14294b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14295c = (short) (this.f14295c + 1);
                if (this.f14294b == 0 || this.f14298f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14296d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14295c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Fecha", d0.trim(this.f14299g));
        dVar.b("Movimiento", d0.trim(this.f14300h));
        dVar.b("MN", d0.trim(this.f14301i));
        dVar.b("Saldo", d0.trim(this.f14302j));
        dVar.b("Sucursal", d0.trim(this.f14303k));
        dVar.b("FechaDescripcion", d0.trim(this.f14304l));
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fecha(String str) {
        this.f14293a = (byte) 0;
        this.f14299g = str;
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Fechadescripcion(String str) {
        this.f14293a = (byte) 0;
        this.f14304l = str;
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Mn(String str) {
        this.f14293a = (byte) 0;
        this.f14301i = str;
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Movimiento(String str) {
        this.f14293a = (byte) 0;
        this.f14300h = str;
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Saldo(String str) {
        this.f14293a = (byte) 0;
        this.f14302j = str;
    }

    public void setgxTv_SdtSDT_Mone_EstadoCuenta_Linea_Sucursal(String str) {
        this.f14293a = (byte) 0;
        this.f14303k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_EstadoCuenta_Linea";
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
        kVar.s("Fecha", this.f14299g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Movimiento", this.f14300h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("MN", this.f14301i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Saldo", this.f14302j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Sucursal", this.f14303k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaDescripcion", this.f14304l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_EstadoCuenta_Linea(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_EstadoCuenta_Linea");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDT_Mone_EstadoCuenta_Linea(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_EstadoCuenta_Linea");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Fecha", this.f14299g, false, false);
        AddObjectProperty("Movimiento", this.f14300h, false, false);
        AddObjectProperty("MN", this.f14301i, false, false);
        AddObjectProperty("Saldo", this.f14302j, false, false);
        AddObjectProperty("Sucursal", this.f14303k, false, false);
        AddObjectProperty("FechaDescripcion", this.f14304l, false, false);
    }
}
