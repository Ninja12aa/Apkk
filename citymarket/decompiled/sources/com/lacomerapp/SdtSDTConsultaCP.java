package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTConsultaCP extends com.genexus.xml.c {

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f12433n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12434a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12435b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12436c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12437d;

    /* renamed from: e, reason: collision with root package name */
    protected long f12438e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12439f;

    /* renamed from: g, reason: collision with root package name */
    protected String f12440g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12441h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12442i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12443j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12444k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12445l;

    /* renamed from: m, reason: collision with root package name */
    protected h2.p f12446m;

    public SdtSDTConsultaCP() {
        this(new u0(SdtSDTConsultaCP.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12433n.get(str);
    }

    public String getgxTv_SdtSDTConsultaCP_Estado() {
        return this.f12443j;
    }

    public long getgxTv_SdtSDTConsultaCP_Estatus() {
        return this.f12439f;
    }

    public h2.p getgxTv_SdtSDTConsultaCP_Listacoloniavo() {
        if (this.f12446m == null) {
            this.f12446m = new h2.p(SdtSDTConsultaCP_listaColoniaVOItem.class, "SDTConsultaCP.listaColoniaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f12434a = (byte) 0;
        this.f12435b = (byte) 0;
        return this.f12446m;
    }

    public boolean getgxTv_SdtSDTConsultaCP_Listacoloniavo_IsNull() {
        return this.f12446m == null;
    }

    public byte getgxTv_SdtSDTConsultaCP_Listacoloniavo_N() {
        return this.f12434a;
    }

    public String getgxTv_SdtSDTConsultaCP_Mensaje() {
        return this.f12445l;
    }

    public String getgxTv_SdtSDTConsultaCP_Municipio() {
        return this.f12444k;
    }

    public long getgxTv_SdtSDTConsultaCP_Zonaid() {
        return this.f12438e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12442i = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12434a = (byte) 1;
        this.f12435b = (byte) 1;
        this.f12443j = "";
        this.f12444k = "";
        this.f12445l = "";
        this.f12440g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12442i = false;
        this.f12440g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12437d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12440g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12436c = (short) 0;
                this.f12441h = false;
                if (d0.strcmp2(jVar.h0(), "listaColoniaVO")) {
                    if (this.f12446m == null) {
                        this.f12446m = new h2.p(SdtSDTConsultaCP_listaColoniaVOItem.class, "SDTConsultaCP.listaColoniaVOItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.f12446m.T(jVar, "listaColoniaVO", "listaColoniaVOItem");
                    }
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "listaColoniaVO")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "estado")) {
                    this.f12443j = jVar.m0();
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "municipio")) {
                    this.f12444k = jVar.m0();
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "mensaje")) {
                    this.f12445l = jVar.m0();
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaId")) {
                    this.f12438e = getnumericvalue(jVar.m0());
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatus")) {
                    this.f12439f = getnumericvalue(jVar.m0());
                    this.f12441h = true;
                    if (t02 > 0) {
                        this.f12436c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12441h) {
                    this.f12436c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12437d = (short) (this.f12437d + 1);
                if (this.f12436c == 0 || this.f12442i) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12440g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12437d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTConsultaCP_Estado(String str) {
        this.f12435b = (byte) 0;
        this.f12443j = str;
    }

    public void setgxTv_SdtSDTConsultaCP_Estatus(long j10) {
        this.f12435b = (byte) 0;
        this.f12439f = j10;
    }

    public void setgxTv_SdtSDTConsultaCP_Listacoloniavo(h2.p pVar) {
        this.f12434a = (byte) 0;
        this.f12435b = (byte) 0;
        this.f12446m = pVar;
    }

    public void setgxTv_SdtSDTConsultaCP_Listacoloniavo_SetNull() {
        this.f12434a = (byte) 1;
        this.f12446m = null;
    }

    public void setgxTv_SdtSDTConsultaCP_Mensaje(String str) {
        this.f12435b = (byte) 0;
        this.f12445l = str;
    }

    public void setgxTv_SdtSDTConsultaCP_Municipio(String str) {
        this.f12435b = (byte) 0;
        this.f12444k = str;
    }

    public void setgxTv_SdtSDTConsultaCP_Zonaid(long j10) {
        this.f12435b = (byte) 0;
        this.f12438e = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTConsultaCP";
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
        if (this.f12446m != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.f12446m.f0(kVar, "listaColoniaVO", str3, "listaColoniaVOItem", str3);
        }
        kVar.s("estado", this.f12443j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("municipio", this.f12444k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("mensaje", this.f12445l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaId", d0.trim(d0.str(this.f12438e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatus", d0.trim(d0.str(this.f12439f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTConsultaCP(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTConsultaCP");
        this.f12446m = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTConsultaCP(u0 u0Var) {
        super(u0Var, "SdtSDTConsultaCP");
        this.f12446m = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.f12446m;
        if (pVar != null) {
            AddObjectProperty("listaColoniaVO", pVar, false, false);
        }
        AddObjectProperty("estado", this.f12443j, false, false);
        AddObjectProperty("municipio", this.f12444k, false, false);
        AddObjectProperty("mensaje", this.f12445l, false, false);
        AddObjectProperty("zonaId", Long.valueOf(this.f12438e), false, false);
        AddObjectProperty("estatus", Long.valueOf(this.f12439f), false, false);
    }
}
