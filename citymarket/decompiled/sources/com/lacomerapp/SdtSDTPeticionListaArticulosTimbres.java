package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPeticionListaArticulosTimbres extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13196k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13197a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13198b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13199c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13200d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13201e;

    /* renamed from: f, reason: collision with root package name */
    protected long f13202f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13203g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13204h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13205i;

    /* renamed from: j, reason: collision with root package name */
    protected h2.p f13206j;

    public SdtSDTPeticionListaArticulosTimbres() {
        this(new u0(SdtSDTPeticionListaArticulosTimbres.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13196k.get(str);
    }

    public h2.p getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre() {
        if (this.f13206j == null) {
            this.f13206j = new h2.p(SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem.class, "SDTPeticionListaArticulosTimbres.articuloTimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13198b = (byte) 0;
        this.f13197a = (byte) 0;
        return this.f13206j;
    }

    public boolean getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre_IsNull() {
        return this.f13206j == null;
    }

    public byte getgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre_N() {
        return this.f13198b;
    }

    public long getgxTv_SdtSDTPeticionListaArticulosTimbres_Pediid() {
        return this.f13202f;
    }

    public short getgxTv_SdtSDTPeticionListaArticulosTimbres_Tipoaccion() {
        return this.f13199c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13205i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13197a = (byte) 1;
        this.f13198b = (byte) 1;
        this.f13203g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13205i = false;
        this.f13203g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13201e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13203g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13200d = (short) 0;
                this.f13204h = false;
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f13202f = getnumericvalue(jVar.m0());
                    this.f13204h = true;
                    if (t02 > 0) {
                        this.f13200d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipoAccion")) {
                    this.f13199c = (short) getnumericvalue(jVar.m0());
                    this.f13204h = true;
                    if (t02 > 0) {
                        this.f13200d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "articuloTimbre")) {
                    if (this.f13206j == null) {
                        this.f13206j = new h2.p(SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem.class, "SDTPeticionListaArticulosTimbres.articuloTimbreItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f13206j.T(jVar, "articuloTimbre", "articuloTimbreItem");
                    }
                    this.f13204h = true;
                    if (t02 > 0) {
                        this.f13200d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "articuloTimbre")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f13204h) {
                    this.f13200d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13201e = (short) (this.f13201e + 1);
                if (this.f13200d == 0 || this.f13205i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13203g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13201e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre(h2.p pVar) {
        this.f13198b = (byte) 0;
        this.f13197a = (byte) 0;
        this.f13206j = pVar;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_Articulotimbre_SetNull() {
        this.f13198b = (byte) 1;
        this.f13206j = null;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_Pediid(long j10) {
        this.f13197a = (byte) 0;
        this.f13202f = j10;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_Tipoaccion(short s10) {
        this.f13197a = (byte) 0;
        this.f13199c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPeticionListaArticulosTimbres";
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
        kVar.s("pediId", d0.trim(d0.str(this.f13202f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipoAccion", d0.trim(d0.str(this.f13199c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f13206j != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f13206j.f0(kVar, "articuloTimbre", str3, "articuloTimbreItem", str3);
        }
        kVar.t();
    }

    public SdtSDTPeticionListaArticulosTimbres(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPeticionListaArticulosTimbres");
        this.f13206j = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPeticionListaArticulosTimbres(u0 u0Var) {
        super(u0Var, "SdtSDTPeticionListaArticulosTimbres");
        this.f13206j = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediId", Long.valueOf(this.f13202f), false, false);
        AddObjectProperty("tipoAccion", Short.valueOf(this.f13199c), false, false);
        h2.p pVar = this.f13206j;
        if (pVar != null) {
            AddObjectProperty("articuloTimbre", pVar, false, false);
        }
    }
}
