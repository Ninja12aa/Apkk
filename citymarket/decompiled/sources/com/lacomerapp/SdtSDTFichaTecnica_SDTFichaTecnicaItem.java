package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTFichaTecnica_SDTFichaTecnicaItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f12798j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12799a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12800b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12801c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12802d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12803e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12804f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12805g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12806h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12807i;

    public SdtSDTFichaTecnica_SDTFichaTecnicaItem() {
        this(new u0(SdtSDTFichaTecnica_SDTFichaTecnicaItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12798j.get(str);
    }

    public String getgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Descripcion() {
        return this.f12806h;
    }

    public short getgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Orden() {
        return this.f12800b;
    }

    public String getgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Titulo() {
        return this.f12807i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12805g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12807i = "";
        this.f12799a = (byte) 1;
        this.f12806h = "";
        this.f12803e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12805g = false;
        this.f12803e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12802d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12803e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12801c = (short) 0;
                this.f12804f = false;
                if (d0.strcmp2(jVar.h0(), "titulo")) {
                    this.f12807i = jVar.m0();
                    this.f12804f = true;
                    if (t02 > 0) {
                        this.f12801c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f12806h = jVar.m0();
                    this.f12804f = true;
                    if (t02 > 0) {
                        this.f12801c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orden")) {
                    this.f12800b = (short) getnumericvalue(jVar.m0());
                    this.f12804f = true;
                    if (t02 > 0) {
                        this.f12801c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12804f) {
                    this.f12801c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12802d = (short) (this.f12802d + 1);
                if (this.f12801c == 0 || this.f12805g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12803e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12802d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("titulo", d0.trim(this.f12807i));
        dVar.b("descripcion", d0.trim(this.f12806h));
        dVar.b("orden", d0.trim(d0.str(this.f12800b, 4, 0)));
    }

    public void setgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Descripcion(String str) {
        this.f12799a = (byte) 0;
        this.f12806h = str;
    }

    public void setgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Orden(short s10) {
        this.f12799a = (byte) 0;
        this.f12800b = s10;
    }

    public void setgxTv_SdtSDTFichaTecnica_SDTFichaTecnicaItem_Titulo(String str) {
        this.f12799a = (byte) 0;
        this.f12807i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTFichaTecnica.SDTFichaTecnicaItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("titulo", this.f12807i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f12806h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orden", d0.trim(d0.str(this.f12800b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTFichaTecnica_SDTFichaTecnicaItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTFichaTecnica_SDTFichaTecnicaItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTFichaTecnica_SDTFichaTecnicaItem(u0 u0Var) {
        super(u0Var, "SdtSDTFichaTecnica_SDTFichaTecnicaItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("titulo", this.f12807i, false, false);
        AddObjectProperty("descripcion", this.f12806h, false, false);
        AddObjectProperty("orden", Short.valueOf(this.f12800b), false, false);
    }
}
