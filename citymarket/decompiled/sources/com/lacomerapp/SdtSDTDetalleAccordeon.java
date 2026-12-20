package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtSDTDetalleAccordeon extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f12632s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12633a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12634b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12635c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f12636d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12637e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12638f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12639g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12640h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12641i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12642j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12643k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12644l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12645m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12646n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12647o;

    /* renamed from: p, reason: collision with root package name */
    protected b0 f12648p;

    /* renamed from: q, reason: collision with root package name */
    protected h2.p f12649q;

    /* renamed from: r, reason: collision with root package name */
    protected h2.p f12650r;

    public SdtSDTDetalleAccordeon() {
        this(new u0(SdtSDTDetalleAccordeon.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDetalleAccordeon_Estatus(dVar.k("estatus"));
        setgxTv_SdtSDTDetalleAccordeon_Mensaje(dVar.k("mensaje"));
        setgxTv_SdtSDTDetalleAccordeon_Marca(dVar.k("marca"));
        setgxTv_SdtSDTDetalleAccordeon_Nombre(dVar.k("nombre"));
        setgxTv_SdtSDTDetalleAccordeon_Contenidoneto(dVar.k("contenidoNeto"));
        setgxTv_SdtSDTDetalleAccordeon_Hechoen(dVar.k("hechoEn"));
        List<b2.d> list = (List) dVar.a("listItem");
        if (list != null) {
            this.f12649q = getgxTv_SdtSDTDetalleAccordeon_Listitem();
            for (b2.d dVar2 : list) {
                SdtSDTListaAccord_SDTListaAccordItem sdtSDTListaAccord_SDTListaAccordItem = new SdtSDTListaAccord_SDTListaAccordItem();
                sdtSDTListaAccord_SDTListaAccordItem.entitytosdt(dVar2);
                this.f12649q.add(sdtSDTListaAccord_SDTListaAccordItem);
            }
        }
        if (!dVar.k("listSellosNutri").isEmpty()) {
            b0 b0Var = getgxTv_SdtSDTDetalleAccordeon_Listsellosnutri();
            this.f12648p = b0Var;
            b0Var.fromJSonString(dVar.k("listSellosNutri"));
        }
        List<b2.d> list2 = (List) dVar.a("sellos");
        if (list2 != null) {
            this.f12650r = getgxTv_SdtSDTDetalleAccordeon_Sellos();
            for (b2.d dVar3 : list2) {
                SdtSDTSelloImg_SDTSelloImgItem sdtSDTSelloImg_SDTSelloImgItem = new SdtSDTSelloImg_SDTSelloImgItem();
                sdtSDTSelloImg_SDTSelloImgItem.entitytosdt(dVar3);
                this.f12650r.add(sdtSDTSelloImg_SDTSelloImgItem);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12632s.get(str);
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Contenidoneto() {
        return this.f12646n;
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Estatus() {
        return this.f12642j;
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Hechoen() {
        return this.f12647o;
    }

    public h2.p getgxTv_SdtSDTDetalleAccordeon_Listitem() {
        if (this.f12649q == null) {
            this.f12649q = new h2.p(SdtSDTListaAccord_SDTListaAccordItem.class, "SDTListaAccordItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12634b = (byte) 0;
        this.f12633a = (byte) 0;
        return this.f12649q;
    }

    public boolean getgxTv_SdtSDTDetalleAccordeon_Listitem_IsNull() {
        return this.f12649q == null;
    }

    public byte getgxTv_SdtSDTDetalleAccordeon_Listitem_N() {
        return this.f12634b;
    }

    public b0 getgxTv_SdtSDTDetalleAccordeon_Listsellosnutri() {
        if (this.f12648p == null) {
            this.f12648p = new b0(String.class, "internal", "");
        }
        this.f12635c = (byte) 0;
        this.f12633a = (byte) 0;
        return this.f12648p;
    }

    public boolean getgxTv_SdtSDTDetalleAccordeon_Listsellosnutri_IsNull() {
        return this.f12648p == null;
    }

    public byte getgxTv_SdtSDTDetalleAccordeon_Listsellosnutri_N() {
        return this.f12635c;
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Marca() {
        return this.f12644l;
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Mensaje() {
        return this.f12643k;
    }

    public String getgxTv_SdtSDTDetalleAccordeon_Nombre() {
        return this.f12645m;
    }

    public h2.p getgxTv_SdtSDTDetalleAccordeon_Sellos() {
        if (this.f12650r == null) {
            this.f12650r = new h2.p(SdtSDTSelloImg_SDTSelloImgItem.class, "SDTSelloImgItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12636d = (byte) 0;
        this.f12633a = (byte) 0;
        return this.f12650r;
    }

    public boolean getgxTv_SdtSDTDetalleAccordeon_Sellos_IsNull() {
        return this.f12650r == null;
    }

    public byte getgxTv_SdtSDTDetalleAccordeon_Sellos_N() {
        return this.f12636d;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12642j = "";
        this.f12633a = (byte) 1;
        this.f12643k = "";
        this.f12644l = "";
        this.f12645m = "";
        this.f12646n = "";
        this.f12647o = "";
        this.f12634b = (byte) 1;
        this.f12635c = (byte) 1;
        this.f12636d = (byte) 1;
        this.f12639g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12641i = false;
        this.f12639g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12638f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12639g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12637e = (short) 0;
                this.f12640h = false;
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f12642j = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f12643k = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "marca")) {
                    this.f12644l = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombre")) {
                    this.f12645m = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "contenidoNeto")) {
                    this.f12646n = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "hechoEn")) {
                    this.f12647o = jVar.m0();
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "listItem")) {
                    if (this.f12649q == null) {
                        this.f12649q = new h2.p(SdtSDTListaAccord_SDTListaAccordItem.class, "SDTListaAccordItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12649q.S(jVar, "listItem");
                    }
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listItem")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "listSellosNutri")) {
                    if (this.f12648p == null) {
                        this.f12648p = new b0(String.class, "internal", "");
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12648p.T(jVar, "listSellosNutri", "Item");
                    }
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listSellosNutri")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "sellos")) {
                    if (this.f12650r == null) {
                        this.f12650r = new h2.p(SdtSDTSelloImg_SDTSelloImgItem.class, "SDTSelloImgItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f12650r.S(jVar, "sellos");
                    }
                    this.f12640h = true;
                    if (t02 > 0) {
                        this.f12637e = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "sellos")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12640h) {
                    this.f12637e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12638f = (short) (this.f12638f + 1);
                if (this.f12637e == 0 || this.f12641i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12639g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12638f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("estatus", d0.trim(this.f12642j));
        dVar.b("mensaje", d0.trim(this.f12643k));
        dVar.b("marca", d0.trim(this.f12644l));
        dVar.b("nombre", d0.trim(this.f12645m));
        dVar.b("contenidoNeto", d0.trim(this.f12646n));
        dVar.b("hechoEn", d0.trim(this.f12647o));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f12649q != null) {
            for (int i10 = 0; i10 < this.f12649q.size(); i10++) {
                SdtSDTListaAccord_SDTListaAccordItem sdtSDTListaAccord_SDTListaAccordItem = (SdtSDTListaAccord_SDTListaAccordItem) this.f12649q.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTListaAccord.SDTListaAccordItem", dVar, f10);
                sdtSDTListaAccord_SDTListaAccordItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("listItem", f10);
        b0 b0Var = this.f12648p;
        if (b0Var != null) {
            dVar.b("listSellosNutri", b0Var.W());
        }
        b2.e f11 = b2.a.f5233a.f();
        if (this.f12650r != null) {
            for (int i11 = 0; i11 < this.f12650r.size(); i11++) {
                SdtSDTSelloImg_SDTSelloImgItem sdtSDTSelloImg_SDTSelloImgItem = (SdtSDTSelloImg_SDTSelloImgItem) this.f12650r.elementAt(i11);
                b2.d b11 = b2.a.f5233a.b("", "SDTSelloImg.SDTSelloImgItem", dVar, f11);
                sdtSDTSelloImg_SDTSelloImgItem.sdttoentity(b11);
                f11.l(b11);
            }
        }
        dVar.b("sellos", f11);
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Contenidoneto(String str) {
        this.f12633a = (byte) 0;
        this.f12646n = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Estatus(String str) {
        this.f12633a = (byte) 0;
        this.f12642j = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Hechoen(String str) {
        this.f12633a = (byte) 0;
        this.f12647o = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Listitem(h2.p pVar) {
        this.f12634b = (byte) 0;
        this.f12633a = (byte) 0;
        this.f12649q = pVar;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Listitem_SetNull() {
        this.f12634b = (byte) 1;
        this.f12649q = null;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Listsellosnutri(b0 b0Var) {
        this.f12635c = (byte) 0;
        this.f12633a = (byte) 0;
        this.f12648p = b0Var;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Listsellosnutri_SetNull() {
        this.f12635c = (byte) 1;
        this.f12648p = null;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Marca(String str) {
        this.f12633a = (byte) 0;
        this.f12644l = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Mensaje(String str) {
        this.f12633a = (byte) 0;
        this.f12643k = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Nombre(String str) {
        this.f12633a = (byte) 0;
        this.f12645m = str;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Sellos(h2.p pVar) {
        this.f12636d = (byte) 0;
        this.f12633a = (byte) 0;
        this.f12650r = pVar;
    }

    public void setgxTv_SdtSDTDetalleAccordeon_Sellos_SetNull() {
        this.f12636d = (byte) 1;
        this.f12650r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTDetalleAccordeon(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDetalleAccordeon");
        this.f12648p = null;
        this.f12649q = null;
        this.f12650r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDetalleAccordeon";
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
        kVar.s("estatus", this.f12642j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f12643k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("marca", this.f12644l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombre", this.f12645m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("contenidoNeto", this.f12646n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("hechoEn", this.f12647o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12649q != null) {
            this.f12649q.e0(kVar, "listItem", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        if (this.f12648p != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12648p.f0(kVar, "listSellosNutri", str3, "Item", str3);
        }
        if (this.f12650r != null) {
            this.f12650r.e0(kVar, "sellos", d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario", z10);
        }
        kVar.t();
    }

    public SdtSDTDetalleAccordeon(u0 u0Var) {
        super(u0Var, "SdtSDTDetalleAccordeon");
        this.f12648p = null;
        this.f12649q = null;
        this.f12650r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("estatus", this.f12642j, false, false);
        AddObjectProperty("mensaje", this.f12643k, false, false);
        AddObjectProperty("marca", this.f12644l, false, false);
        AddObjectProperty("nombre", this.f12645m, false, false);
        AddObjectProperty("contenidoNeto", this.f12646n, false, false);
        AddObjectProperty("hechoEn", this.f12647o, false, false);
        h2.p pVar = this.f12649q;
        if (pVar != null) {
            AddObjectProperty("listItem", pVar, false, false);
        }
        b0 b0Var = this.f12648p;
        if (b0Var != null) {
            AddObjectProperty("listSellosNutri", b0Var, false, false);
        }
        h2.p pVar2 = this.f12650r;
        if (pVar2 != null) {
            AddObjectProperty("sellos", pVar2, false, false);
        }
    }
}
