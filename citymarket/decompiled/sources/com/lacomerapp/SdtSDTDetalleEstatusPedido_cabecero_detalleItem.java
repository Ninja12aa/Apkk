package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDetalleEstatusPedido_cabecero_detalleItem extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f12678p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12679a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12680b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12681c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f12682d;

    /* renamed from: e, reason: collision with root package name */
    protected String f12683e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f12684f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12685g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12686h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12687i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12688j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12689k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12690l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12691m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12692n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12693o;

    public SdtSDTDetalleEstatusPedido_cabecero_detalleItem() {
        this(new u0(SdtSDTDetalleEstatusPedido_cabecero_detalleItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedinotifh(dVar.k("pediNotiFh"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatdes(dVar.k("pediStatDes"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedientdom(dVar.k("pediEntDom"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedienttie(dVar.k("pediEntTie"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pediverhor(dVar.k("pediVerHor"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedisegfh(dVar.k("pediSegFh"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Orden(dVar.k("orden"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatnom(dVar.k("pediStatNom"));
        setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatid(h2.k.f(dVar.k("pediStatId")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12678p.get(str);
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Orden() {
        return this.f12692n;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedientdom() {
        return this.f12688j;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedienttie() {
        return this.f12689k;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedinotifh() {
        return this.f12686h;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedisegfh() {
        return this.f12691m;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatdes() {
        return this.f12687i;
    }

    public BigDecimal getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatid() {
        return this.f12682d;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatnom() {
        return this.f12693o;
    }

    public String getgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pediverhor() {
        return this.f12690l;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12686h = "";
        this.f12679a = (byte) 1;
        this.f12687i = "";
        this.f12688j = "";
        this.f12689k = "";
        this.f12690l = "";
        this.f12691m = "";
        this.f12692n = "";
        this.f12693o = "";
        this.f12682d = h2.k.f28513a;
        this.f12683e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12685g = false;
        this.f12683e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12681c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12683e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12680b = (short) 0;
                this.f12684f = false;
                if (d0.strcmp2(jVar.h0(), "pediNotiFh")) {
                    this.f12686h = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatDes")) {
                    this.f12687i = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediEntDom")) {
                    this.f12688j = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediEntTie")) {
                    this.f12689k = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediVerHor")) {
                    this.f12690l = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediSegFh")) {
                    this.f12691m = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "orden")) {
                    this.f12692n = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatNom")) {
                    this.f12693o = jVar.m0();
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatId")) {
                    this.f12682d = h2.k.f(jVar.m0());
                    this.f12684f = true;
                    if (t02 > 0) {
                        this.f12680b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12684f) {
                    this.f12680b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12681c = (short) (this.f12681c + 1);
                if (this.f12680b == 0 || this.f12685g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12683e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12681c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Orden(String str) {
        this.f12679a = (byte) 0;
        this.f12692n = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedientdom(String str) {
        this.f12679a = (byte) 0;
        this.f12688j = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedienttie(String str) {
        this.f12679a = (byte) 0;
        this.f12689k = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedinotifh(String str) {
        this.f12679a = (byte) 0;
        this.f12686h = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedisegfh(String str) {
        this.f12679a = (byte) 0;
        this.f12691m = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatdes(String str) {
        this.f12679a = (byte) 0;
        this.f12687i = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatid(BigDecimal bigDecimal) {
        this.f12679a = (byte) 0;
        this.f12682d = bigDecimal;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pedistatnom(String str) {
        this.f12679a = (byte) 0;
        this.f12693o = str;
    }

    public void setgxTv_SdtSDTDetalleEstatusPedido_cabecero_detalleItem_Pediverhor(String str) {
        this.f12679a = (byte) 0;
        this.f12690l = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDetalleEstatusPedido.cabecero.detalleItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("pediNotiFh", this.f12686h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatDes", this.f12687i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediEntDom", this.f12688j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediEntTie", this.f12689k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediVerHor", this.f12690l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediSegFh", this.f12691m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("orden", this.f12692n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatNom", this.f12693o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatId", d0.trim(d0.strNoRound(this.f12682d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDetalleEstatusPedido_cabecero_detalleItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDetalleEstatusPedido_cabecero_detalleItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDetalleEstatusPedido_cabecero_detalleItem(u0 u0Var) {
        super(u0Var, "SdtSDTDetalleEstatusPedido_cabecero_detalleItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediNotiFh", this.f12686h, false, false);
        AddObjectProperty("pediStatDes", this.f12687i, false, false);
        AddObjectProperty("pediEntDom", this.f12688j, false, false);
        AddObjectProperty("pediEntTie", this.f12689k, false, false);
        AddObjectProperty("pediVerHor", this.f12690l, false, false);
        AddObjectProperty("pediSegFh", this.f12691m, false, false);
        AddObjectProperty("orden", this.f12692n, false, false);
        AddObjectProperty("pediStatNom", this.f12693o, false, false);
        AddObjectProperty("pediStatId", this.f12682d, false, false);
    }
}
