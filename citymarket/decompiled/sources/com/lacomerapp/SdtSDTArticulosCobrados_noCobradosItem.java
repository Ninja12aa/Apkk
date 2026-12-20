package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTArticulosCobrados_noCobradosItem extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f12302m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12303a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12304b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12305c;

    /* renamed from: d, reason: collision with root package name */
    protected String f12306d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f12307e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12308f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12309g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12310h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12311i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12312j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12313k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12314l;

    public SdtSDTArticulosCobrados_noCobradosItem() {
        this(new u0(SdtSDTArticulosCobrados_noCobradosItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12302m.get(str);
    }

    public String getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Descripcion() {
        return this.f12312j;
    }

    @k0
    public String getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf() {
        return this.f12314l;
    }

    public String getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf_gxi() {
        return this.f12313k;
    }

    public String getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Nombre() {
        return this.f12311i;
    }

    public boolean getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Seleccionn() {
        return this.f12307e;
    }

    public String getgxTv_SdtSDTArticulosCobrados_noCobradosItem_Sku() {
        return this.f12310h;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12310h = "";
        this.f12303a = (byte) 1;
        this.f12311i = "";
        this.f12312j = "";
        this.f12314l = "";
        this.f12313k = "";
        this.f12306d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12309g = false;
        this.f12306d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12305c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12306d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12304b = (short) 0;
                this.f12308f = false;
                if (d0.strcmp2(jVar.h0(), "sku")) {
                    this.f12310h = jVar.m0();
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f12311i = jVar.m0();
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12312j = jVar.m0();
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SeleccionN")) {
                    this.f12307e = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgNCSF")) {
                    this.f12314l = jVar.m0();
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgNCSF_GXI")) {
                    this.f12313k = jVar.m0();
                    this.f12308f = true;
                    if (t02 > 0) {
                        this.f12304b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12308f) {
                    this.f12304b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12305c = (short) (this.f12305c + 1);
                if (this.f12304b == 0 || this.f12309g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12306d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12305c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("sku", d0.trim(this.f12310h));
        dVar.b("nombre", d0.trim(this.f12311i));
        dVar.b("descripcion", d0.trim(this.f12312j));
        dVar.b("SeleccionN", d0.trim(d0.booltostr(this.f12307e)));
        String str = this.f12314l;
        dVar.b("ImgNCSF", (str == null || str.length() != 0) ? d0.trim(this.f12314l) : h2.r.b(this.f12313k));
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Descripcion(String str) {
        this.f12303a = (byte) 0;
        this.f12312j = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf(String str) {
        this.f12303a = (byte) 0;
        this.f12314l = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Imgncsf_gxi(String str) {
        this.f12303a = (byte) 0;
        this.f12313k = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Nombre(String str) {
        this.f12303a = (byte) 0;
        this.f12311i = str;
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Seleccionn(boolean z10) {
        this.f12303a = (byte) 0;
        this.f12307e = z10;
    }

    public void setgxTv_SdtSDTArticulosCobrados_noCobradosItem_Sku(String str) {
        this.f12303a = (byte) 0;
        this.f12310h = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTArticulosCobrados.noCobradosItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("sku", this.f12310h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f12311i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12312j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("SeleccionN", d0.booltostr(this.f12307e));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgNCSF", this.f12314l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgNCSF_GXI", this.f12313k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTArticulosCobrados_noCobradosItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTArticulosCobrados_noCobradosItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTArticulosCobrados_noCobradosItem(u0 u0Var) {
        super(u0Var, "SdtSDTArticulosCobrados_noCobradosItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("sku", this.f12310h, false, false);
        AddObjectProperty("nombre", this.f12311i, false, false);
        AddObjectProperty("descripcion", this.f12312j, false, false);
        AddObjectProperty("SeleccionN", Boolean.valueOf(this.f12307e), false, false);
        AddObjectProperty("ImgNCSF", this.f12314l, false, false);
        AddObjectProperty("ImgNCSF_GXI", this.f12313k, false, false);
    }
}
