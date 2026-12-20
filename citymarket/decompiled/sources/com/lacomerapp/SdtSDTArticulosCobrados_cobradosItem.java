package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArticulosCobrados_cobradosItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12289m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12290a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12291b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12292c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12293d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12294e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12295f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12296g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12297h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12298i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12299j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12300k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12301l;

    public SdtSDTArticulosCobrados_cobradosItem() {
        this(new u0(SdtSDTArticulosCobrados_cobradosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12289m.get(str);
    }

    public String getgxTv_SdtSDTArticulosCobrados_cobradosItem_Descripcion() {
        return this.f12299j;
    }

    @k0
    public String getgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf() {
        return this.f12301l;
    }

    public String getgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf_gxi() {
        return this.f12300k;
    }

    public String getgxTv_SdtSDTArticulosCobrados_cobradosItem_Nombre() {
        return this.f12298i;
    }

    public boolean getgxTv_SdtSDTArticulosCobrados_cobradosItem_Seleccionc() {
        return this.f12294e;
    }

    public String getgxTv_SdtSDTArticulosCobrados_cobradosItem_Sku() {
        return this.f12297h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12297h = "";
        this.f12290a = (byte) 1;
        this.f12298i = "";
        this.f12299j = "";
        this.f12301l = "";
        this.f12300k = "";
        this.f12293d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12296g = false;
        this.f12293d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12292c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12293d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12291b = (short) 0;
                this.f12295f = false;
                if (d0.strcmp2(jVar.h0(), "sku")) {
                    this.f12297h = jVar.m0();
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f12298i = jVar.m0();
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12299j = jVar.m0();
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeleccionC")) {
                    this.f12294e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgCSF")) {
                    this.f12301l = jVar.m0();
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgCSF_GXI")) {
                    this.f12300k = jVar.m0();
                    this.f12295f = true;
                    if (t02 > 0) {
                        this.f12291b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12295f) {
                    this.f12291b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12292c = (short) (this.f12292c + 1);
                if (this.f12291b == 0 || this.f12296g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12293d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12292c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("sku", d0.trim(this.f12297h));
        dVar.b("nombre", d0.trim(this.f12298i));
        dVar.b("descripcion", d0.trim(this.f12299j));
        dVar.b("SeleccionC", d0.trim(d0.booltostr(this.f12294e)));
        String str = this.f12301l;
        dVar.b("ImgCSF", (str == null || str.length() != 0) ? d0.trim(this.f12301l) : h2.r.b(this.f12300k));
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Descripcion(String str) {
        this.f12290a = (byte) 0;
        this.f12299j = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf(String str) {
        this.f12290a = (byte) 0;
        this.f12301l = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Imgcsf_gxi(String str) {
        this.f12290a = (byte) 0;
        this.f12300k = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Nombre(String str) {
        this.f12290a = (byte) 0;
        this.f12298i = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Seleccionc(boolean z10) {
        this.f12290a = (byte) 0;
        this.f12294e = z10;
    }

    public void setgxTv_SdtSDTArticulosCobrados_cobradosItem_Sku(String str) {
        this.f12290a = (byte) 0;
        this.f12297h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArticulosCobrados.cobradosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("sku", this.f12297h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f12298i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12299j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeleccionC", d0.booltostr(this.f12294e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgCSF", this.f12301l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgCSF_GXI", this.f12300k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTArticulosCobrados_cobradosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArticulosCobrados_cobradosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArticulosCobrados_cobradosItem(u0 u0Var) {
        super(u0Var, "SdtSDTArticulosCobrados_cobradosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("sku", this.f12297h, false, false);
        AddObjectProperty("nombre", this.f12298i, false, false);
        AddObjectProperty("descripcion", this.f12299j, false, false);
        AddObjectProperty("SeleccionC", Boolean.valueOf(this.f12294e), false, false);
        AddObjectProperty("ImgCSF", this.f12301l, false, false);
        AddObjectProperty("ImgCSF_GXI", this.f12300k, false, false);
    }
}
