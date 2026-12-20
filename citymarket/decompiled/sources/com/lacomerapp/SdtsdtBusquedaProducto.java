package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class SdtsdtBusquedaProducto extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f15773q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15774a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f15775b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f15776c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f15777d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f15778e;

    /* renamed from: f, reason: collision with root package name */
    protected short f15779f;

    /* renamed from: g, reason: collision with root package name */
    protected short f15780g;

    /* renamed from: h, reason: collision with root package name */
    protected String f15781h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f15782i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f15783j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f15784k;

    /* renamed from: l, reason: collision with root package name */
    protected String f15785l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f15786m;

    /* renamed from: n, reason: collision with root package name */
    protected h2.p f15787n;

    /* renamed from: o, reason: collision with root package name */
    protected h2.p f15788o;

    /* renamed from: p, reason: collision with root package name */
    protected h2.p f15789p;

    public SdtsdtBusquedaProducto() {
        this(new u0(SdtsdtBusquedaProducto.class));
    }

    public void entitytosdt(b2.d dVar) {
        List<b2.d> list = (List) dVar.a("Producto");
        if (list != null) {
            this.f15786m = getgxTv_SdtsdtBusquedaProducto_Producto();
            for (b2.d dVar2 : list) {
                SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                sdtSDTProducto.entitytosdt(dVar2);
                this.f15786m.add(sdtSDTProducto);
            }
        }
        List<b2.d> list2 = (List) dVar.a("Departamento");
        if (list2 != null) {
            this.f15787n = getgxTv_SdtsdtBusquedaProducto_Departamento();
            for (b2.d dVar3 : list2) {
                SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                sdtSDTDepartamento.entitytosdt(dVar3);
                this.f15787n.add(sdtSDTDepartamento);
            }
        }
        List<b2.d> list3 = (List) dVar.a("Pagina");
        if (list3 != null) {
            this.f15788o = getgxTv_SdtsdtBusquedaProducto_Pagina();
            for (b2.d dVar4 : list3) {
                SdtSDTPagina sdtSDTPagina = new SdtSDTPagina();
                sdtSDTPagina.entitytosdt(dVar4);
                this.f15788o.add(sdtSDTPagina);
            }
        }
        List<b2.d> list4 = (List) dVar.a("FiltroAtributo");
        if (list4 != null) {
            this.f15789p = getgxTv_SdtsdtBusquedaProducto_Filtroatributo();
            for (b2.d dVar5 : list4) {
                SdtSdtFiltroAtributo_SdtFiltroAtributoItem sdtSdtFiltroAtributo_SdtFiltroAtributoItem = new SdtSdtFiltroAtributo_SdtFiltroAtributoItem();
                sdtSdtFiltroAtributo_SdtFiltroAtributoItem.entitytosdt(dVar5);
                this.f15789p.add(sdtSdtFiltroAtributo_SdtFiltroAtributoItem);
            }
        }
        setgxTv_SdtsdtBusquedaProducto_Motorbusqueda(dVar.k("MotorBusqueda"));
        setgxTv_SdtsdtBusquedaProducto_Isdataweb(d0.boolval(dVar.k("IsDataWeb")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15773q.get(str);
    }

    public h2.p getgxTv_SdtsdtBusquedaProducto_Departamento() {
        if (this.f15787n == null) {
            this.f15787n = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15776c = (byte) 0;
        this.f15775b = (byte) 0;
        return this.f15787n;
    }

    public boolean getgxTv_SdtsdtBusquedaProducto_Departamento_IsNull() {
        return this.f15787n == null;
    }

    public byte getgxTv_SdtsdtBusquedaProducto_Departamento_N() {
        return this.f15776c;
    }

    public h2.p getgxTv_SdtsdtBusquedaProducto_Filtroatributo() {
        if (this.f15789p == null) {
            this.f15789p = new h2.p(SdtSdtFiltroAtributo_SdtFiltroAtributoItem.class, "SdtFiltroAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15778e = (byte) 0;
        this.f15775b = (byte) 0;
        return this.f15789p;
    }

    public boolean getgxTv_SdtsdtBusquedaProducto_Filtroatributo_IsNull() {
        return this.f15789p == null;
    }

    public byte getgxTv_SdtsdtBusquedaProducto_Filtroatributo_N() {
        return this.f15778e;
    }

    public boolean getgxTv_SdtsdtBusquedaProducto_Isdataweb() {
        return this.f15782i;
    }

    public String getgxTv_SdtsdtBusquedaProducto_Motorbusqueda() {
        return this.f15785l;
    }

    public h2.p getgxTv_SdtsdtBusquedaProducto_Pagina() {
        if (this.f15788o == null) {
            this.f15788o = new h2.p(SdtSDTPagina.class, "SDTPagina", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15777d = (byte) 0;
        this.f15775b = (byte) 0;
        return this.f15788o;
    }

    public boolean getgxTv_SdtsdtBusquedaProducto_Pagina_IsNull() {
        return this.f15788o == null;
    }

    public byte getgxTv_SdtsdtBusquedaProducto_Pagina_N() {
        return this.f15777d;
    }

    public h2.p getgxTv_SdtsdtBusquedaProducto_Producto() {
        if (this.f15786m == null) {
            this.f15786m = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15774a = (byte) 0;
        this.f15775b = (byte) 0;
        return this.f15786m;
    }

    public boolean getgxTv_SdtsdtBusquedaProducto_Producto_IsNull() {
        return this.f15786m == null;
    }

    public byte getgxTv_SdtsdtBusquedaProducto_Producto_N() {
        return this.f15774a;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15774a = (byte) 1;
        this.f15775b = (byte) 1;
        this.f15776c = (byte) 1;
        this.f15777d = (byte) 1;
        this.f15778e = (byte) 1;
        this.f15785l = "";
        this.f15781h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15784k = false;
        this.f15781h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15780g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15781h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15779f = (short) 0;
                this.f15783j = false;
                if (d0.strcmp2(jVar.h0(), "Producto")) {
                    if (this.f15786m == null) {
                        this.f15786m = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15786m.T(jVar, "Producto", "Item");
                    }
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Producto")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Departamento")) {
                    if (this.f15787n == null) {
                        this.f15787n = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15787n.T(jVar, "Departamento", "Item");
                    }
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Departamento")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Pagina")) {
                    if (this.f15788o == null) {
                        this.f15788o = new h2.p(SdtSDTPagina.class, "SDTPagina", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f15788o.T(jVar, "Pagina", "Item");
                    }
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Pagina")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "FiltroAtributo")) {
                    if (this.f15789p == null) {
                        this.f15789p = new h2.p(SdtSdtFiltroAtributo_SdtFiltroAtributoItem.class, "SdtFiltroAtributoItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15789p.S(jVar, "FiltroAtributo");
                    }
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "FiltroAtributo")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "MotorBusqueda")) {
                    this.f15785l = jVar.m0();
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsDataWeb")) {
                    this.f15782i = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15783j = true;
                    if (t02 > 0) {
                        this.f15779f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15783j) {
                    this.f15779f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15780g = (short) (this.f15780g + 1);
                if (this.f15779f == 0 || this.f15784k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15781h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15780g * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Departamento(h2.p pVar) {
        this.f15776c = (byte) 0;
        this.f15775b = (byte) 0;
        this.f15787n = pVar;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Departamento_SetNull() {
        this.f15776c = (byte) 1;
        this.f15787n = null;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Filtroatributo(h2.p pVar) {
        this.f15778e = (byte) 0;
        this.f15775b = (byte) 0;
        this.f15789p = pVar;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Filtroatributo_SetNull() {
        this.f15778e = (byte) 1;
        this.f15789p = null;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Isdataweb(boolean z10) {
        this.f15775b = (byte) 0;
        this.f15782i = z10;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Motorbusqueda(String str) {
        this.f15775b = (byte) 0;
        this.f15785l = str;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Pagina(h2.p pVar) {
        this.f15777d = (byte) 0;
        this.f15775b = (byte) 0;
        this.f15788o = pVar;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Pagina_SetNull() {
        this.f15777d = (byte) 1;
        this.f15788o = null;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Producto(h2.p pVar) {
        this.f15774a = (byte) 0;
        this.f15775b = (byte) 0;
        this.f15786m = pVar;
    }

    public void setgxTv_SdtsdtBusquedaProducto_Producto_SetNull() {
        this.f15774a = (byte) 1;
        this.f15786m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtBusquedaProducto";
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
        if (this.f15786m != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15786m.f0(kVar, "Producto", str3, "Item", str3);
        }
        if (this.f15787n != null) {
            String str4 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15787n.f0(kVar, "Departamento", str4, "Item", str4);
        }
        if (this.f15788o != null) {
            String str5 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f15788o.f0(kVar, "Pagina", str5, "Item", str5);
        }
        if (this.f15789p != null) {
            this.f15789p.e0(kVar, "FiltroAtributo", d0.strcmp(str2, "LaComerApp_PerfHorario") != 0 ? "LaComerApp_PerfHorario" : "[*:nosend]LaComerApp_PerfHorario", z10);
        }
        kVar.s("MotorBusqueda", this.f15785l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsDataWeb", d0.booltostr(this.f15782i));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtBusquedaProducto(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtBusquedaProducto");
        this.f15786m = null;
        this.f15787n = null;
        this.f15788o = null;
        this.f15789p = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtBusquedaProducto(u0 u0Var) {
        super(u0Var, "SdtsdtBusquedaProducto");
        this.f15786m = null;
        this.f15787n = null;
        this.f15788o = null;
        this.f15789p = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f15786m;
        if (pVar != null) {
            AddObjectProperty("Producto", pVar, false, false);
        }
        h2.p pVar2 = this.f15787n;
        if (pVar2 != null) {
            AddObjectProperty("Departamento", pVar2, false, false);
        }
        h2.p pVar3 = this.f15788o;
        if (pVar3 != null) {
            AddObjectProperty("Pagina", pVar3, false, false);
        }
        h2.p pVar4 = this.f15789p;
        if (pVar4 != null) {
            AddObjectProperty("FiltroAtributo", pVar4, false, false);
        }
        AddObjectProperty("MotorBusqueda", this.f15785l, false, false);
        AddObjectProperty("IsDataWeb", Boolean.valueOf(this.f15782i), false, false);
    }
}
