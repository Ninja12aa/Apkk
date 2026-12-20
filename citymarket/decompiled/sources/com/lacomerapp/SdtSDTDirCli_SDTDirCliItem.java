package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTDirCli_SDTDirCliItem extends com.genexus.xml.c {
    private static HashMap D = new HashMap();
    protected String A;
    protected String B;
    protected String C;

    /* renamed from: a, reason: collision with root package name */
    protected byte f12694a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12695b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12696c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12697d;

    /* renamed from: e, reason: collision with root package name */
    protected long f12698e;

    /* renamed from: f, reason: collision with root package name */
    protected long f12699f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12700g;

    /* renamed from: h, reason: collision with root package name */
    protected long f12701h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f12702i;

    /* renamed from: j, reason: collision with root package name */
    protected BigDecimal f12703j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12704k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12705l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12706m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12707n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12708o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12709p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12710q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12711r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12712s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12713t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12714u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12715v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12716w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12717x;

    /* renamed from: y, reason: collision with root package name */
    protected String f12718y;

    /* renamed from: z, reason: collision with root package name */
    protected String f12719z;

    public SdtSDTDirCli_SDTDirCliItem() {
        this(new u0(SdtSDTDirCli_SDTDirCliItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) D.get(str);
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Calle() {
        return this.f12713t;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Clielatitud() {
        return this.f12708o;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Clielongitud() {
        return this.f12709p;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Colonia() {
        return this.f12715v;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Cp() {
        return this.f12716w;
    }

    public long getgxTv_SdtSDTDirCli_SDTDirCliItem_Dircid() {
        return this.f12698e;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Dircomp() {
        return this.f12719z;
    }

    @k0
    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Dirimage() {
        return this.C;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Dirimage_gxi() {
        return this.B;
    }

    public BigDecimal getgxTv_SdtSDTDirCli_SDTDirCliItem_Distancia() {
        return this.f12702i;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Encalle() {
        return this.f12714u;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Estado() {
        return this.f12717x;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Imagen() {
        return this.A;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Municipio() {
        return this.f12718y;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Nombredir() {
        return this.f12707n;
    }

    public short getgxTv_SdtSDTDirCli_SDTDirCliItem_Principal() {
        return this.f12695b;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Succdes() {
        return this.f12710q;
    }

    public long getgxTv_SdtSDTDirCli_SDTDirCliItem_Succid() {
        return this.f12699f;
    }

    public long getgxTv_SdtSDTDirCli_SDTDirCliItem_Succidvirtual() {
        return this.f12700g;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Succlatitud() {
        return this.f12711r;
    }

    public String getgxTv_SdtSDTDirCli_SDTDirCliItem_Succlongitud() {
        return this.f12712s;
    }

    public BigDecimal getgxTv_SdtSDTDirCli_SDTDirCliItem_Tipdir() {
        return this.f12703j;
    }

    public long getgxTv_SdtSDTDirCli_SDTDirCliItem_Zonaid() {
        return this.f12701h;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12706m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12694a = (byte) 1;
        this.f12707n = "";
        this.f12708o = "";
        this.f12709p = "";
        this.f12710q = "";
        this.f12711r = "";
        this.f12712s = "";
        this.f12713t = "";
        this.f12714u = "";
        this.f12715v = "";
        this.f12716w = "";
        this.f12717x = "";
        this.f12718y = "";
        this.f12719z = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12702i = bigDecimal;
        this.f12703j = bigDecimal;
        this.A = "";
        this.C = "";
        this.B = "";
        this.f12704k = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12706m = false;
        this.f12704k = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12697d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12704k) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12696c = (short) 0;
                this.f12705l = false;
                if (d0.strcmp2(jVar.h0(), "dircId")) {
                    this.f12698e = getnumericvalue(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "nombreDir")) {
                    this.f12707n = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieLatitud")) {
                    this.f12708o = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieLongitud")) {
                    this.f12709p = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succId")) {
                    this.f12699f = getnumericvalue(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succIdVirtual")) {
                    this.f12700g = getnumericvalue(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succDes")) {
                    this.f12710q = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succLatitud")) {
                    this.f12711r = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "succLongitud")) {
                    this.f12712s = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "calle")) {
                    this.f12713t = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "enCalle")) {
                    this.f12714u = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "colonia")) {
                    this.f12715v = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "cp")) {
                    this.f12716w = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estado")) {
                    this.f12717x = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "municipio")) {
                    this.f12718y = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "zonaId")) {
                    this.f12701h = getnumericvalue(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DirComp")) {
                    this.f12719z = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Distancia")) {
                    this.f12702i = h2.k.f(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipdir")) {
                    this.f12703j = h2.k.f(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "imagen")) {
                    this.A = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dirImage")) {
                    this.C = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "dirImage_GXI")) {
                    this.B = jVar.m0();
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "principal")) {
                    this.f12695b = (short) getnumericvalue(jVar.m0());
                    this.f12705l = true;
                    if (t02 > 0) {
                        this.f12696c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12705l) {
                    this.f12696c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12697d = (short) (this.f12697d + 1);
                if (this.f12696c == 0 || this.f12706m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12704k);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12697d * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("dircId", d0.trim(d0.str(this.f12698e, 10, 0)));
        dVar.b("nombreDir", d0.trim(this.f12707n));
        dVar.b("clieLatitud", d0.trim(this.f12708o));
        dVar.b("clieLongitud", d0.trim(this.f12709p));
        dVar.b("succId", d0.trim(d0.str(this.f12699f, 10, 0)));
        dVar.b("succIdVirtual", d0.trim(d0.str(this.f12700g, 10, 0)));
        dVar.b("succDes", d0.trim(this.f12710q));
        dVar.b("succLatitud", d0.trim(this.f12711r));
        dVar.b("succLongitud", d0.trim(this.f12712s));
        dVar.b("calle", d0.trim(this.f12713t));
        dVar.b("enCalle", d0.trim(this.f12714u));
        dVar.b("colonia", d0.trim(this.f12715v));
        dVar.b("cp", d0.trim(this.f12716w));
        dVar.b("estado", d0.trim(this.f12717x));
        dVar.b("municipio", d0.trim(this.f12718y));
        dVar.b("zonaId", d0.trim(d0.str(this.f12701h, 10, 0)));
        dVar.b("DirComp", d0.trim(this.f12719z));
        dVar.b("Distancia", d0.trim(d0.str(this.f12702i, 12, 4)));
        dVar.b("tipdir", d0.trim(d0.str(this.f12703j, 10, 5)));
        dVar.b("imagen", d0.trim(this.A));
        String str = this.C;
        dVar.b("dirImage", (str == null || str.length() != 0) ? d0.trim(this.C) : h2.r.b(this.B));
        dVar.b("principal", d0.trim(d0.str(this.f12695b, 4, 0)));
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Calle(String str) {
        this.f12694a = (byte) 0;
        this.f12713t = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Clielatitud(String str) {
        this.f12694a = (byte) 0;
        this.f12708o = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Clielongitud(String str) {
        this.f12694a = (byte) 0;
        this.f12709p = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Colonia(String str) {
        this.f12694a = (byte) 0;
        this.f12715v = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Cp(String str) {
        this.f12694a = (byte) 0;
        this.f12716w = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Dircid(long j10) {
        this.f12694a = (byte) 0;
        this.f12698e = j10;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Dircomp(String str) {
        this.f12694a = (byte) 0;
        this.f12719z = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Dirimage(String str) {
        this.f12694a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Dirimage_gxi(String str) {
        this.f12694a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Distancia(BigDecimal bigDecimal) {
        this.f12694a = (byte) 0;
        this.f12702i = bigDecimal;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Encalle(String str) {
        this.f12694a = (byte) 0;
        this.f12714u = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Estado(String str) {
        this.f12694a = (byte) 0;
        this.f12717x = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Imagen(String str) {
        this.f12694a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Municipio(String str) {
        this.f12694a = (byte) 0;
        this.f12718y = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Nombredir(String str) {
        this.f12694a = (byte) 0;
        this.f12707n = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Principal(short s10) {
        this.f12694a = (byte) 0;
        this.f12695b = s10;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Succdes(String str) {
        this.f12694a = (byte) 0;
        this.f12710q = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Succid(long j10) {
        this.f12694a = (byte) 0;
        this.f12699f = j10;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Succidvirtual(long j10) {
        this.f12694a = (byte) 0;
        this.f12700g = j10;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Succlatitud(String str) {
        this.f12694a = (byte) 0;
        this.f12711r = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Succlongitud(String str) {
        this.f12694a = (byte) 0;
        this.f12712s = str;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Tipdir(BigDecimal bigDecimal) {
        this.f12694a = (byte) 0;
        this.f12703j = bigDecimal;
    }

    public void setgxTv_SdtSDTDirCli_SDTDirCliItem_Zonaid(long j10) {
        this.f12694a = (byte) 0;
        this.f12701h = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTDirCli.SDTDirCliItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("dircId", d0.trim(d0.str(this.f12698e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("nombreDir", this.f12707n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieLatitud", this.f12708o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieLongitud", this.f12709p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succId", d0.trim(d0.str(this.f12699f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succIdVirtual", d0.trim(d0.str(this.f12700g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succDes", this.f12710q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succLatitud", this.f12711r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("succLongitud", this.f12712s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("calle", this.f12713t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("enCalle", this.f12714u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("colonia", this.f12715v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("cp", this.f12716w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estado", this.f12717x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("municipio", this.f12718y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("zonaId", d0.trim(d0.str(this.f12701h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DirComp", this.f12719z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Distancia", d0.trim(d0.strNoRound(this.f12702i, 12, 4)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipdir", d0.trim(d0.strNoRound(this.f12703j, 10, 5)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("imagen", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dirImage", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("dirImage_GXI", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("principal", d0.trim(d0.str(this.f12695b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTDirCli_SDTDirCliItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTDirCli_SDTDirCliItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTDirCli_SDTDirCliItem(u0 u0Var) {
        super(u0Var, "SdtSDTDirCli_SDTDirCliItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("dircId", Long.valueOf(this.f12698e), false, false);
        AddObjectProperty("nombreDir", this.f12707n, false, false);
        AddObjectProperty("clieLatitud", this.f12708o, false, false);
        AddObjectProperty("clieLongitud", this.f12709p, false, false);
        AddObjectProperty("succId", Long.valueOf(this.f12699f), false, false);
        AddObjectProperty("succIdVirtual", Long.valueOf(this.f12700g), false, false);
        AddObjectProperty("succDes", this.f12710q, false, false);
        AddObjectProperty("succLatitud", this.f12711r, false, false);
        AddObjectProperty("succLongitud", this.f12712s, false, false);
        AddObjectProperty("calle", this.f12713t, false, false);
        AddObjectProperty("enCalle", this.f12714u, false, false);
        AddObjectProperty("colonia", this.f12715v, false, false);
        AddObjectProperty("cp", this.f12716w, false, false);
        AddObjectProperty("estado", this.f12717x, false, false);
        AddObjectProperty("municipio", this.f12718y, false, false);
        AddObjectProperty("zonaId", Long.valueOf(this.f12701h), false, false);
        AddObjectProperty("DirComp", this.f12719z, false, false);
        AddObjectProperty("Distancia", this.f12702i, false, false);
        AddObjectProperty("tipdir", this.f12703j, false, false);
        AddObjectProperty("imagen", this.A, false, false);
        AddObjectProperty("dirImage", this.C, false, false);
        AddObjectProperty("dirImage_GXI", this.B, false, false);
        AddObjectProperty("principal", Short.valueOf(this.f12695b), false, false);
    }
}
