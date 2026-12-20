package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f12992q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12993a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12994b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12995c;

    /* renamed from: d, reason: collision with root package name */
    protected BigDecimal f12996d;

    /* renamed from: e, reason: collision with root package name */
    protected BigDecimal f12997e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12998f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12999g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13000h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13001i;

    /* renamed from: j, reason: collision with root package name */
    protected String f13002j;

    /* renamed from: k, reason: collision with root package name */
    protected String f13003k;

    /* renamed from: l, reason: collision with root package name */
    protected String f13004l;

    /* renamed from: m, reason: collision with root package name */
    protected String f13005m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13006n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13007o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13008p;

    public SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem() {
        this(new u0(SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pediid(h2.k.f(dVar.k("pediId")));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatid(h2.k.f(dVar.k("pediStatId")));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatdes(dVar.k("pediStatDes"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatnom(dVar.k("pediStatNom"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusimg(dVar.k("estatusImg"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedisegfh(dVar.k("pediSegFh"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedinotifh(dVar.k("pediNotiFh"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusfecha(dVar.k("estatusFecha"));
        setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusdesc(dVar.k("estatusDesc"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12992q.get(str);
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusdesc() {
        return this.f13007o;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusfecha() {
        return this.f13006n;
    }

    @k0
    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusimg() {
        return this.f13008p;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusimg_gxi() {
        return this.f13003k;
    }

    public BigDecimal getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pediid() {
        return this.f12996d;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedinotifh() {
        return this.f13005m;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedisegfh() {
        return this.f13004l;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatdes() {
        return this.f13001i;
    }

    public BigDecimal getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatid() {
        return this.f12997e;
    }

    public String getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatnom() {
        return this.f13002j;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12996d = bigDecimal;
        this.f12993a = (byte) 1;
        this.f12997e = bigDecimal;
        this.f13001i = "";
        this.f13002j = "";
        this.f13008p = "";
        this.f13003k = "";
        this.f13004l = "";
        this.f13005m = "";
        this.f13006n = "";
        this.f13007o = "";
        this.f12998f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13000h = false;
        this.f12998f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12995c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12998f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12994b = (short) 0;
                this.f12999g = false;
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f12996d = h2.k.f(jVar.m0());
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatId")) {
                    this.f12997e = h2.k.f(jVar.m0());
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatDes")) {
                    this.f13001i = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediStatNom")) {
                    this.f13002j = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusImg")) {
                    this.f13008p = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusImg_GXI")) {
                    this.f13003k = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediSegFh")) {
                    this.f13004l = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediNotiFh")) {
                    this.f13005m = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusFecha")) {
                    this.f13006n = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusDesc")) {
                    this.f13007o = jVar.m0();
                    this.f12999g = true;
                    if (t02 > 0) {
                        this.f12994b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12999g) {
                    this.f12994b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12995c = (short) (this.f12995c + 1);
                if (this.f12994b == 0 || this.f13000h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12998f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12995c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("pediId", d0.trim(d0.str(this.f12996d, 10, 5)));
        dVar.b("pediStatId", d0.trim(d0.str(this.f12997e, 10, 5)));
        dVar.b("pediStatDes", d0.trim(this.f13001i));
        dVar.b("pediStatNom", d0.trim(this.f13002j));
        String str = this.f13008p;
        dVar.b("estatusImg", (str == null || str.length() != 0) ? d0.trim(this.f13008p) : h2.r.b(this.f13003k));
        dVar.b("pediSegFh", d0.trim(this.f13004l));
        dVar.b("pediNotiFh", d0.trim(this.f13005m));
        dVar.b("estatusFecha", d0.trim(this.f13006n));
        dVar.b("estatusDesc", d0.trim(this.f13007o));
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusdesc(String str) {
        this.f12993a = (byte) 0;
        this.f13007o = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusfecha(String str) {
        this.f12993a = (byte) 0;
        this.f13006n = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusimg(String str) {
        this.f12993a = (byte) 0;
        this.f13008p = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusimg_gxi(String str) {
        this.f12993a = (byte) 0;
        this.f13003k = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pediid(BigDecimal bigDecimal) {
        this.f12993a = (byte) 0;
        this.f12996d = bigDecimal;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedinotifh(String str) {
        this.f12993a = (byte) 0;
        this.f13005m = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedisegfh(String str) {
        this.f12993a = (byte) 0;
        this.f13004l = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatdes(String str) {
        this.f12993a = (byte) 0;
        this.f13001i = str;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatid(BigDecimal bigDecimal) {
        this.f12993a = (byte) 0;
        this.f12997e = bigDecimal;
    }

    public void setgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatnom(String str) {
        this.f12993a = (byte) 0;
        this.f13002j = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTListaEstatusPedido.SDTListaEstatusPedidoItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("pediId", d0.trim(d0.strNoRound(this.f12996d, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatId", d0.trim(d0.strNoRound(this.f12997e, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatDes", this.f13001i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediStatNom", this.f13002j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusImg", this.f13008p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusImg_GXI", this.f13003k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediSegFh", this.f13004l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediNotiFh", this.f13005m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusFecha", this.f13006n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusDesc", this.f13007o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem(u0 u0Var) {
        super(u0Var, "SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("pediId", this.f12996d, false, false);
        AddObjectProperty("pediStatId", this.f12997e, false, false);
        AddObjectProperty("pediStatDes", this.f13001i, false, false);
        AddObjectProperty("pediStatNom", this.f13002j, false, false);
        AddObjectProperty("estatusImg", this.f13008p, false, false);
        AddObjectProperty("estatusImg_GXI", this.f13003k, false, false);
        AddObjectProperty("pediSegFh", this.f13004l, false, false);
        AddObjectProperty("pediNotiFh", this.f13005m, false, false);
        AddObjectProperty("estatusFecha", this.f13006n, false, false);
        AddObjectProperty("estatusDesc", this.f13007o, false, false);
    }
}
