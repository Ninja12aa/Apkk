package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDEdicionPedido_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f11364n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f11365a;

    /* renamed from: b, reason: collision with root package name */
    protected short f11366b;

    /* renamed from: c, reason: collision with root package name */
    protected short f11367c;

    /* renamed from: d, reason: collision with root package name */
    protected int f11368d;

    /* renamed from: e, reason: collision with root package name */
    protected int f11369e;

    /* renamed from: f, reason: collision with root package name */
    protected int f11370f;

    /* renamed from: g, reason: collision with root package name */
    protected long f11371g;

    /* renamed from: h, reason: collision with root package name */
    protected String f11372h;

    /* renamed from: i, reason: collision with root package name */
    protected String f11373i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f11374j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f11375k;

    /* renamed from: l, reason: collision with root package name */
    protected String f11376l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f11377m;

    public SdtSDEdicionPedido_Level_DetailSdt() {
        this(new u0(SdtSDEdicionPedido_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f11364n.get(str);
    }

    public long getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Clienteid() {
        return this.f11371g;
    }

    public String getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Gxprops_sdtlistapedidos() {
        return this.f11372h;
    }

    public int getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Reloadtime() {
        return this.f11369e;
    }

    public h2.p getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sdtlistapedidos() {
        if (this.f11377m == null) {
            this.f11377m = new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f11365a = (byte) 0;
        return this.f11377m;
    }

    public boolean getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sdtlistapedidos_IsNull() {
        return this.f11377m == null;
    }

    public String getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Seguridadjson() {
        return this.f11376l;
    }

    public int getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Slidertime() {
        return this.f11368d;
    }

    public int getgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sucursalid() {
        return this.f11370f;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f11375k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f11372h = "";
        this.f11365a = (byte) 1;
        this.f11376l = "";
        this.f11373i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f11375k = false;
        this.f11373i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f11367c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f11373i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f11366b = (short) 0;
                this.f11374j = false;
                if (d0.strcmp2(jVar.h0(), "Gxprops_sdtlistapedidos")) {
                    this.f11372h = jVar.m0();
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sdtlistapedidos")) {
                    if (this.f11377m == null) {
                        this.f11377m = new h2.p(SdtsdtListaPedidos_Item.class, "Item", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f11377m.S(jVar, "Sdtlistapedidos");
                    }
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtlistapedidos")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Slidertime")) {
                    this.f11368d = (int) getnumericvalue(jVar.m0());
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Reloadtime")) {
                    this.f11369e = (int) getnumericvalue(jVar.m0());
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f11371g = getnumericvalue(jVar.m0());
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f11370f = (int) getnumericvalue(jVar.m0());
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Seguridadjson")) {
                    this.f11376l = jVar.m0();
                    this.f11374j = true;
                    if (t02 > 0) {
                        this.f11366b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f11374j) {
                    this.f11366b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f11367c = (short) (this.f11367c + 1);
                if (this.f11366b == 0 || this.f11375k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f11373i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f11367c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Gxprops_sdtlistapedidos", d0.trim(this.f11372h));
        b2.e f10 = b2.a.f5233a.f();
        if (this.f11377m != null) {
            for (int i10 = 0; i10 < this.f11377m.size(); i10++) {
                SdtsdtListaPedidos_Item sdtsdtListaPedidos_Item = (SdtsdtListaPedidos_Item) this.f11377m.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtListaPedidos.Item", dVar, f10);
                sdtsdtListaPedidos_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtlistapedidos", f10);
        dVar.b("Slidertime", d0.trim(d0.str(this.f11368d, 8, 0)));
        dVar.b("Reloadtime", d0.trim(d0.str(this.f11369e, 8, 0)));
        dVar.b("Clienteid", d0.trim(d0.str(this.f11371g, 10, 0)));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f11370f, 8, 0)));
        dVar.b("Seguridadjson", d0.trim(this.f11376l));
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Clienteid(long j10) {
        this.f11365a = (byte) 0;
        this.f11371g = j10;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Gxprops_sdtlistapedidos(String str) {
        this.f11365a = (byte) 0;
        this.f11372h = str;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Reloadtime(int i10) {
        this.f11365a = (byte) 0;
        this.f11369e = i10;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sdtlistapedidos(h2.p pVar) {
        this.f11365a = (byte) 0;
        this.f11377m = pVar;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sdtlistapedidos_SetNull() {
        this.f11377m = null;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Seguridadjson(String str) {
        this.f11365a = (byte) 0;
        this.f11376l = str;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Slidertime(int i10) {
        this.f11365a = (byte) 0;
        this.f11368d = i10;
    }

    public void setgxTv_SdtSDEdicionPedido_Level_DetailSdt_Sucursalid(int i10) {
        this.f11365a = (byte) 0;
        this.f11370f = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDEdicionPedido_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Gxprops_sdtlistapedidos", this.f11372h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        if (this.f11377m != null) {
            this.f11377m.e0(kVar, "Sdtlistapedidos", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Slidertime", d0.trim(d0.str(this.f11368d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Reloadtime", d0.trim(d0.str(this.f11369e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f11371g, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f11370f, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Seguridadjson", this.f11376l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSDEdicionPedido_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDEdicionPedido_Level_DetailSdt");
        this.f11377m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDEdicionPedido_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSDEdicionPedido_Level_DetailSdt");
        this.f11377m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Gxprops_sdtlistapedidos", this.f11372h, false, false);
        h2.p pVar = this.f11377m;
        if (pVar != null) {
            AddObjectProperty("Sdtlistapedidos", pVar, false, false);
        }
        AddObjectProperty("Slidertime", Integer.valueOf(this.f11368d), false, false);
        AddObjectProperty("Reloadtime", Integer.valueOf(this.f11369e), false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f11371g), false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f11370f), false, false);
        AddObjectProperty("Seguridadjson", this.f11376l, false, false);
    }
}
