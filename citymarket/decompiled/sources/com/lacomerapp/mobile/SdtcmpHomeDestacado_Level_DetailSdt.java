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
public final class SdtcmpHomeDestacado_Level_DetailSdt extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f18945n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f18946a;

    /* renamed from: b, reason: collision with root package name */
    protected short f18947b;

    /* renamed from: c, reason: collision with root package name */
    protected short f18948c;

    /* renamed from: d, reason: collision with root package name */
    protected short f18949d;

    /* renamed from: e, reason: collision with root package name */
    protected int f18950e;

    /* renamed from: f, reason: collision with root package name */
    protected String f18951f;

    /* renamed from: g, reason: collision with root package name */
    protected String f18952g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f18953h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f18954i;

    /* renamed from: j, reason: collision with root package name */
    protected String f18955j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18956k;

    /* renamed from: l, reason: collision with root package name */
    protected String f18957l;

    /* renamed from: m, reason: collision with root package name */
    protected p f18958m;

    public SdtcmpHomeDestacado_Level_DetailSdt() {
        this(new u0(SdtcmpHomeDestacado_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f18945n.get(str);
    }

    public String getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Cformato() {
        return this.f18956k;
    }

    public short getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Ctime() {
        return this.f18947b;
    }

    public String getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Gxdynprop() {
        return this.f18951f;
    }

    @k0
    public String getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados() {
        return this.f18957l;
    }

    public String getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados_gxi() {
        return this.f18955j;
    }

    public p getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sdtdestacados() {
        if (this.f18958m == null) {
            this.f18958m = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f18946a = (byte) 0;
        return this.f18958m;
    }

    public boolean getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sdtdestacados_IsNull() {
        return this.f18958m == null;
    }

    public int getgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sucursalid() {
        return this.f18950e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f18954i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18946a = (byte) 1;
        this.f18957l = "";
        this.f18955j = "";
        this.f18956k = "";
        this.f18951f = "";
        this.f18952g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18954i = false;
        this.f18952g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18949d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18952g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18948c = (short) 0;
                this.f18953h = false;
                if (d0.strcmp2(jVar.h0(), "Sdtdestacados")) {
                    if (this.f18958m == null) {
                        this.f18958m = new p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.f18958m.S(jVar, "Sdtdestacados");
                    }
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtdestacados")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Imgdestacados")) {
                    this.f18957l = jVar.m0();
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imgdestacados_GXI")) {
                    this.f18955j = jVar.m0();
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ctime")) {
                    this.f18947b = (short) getnumericvalue(jVar.m0());
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cformato")) {
                    this.f18956k = jVar.m0();
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalid")) {
                    this.f18950e = (int) getnumericvalue(jVar.m0());
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Gxdynprop")) {
                    this.f18951f = jVar.m0();
                    this.f18953h = true;
                    if (t02 > 0) {
                        this.f18948c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18953h) {
                    this.f18948c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18949d = (short) (this.f18949d + 1);
                if (this.f18948c == 0 || this.f18954i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18952g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18949d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(d dVar) {
        e f10 = b2.a.f5233a.f();
        if (this.f18958m != null) {
            for (int i10 = 0; i10 < this.f18958m.size(); i10++) {
                SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) this.f18958m.elementAt(i10);
                d b10 = b2.a.f5233a.b("", "SDTDepartamento", dVar, f10);
                sdtSDTDepartamento.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtdestacados", f10);
        String str = this.f18957l;
        dVar.b("Imgdestacados", (str == null || str.length() != 0) ? d0.trim(this.f18957l) : r.b(this.f18955j));
        dVar.b("Ctime", d0.trim(d0.str(this.f18947b, 4, 0)));
        dVar.b("Cformato", d0.trim(this.f18956k));
        dVar.b("Sucursalid", d0.trim(d0.str(this.f18950e, 8, 0)));
        dVar.b("Gxdynprop", d0.trim(this.f18951f));
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Cformato(String str) {
        this.f18946a = (byte) 0;
        this.f18956k = str;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Ctime(short s10) {
        this.f18946a = (byte) 0;
        this.f18947b = s10;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Gxdynprop(String str) {
        this.f18946a = (byte) 0;
        this.f18951f = str;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados(String str) {
        this.f18946a = (byte) 0;
        this.f18957l = str;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Imgdestacados_gxi(String str) {
        this.f18946a = (byte) 0;
        this.f18955j = str;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sdtdestacados(p pVar) {
        this.f18946a = (byte) 0;
        this.f18958m = pVar;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sdtdestacados_SetNull() {
        this.f18958m = null;
    }

    public void setgxTv_SdtcmpHomeDestacado_Level_DetailSdt_Sucursalid(int i10) {
        this.f18946a = (byte) 0;
        this.f18950e = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "cmpHomeDestacado_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.f18958m != null) {
            this.f18958m.e0(kVar, "Sdtdestacados", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Imgdestacados", this.f18957l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Imgdestacados_GXI", this.f18955j);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ctime", d0.trim(d0.str(this.f18947b, 4, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cformato", this.f18956k);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalid", d0.trim(d0.str(this.f18950e, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Gxdynprop", this.f18951f);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtcmpHomeDestacado_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtcmpHomeDestacado_Level_DetailSdt");
        this.f18958m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtcmpHomeDestacado_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtcmpHomeDestacado_Level_DetailSdt");
        this.f18958m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        p pVar = this.f18958m;
        if (pVar != null) {
            AddObjectProperty("Sdtdestacados", pVar, false, false);
        }
        AddObjectProperty("Imgdestacados", this.f18957l, false, false);
        AddObjectProperty("Imgdestacados_GXI", this.f18955j, false, false);
        AddObjectProperty("Ctime", Short.valueOf(this.f18947b), false, false);
        AddObjectProperty("Cformato", this.f18956k, false, false);
        AddObjectProperty("Sucursalid", Integer.valueOf(this.f18950e), false, false);
        AddObjectProperty("Gxdynprop", this.f18951f, false, false);
    }
}
