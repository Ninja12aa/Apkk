package com.lacomerapp;

import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Saldo_Header extends com.genexus.xml.c {

    /* renamed from: x, reason: collision with root package name */
    private static HashMap f14426x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14427a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f14428b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f14429c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f14430d;

    /* renamed from: e, reason: collision with root package name */
    protected byte f14431e;

    /* renamed from: f, reason: collision with root package name */
    protected byte f14432f;

    /* renamed from: g, reason: collision with root package name */
    protected byte f14433g;

    /* renamed from: h, reason: collision with root package name */
    protected byte f14434h;

    /* renamed from: i, reason: collision with root package name */
    protected short f14435i;

    /* renamed from: j, reason: collision with root package name */
    protected short f14436j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14437k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f14438l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f14439m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14440n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14441o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14442p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14443q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14444r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14445s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14446t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14447u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14448v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14449w;

    public SdtSDT_Mone_Saldo_Header() {
        this(new u0(SdtSDT_Mone_Saldo_Header.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDT_Mone_Saldo_Header_Clientenombre(dVar.k("ClienteNombre"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Notarjeta(dVar.k("NoTarjeta"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Fechaalta(dVar.k("FechaAlta"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Fechaconsulta(dVar.k("FechaConsulta"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Horaconsulta(dVar.k("HoraConsulta"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Estatus(dVar.k("Estatus"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Nota(dVar.k("Nota"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Promocion(dVar.k("Promocion"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Saldo(dVar.k("Saldo"));
        setgxTv_SdtSDT_Mone_Saldo_Header_Link(dVar.k(HttpHeaders.LINK));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14426x.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Clientenombre() {
        return this.f14441o;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Estatus() {
        return this.f14446t;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Fechaalta() {
        return this.f14443q;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Fechaconsulta() {
        return this.f14444r;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Horaconsulta() {
        return this.f14445s;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Link() {
        return this.f14449w;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Nota() {
        return this.f14440n;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Notarjeta() {
        return this.f14442p;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Promocion() {
        return this.f14447u;
    }

    public String getgxTv_SdtSDT_Mone_Saldo_Header_Saldo() {
        return this.f14448v;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14441o = "";
        this.f14427a = (byte) 1;
        this.f14428b = (byte) 1;
        this.f14442p = "";
        this.f14429c = (byte) 1;
        this.f14443q = "";
        this.f14430d = (byte) 1;
        this.f14444r = "";
        this.f14431e = (byte) 1;
        this.f14445s = "";
        this.f14432f = (byte) 1;
        this.f14446t = "";
        this.f14433g = (byte) 1;
        this.f14440n = "";
        this.f14447u = "";
        this.f14434h = (byte) 1;
        this.f14448v = "";
        this.f14449w = "";
        this.f14437k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14439m = false;
        this.f14437k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14436j = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14437k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14435i = (short) 0;
                this.f14438l = false;
                if (d0.strcmp2(jVar.h0(), "ClienteNombre")) {
                    this.f14441o = jVar.m0();
                    this.f14427a = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "NoTarjeta")) {
                    this.f14442p = jVar.m0();
                    this.f14429c = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaAlta")) {
                    this.f14443q = jVar.m0();
                    this.f14430d = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaConsulta")) {
                    this.f14444r = jVar.m0();
                    this.f14431e = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraConsulta")) {
                    this.f14445s = jVar.m0();
                    this.f14432f = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Estatus")) {
                    this.f14446t = jVar.m0();
                    this.f14433g = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Nota")) {
                    this.f14440n = jVar.m0();
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocion")) {
                    this.f14447u = jVar.m0();
                    this.f14434h = (byte) 0;
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Saldo")) {
                    this.f14448v = jVar.m0();
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), HttpHeaders.LINK)) {
                    this.f14449w = jVar.m0();
                    this.f14438l = true;
                    if (t02 > 0) {
                        this.f14435i = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14438l) {
                    this.f14435i = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14436j = (short) (this.f14436j + 1);
                if (this.f14435i == 0 || this.f14439m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14437k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14436j * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ClienteNombre", d0.trim(this.f14441o));
        dVar.b("NoTarjeta", d0.trim(this.f14442p));
        dVar.b("FechaAlta", d0.trim(this.f14443q));
        dVar.b("FechaConsulta", d0.trim(this.f14444r));
        dVar.b("HoraConsulta", d0.trim(this.f14445s));
        dVar.b("Estatus", d0.trim(this.f14446t));
        dVar.b("Nota", d0.trim(this.f14440n));
        dVar.b("Promocion", d0.trim(this.f14447u));
        dVar.b("Saldo", d0.trim(this.f14448v));
        dVar.b(HttpHeaders.LINK, d0.trim(this.f14449w));
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Clientenombre(String str) {
        this.f14427a = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14441o = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Estatus(String str) {
        this.f14433g = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14446t = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Fechaalta(String str) {
        this.f14430d = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14443q = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Fechaconsulta(String str) {
        this.f14431e = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14444r = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Horaconsulta(String str) {
        this.f14432f = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14445s = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Link(String str) {
        this.f14428b = (byte) 0;
        this.f14449w = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Nota(String str) {
        this.f14428b = (byte) 0;
        this.f14440n = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Notarjeta(String str) {
        this.f14429c = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14442p = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Promocion(String str) {
        this.f14434h = (byte) 0;
        this.f14428b = (byte) 0;
        this.f14447u = str;
    }

    public void setgxTv_SdtSDT_Mone_Saldo_Header_Saldo(String str) {
        this.f14428b = (byte) 0;
        this.f14448v = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDT_Mone_Saldo_Header(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Saldo_Header");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Saldo_Header";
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
        if (d0.strcmp("", this.f14441o) != 0 || this.f14427a != 1) {
            kVar.s("ClienteNombre", this.f14441o);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14442p) != 0 || this.f14429c != 1) {
            kVar.s("NoTarjeta", this.f14442p);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14443q) != 0 || this.f14430d != 1) {
            kVar.s("FechaAlta", this.f14443q);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14444r) != 0 || this.f14431e != 1) {
            kVar.s("FechaConsulta", this.f14444r);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14445s) != 0 || this.f14432f != 1) {
            kVar.s("HoraConsulta", this.f14445s);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        if (d0.strcmp("", this.f14446t) != 0 || this.f14433g != 1) {
            kVar.s("Estatus", this.f14446t);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("Nota", this.f14440n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.strcmp("", this.f14447u) != 0 || this.f14434h != 1) {
            kVar.s("Promocion", this.f14447u);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.s("Saldo", this.f14448v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(HttpHeaders.LINK, this.f14449w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Saldo_Header(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Saldo_Header");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ClienteNombre", this.f14441o, false, false);
        AddObjectProperty("NoTarjeta", this.f14442p, false, false);
        AddObjectProperty("FechaAlta", this.f14443q, false, false);
        AddObjectProperty("FechaConsulta", this.f14444r, false, false);
        AddObjectProperty("HoraConsulta", this.f14445s, false, false);
        AddObjectProperty("Estatus", this.f14446t, false, false);
        AddObjectProperty("Nota", this.f14440n, false, false);
        AddObjectProperty("Promocion", this.f14447u, false, false);
        AddObjectProperty("Saldo", this.f14448v, false, false);
        AddObjectProperty(HttpHeaders.LINK, this.f14449w, false, false);
    }
}
