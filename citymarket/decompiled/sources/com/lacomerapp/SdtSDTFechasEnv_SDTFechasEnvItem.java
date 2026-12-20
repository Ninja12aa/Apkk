package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTFechasEnv_SDTFechasEnvItem extends com.genexus.xml.c {

    /* renamed from: r, reason: collision with root package name */
    private static HashMap f12780r = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f12781a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f12782b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f12783c;

    /* renamed from: d, reason: collision with root package name */
    protected byte f12784d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12785e;

    /* renamed from: f, reason: collision with root package name */
    protected short f12786f;

    /* renamed from: g, reason: collision with root package name */
    protected short f12787g;

    /* renamed from: h, reason: collision with root package name */
    protected String f12788h;

    /* renamed from: i, reason: collision with root package name */
    protected String f12789i;

    /* renamed from: j, reason: collision with root package name */
    protected String f12790j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f12791k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f12792l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f12793m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12794n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12795o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12796p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12797q;

    public SdtSDTFechasEnv_SDTFechasEnvItem() {
        this(new u0(SdtSDTFechasEnv_SDTFechasEnvItem.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechai(d0.charToDateREST(dVar.k("FechaI")));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Id((short) d0.lval(dVar.k("Id")));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadesc(dVar.k("DiaDesc"));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadescblanco(dVar.k("DiaDescBlanco"));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianum((byte) d0.lval(dVar.k("DiaNum")));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianumblanco((byte) d0.lval(dVar.k("DiaNumBlanco")));
        setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechaimage(dVar.k("FechaImage"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f12780r.get(str);
    }

    public String getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadesc() {
        return this.f12794n;
    }

    public String getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadescblanco() {
        return this.f12795o;
    }

    public byte getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianum() {
        return this.f12783c;
    }

    public byte getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianumblanco() {
        return this.f12784d;
    }

    public Date getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechai() {
        return this.f12791k;
    }

    @k0
    public String getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechaimage() {
        return this.f12797q;
    }

    public String getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechaimage_gxi() {
        return this.f12796p;
    }

    public short getgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Id() {
        return this.f12785e;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12793m = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12791k = d0.nullDate();
        this.f12781a = (byte) 1;
        this.f12782b = (byte) 1;
        this.f12794n = "";
        this.f12795o = "";
        this.f12797q = "";
        this.f12796p = "";
        this.f12788h = "";
        this.f12789i = "";
        this.f12790j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12793m = false;
        this.f12788h = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12787g = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12788h) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12786f = (short) 0;
                this.f12792l = false;
                if (d0.strcmp2(jVar.h0(), "FechaI")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f12791k = d0.nullDate();
                        this.f12781a = (byte) 1;
                    } else {
                        this.f12781a = (byte) 0;
                        this.f12791k = com.genexus.xml.c.localUtil.ymdtod((int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    }
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f12785e = (short) getnumericvalue(jVar.m0());
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaDesc")) {
                    this.f12794n = jVar.m0();
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaDescBlanco")) {
                    this.f12795o = jVar.m0();
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaNum")) {
                    this.f12783c = (byte) getnumericvalue(jVar.m0());
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "DiaNumBlanco")) {
                    this.f12784d = (byte) getnumericvalue(jVar.m0());
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaImage")) {
                    this.f12797q = jVar.m0();
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "FechaImage_GXI")) {
                    this.f12796p = jVar.m0();
                    this.f12792l = true;
                    if (t02 > 0) {
                        this.f12786f = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12792l) {
                    this.f12786f = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12787g = (short) (this.f12787g + 1);
                if (this.f12786f == 0 || this.f12793m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12788h);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12787g * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("FechaI", d0.dateToCharREST(this.f12791k));
        dVar.b("Id", d0.trim(d0.str(this.f12785e, 4, 0)));
        dVar.b("DiaDesc", d0.trim(this.f12794n));
        dVar.b("DiaDescBlanco", d0.trim(this.f12795o));
        dVar.b("DiaNum", d0.trim(d0.str(this.f12783c, 2, 0)));
        dVar.b("DiaNumBlanco", d0.trim(d0.str(this.f12784d, 2, 0)));
        String str = this.f12797q;
        dVar.b("FechaImage", (str == null || str.length() != 0) ? d0.trim(this.f12797q) : h2.r.b(this.f12796p));
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadesc(String str) {
        this.f12782b = (byte) 0;
        this.f12794n = str;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Diadescblanco(String str) {
        this.f12782b = (byte) 0;
        this.f12795o = str;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianum(byte b10) {
        this.f12782b = (byte) 0;
        this.f12783c = b10;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Dianumblanco(byte b10) {
        this.f12782b = (byte) 0;
        this.f12784d = b10;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechai(Date date) {
        this.f12781a = (byte) 0;
        this.f12782b = (byte) 0;
        this.f12791k = date;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechaimage(String str) {
        this.f12782b = (byte) 0;
        this.f12797q = str;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Fechaimage_gxi(String str) {
        this.f12782b = (byte) 0;
        this.f12796p = str;
    }

    public void setgxTv_SdtSDTFechasEnv_SDTFechasEnvItem_Id(short s10) {
        this.f12782b = (byte) 0;
        this.f12785e = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        if (h2.d0.strcmp(r2, "LaComerApp_PerfHorario") != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        r16.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0137, code lost:
    
        if (h2.d0.strcmp(r2, "LaComerApp_PerfHorario") != 0) goto L15;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3 = str2;
        String str4 = str;
        if (d0.strcmp("", str4) == 0) {
            str4 = "SDTFechasEnv.SDTFechasEnvItem";
        }
        kVar.y(str4);
        if (d0.strcmp(d0.left(str3, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str3);
        } else {
            str3 = d0.right(str3, d0.len(str2) - 10);
        }
        if (d0.dateCompare(d0.resetTime(d0.nullDate()), d0.resetTime(this.f12791k)) && this.f12781a == 1) {
            kVar.s("FechaI", "");
        } else {
            this.f12789i = "";
            this.f12790j = d0.trim(d0.str(d0.year(this.f12791k), 10, 0));
            this.f12789i += d0.substring("0000", 1, 4 - d0.len(this.f12790j)) + this.f12790j;
            this.f12789i += "-";
            this.f12790j = d0.trim(d0.str(d0.month(this.f12791k), 10, 0));
            this.f12789i += d0.substring("00", 1, 2 - d0.len(this.f12790j)) + this.f12790j;
            this.f12789i += "-";
            this.f12790j = d0.trim(d0.str(d0.day(this.f12791k), 10, 0));
            String str5 = this.f12789i + d0.substring("00", 1, 2 - d0.len(this.f12790j)) + this.f12790j;
            this.f12789i = str5;
            kVar.s("FechaI", str5);
        }
        kVar.s("Id", d0.trim(d0.str(this.f12785e, 4, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaDesc", this.f12794n);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaDescBlanco", this.f12795o);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaNum", d0.trim(d0.str(this.f12783c, 2, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("DiaNumBlanco", d0.trim(d0.str(this.f12784d, 2, 0)));
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaImage", this.f12797q);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("FechaImage_GXI", this.f12796p);
        if (d0.strcmp(str3, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTFechasEnv_SDTFechasEnvItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTFechasEnv_SDTFechasEnvItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTFechasEnv_SDTFechasEnvItem(u0 u0Var) {
        super(u0Var, "SdtSDTFechasEnv_SDTFechasEnvItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        this.f12789i = "";
        this.f12790j = d0.trim(d0.str(d0.year(this.f12791k), 10, 0));
        this.f12789i += d0.substring("0000", 1, 4 - d0.len(this.f12790j)) + this.f12790j;
        this.f12789i += "-";
        this.f12790j = d0.trim(d0.str(d0.month(this.f12791k), 10, 0));
        this.f12789i += d0.substring("00", 1, 2 - d0.len(this.f12790j)) + this.f12790j;
        this.f12789i += "-";
        this.f12790j = d0.trim(d0.str(d0.day(this.f12791k), 10, 0));
        String str = this.f12789i + d0.substring("00", 1, 2 - d0.len(this.f12790j)) + this.f12790j;
        this.f12789i = str;
        AddObjectProperty("FechaI", str, false, false);
        AddObjectProperty("Id", Short.valueOf(this.f12785e), false, false);
        AddObjectProperty("DiaDesc", this.f12794n, false, false);
        AddObjectProperty("DiaDescBlanco", this.f12795o, false, false);
        AddObjectProperty("DiaNum", Byte.valueOf(this.f12783c), false, false);
        AddObjectProperty("DiaNumBlanco", Byte.valueOf(this.f12784d), false, false);
        AddObjectProperty("FechaImage", this.f12797q, false, false);
        AddObjectProperty("FechaImage_GXI", this.f12796p, false, false);
    }
}
