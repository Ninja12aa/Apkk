package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f16596m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f16597a;

    /* renamed from: b, reason: collision with root package name */
    protected short f16598b;

    /* renamed from: c, reason: collision with root package name */
    protected short f16599c;

    /* renamed from: d, reason: collision with root package name */
    protected short f16600d;

    /* renamed from: e, reason: collision with root package name */
    protected String f16601e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f16602f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f16603g;

    /* renamed from: h, reason: collision with root package name */
    protected String f16604h;

    /* renamed from: i, reason: collision with root package name */
    protected String f16605i;

    /* renamed from: j, reason: collision with root package name */
    protected String f16606j;

    /* renamed from: k, reason: collision with root package name */
    protected String f16607k;

    /* renamed from: l, reason: collision with root package name */
    protected String f16608l;

    public Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem() {
        this(new u0(Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f16596m.get(str);
    }

    public String getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagodescripcion() {
        return this.f16604h;
    }

    public short getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoid() {
        return this.f16598b;
    }

    @k0
    public String getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage() {
        return this.f16607k;
    }

    @k0
    public String getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage2() {
        return this.f16608l;
    }

    public String getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage2_gxi() {
        return this.f16606j;
    }

    public String getgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage_gxi() {
        return this.f16605i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f16603g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f16597a = (byte) 1;
        this.f16604h = "";
        this.f16607k = "";
        this.f16605i = "";
        this.f16608l = "";
        this.f16606j = "";
        this.f16601e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f16603g = false;
        this.f16601e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f16600d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f16601e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f16599c = (short) 0;
                this.f16602f = false;
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoId")) {
                    this.f16598b = (short) getnumericvalue(jVar.m0());
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoDescripcion")) {
                    this.f16604h = jVar.m0();
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoImage")) {
                    this.f16607k = jVar.m0();
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoImage_GXI")) {
                    this.f16605i = jVar.m0();
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoImage2")) {
                    this.f16608l = jVar.m0();
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "OpcionesPagoImage2_GXI")) {
                    this.f16606j = jVar.m0();
                    this.f16602f = true;
                    if (t02 > 0) {
                        this.f16599c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f16602f) {
                    this.f16599c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f16600d = (short) (this.f16600d + 1);
                if (this.f16599c == 0 || this.f16603g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f16601e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f16600d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("OpcionesPagoId", d0.trim(d0.str(this.f16598b, 4, 0)));
        dVar.b("OpcionesPagoDescripcion", d0.trim(this.f16604h));
        String str = this.f16607k;
        dVar.b("OpcionesPagoImage", (str == null || str.length() != 0) ? d0.trim(this.f16607k) : h2.r.b(this.f16605i));
        String str2 = this.f16608l;
        dVar.b("OpcionesPagoImage2", (str2 == null || str2.length() != 0) ? d0.trim(this.f16608l) : h2.r.b(this.f16606j));
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagodescripcion(String str) {
        this.f16597a = (byte) 0;
        this.f16604h = str;
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoid(short s10) {
        this.f16597a = (byte) 0;
        this.f16598b = s10;
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage(String str) {
        this.f16597a = (byte) 0;
        this.f16607k = str;
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage2(String str) {
        this.f16597a = (byte) 0;
        this.f16608l = str;
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage2_gxi(String str) {
        this.f16597a = (byte) 0;
        this.f16606j = str;
    }

    public void setgxTv_Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem_Opcionespagoimage_gxi(String str) {
        this.f16597a = (byte) 0;
        this.f16605i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdt_OpcionesPago.sdt_OpcionesPagoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("OpcionesPagoId", d0.trim(d0.str(this.f16598b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionesPagoDescripcion", this.f16604h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionesPagoImage", this.f16607k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionesPagoImage_GXI", this.f16605i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionesPagoImage2", this.f16608l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("OpcionesPagoImage2_GXI", this.f16606j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem(u0 u0Var) {
        super(u0Var, "Sdtsdt_OpcionesPago_sdt_OpcionesPagoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("OpcionesPagoId", Short.valueOf(this.f16598b), false, false);
        AddObjectProperty("OpcionesPagoDescripcion", this.f16604h, false, false);
        AddObjectProperty("OpcionesPagoImage", this.f16607k, false, false);
        AddObjectProperty("OpcionesPagoImage_GXI", this.f16605i, false, false);
        AddObjectProperty("OpcionesPagoImage2", this.f16608l, false, false);
        AddObjectProperty("OpcionesPagoImage2_GXI", this.f16606j, false, false);
    }
}
