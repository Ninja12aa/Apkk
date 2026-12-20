package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtSDTDetalleEstatusPedido_cabecero extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f12662p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12663a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12664b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12665c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12666d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12667e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f12668f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f12669g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f12670h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f12671i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f12672j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12673k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12674l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12675m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12676n;

    /* renamed from: o, reason: collision with root package name */
    protected h2.p f12677o;

    public SdtSDTDetalleEstatusPedido_cabecero() {
        this(new u0(SdtSDTDetalleEstatusPedido_cabecero.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pedicoenv(h2.k.f(dVar.k("pediCoenv")));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchfin(h2.k.f(dVar.k("horcHfin")));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Succdes((short) d0.lval(dVar.k("succDes")));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pediid(h2.k.f(dVar.k("pediId")));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec(h2.k.f(dVar.k("horcFec")));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Formapago(dVar.k("formaPago"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchini(h2.k.f(dVar.k("horcHini")));
        List<b2.d> list = (List) dVar.a("detalle");
        if (list != null) {
            this.f12677o = getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle();
            for (b2.d dVar2 : list) {
                SdtSDTDetalleEstatusPedido_cabecero_detalleItem sdtSDTDetalleEstatusPedido_cabecero_detalleItem = new SdtSDTDetalleEstatusPedido_cabecero_detalleItem();
                sdtSDTDetalleEstatusPedido_cabecero_detalleItem.entitytosdt(dVar2);
                this.f12677o.add(sdtSDTDetalleEstatusPedido_cabecero_detalleItem);
            }
        }
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12662p.get(str);
    }

    public h2.p getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle() {
        if (this.f12677o == null) {
            this.f12677o = new h2.p(SdtSDTDetalleEstatusPedido_cabecero_detalleItem.class, "SDTDetalleEstatusPedido.cabecero.detalleItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12664b = (byte) 0;
        this.f12663a = (byte) 0;
        return this.f12677o;
    }

    public boolean getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle_IsNull() {
        return this.f12677o == null;
    }

    public byte getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle_N() {
        return this.f12664b;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Formapago() {
        return this.f12676n;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec() {
        return this.f12671i;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchfin() {
        return this.f12669g;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchini() {
        return this.f12672j;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pedicoenv() {
        return this.f12668f;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pediid() {
        return this.f12670h;
    }

    public short getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Succdes() {
        return this.f12665c;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12675m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12668f = bigDecimal;
        this.f12663a = (byte) 1;
        this.f12669g = bigDecimal;
        this.f12670h = bigDecimal;
        this.f12671i = bigDecimal;
        this.f12676n = "";
        this.f12672j = bigDecimal;
        this.f12664b = (byte) 1;
        this.f12673k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12675m = false;
        this.f12673k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12667e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12673k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12666d = (short) 0;
                this.f12674l = false;
                if (d0.strcmp2(jVar.h0(), "pediCoenv")) {
                    this.f12668f = h2.k.f(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horcHfin")) {
                    this.f12669g = h2.k.f(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f12665c = (short) getnumericvalue(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f12670h = h2.k.f(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horcFec")) {
                    this.f12671i = h2.k.f(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "formaPago")) {
                    this.f12676n = jVar.m0();
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "horcHini")) {
                    this.f12672j = h2.k.f(jVar.m0());
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "detalle")) {
                    if (this.f12677o == null) {
                        this.f12677o = new h2.p(SdtSDTDetalleEstatusPedido_cabecero_detalleItem.class, "SDTDetalleEstatusPedido.cabecero.detalleItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12677o.T(jVar, "detalle", "detalleItem");
                    }
                    this.f12674l = true;
                    if (t02 > 0) {
                        this.f12666d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "detalle")) {
                        t02 = jVar.t0();
                    }
                }
                if (!this.f12674l) {
                    this.f12666d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12667e = (short) (this.f12667e + 1);
                if (this.f12666d == 0 || this.f12675m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12673k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12667e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle(h2.p pVar) {
        this.f12664b = (byte) 0;
        this.f12663a = (byte) 0;
        this.f12677o = pVar;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Detalle_SetNull() {
        this.f12664b = (byte) 1;
        this.f12677o = null;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Formapago(String str) {
        this.f12663a = (byte) 0;
        this.f12676n = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec(BigDecimal bigDecimal) {
        this.f12663a = (byte) 0;
        this.f12671i = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchfin(BigDecimal bigDecimal) {
        this.f12663a = (byte) 0;
        this.f12669g = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchini(BigDecimal bigDecimal) {
        this.f12663a = (byte) 0;
        this.f12672j = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pedicoenv(BigDecimal bigDecimal) {
        this.f12663a = (byte) 0;
        this.f12668f = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pediid(BigDecimal bigDecimal) {
        this.f12663a = (byte) 0;
        this.f12670h = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_Succdes(short s10) {
        this.f12663a = (byte) 0;
        this.f12665c = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTDetalleEstatusPedido_cabecero(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDetalleEstatusPedido_cabecero");
        this.f12677o = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDetalleEstatusPedido.cabecero";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("pediCoenv", d0.trim(d0.strNoRound(this.f12668f, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horcHfin", d0.trim(d0.strNoRound(this.f12669g, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", d0.trim(d0.str(this.f12665c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediId", d0.trim(d0.strNoRound(this.f12670h, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horcFec", d0.trim(d0.strNoRound(this.f12671i, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("formaPago", this.f12676n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("horcHini", d0.trim(d0.strNoRound(this.f12672j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.f12677o != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12677o.f0(kVar, "detalle", str3, "detalleItem", str3);
        }
        kVar.t();
    }

    public SdtSDTDetalleEstatusPedido_cabecero(u0 u0Var) {
        super(u0Var, "SdtSDTDetalleEstatusPedido_cabecero");
        this.f12677o = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediCoenv", this.f12668f, false, false);
        AddObjectProperty("horcHfin", this.f12669g, false, false);
        AddObjectProperty("succDes", Short.valueOf(this.f12665c), false, false);
        AddObjectProperty("pediId", this.f12670h, false, false);
        AddObjectProperty("horcFec", this.f12671i, false, false);
        AddObjectProperty("formaPago", this.f12676n, false, false);
        AddObjectProperty("horcHini", this.f12672j, false, false);
        h2.p pVar = this.f12677o;
        if (pVar != null) {
            AddObjectProperty("detalle", pVar, false, false);
        }
    }
}
