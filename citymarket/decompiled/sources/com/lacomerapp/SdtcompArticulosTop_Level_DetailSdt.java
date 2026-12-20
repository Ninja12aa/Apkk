package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcompArticulosTop_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f15370s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f15371a;

    /* renamed from: b, reason: collision with root package name */
    protected short f15372b;

    /* renamed from: c, reason: collision with root package name */
    protected short f15373c;

    /* renamed from: d, reason: collision with root package name */
    protected short f15374d;

    /* renamed from: e, reason: collision with root package name */
    protected int f15375e;

    /* renamed from: f, reason: collision with root package name */
    protected long f15376f;

    /* renamed from: g, reason: collision with root package name */
    protected long f15377g;

    /* renamed from: h, reason: collision with root package name */
    protected long f15378h;

    /* renamed from: i, reason: collision with root package name */
    protected String f15379i;

    /* renamed from: j, reason: collision with root package name */
    protected String f15380j;

    /* renamed from: k, reason: collision with root package name */
    protected String f15381k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f15382l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f15383m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f15384n;

    /* renamed from: o, reason: collision with root package name */
    protected String f15385o;

    /* renamed from: p, reason: collision with root package name */
    protected String f15386p;

    /* renamed from: q, reason: collision with root package name */
    protected String f15387q;

    /* renamed from: r, reason: collision with root package name */
    protected h2.p f15388r;

    public SdtcompArticulosTop_Level_DetailSdt() {
        this(new u0(SdtcompArticulosTop_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f15370s.get(str);
    }

    public h2.p getgxTv_SdtcompArticulosTop_Level_DetailSdt_Articulos() {
        if (this.f15388r == null) {
            this.f15388r = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f15371a = (byte) 0;
        return this.f15388r;
    }

    public boolean getgxTv_SdtcompArticulosTop_Level_DetailSdt_Articulos_IsNull() {
        return this.f15388r == null;
    }

    public long getgxTv_SdtcompArticulosTop_Level_DetailSdt_Carritoid() {
        return this.f15376f;
    }

    public long getgxTv_SdtcompArticulosTop_Level_DetailSdt_Clienteid() {
        return this.f15377g;
    }

    public boolean getgxTv_SdtcompArticulosTop_Level_DetailSdt_Escarritovacio() {
        return this.f15382l;
    }

    public String getgxTv_SdtcompArticulosTop_Level_DetailSdt_Formato() {
        return this.f15386p;
    }

    public String getgxTv_SdtcompArticulosTop_Level_DetailSdt_Gxprops_articulos() {
        return this.f15379i;
    }

    @k0
    public String getgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono() {
        return this.f15387q;
    }

    public String getgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono_gxi() {
        return this.f15385o;
    }

    public long getgxTv_SdtcompArticulosTop_Level_DetailSdt_Pedidoid() {
        return this.f15378h;
    }

    public String getgxTv_SdtcompArticulosTop_Level_DetailSdt_Pgmname() {
        return this.f15380j;
    }

    public int getgxTv_SdtcompArticulosTop_Level_DetailSdt_Sucursalid() {
        return this.f15375e;
    }

    public short getgxTv_SdtcompArticulosTop_Level_DetailSdt_Totalarticulosexpres() {
        return this.f15372b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f15384n = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f15379i = "";
        this.f15371a = (byte) 1;
        this.f15387q = "";
        this.f15385o = "";
        this.f15386p = "";
        this.f15380j = "";
        this.f15381k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f15384n = false;
        this.f15381k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f15374d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f15381k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f15373c = (short) 0;
                this.f15383m = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_articulos")) {
                    this.f15379i = jVar.m0();
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Articulos")) {
                    if (this.f15388r == null) {
                        this.f15388r = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f15388r.S(jVar, "Articulos");
                    }
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Articulos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.f15387q = jVar.m0();
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono_GXI")) {
                    this.f15385o = jVar.m0();
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Carritoid")) {
                    this.f15376f = getnumericvalue(jVar.m0());
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulosexpres")) {
                    this.f15372b = (short) getnumericvalue(jVar.m0());
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formato")) {
                    this.f15386p = jVar.m0();
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f15377g = getnumericvalue(jVar.m0());
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f15375e = (int) getnumericvalue(jVar.m0());
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pedidoid")) {
                    this.f15378h = getnumericvalue(jVar.m0());
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Escarritovacio")) {
                    this.f15382l = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f15380j = jVar.m0();
                    this.f15383m = true;
                    if (t02 > 0) {
                        this.f15373c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f15383m) {
                    this.f15373c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f15374d = (short) (this.f15374d + 1);
                if (this.f15373c == 0 || this.f15384n) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f15381k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f15374d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_articulos", d0.trim(this.f15379i));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f15388r != null) {
            for (int i10 = 0; i10 < this.f15388r.size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f15388r.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", dVar, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Articulos", f10);
        String str = this.f15387q;
        dVar.b("Icono", (str == null || str.length() != 0) ? d0.trim(this.f15387q) : h2.r.b(this.f15385o));
        dVar.b("Carritoid", d0.trim(d0.str(this.f15376f, 14, 0)));
        dVar.b("Totalarticulosexpres", d0.trim(d0.str(this.f15372b, 4, 0)));
        dVar.b("Formato", d0.trim(this.f15386p));
        dVar.b("Clienteid", d0.trim(d0.str(this.f15377g, 10, 0)));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f15375e, 8, 0)));
        dVar.b("Pedidoid", d0.trim(d0.str(this.f15378h, 10, 0)));
        dVar.b("Escarritovacio", d0.trim(d0.booltostr(this.f15382l)));
        dVar.b("Pgmname", d0.trim(this.f15380j));
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Articulos(h2.p pVar) {
        this.f15371a = (byte) 0;
        this.f15388r = pVar;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Articulos_SetNull() {
        this.f15388r = null;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Carritoid(long j10) {
        this.f15371a = (byte) 0;
        this.f15376f = j10;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Clienteid(long j10) {
        this.f15371a = (byte) 0;
        this.f15377g = j10;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Escarritovacio(boolean z10) {
        this.f15371a = (byte) 0;
        this.f15382l = z10;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Formato(String str) {
        this.f15371a = (byte) 0;
        this.f15386p = str;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Gxprops_articulos(String str) {
        this.f15371a = (byte) 0;
        this.f15379i = str;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono(String str) {
        this.f15371a = (byte) 0;
        this.f15387q = str;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono_gxi(String str) {
        this.f15371a = (byte) 0;
        this.f15385o = str;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Pedidoid(long j10) {
        this.f15371a = (byte) 0;
        this.f15378h = j10;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Pgmname(String str) {
        this.f15371a = (byte) 0;
        this.f15380j = str;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Sucursalid(int i10) {
        this.f15371a = (byte) 0;
        this.f15375e = i10;
    }

    public void setgxTv_SdtcompArticulosTop_Level_DetailSdt_Totalarticulosexpres(short s10) {
        this.f15371a = (byte) 0;
        this.f15372b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "compArticulosTop_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_articulos", this.f15379i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f15388r != null) {
            this.f15388r.e0(kVar, "Articulos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Icono", this.f15387q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icono_GXI", this.f15385o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Carritoid", d0.trim(d0.str(this.f15376f, 14, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Totalarticulosexpres", d0.trim(d0.str(this.f15372b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formato", this.f15386p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f15377g, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f15375e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pedidoid", d0.trim(d0.str(this.f15378h, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Escarritovacio", d0.booltostr(this.f15382l));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f15380j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcompArticulosTop_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcompArticulosTop_Level_DetailSdt");
        this.f15388r = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcompArticulosTop_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcompArticulosTop_Level_DetailSdt");
        this.f15388r = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_articulos", this.f15379i, false, false);
        h2.p pVar = this.f15388r;
        if (pVar != null) {
            AddObjectProperty("Articulos", pVar, false, false);
        }
        AddObjectProperty("Icono", this.f15387q, false, false);
        AddObjectProperty("Icono_GXI", this.f15385o, false, false);
        AddObjectProperty("Carritoid", Long.valueOf(this.f15376f), false, false);
        AddObjectProperty("Totalarticulosexpres", Short.valueOf(this.f15372b), false, false);
        AddObjectProperty("Formato", this.f15386p, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f15377g), false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f15375e), false, false);
        AddObjectProperty("Pedidoid", Long.valueOf(this.f15378h), false, false);
        AddObjectProperty("Escarritovacio", Boolean.valueOf(this.f15382l), false, false);
        AddObjectProperty("Pgmname", this.f15380j, false, false);
    }
}
