package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTLista extends com.genexus.xml.c {

    /* renamed from: u, reason: collision with root package name */
    private static HashMap f12932u = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12933a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12934b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12935c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12936d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12937e;

    /* renamed from: f, reason: collision with root package name */
    protected BigDecimal f12938f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12939g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12940h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12941i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12942j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12943k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12944l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12945m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12946n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12947o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12948p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12949q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12950r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12951s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12952t;

    public SdtSDTLista() {
        this(new u0(SdtSDTLista.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTLista_Listaid((short) d0.lval(dVar.k("ListaId")));
        setgxTv_SdtSDTLista_Listadesc(dVar.k("ListaDesc"));
        setgxTv_SdtSDTLista_Listaproductos(dVar.k("ListaProductos"));
        setgxTv_SdtSDTLista_Listatotal(h2.k.f(dVar.k("ListaTotal")));
        setgxTv_SdtSDTLista_Icono((byte) d0.lval(dVar.k("icono")));
        setgxTv_SdtSDTLista_Logo(dVar.k("Logo"));
        setgxTv_SdtSDTLista_Iconoeditar(dVar.k("IconoEditar"));
        setgxTv_SdtSDTLista_Iconoduplicar(dVar.k("IconoDuplicar"));
        setgxTv_SdtSDTLista_Iconoeliminar(dVar.k("IconoEliminar"));
        setgxTv_SdtSDTLista_Issugerida(d0.boolval(dVar.k("IsSugerida")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12932u.get(str);
    }

    public byte getgxTv_SdtSDTLista_Icono() {
        return this.f12934b;
    }

    @k0
    public String getgxTv_SdtSDTLista_Iconoduplicar() {
        return this.f12951s;
    }

    public String getgxTv_SdtSDTLista_Iconoduplicar_gxi() {
        return this.f12947o;
    }

    @k0
    public String getgxTv_SdtSDTLista_Iconoeditar() {
        return this.f12950r;
    }

    public String getgxTv_SdtSDTLista_Iconoeditar_gxi() {
        return this.f12946n;
    }

    @k0
    public String getgxTv_SdtSDTLista_Iconoeliminar() {
        return this.f12952t;
    }

    public String getgxTv_SdtSDTLista_Iconoeliminar_gxi() {
        return this.f12948p;
    }

    public boolean getgxTv_SdtSDTLista_Issugerida() {
        return this.f12940h;
    }

    public String getgxTv_SdtSDTLista_Listadesc() {
        return this.f12943k;
    }

    public short getgxTv_SdtSDTLista_Listaid() {
        return this.f12935c;
    }

    public String getgxTv_SdtSDTLista_Listaproductos() {
        return this.f12944l;
    }

    public BigDecimal getgxTv_SdtSDTLista_Listatotal() {
        return this.f12938f;
    }

    @k0
    public String getgxTv_SdtSDTLista_Logo() {
        return this.f12949q;
    }

    public String getgxTv_SdtSDTLista_Logo_gxi() {
        return this.f12945m;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12942j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12933a = (byte) 1;
        this.f12943k = "";
        this.f12944l = "";
        this.f12938f = h2.k.f28513a;
        this.f12949q = "";
        this.f12945m = "";
        this.f12950r = "";
        this.f12946n = "";
        this.f12951s = "";
        this.f12947o = "";
        this.f12952t = "";
        this.f12948p = "";
        this.f12939g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12942j = false;
        this.f12939g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12937e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12939g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12936d = (short) 0;
                this.f12941i = false;
                if (d0.strcmp2(jVar.h0(), "ListaId")) {
                    this.f12935c = (short) getnumericvalue(jVar.m0());
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaDesc")) {
                    this.f12943k = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaProductos")) {
                    this.f12944l = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ListaTotal")) {
                    this.f12938f = h2.k.f(jVar.m0());
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "icono")) {
                    this.f12934b = (byte) getnumericvalue(jVar.m0());
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo")) {
                    this.f12949q = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Logo_GXI")) {
                    this.f12945m = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEditar")) {
                    this.f12950r = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEditar_GXI")) {
                    this.f12946n = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoDuplicar")) {
                    this.f12951s = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoDuplicar_GXI")) {
                    this.f12947o = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEliminar")) {
                    this.f12952t = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoEliminar_GXI")) {
                    this.f12948p = jVar.m0();
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsSugerida")) {
                    this.f12940h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12941i = true;
                    if (t02 > 0) {
                        this.f12936d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12941i) {
                    this.f12936d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12937e = (short) (this.f12937e + 1);
                if (this.f12936d == 0 || this.f12942j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12939g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12937e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ListaId", d0.trim(d0.str(this.f12935c, 4, 0)));
        dVar.b("ListaDesc", d0.trim(this.f12943k));
        dVar.b("ListaProductos", d0.trim(this.f12944l));
        dVar.b("ListaTotal", d0.trim(d0.str(this.f12938f, 18, 2)));
        dVar.b("icono", d0.trim(d0.str(this.f12934b, 1, 0)));
        String str = this.f12949q;
        dVar.b("Logo", (str == null || str.length() != 0) ? d0.trim(this.f12949q) : h2.r.b(this.f12945m));
        String str2 = this.f12950r;
        dVar.b("IconoEditar", (str2 == null || str2.length() != 0) ? d0.trim(this.f12950r) : h2.r.b(this.f12946n));
        String str3 = this.f12951s;
        dVar.b("IconoDuplicar", (str3 == null || str3.length() != 0) ? d0.trim(this.f12951s) : h2.r.b(this.f12947o));
        String str4 = this.f12952t;
        dVar.b("IconoEliminar", (str4 == null || str4.length() != 0) ? d0.trim(this.f12952t) : h2.r.b(this.f12948p));
        dVar.b("IsSugerida", d0.trim(d0.booltostr(this.f12940h)));
    }

    public void setgxTv_SdtSDTLista_Icono(byte b10) {
        this.f12933a = (byte) 0;
        this.f12934b = b10;
    }

    public void setgxTv_SdtSDTLista_Iconoduplicar(String str) {
        this.f12933a = (byte) 0;
        this.f12951s = str;
    }

    public void setgxTv_SdtSDTLista_Iconoduplicar_gxi(String str) {
        this.f12933a = (byte) 0;
        this.f12947o = str;
    }

    public void setgxTv_SdtSDTLista_Iconoeditar(String str) {
        this.f12933a = (byte) 0;
        this.f12950r = str;
    }

    public void setgxTv_SdtSDTLista_Iconoeditar_gxi(String str) {
        this.f12933a = (byte) 0;
        this.f12946n = str;
    }

    public void setgxTv_SdtSDTLista_Iconoeliminar(String str) {
        this.f12933a = (byte) 0;
        this.f12952t = str;
    }

    public void setgxTv_SdtSDTLista_Iconoeliminar_gxi(String str) {
        this.f12933a = (byte) 0;
        this.f12948p = str;
    }

    public void setgxTv_SdtSDTLista_Issugerida(boolean z10) {
        this.f12933a = (byte) 0;
        this.f12940h = z10;
    }

    public void setgxTv_SdtSDTLista_Listadesc(String str) {
        this.f12933a = (byte) 0;
        this.f12943k = str;
    }

    public void setgxTv_SdtSDTLista_Listaid(short s10) {
        this.f12933a = (byte) 0;
        this.f12935c = s10;
    }

    public void setgxTv_SdtSDTLista_Listaproductos(String str) {
        this.f12933a = (byte) 0;
        this.f12944l = str;
    }

    public void setgxTv_SdtSDTLista_Listatotal(BigDecimal bigDecimal) {
        this.f12933a = (byte) 0;
        this.f12938f = bigDecimal;
    }

    public void setgxTv_SdtSDTLista_Logo(String str) {
        this.f12933a = (byte) 0;
        this.f12949q = str;
    }

    public void setgxTv_SdtSDTLista_Logo_gxi(String str) {
        this.f12933a = (byte) 0;
        this.f12945m = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTLista(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTLista");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTLista";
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
        kVar.s("ListaId", d0.trim(d0.str(this.f12935c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaDesc", this.f12943k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaProductos", this.f12944l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ListaTotal", d0.trim(d0.strNoRound(this.f12938f, 18, 2)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("icono", d0.trim(d0.str(this.f12934b, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo", this.f12949q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Logo_GXI", this.f12945m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEditar", this.f12950r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEditar_GXI", this.f12946n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoDuplicar", this.f12951s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoDuplicar_GXI", this.f12947o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEliminar", this.f12952t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoEliminar_GXI", this.f12948p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsSugerida", d0.booltostr(this.f12940h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTLista(u0 u0Var) {
        super(u0Var, "SdtSDTLista");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ListaId", Short.valueOf(this.f12935c), false, false);
        AddObjectProperty("ListaDesc", this.f12943k, false, false);
        AddObjectProperty("ListaProductos", this.f12944l, false, false);
        AddObjectProperty("ListaTotal", d0.ltrim(d0.strNoRound(this.f12938f, 18, 2)), false, false);
        AddObjectProperty("icono", Byte.valueOf(this.f12934b), false, false);
        AddObjectProperty("Logo", this.f12949q, false, false);
        AddObjectProperty("Logo_GXI", this.f12945m, false, false);
        AddObjectProperty("IconoEditar", this.f12950r, false, false);
        AddObjectProperty("IconoEditar_GXI", this.f12946n, false, false);
        AddObjectProperty("IconoDuplicar", this.f12951s, false, false);
        AddObjectProperty("IconoDuplicar_GXI", this.f12947o, false, false);
        AddObjectProperty("IconoEliminar", this.f12952t, false, false);
        AddObjectProperty("IconoEliminar_GXI", this.f12948p, false, false);
        AddObjectProperty("IsSugerida", Boolean.valueOf(this.f12940h), false, false);
    }
}
