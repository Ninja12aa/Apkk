package com.lacomerapp.mobile;

import b2.d;
import b2.e;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.lacomerapp.SdtSDTDepartamento;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.p;
import h2.r;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcmpHomeDepartamento_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: o, reason: collision with root package name */
    private static HashMap f18930o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f18931a;

    /* renamed from: b, reason: collision with root package name */
    protected short f18932b;

    /* renamed from: c, reason: collision with root package name */
    protected short f18933c;

    /* renamed from: d, reason: collision with root package name */
    protected int f18934d;

    /* renamed from: e, reason: collision with root package name */
    protected String f18935e;

    /* renamed from: f, reason: collision with root package name */
    protected String f18936f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f18937g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f18938h;

    /* renamed from: i, reason: collision with root package name */
    protected String f18939i;

    /* renamed from: j, reason: collision with root package name */
    protected String f18940j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18941k;

    /* renamed from: l, reason: collision with root package name */
    protected String f18942l;

    /* renamed from: m, reason: collision with root package name */
    protected String f18943m;

    /* renamed from: n, reason: collision with root package name */
    protected p f18944n;

    public SdtcmpHomeDepartamento_Level_DetailSdt() {
        this(new u0(SdtcmpHomeDepartamento_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18930o.get(str);
    }

    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Cformato() {
        return this.f18941k;
    }

    public p getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Dsdtdepartamento() {
        if (this.f18944n == null) {
            this.f18944n = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f18931a = (byte) 0;
        return this.f18944n;
    }

    public boolean getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Dsdtdepartamento_IsNull() {
        return this.f18944n == null;
    }

    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Gxdynprop() {
        return this.f18935e;
    }

    @k0
    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento() {
        return this.f18943m;
    }

    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento_gxi() {
        return this.f18940j;
    }

    @k0
    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos() {
        return this.f18942l;
    }

    public String getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos_gxi() {
        return this.f18939i;
    }

    public int getgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Sucursalid() {
        return this.f18934d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f18938h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18931a = (byte) 1;
        this.f18942l = "";
        this.f18939i = "";
        this.f18943m = "";
        this.f18940j = "";
        this.f18941k = "";
        this.f18935e = "";
        this.f18936f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18938h = false;
        this.f18936f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18933c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18936f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18932b = (short) 0;
                this.f18937g = false;
                if (d0.strcmp2(jVar.h0(), "Dsdtdepartamento")) {
                    if (this.f18944n == null) {
                        this.f18944n = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f18944n.S(jVar, "Dsdtdepartamento");
                    }
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Dsdtdepartamento")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Imgdeptos")) {
                    this.f18942l = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgdeptos_GXI")) {
                    this.f18939i = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icodepartamento")) {
                    this.f18943m = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icodepartamento_GXI")) {
                    this.f18940j = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cformato")) {
                    this.f18941k = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f18934d = (int) getnumericvalue(jVar.m0());
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f18935e = jVar.m0();
                    this.f18937g = true;
                    if (t02 > 0) {
                        this.f18932b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18937g) {
                    this.f18932b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18933c = (short) (this.f18933c + 1);
                if (this.f18932b == 0 || this.f18938h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18936f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18933c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        e f10 = b2.a.f5233a.f();
        if (this.f18944n != null) {
            for (int i10 = 0; i10 < this.f18944n.size(); i10++) {
                SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) this.f18944n.elementAt(i10);
                d b10 = b2.a.f5233a.b("", "SDTDepartamento", dVar, f10);
                sdtSDTDepartamento.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Dsdtdepartamento", f10);
        String str = this.f18942l;
        dVar.b("Imgdeptos", (str == null || str.length() != 0) ? d0.trim(this.f18942l) : r.b(this.f18939i));
        String str2 = this.f18943m;
        dVar.b("Icodepartamento", (str2 == null || str2.length() != 0) ? d0.trim(this.f18943m) : r.b(this.f18940j));
        dVar.b("Cformato", d0.trim(this.f18941k));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f18934d, 8, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f18935e));
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Cformato(String str) {
        this.f18931a = (byte) 0;
        this.f18941k = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Dsdtdepartamento(p pVar) {
        this.f18931a = (byte) 0;
        this.f18944n = pVar;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Dsdtdepartamento_SetNull() {
        this.f18944n = null;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Gxdynprop(String str) {
        this.f18931a = (byte) 0;
        this.f18935e = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento(String str) {
        this.f18931a = (byte) 0;
        this.f18943m = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Icodepartamento_gxi(String str) {
        this.f18931a = (byte) 0;
        this.f18940j = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos(String str) {
        this.f18931a = (byte) 0;
        this.f18942l = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Imgdeptos_gxi(String str) {
        this.f18931a = (byte) 0;
        this.f18939i = str;
    }

    public void setgxTv_SdtcmpHomeDepartamento_Level_DetailSdt_Sucursalid(int i10) {
        this.f18931a = (byte) 0;
        this.f18934d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmpHomeDepartamento_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f18944n != null) {
            this.f18944n.e0(kVar, "Dsdtdepartamento", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Imgdeptos", this.f18942l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgdeptos_GXI", this.f18939i);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icodepartamento", this.f18943m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Icodepartamento_GXI", this.f18940j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cformato", this.f18941k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f18934d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f18935e);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcmpHomeDepartamento_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmpHomeDepartamento_Level_DetailSdt");
        this.f18944n = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmpHomeDepartamento_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmpHomeDepartamento_Level_DetailSdt");
        this.f18944n = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f18944n;
        if (pVar != null) {
            AddObjectProperty("Dsdtdepartamento", pVar, false, false);
        }
        AddObjectProperty("Imgdeptos", this.f18942l, false, false);
        AddObjectProperty("Imgdeptos_GXI", this.f18939i, false, false);
        AddObjectProperty("Icodepartamento", this.f18943m, false, false);
        AddObjectProperty("Icodepartamento_GXI", this.f18940j, false, false);
        AddObjectProperty("Cformato", this.f18941k, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f18934d), false, false);
        AddObjectProperty("Gxdynprop", this.f18935e, false, false);
    }
}
