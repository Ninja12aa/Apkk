package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTRespuestaAdminTimbres_articuloTimbreItem extends com.genexus.xml.c {

    /* renamed from: l, reason: collision with root package name */
    private static HashMap f13730l = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13731a;

    /* renamed from: b, reason: collision with root package name */
    protected short f13732b;

    /* renamed from: c, reason: collision with root package name */
    protected short f13733c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13734d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13735e;

    /* renamed from: f, reason: collision with root package name */
    protected short f13736f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13737g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13738h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f13739i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13740j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13741k;

    public SdtSDTRespuestaAdminTimbres_articuloTimbreItem() {
        this(new u0(SdtSDTRespuestaAdminTimbres_articuloTimbreItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13730l.get(str);
    }

    public String getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Artean() {
        return this.f13741k;
    }

    public short getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Cantarticulo() {
        return this.f13732b;
    }

    public short getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres() {
        return this.f13733c;
    }

    public String getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Idtimart() {
        return this.f13740j;
    }

    public short getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion() {
        return this.f13734d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13739i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13740j = "";
        this.f13731a = (byte) 1;
        this.f13741k = "";
        this.f13737g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13739i = false;
        this.f13737g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13736f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13737g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13735e = (short) 0;
                this.f13738h = false;
                if (d0.strcmp2(jVar.h0(), "idTimArt")) {
                    this.f13740j = jVar.m0();
                    this.f13738h = true;
                    if (t02 > 0) {
                        this.f13735e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f13741k = jVar.m0();
                    this.f13738h = true;
                    if (t02 > 0) {
                        this.f13735e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantArticulo")) {
                    this.f13732b = (short) getnumericvalue(jVar.m0());
                    this.f13738h = true;
                    if (t02 > 0) {
                        this.f13735e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cantTimbres")) {
                    this.f13733c = (short) getnumericvalue(jVar.m0());
                    this.f13738h = true;
                    if (t02 > 0) {
                        this.f13735e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "promocion")) {
                    this.f13734d = (short) getnumericvalue(jVar.m0());
                    this.f13738h = true;
                    if (t02 > 0) {
                        this.f13735e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13738h) {
                    this.f13735e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13736f = (short) (this.f13736f + 1);
                if (this.f13735e == 0 || this.f13739i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13737g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13736f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Artean(String str) {
        this.f13731a = (byte) 0;
        this.f13741k = str;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Cantarticulo(short s10) {
        this.f13731a = (byte) 0;
        this.f13732b = s10;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres(short s10) {
        this.f13731a = (byte) 0;
        this.f13733c = s10;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Idtimart(String str) {
        this.f13731a = (byte) 0;
        this.f13740j = str;
    }

    public void setgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion(short s10) {
        this.f13731a = (byte) 0;
        this.f13734d = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTRespuestaAdminTimbres.articuloTimbreItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("idTimArt", this.f13740j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("artEan", this.f13741k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantArticulo", d0.trim(d0.str(this.f13732b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cantTimbres", d0.trim(d0.str(this.f13733c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("promocion", d0.trim(d0.str(this.f13734d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTRespuestaAdminTimbres_articuloTimbreItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTRespuestaAdminTimbres_articuloTimbreItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTRespuestaAdminTimbres_articuloTimbreItem(u0 u0Var) {
        super(u0Var, "SdtSDTRespuestaAdminTimbres_articuloTimbreItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("idTimArt", this.f13740j, false, false);
        AddObjectProperty("artEan", this.f13741k, false, false);
        AddObjectProperty("cantArticulo", Short.valueOf(this.f13732b), false, false);
        AddObjectProperty("cantTimbres", Short.valueOf(this.f13733c), false, false);
        AddObjectProperty("promocion", Short.valueOf(this.f13734d), false, false);
    }
}
