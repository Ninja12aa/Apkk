package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtSdtFiltroAtributo_SdtFiltroAtributoItem extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f15143n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15144a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15145b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15146c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15147d;

    /* renamed from: e, reason: collision with root package name */
    protected String f15148e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f15149f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f15150g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15151h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15152i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15153j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15154k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15155l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f15156m;

    public SdtSdtFiltroAtributo_SdtFiltroAtributoItem() {
        this(new u0(SdtSdtFiltroAtributo_SdtFiltroAtributoItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoid(dVar.k("AtributoId"));
        setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagen(dVar.k("AtributoImagen"));
        setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagensel(dVar.k("AtributoImagenSel"));
        List<b2.d> list = (List) dVar.a("SDTFiltroValor");
        if (list != null) {
            this.f15156m = getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor();
            for (b2.d dVar2 : list) {
                SdtSDTFiltroValor_SDTFiltroValorItem sdtSDTFiltroValor_SDTFiltroValorItem = new SdtSDTFiltroValor_SDTFiltroValorItem();
                sdtSDTFiltroValor_SDTFiltroValorItem.entitytosdt(dVar2);
                this.f15156m.add(sdtSDTFiltroValor_SDTFiltroValorItem);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15143n.get(str);
    }

    public String getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoid() {
        return this.f15151h;
    }

    @k0
    public String getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagen() {
        return this.f15154k;
    }

    public String getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagen_gxi() {
        return this.f15152i;
    }

    @k0
    public String getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagensel() {
        return this.f15155l;
    }

    public String getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagensel_gxi() {
        return this.f15153j;
    }

    public h2.p getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor() {
        if (this.f15156m == null) {
            this.f15156m = new h2.p(SdtSDTFiltroValor_SDTFiltroValorItem.class, "SDTFiltroValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15145b = (byte) 0;
        this.f15144a = (byte) 0;
        return this.f15156m;
    }

    public boolean getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor_IsNull() {
        return this.f15156m == null;
    }

    public byte getgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor_N() {
        return this.f15145b;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15151h = "";
        this.f15144a = (byte) 1;
        this.f15154k = "";
        this.f15152i = "";
        this.f15155l = "";
        this.f15153j = "";
        this.f15145b = (byte) 1;
        this.f15148e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15150g = false;
        this.f15148e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15147d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15148e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15146c = (short) 0;
                this.f15149f = false;
                if (d0.strcmp2(jVar.h0(), "AtributoId")) {
                    this.f15151h = jVar.m0();
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AtributoImagen")) {
                    this.f15154k = jVar.m0();
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AtributoImagen_GXI")) {
                    this.f15152i = jVar.m0();
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AtributoImagenSel")) {
                    this.f15155l = jVar.m0();
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AtributoImagenSel_GXI")) {
                    this.f15153j = jVar.m0();
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "SDTFiltroValor")) {
                    if (this.f15156m == null) {
                        this.f15156m = new h2.p(SdtSDTFiltroValor_SDTFiltroValorItem.class, "SDTFiltroValorItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15156m.S(jVar, "SDTFiltroValor");
                    }
                    this.f15149f = true;
                    if (t02 > 0) {
                        this.f15146c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "SDTFiltroValor")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f15149f) {
                    this.f15146c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15147d = (short) (this.f15147d + 1);
                if (this.f15146c == 0 || this.f15150g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15148e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15147d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("AtributoId", d0.trim(this.f15151h));
        String str = this.f15154k;
        dVar.b("AtributoImagen", (str == null || str.length() != 0) ? d0.trim(this.f15154k) : h2.r.b(this.f15152i));
        String str2 = this.f15155l;
        dVar.b("AtributoImagenSel", (str2 == null || str2.length() != 0) ? d0.trim(this.f15155l) : h2.r.b(this.f15153j));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15156m != null) {
            for (int i10 = 0; i10 < this.f15156m.size(); i10++) {
                SdtSDTFiltroValor_SDTFiltroValorItem sdtSDTFiltroValor_SDTFiltroValorItem = (SdtSDTFiltroValor_SDTFiltroValorItem) this.f15156m.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTFiltroValor.SDTFiltroValorItem", dVar, f10);
                sdtSDTFiltroValor_SDTFiltroValorItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("SDTFiltroValor", f10);
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoid(String str) {
        this.f15144a = (byte) 0;
        this.f15151h = str;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagen(String str) {
        this.f15144a = (byte) 0;
        this.f15154k = str;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagen_gxi(String str) {
        this.f15144a = (byte) 0;
        this.f15152i = str;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagensel(String str) {
        this.f15144a = (byte) 0;
        this.f15155l = str;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Atributoimagensel_gxi(String str) {
        this.f15144a = (byte) 0;
        this.f15153j = str;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor(h2.p pVar) {
        this.f15145b = (byte) 0;
        this.f15144a = (byte) 0;
        this.f15156m = pVar;
    }

    public void setgxTv_SdtSdtFiltroAtributo_SdtFiltroAtributoItem_Sdtfiltrovalor_SetNull() {
        this.f15145b = (byte) 1;
        this.f15156m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SdtFiltroAtributo.SdtFiltroAtributoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("AtributoId", this.f15151h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AtributoImagen", this.f15154k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AtributoImagen_GXI", this.f15152i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AtributoImagenSel", this.f15155l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AtributoImagenSel_GXI", this.f15153j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f15156m != null) {
            this.f15156m.e0(kVar, "SDTFiltroValor", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.t();
    }

    public SdtSdtFiltroAtributo_SdtFiltroAtributoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSdtFiltroAtributo_SdtFiltroAtributoItem");
        this.f15156m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSdtFiltroAtributo_SdtFiltroAtributoItem(u0 u0Var) {
        super(u0Var, "SdtSdtFiltroAtributo_SdtFiltroAtributoItem");
        this.f15156m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AtributoId", this.f15151h, false, false);
        AddObjectProperty("AtributoImagen", this.f15154k, false, false);
        AddObjectProperty("AtributoImagen_GXI", this.f15152i, false, false);
        AddObjectProperty("AtributoImagenSel", this.f15155l, false, false);
        AddObjectProperty("AtributoImagenSel_GXI", this.f15153j, false, false);
        h2.p pVar = this.f15156m;
        if (pVar != null) {
            AddObjectProperty("SDTFiltroValor", pVar, false, false);
        }
    }
}
