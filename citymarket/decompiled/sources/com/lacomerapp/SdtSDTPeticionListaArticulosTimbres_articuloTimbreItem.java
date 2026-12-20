package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem extends com.genexus.xml.c {

    /* renamed from: k, reason: collision with root package name */
    private static HashMap f13207k = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13208a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13209b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13210c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13211d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13212e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13213f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f13214g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13215h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13216i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13217j;

    public SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem() {
        this(new u0(SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13207k.get(str);
    }

    public String getgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Artean() {
        return this.f13217j;
    }

    public short getgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Cantarticulo() {
        return this.f13209b;
    }

    public short getgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Canttimbres() {
        return this.f13210c;
    }

    public String getgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Idtimart() {
        return this.f13216i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13215h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13216i = "";
        this.f13208a = (byte) 1;
        this.f13217j = "";
        this.f13213f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13215h = false;
        this.f13213f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13212e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13213f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13211d = (short) 0;
                this.f13214g = false;
                if (d0.strcmp2(jVar.h0(), "idTimArt")) {
                    this.f13216i = jVar.m0();
                    this.f13214g = true;
                    if (t02 > 0) {
                        this.f13211d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f13217j = jVar.m0();
                    this.f13214g = true;
                    if (t02 > 0) {
                        this.f13211d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantArticulo")) {
                    this.f13209b = (short) getnumericvalue(jVar.m0());
                    this.f13214g = true;
                    if (t02 > 0) {
                        this.f13211d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantTimbres")) {
                    this.f13210c = (short) getnumericvalue(jVar.m0());
                    this.f13214g = true;
                    if (t02 > 0) {
                        this.f13211d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13214g) {
                    this.f13211d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13212e = (short) (this.f13212e + 1);
                if (this.f13211d == 0 || this.f13215h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13213f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13212e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Artean(String str) {
        this.f13208a = (byte) 0;
        this.f13217j = str;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Cantarticulo(short s10) {
        this.f13208a = (byte) 0;
        this.f13209b = s10;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Canttimbres(short s10) {
        this.f13208a = (byte) 0;
        this.f13210c = s10;
    }

    public void setgxTv_SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem_Idtimart(String str) {
        this.f13208a = (byte) 0;
        this.f13216i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTPeticionListaArticulosTimbres.articuloTimbreItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("idTimArt", this.f13216i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f13217j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantArticulo", d0.trim(d0.str(this.f13209b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantTimbres", d0.trim(d0.str(this.f13210c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem(u0 u0Var) {
        super(u0Var, "SdtSDTPeticionListaArticulosTimbres_articuloTimbreItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idTimArt", this.f13216i, false, false);
        AddObjectProperty("artEan", this.f13217j, false, false);
        AddObjectProperty("cantArticulo", Short.valueOf(this.f13209b), false, false);
        AddObjectProperty("cantTimbres", Short.valueOf(this.f13210c), false, false);
    }
}
