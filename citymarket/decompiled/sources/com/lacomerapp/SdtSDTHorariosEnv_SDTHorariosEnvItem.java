package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTHorariosEnv_SDTHorariosEnvItem extends com.genexus.xml.c {

    /* renamed from: y, reason: collision with root package name */
    private static HashMap f12845y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12846a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12847b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12848c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12849d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12850e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12851f;

    /* renamed from: g, reason: collision with root package name */
    protected long f12852g;

    /* renamed from: h, reason: collision with root package name */
    protected BigDecimal f12853h;

    /* renamed from: i, reason: collision with root package name */
    protected BigDecimal f12854i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12855j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12856k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12857l;

    /* renamed from: m, reason: collision with root package name */
    protected Date f12858m;

    /* renamed from: n, reason: collision with root package name */
    protected Date f12859n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f12860o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f12861p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12862q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12863r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12864s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12865t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12866u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12867v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12868w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12869x;

    public SdtSDTHorariosEnv_SDTHorariosEnvItem() {
        this(new u0(SdtSDTHorariosEnv_SDTHorariosEnvItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaini(dVar.k("HoraIni"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horafin(dVar.k("HoraFin"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horario(dVar.k("Horario"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Id((short) d0.lval(dVar.k("Id")));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Desc(dVar.k("Desc"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Descblanco(dVar.k("DescBlanco"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaimage(dVar.k("HoraImage"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Activo((byte) d0.lval(dVar.k("Activo")));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costoenvio(dVar.k("CostoEnvio"));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costonum(h2.k.f(dVar.k("CostoNum")));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horcid(d0.lval(dVar.k("HorcId")));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Hora(d0.charToTimeREST(dVar.k("Hora")));
        setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costooriginal(h2.k.f(dVar.k("CostoOriginal")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12845y.get(str);
    }

    public byte getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Activo() {
        return this.f12847b;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costoenvio() {
        return this.f12868w;
    }

    public BigDecimal getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costonum() {
        return this.f12853h;
    }

    public BigDecimal getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costooriginal() {
        return this.f12854i;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Desc() {
        return this.f12865t;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Descblanco() {
        return this.f12866u;
    }

    public Date getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Hora() {
        return this.f12858m;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horafin() {
        return this.f12863r;
    }

    @k0
    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaimage() {
        return this.f12869x;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaimage_gxi() {
        return this.f12867v;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaini() {
        return this.f12862q;
    }

    public String getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horario() {
        return this.f12864s;
    }

    public long getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horcid() {
        return this.f12852g;
    }

    public short getgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Id() {
        return this.f12849d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12861p = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12862q = "";
        this.f12846a = (byte) 1;
        this.f12863r = "";
        this.f12864s = "";
        this.f12865t = "";
        this.f12866u = "";
        this.f12869x = "";
        this.f12867v = "";
        this.f12868w = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f12853h = bigDecimal;
        this.f12858m = d0.resetTime(d0.nullDate());
        this.f12848c = (byte) 1;
        this.f12854i = bigDecimal;
        this.f12855j = "";
        this.f12856k = "";
        this.f12857l = "";
        this.f12859n = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12861p = false;
        this.f12855j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12851f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12855j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12850e = (short) 0;
                this.f12860o = false;
                if (d0.strcmp2(jVar.h0(), "HoraIni")) {
                    this.f12862q = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraFin")) {
                    this.f12863r = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Horario")) {
                    this.f12864s = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f12849d = (short) getnumericvalue(jVar.m0());
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Desc")) {
                    this.f12865t = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DescBlanco")) {
                    this.f12866u = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraImage")) {
                    this.f12869x = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HoraImage_GXI")) {
                    this.f12867v = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Activo")) {
                    this.f12847b = (byte) getnumericvalue(jVar.m0());
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoEnvio")) {
                    this.f12868w = jVar.m0();
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoNum")) {
                    this.f12853h = h2.k.f(jVar.m0());
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "HorcId")) {
                    this.f12852g = getnumericvalue(jVar.m0());
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Hora")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f12858m = d0.resetTime(d0.nullDate());
                        this.f12848c = (byte) 1;
                    } else {
                        this.f12848c = (byte) 0;
                        this.f12858m = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CostoOriginal")) {
                    this.f12854i = h2.k.f(jVar.m0());
                    this.f12860o = true;
                    if (t02 > 0) {
                        this.f12850e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12860o) {
                    this.f12850e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12851f = (short) (this.f12851f + 1);
                if (this.f12850e == 0 || this.f12861p) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12855j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12851f * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("HoraIni", d0.trim(this.f12862q));
        dVar.b("HoraFin", d0.trim(this.f12863r));
        dVar.b("Horario", d0.trim(this.f12864s));
        dVar.b("Id", d0.trim(d0.str(this.f12849d, 4, 0)));
        dVar.b("Desc", d0.trim(this.f12865t));
        dVar.b("DescBlanco", d0.trim(this.f12866u));
        String str = this.f12869x;
        dVar.b("HoraImage", (str == null || str.length() != 0) ? d0.trim(this.f12869x) : h2.r.b(this.f12867v));
        dVar.b("Activo", d0.trim(d0.str(this.f12847b, 1, 0)));
        dVar.b("CostoEnvio", d0.trim(this.f12868w));
        dVar.b("CostoNum", d0.trim(d0.str(this.f12853h, 12, 2)));
        dVar.b("HorcId", d0.trim(d0.str(this.f12852g, 10, 0)));
        dVar.b("Hora", d0.timeToCharREST(this.f12858m));
        dVar.b("CostoOriginal", d0.trim(d0.str(this.f12854i, 12, 2)));
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Activo(byte b10) {
        this.f12846a = (byte) 0;
        this.f12847b = b10;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costoenvio(String str) {
        this.f12846a = (byte) 0;
        this.f12868w = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costonum(BigDecimal bigDecimal) {
        this.f12846a = (byte) 0;
        this.f12853h = bigDecimal;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Costooriginal(BigDecimal bigDecimal) {
        this.f12846a = (byte) 0;
        this.f12854i = bigDecimal;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Desc(String str) {
        this.f12846a = (byte) 0;
        this.f12865t = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Descblanco(String str) {
        this.f12846a = (byte) 0;
        this.f12866u = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Hora(Date date) {
        this.f12848c = (byte) 0;
        this.f12846a = (byte) 0;
        this.f12858m = date;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horafin(String str) {
        this.f12846a = (byte) 0;
        this.f12863r = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaimage(String str) {
        this.f12846a = (byte) 0;
        this.f12869x = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaimage_gxi(String str) {
        this.f12846a = (byte) 0;
        this.f12867v = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horaini(String str) {
        this.f12846a = (byte) 0;
        this.f12862q = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horario(String str) {
        this.f12846a = (byte) 0;
        this.f12864s = str;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Horcid(long j10) {
        this.f12846a = (byte) 0;
        this.f12852g = j10;
    }

    public void setgxTv_SdtSDTHorariosEnv_SDTHorariosEnvItem_Id(short s10) {
        this.f12846a = (byte) 0;
        this.f12849d = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0135, code lost:
    
        if (h2.d0.strcmp(r2, "LaComerApp_PerfHorario") != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0137, code lost:
    
        r17.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x02eb, code lost:
    
        if (h2.d0.strcmp(r2, "LaComerApp_PerfHorario") != 0) goto L51;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3 = str2;
        String str4 = str;
        if (d0.strcmp("", str4) == 0) {
            str4 = "SDTHorariosEnv.SDTHorariosEnvItem";
        }
        kVar.y(str4);
        if (d0.strcmp(d0.left(str3, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str3);
        } else {
            str3 = d0.right(str3, d0.len(str2) - 10);
        }
        kVar.s("HoraIni", this.f12862q);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraFin", this.f12863r);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Horario", this.f12864s);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Id", d0.trim(d0.str(this.f12849d, 4, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Desc", this.f12865t);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DescBlanco", this.f12866u);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraImage", this.f12869x);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HoraImage_GXI", this.f12867v);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Activo", d0.trim(d0.str(this.f12847b, 1, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CostoEnvio", this.f12868w);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CostoNum", d0.trim(d0.strNoRound(this.f12853h, 12, 2)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("HorcId", d0.trim(d0.str(this.f12852g, 10, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f12858m) && this.f12848c == 1) {
            kVar.s("Hora", "");
        } else {
            this.f12856k = "";
            this.f12857l = d0.trim(d0.str(d0.year(this.f12858m), 10, 0));
            this.f12856k += d0.substring("0000", 1, 4 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k += "-";
            this.f12857l = d0.trim(d0.str(d0.month(this.f12858m), 10, 0));
            this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k += "-";
            this.f12857l = d0.trim(d0.str(d0.day(this.f12858m), 10, 0));
            this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k += "T";
            this.f12857l = d0.trim(d0.str(d0.hour(this.f12858m), 10, 0));
            this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k += ":";
            this.f12857l = d0.trim(d0.str(d0.minute(this.f12858m), 10, 0));
            this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k += ":";
            this.f12857l = d0.trim(d0.str(d0.second(this.f12858m), 10, 0));
            String str5 = this.f12856k + d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
            this.f12856k = str5;
            kVar.s("Hora", str5);
        }
        kVar.s("CostoOriginal", d0.trim(d0.strNoRound(this.f12854i, 12, 2)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTHorariosEnv_SDTHorariosEnvItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTHorariosEnv_SDTHorariosEnvItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTHorariosEnv_SDTHorariosEnvItem(u0 u0Var) {
        super(u0Var, "SdtSDTHorariosEnv_SDTHorariosEnvItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("HoraIni", this.f12862q, false, false);
        AddObjectProperty("HoraFin", this.f12863r, false, false);
        AddObjectProperty("Horario", this.f12864s, false, false);
        AddObjectProperty("Id", Short.valueOf(this.f12849d), false, false);
        AddObjectProperty("Desc", this.f12865t, false, false);
        AddObjectProperty("DescBlanco", this.f12866u, false, false);
        AddObjectProperty("HoraImage", this.f12869x, false, false);
        AddObjectProperty("HoraImage_GXI", this.f12867v, false, false);
        AddObjectProperty("Activo", Byte.valueOf(this.f12847b), false, false);
        AddObjectProperty("CostoEnvio", this.f12868w, false, false);
        AddObjectProperty("CostoNum", this.f12853h, false, false);
        AddObjectProperty("HorcId", Long.valueOf(this.f12852g), false, false);
        this.f12859n = this.f12858m;
        this.f12856k = "";
        this.f12857l = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f12856k += d0.substring("0000", 1, 4 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k += "-";
        this.f12857l = d0.trim(d0.str(d0.month(this.f12859n), 10, 0));
        this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k += "-";
        this.f12857l = d0.trim(d0.str(d0.day(this.f12859n), 10, 0));
        this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k += "T";
        this.f12857l = d0.trim(d0.str(d0.hour(this.f12859n), 10, 0));
        this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k += ":";
        this.f12857l = d0.trim(d0.str(d0.minute(this.f12859n), 10, 0));
        this.f12856k += d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k += ":";
        this.f12857l = d0.trim(d0.str(d0.second(this.f12859n), 10, 0));
        String str = this.f12856k + d0.substring("00", 1, 2 - d0.len(this.f12857l)) + this.f12857l;
        this.f12856k = str;
        AddObjectProperty("Hora", str, false, false);
        AddObjectProperty("CostoOriginal", this.f12854i, false, false);
    }
}
