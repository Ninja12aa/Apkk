package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtConsultaImagenArticulo extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f9491k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9492a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f9493b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9494c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9495d;

    /* renamed from: e, reason: collision with root package name */
    protected long f9496e;

    /* renamed from: f, reason: collision with root package name */
    protected String f9497f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9498g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f9499h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9500i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f9501j;

    public SdtConsultaImagenArticulo() {
        this(new u0(SdtConsultaImagenArticulo.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9491k.get(str);
    }

    public h2.p getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo() {
        if (this.f9501j == null) {
            this.f9501j = new h2.p(SdtConsultaImagenArticulo_articuloImagenVOItem.class, "ConsultaImagenArticulo.articuloImagenVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f9492a = (byte) 0;
        this.f9493b = (byte) 0;
        return this.f9501j;
    }

    public boolean getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo_IsNull() {
        return this.f9501j == null;
    }

    public byte getgxTv_SdtConsultaImagenArticulo_Articuloimagenvo_N() {
        return this.f9492a;
    }

    public long getgxTv_SdtConsultaImagenArticulo_Estatus() {
        return this.f9496e;
    }

    public String getgxTv_SdtConsultaImagenArticulo_Mensaje() {
        return this.f9500i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9499h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9492a = (byte) 1;
        this.f9493b = (byte) 1;
        this.f9500i = "";
        this.f9497f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9499h = false;
        this.f9497f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9495d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9497f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9494c = (short) 0;
                this.f9498g = false;
                if (d0.strcmp2(jVar.h0(), "articuloImagenVO")) {
                    if (this.f9501j == null) {
                        this.f9501j = new h2.p(SdtConsultaImagenArticulo_articuloImagenVOItem.class, "ConsultaImagenArticulo.articuloImagenVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f9501j.T(jVar, "articuloImagenVO", "articuloImagenVOItem");
                    }
                    this.f9498g = true;
                    if (t02 > 0) {
                        this.f9494c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articuloImagenVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f9500i = jVar.m0();
                    this.f9498g = true;
                    if (t02 > 0) {
                        this.f9494c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f9496e = getnumericvalue(jVar.m0());
                    this.f9498g = true;
                    if (t02 > 0) {
                        this.f9494c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9498g) {
                    this.f9494c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9495d = (short) (this.f9495d + 1);
                if (this.f9494c == 0 || this.f9499h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9497f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9495d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtConsultaImagenArticulo_Articuloimagenvo(h2.p pVar) {
        this.f9492a = (byte) 0;
        this.f9493b = (byte) 0;
        this.f9501j = pVar;
    }

    public void setgxTv_SdtConsultaImagenArticulo_Articuloimagenvo_SetNull() {
        this.f9492a = (byte) 1;
        this.f9501j = null;
    }

    public void setgxTv_SdtConsultaImagenArticulo_Estatus(long j10) {
        this.f9493b = (byte) 0;
        this.f9496e = j10;
    }

    public void setgxTv_SdtConsultaImagenArticulo_Mensaje(String str) {
        this.f9493b = (byte) 0;
        this.f9500i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ConsultaImagenArticulo";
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
        if (this.f9501j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f9501j.f0(kVar, "articuloImagenVO", str3, "articuloImagenVOItem", str3);
        }
        kVar.s("mensaje", this.f9500i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f9496e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtConsultaImagenArticulo(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtConsultaImagenArticulo");
        this.f9501j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtConsultaImagenArticulo(u0 u0Var) {
        super(u0Var, "SdtConsultaImagenArticulo");
        this.f9501j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f9501j;
        if (pVar != null) {
            AddObjectProperty("articuloImagenVO", pVar, false, false);
        }
        AddObjectProperty("mensaje", this.f9500i, false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f9496e), false, false);
    }
}
