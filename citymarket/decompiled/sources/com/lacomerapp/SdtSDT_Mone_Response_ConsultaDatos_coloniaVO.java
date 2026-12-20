package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDT_Mone_Response_ConsultaDatos_coloniaVO extends com.genexus.xml.c {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f14329q = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14330a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14331b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14332c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14333d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f14334e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f14335f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14336g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14337h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14338i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14339j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14340k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14341l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14342m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14343n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14344o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14345p;

    public SdtSDT_Mone_Response_ConsultaDatos_coloniaVO() {
        this(new u0(SdtSDT_Mone_Response_ConsultaDatos_coloniaVO.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14329q.get(str);
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Ciudad() {
        return this.f14337h;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Clave() {
        return this.f14344o;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Costoservicio() {
        return this.f14336g;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Descripcion() {
        return this.f14341l;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Estado() {
        return this.f14338i;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Pais() {
        return this.f14339j;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Succid() {
        return this.f14340k;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonacvelada() {
        return this.f14342m;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonadigtel() {
        return this.f14345p;
    }

    public String getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonaid() {
        return this.f14343n;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14336g = "";
        this.f14330a = (byte) 1;
        this.f14337h = "";
        this.f14338i = "";
        this.f14339j = "";
        this.f14340k = "";
        this.f14341l = "";
        this.f14342m = "";
        this.f14343n = "";
        this.f14344o = "";
        this.f14345p = "";
        this.f14333d = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14335f = false;
        this.f14333d = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14332c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14333d) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14331b = (short) 0;
                this.f14334e = false;
                if (d0.strcmp2(jVar.h0(), "costoServicio")) {
                    this.f14336g = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ciudad")) {
                    this.f14337h = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estado")) {
                    this.f14338i = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pais")) {
                    this.f14339j = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f14340k = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "descripcion")) {
                    this.f14341l = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaCveLada")) {
                    this.f14342m = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaId")) {
                    this.f14343n = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clave")) {
                    this.f14344o = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaDigTel")) {
                    this.f14345p = jVar.m0();
                    this.f14334e = true;
                    if (t02 > 0) {
                        this.f14331b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14334e) {
                    this.f14331b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14332c = (short) (this.f14332c + 1);
                if (this.f14331b == 0 || this.f14335f) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14333d);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14332c * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Ciudad(String str) {
        this.f14330a = (byte) 0;
        this.f14337h = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Clave(String str) {
        this.f14330a = (byte) 0;
        this.f14344o = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Costoservicio(String str) {
        this.f14330a = (byte) 0;
        this.f14336g = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Descripcion(String str) {
        this.f14330a = (byte) 0;
        this.f14341l = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Estado(String str) {
        this.f14330a = (byte) 0;
        this.f14338i = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Pais(String str) {
        this.f14330a = (byte) 0;
        this.f14339j = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Succid(String str) {
        this.f14330a = (byte) 0;
        this.f14340k = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonacvelada(String str) {
        this.f14330a = (byte) 0;
        this.f14342m = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonadigtel(String str) {
        this.f14330a = (byte) 0;
        this.f14345p = str;
    }

    public void setgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Zonaid(String str) {
        this.f14330a = (byte) 0;
        this.f14343n = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDT_Mone_Response_ConsultaDatos_coloniaVO(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDT_Mone_Response_ConsultaDatos_coloniaVO");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDT_Mone_Response_ConsultaDatos.coloniaVO";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("costoServicio", this.f14336g);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ciudad", this.f14337h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estado", this.f14338i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pais", this.f14339j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", this.f14340k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("descripcion", this.f14341l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaCveLada", this.f14342m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaId", this.f14343n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clave", this.f14344o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaDigTel", this.f14345p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDT_Mone_Response_ConsultaDatos_coloniaVO(u0 u0Var) {
        super(u0Var, "SdtSDT_Mone_Response_ConsultaDatos_coloniaVO");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("costoServicio", this.f14336g, false, false);
        AddObjectProperty("ciudad", this.f14337h, false, false);
        AddObjectProperty("estado", this.f14338i, false, false);
        AddObjectProperty("pais", this.f14339j, false, false);
        AddObjectProperty("succId", this.f14340k, false, false);
        AddObjectProperty("descripcion", this.f14341l, false, false);
        AddObjectProperty("zonaCveLada", this.f14342m, false, false);
        AddObjectProperty("zonaId", this.f14343n, false, false);
        AddObjectProperty("clave", this.f14344o, false, false);
        AddObjectProperty("zonaDigTel", this.f14345p, false, false);
    }
}
