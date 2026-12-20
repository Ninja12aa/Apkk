package com.lacomerapp.mobile;

import b2.d;
import b2.e;
import com.genexus.xml.j;
import com.genexus.xml.k;
import com.lacomerapp.SdtSDTDepartamento;
import h2.d0;
import h2.f0;
import h2.p;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtcmpHomeBanner_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f18908m = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f18909a;

    /* renamed from: b, reason: collision with root package name */
    protected short f18910b;

    /* renamed from: c, reason: collision with root package name */
    protected short f18911c;

    /* renamed from: d, reason: collision with root package name */
    protected int f18912d;

    /* renamed from: e, reason: collision with root package name */
    protected int f18913e;

    /* renamed from: f, reason: collision with root package name */
    protected long f18914f;

    /* renamed from: g, reason: collision with root package name */
    protected String f18915g;

    /* renamed from: h, reason: collision with root package name */
    protected String f18916h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f18917i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f18918j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18919k;

    /* renamed from: l, reason: collision with root package name */
    protected p f18920l;

    public SdtcmpHomeBanner_Level_DetailSdt() {
        this(new u0(SdtcmpHomeBanner_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18908m.get(str);
    }

    public String getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Cformato() {
        return this.f18919k;
    }

    public long getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Clienteid() {
        return this.f18914f;
    }

    public int getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Ctime() {
        return this.f18912d;
    }

    public String getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Gxdynprop() {
        return this.f18915g;
    }

    public p getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sdtdepartamento() {
        if (this.f18920l == null) {
            this.f18920l = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f18909a = (byte) 0;
        return this.f18920l;
    }

    public boolean getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sdtdepartamento_IsNull() {
        return this.f18920l == null;
    }

    public int getgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sucursalid() {
        return this.f18913e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f18918j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18909a = (byte) 1;
        this.f18919k = "";
        this.f18915g = "";
        this.f18916h = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18918j = false;
        this.f18916h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18911c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18916h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18910b = (short) 0;
                this.f18917i = false;
                if (d0.strcmp2(jVar.h0(), "Sdtdepartamento")) {
                    if (this.f18920l == null) {
                        this.f18920l = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f18920l.S(jVar, "Sdtdepartamento");
                    }
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtdepartamento")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Ctime")) {
                    this.f18912d = (int) getnumericvalue(jVar.m0());
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cformato")) {
                    this.f18919k = jVar.m0();
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f18913e = (int) getnumericvalue(jVar.m0());
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f18914f = getnumericvalue(jVar.m0());
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f18915g = jVar.m0();
                    this.f18917i = true;
                    if (t02 > 0) {
                        this.f18910b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18917i) {
                    this.f18910b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18911c = (short) (this.f18911c + 1);
                if (this.f18910b == 0 || this.f18918j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18916h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18911c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        e f10 = b2.a.f5233a.f();
        if (this.f18920l != null) {
            for (int i10 = 0; i10 < this.f18920l.size(); i10++) {
                SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) this.f18920l.elementAt(i10);
                d b10 = b2.a.f5233a.b("", "SDTDepartamento", dVar, f10);
                sdtSDTDepartamento.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtdepartamento", f10);
        dVar.b("Ctime", d0.trim(d0.str(this.f18912d, 8, 0)));
        dVar.b("Cformato", d0.trim(this.f18919k));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f18913e, 8, 0)));
        dVar.b("Clienteid", d0.trim(d0.str(this.f18914f, 10, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f18915g));
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Cformato(String str) {
        this.f18909a = (byte) 0;
        this.f18919k = str;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Clienteid(long j10) {
        this.f18909a = (byte) 0;
        this.f18914f = j10;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Ctime(int i10) {
        this.f18909a = (byte) 0;
        this.f18912d = i10;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Gxdynprop(String str) {
        this.f18909a = (byte) 0;
        this.f18915g = str;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sdtdepartamento(p pVar) {
        this.f18909a = (byte) 0;
        this.f18920l = pVar;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sdtdepartamento_SetNull() {
        this.f18920l = null;
    }

    public void setgxTv_SdtcmpHomeBanner_Level_DetailSdt_Sucursalid(int i10) {
        this.f18909a = (byte) 0;
        this.f18913e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmpHomeBanner_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f18920l != null) {
            this.f18920l.e0(kVar, "Sdtdepartamento", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Ctime", d0.trim(d0.str(this.f18912d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cformato", this.f18919k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f18913e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f18914f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f18915g);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcmpHomeBanner_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmpHomeBanner_Level_DetailSdt");
        this.f18920l = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmpHomeBanner_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmpHomeBanner_Level_DetailSdt");
        this.f18920l = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f18920l;
        if (pVar != null) {
            AddObjectProperty("Sdtdepartamento", pVar, false, false);
        }
        AddObjectProperty("Ctime", Integer.valueOf(this.f18912d), false, false);
        AddObjectProperty("Cformato", this.f18919k, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f18913e), false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f18914f), false, false);
        AddObjectProperty("Gxdynprop", this.f18915g, false, false);
    }
}
