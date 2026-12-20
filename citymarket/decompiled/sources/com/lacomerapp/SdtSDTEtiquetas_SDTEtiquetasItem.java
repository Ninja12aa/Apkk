package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTEtiquetas_SDTEtiquetasItem extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f12762r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12763a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12764b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12765c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f12766d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12767e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12768f;

    /* renamed from: g, reason: collision with root package name */
    protected short f12769g;

    /* renamed from: h, reason: collision with root package name */
    protected short f12770h;

    /* renamed from: i, reason: collision with root package name */
    protected short f12771i;

    /* renamed from: j, reason: collision with root package name */
    protected short f12772j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12773k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12774l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12775m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12776n;

    /* renamed from: o, reason: collision with root package name */
    protected b0 f12777o;

    /* renamed from: p, reason: collision with root package name */
    protected b0 f12778p;

    /* renamed from: q, reason: collision with root package name */
    protected b0 f12779q;

    public SdtSDTEtiquetas_SDTEtiquetasItem() {
        this(new u0(SdtSDTEtiquetas_SDTEtiquetasItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12762r.get(str);
    }

    public String getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Descripcion() {
        return this.f12776n;
    }

    public short getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Id() {
        return this.f12767e;
    }

    public short getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierearts() {
        return this.f12768f;
    }

    public short getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierecom() {
        return this.f12770h;
    }

    public short getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedido() {
        return this.f12769g;
    }

    public b0 getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedistat() {
        if (this.f12777o == null) {
            this.f12777o = new b0(Short.class, "internal", "");
        }
        this.f12764b = (byte) 0;
        this.f12763a = (byte) 0;
        return this.f12777o;
    }

    public boolean getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedistat_IsNull() {
        return this.f12777o == null;
    }

    public byte getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedistat_N() {
        return this.f12764b;
    }

    public b0 getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepeditipo() {
        if (this.f12778p == null) {
            this.f12778p = new b0(Short.class, "internal", "");
        }
        this.f12765c = (byte) 0;
        this.f12763a = (byte) 0;
        return this.f12778p;
    }

    public boolean getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepeditipo_IsNull() {
        return this.f12778p == null;
    }

    public byte getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepeditipo_N() {
        return this.f12765c;
    }

    public b0 getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Tippadre() {
        if (this.f12779q == null) {
            this.f12779q = new b0(Short.class, "internal", "");
        }
        this.f12766d = (byte) 0;
        this.f12763a = (byte) 0;
        return this.f12779q;
    }

    public boolean getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Tippadre_IsNull() {
        return this.f12779q == null;
    }

    public byte getgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Tippadre_N() {
        return this.f12766d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12775m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12776n = "";
        this.f12763a = (byte) 1;
        this.f12764b = (byte) 1;
        this.f12765c = (byte) 1;
        this.f12766d = (byte) 1;
        this.f12773k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12775m = false;
        this.f12773k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12772j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12773k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12771i = (short) 0;
                this.f12774l = false;
                if (d0.strcmp2(jVar.h0(), "Descripcion")) {
                    this.f12776n = jVar.m0();
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "id")) {
                    this.f12767e = (short) getnumericvalue(jVar.m0());
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requiereArts")) {
                    this.f12768f = (short) getnumericvalue(jVar.m0());
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requierePedido")) {
                    this.f12769g = (short) getnumericvalue(jVar.m0());
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requiereCom")) {
                    this.f12770h = (short) getnumericvalue(jVar.m0());
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "requierePediStat")) {
                    if (this.f12777o == null) {
                        this.f12777o = new b0(Short.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12777o.T(jVar, "requierePediStat", "Item");
                    }
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "requierePediStat")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "requierePediTipo")) {
                    if (this.f12778p == null) {
                        this.f12778p = new b0(Short.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12778p.T(jVar, "requierePediTipo", "Item");
                    }
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "requierePediTipo")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "tipPadre")) {
                    if (this.f12779q == null) {
                        this.f12779q = new b0(Short.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12779q.T(jVar, "tipPadre", "Item");
                    }
                    this.f12774l = true;
                    if (t02 > 0) {
                        this.f12771i = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "tipPadre")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12774l) {
                    this.f12771i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12772j = (short) (this.f12772j + 1);
                if (this.f12771i == 0 || this.f12775m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12773k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12772j * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Descripcion", d0.trim(this.f12776n));
        dVar.b("id", d0.trim(d0.str(this.f12767e, 4, 0)));
        dVar.b("requiereArts", d0.trim(d0.str(this.f12768f, 4, 0)));
        dVar.b("requierePedido", d0.trim(d0.str(this.f12769g, 4, 0)));
        dVar.b("requiereCom", d0.trim(d0.str(this.f12770h, 4, 0)));
        b0 b0Var = this.f12777o;
        if (b0Var != null) {
            dVar.b("requierePediStat", b0Var.W());
        }
        b0 b0Var2 = this.f12778p;
        if (b0Var2 != null) {
            dVar.b("requierePediTipo", b0Var2.W());
        }
        b0 b0Var3 = this.f12779q;
        if (b0Var3 != null) {
            dVar.b("tipPadre", b0Var3.W());
        }
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Descripcion(String str) {
        this.f12763a = (byte) 0;
        this.f12776n = str;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Id(short s10) {
        this.f12763a = (byte) 0;
        this.f12767e = s10;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierearts(short s10) {
        this.f12763a = (byte) 0;
        this.f12768f = s10;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierecom(short s10) {
        this.f12763a = (byte) 0;
        this.f12770h = s10;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedido(short s10) {
        this.f12763a = (byte) 0;
        this.f12769g = s10;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedistat(b0 b0Var) {
        this.f12764b = (byte) 0;
        this.f12763a = (byte) 0;
        this.f12777o = b0Var;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepedistat_SetNull() {
        this.f12764b = (byte) 1;
        this.f12777o = null;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepeditipo(b0 b0Var) {
        this.f12765c = (byte) 0;
        this.f12763a = (byte) 0;
        this.f12778p = b0Var;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Requierepeditipo_SetNull() {
        this.f12765c = (byte) 1;
        this.f12778p = null;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Tippadre(b0 b0Var) {
        this.f12766d = (byte) 0;
        this.f12763a = (byte) 0;
        this.f12779q = b0Var;
    }

    public void setgxTv_SdtSDTEtiquetas_SDTEtiquetasItem_Tippadre_SetNull() {
        this.f12766d = (byte) 1;
        this.f12779q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTEtiquetas.SDTEtiquetasItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Descripcion", this.f12776n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("id", d0.trim(d0.str(this.f12767e, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("requiereArts", d0.trim(d0.str(this.f12768f, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("requierePedido", d0.trim(d0.str(this.f12769g, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("requiereCom", d0.trim(d0.str(this.f12770h, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12777o != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12777o.f0(kVar, "requierePediStat", str3, "Item", str3);
        }
        if (this.f12778p != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12778p.f0(kVar, "requierePediTipo", str4, "Item", str4);
        }
        if (this.f12779q != null) {
            String str5 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12779q.f0(kVar, "tipPadre", str5, "Item", str5);
        }
        kVar.t();
    }

    public SdtSDTEtiquetas_SDTEtiquetasItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTEtiquetas_SDTEtiquetasItem");
        this.f12777o = null;
        this.f12778p = null;
        this.f12779q = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTEtiquetas_SDTEtiquetasItem(u0 u0Var) {
        super(u0Var, "SdtSDTEtiquetas_SDTEtiquetasItem");
        this.f12777o = null;
        this.f12778p = null;
        this.f12779q = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Descripcion", this.f12776n, false, false);
        AddObjectProperty("id", Short.valueOf(this.f12767e), false, false);
        AddObjectProperty("requiereArts", Short.valueOf(this.f12768f), false, false);
        AddObjectProperty("requierePedido", Short.valueOf(this.f12769g), false, false);
        AddObjectProperty("requiereCom", Short.valueOf(this.f12770h), false, false);
        b0 b0Var = this.f12777o;
        if (b0Var != null) {
            AddObjectProperty("requierePediStat", b0Var, false, false);
        }
        b0 b0Var2 = this.f12778p;
        if (b0Var2 != null) {
            AddObjectProperty("requierePediTipo", b0Var2, false, false);
        }
        b0 b0Var3 = this.f12779q;
        if (b0Var3 != null) {
            AddObjectProperty("tipPadre", b0Var3, false, false);
        }
    }
}
