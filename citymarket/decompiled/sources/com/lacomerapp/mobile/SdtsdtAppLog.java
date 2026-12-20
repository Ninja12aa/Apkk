package com.lacomerapp.mobile;

import com.genexus.xml.j;
import h2.d0;
import h2.f0;
import h2.g;
import h2.k;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtsdtAppLog extends com.genexus.xml.c {
    private static HashMap C = new HashMap();
    protected String A;
    protected String B;

    /* renamed from: a, reason: collision with root package name */
    protected byte f18973a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f18974b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f18975c;

    /* renamed from: d, reason: collision with root package name */
    protected short f18976d;

    /* renamed from: e, reason: collision with root package name */
    protected short f18977e;

    /* renamed from: f, reason: collision with root package name */
    protected short f18978f;

    /* renamed from: g, reason: collision with root package name */
    protected long f18979g;

    /* renamed from: h, reason: collision with root package name */
    protected long f18980h;

    /* renamed from: i, reason: collision with root package name */
    protected long f18981i;

    /* renamed from: j, reason: collision with root package name */
    protected long f18982j;

    /* renamed from: k, reason: collision with root package name */
    protected String f18983k;

    /* renamed from: l, reason: collision with root package name */
    protected String f18984l;

    /* renamed from: m, reason: collision with root package name */
    protected String f18985m;

    /* renamed from: n, reason: collision with root package name */
    protected String f18986n;

    /* renamed from: o, reason: collision with root package name */
    protected Date f18987o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f18988p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f18989q;

    /* renamed from: r, reason: collision with root package name */
    protected String f18990r;

    /* renamed from: s, reason: collision with root package name */
    protected String f18991s;

    /* renamed from: t, reason: collision with root package name */
    protected String f18992t;

    /* renamed from: u, reason: collision with root package name */
    protected String f18993u;

    /* renamed from: v, reason: collision with root package name */
    protected String f18994v;

    /* renamed from: w, reason: collision with root package name */
    protected String f18995w;

    /* renamed from: x, reason: collision with root package name */
    protected String f18996x;

    /* renamed from: y, reason: collision with root package name */
    protected String f18997y;

    /* renamed from: z, reason: collision with root package name */
    protected String f18998z;

    public SdtsdtAppLog() {
        this(new u0(SdtsdtAppLog.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) C.get(str);
    }

    public String getgxTv_SdtsdtAppLog_Applogagrupa() {
        return this.f18992t;
    }

    public String getgxTv_SdtsdtAppLog_Applogappbase() {
        return this.f18998z;
    }

    public String getgxTv_SdtsdtAppLog_Applogappvercode() {
        return this.f18996x;
    }

    public String getgxTv_SdtsdtAppLog_Applogappvername() {
        return this.f18997y;
    }

    public long getgxTv_SdtsdtAppLog_Applogcarritoid() {
        return this.f18981i;
    }

    public String getgxTv_SdtsdtAppLog_Applogcontext() {
        return this.f18995w;
    }

    public String getgxTv_SdtsdtAppLog_Applogdeviceid() {
        return this.f18994v;
    }

    public String getgxTv_SdtsdtAppLog_Applogemail() {
        return this.B;
    }

    public String getgxTv_SdtsdtAppLog_Apploggeo() {
        return this.f18983k;
    }

    public short getgxTv_SdtsdtAppLog_Apploglevel() {
        return this.f18976d;
    }

    public Date getgxTv_SdtsdtAppLog_Applognow() {
        return this.f18987o;
    }

    public String getgxTv_SdtsdtAppLog_Applogobject() {
        return this.f18993u;
    }

    public String getgxTv_SdtsdtAppLog_Applogos() {
        return this.A;
    }

    public long getgxTv_SdtsdtAppLog_Applogpedidoid() {
        return this.f18980h;
    }

    public byte getgxTv_SdtsdtAppLog_Applogsmartdevice() {
        return this.f18975c;
    }

    public long getgxTv_SdtsdtAppLog_Applogsucursalid() {
        return this.f18982j;
    }

    public String getgxTv_SdtsdtAppLog_Applogtext() {
        return this.f18990r;
    }

    public String getgxTv_SdtsdtAppLog_Apploguser() {
        return this.f18991s;
    }

    public long getgxTv_SdtsdtAppLog_Apploguserid() {
        return this.f18979g;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f18989q = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f18991s = "";
        this.f18973a = (byte) 1;
        this.f18992t = "";
        this.f18987o = d0.nullDate();
        this.f18974b = (byte) 1;
        this.f18993u = "";
        this.f18990r = "";
        this.f18994v = "";
        this.f18995w = "";
        this.f18983k = "";
        this.f18996x = "";
        this.f18997y = "";
        this.f18998z = "";
        this.A = "";
        this.B = "";
        this.f18984l = "";
        this.f18985m = "";
        this.f18986n = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(j jVar, String str) {
        this.f18989q = false;
        this.f18984l = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f18978f = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f18984l) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f18977e = (short) 0;
                this.f18988p = false;
                if (d0.strcmp2(jVar.h0(), "AppLogUser")) {
                    this.f18991s = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogAgrupa")) {
                    this.f18992t = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogLevel")) {
                    this.f18976d = (short) getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogNow")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f18987o = d0.nullDate();
                        this.f18974b = (byte) 1;
                    } else {
                        this.f18974b = (byte) 0;
                        this.f18987o = com.genexus.xml.c.localUtil.ymdtod((int) k.b(g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (int) k.b(g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (int) k.b(g.a0(d0.substring(jVar.m0(), 9, 2), ".")));
                    }
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogObject")) {
                    this.f18993u = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogText")) {
                    this.f18990r = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogUserId")) {
                    this.f18979g = getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogPedidoId")) {
                    this.f18980h = getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogCarritoId")) {
                    this.f18981i = getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogSucursalId")) {
                    this.f18982j = getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogDeviceId")) {
                    this.f18994v = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogContext")) {
                    this.f18995w = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogGeo")) {
                    this.f18983k = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogSmartDevice")) {
                    this.f18975c = (byte) getnumericvalue(jVar.m0());
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogAppVerCode")) {
                    this.f18996x = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogAppVerName")) {
                    this.f18997y = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogAppBase")) {
                    this.f18998z = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogOs")) {
                    this.A = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "AppLogEmail")) {
                    this.B = jVar.m0();
                    this.f18988p = true;
                    if (t02 > 0) {
                        this.f18977e = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f18988p) {
                    this.f18977e = (short) 1;
                    t02 = jVar.t0();
                }
                this.f18978f = (short) (this.f18978f + 1);
                if (this.f18977e == 0 || this.f18989q) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f18984l);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f18978f * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtsdtAppLog_Applogagrupa(String str) {
        this.f18973a = (byte) 0;
        this.f18992t = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogappbase(String str) {
        this.f18973a = (byte) 0;
        this.f18998z = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogappvercode(String str) {
        this.f18973a = (byte) 0;
        this.f18996x = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogappvername(String str) {
        this.f18973a = (byte) 0;
        this.f18997y = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogcarritoid(long j10) {
        this.f18973a = (byte) 0;
        this.f18981i = j10;
    }

    public void setgxTv_SdtsdtAppLog_Applogcontext(String str) {
        this.f18973a = (byte) 0;
        this.f18995w = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogdeviceid(String str) {
        this.f18973a = (byte) 0;
        this.f18994v = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogemail(String str) {
        this.f18973a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtsdtAppLog_Apploggeo(String str) {
        this.f18973a = (byte) 0;
        this.f18983k = str;
    }

    public void setgxTv_SdtsdtAppLog_Apploglevel(short s10) {
        this.f18973a = (byte) 0;
        this.f18976d = s10;
    }

    public void setgxTv_SdtsdtAppLog_Applognow(Date date) {
        this.f18974b = (byte) 0;
        this.f18973a = (byte) 0;
        this.f18987o = date;
    }

    public void setgxTv_SdtsdtAppLog_Applogobject(String str) {
        this.f18973a = (byte) 0;
        this.f18993u = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogos(String str) {
        this.f18973a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtsdtAppLog_Applogpedidoid(long j10) {
        this.f18973a = (byte) 0;
        this.f18980h = j10;
    }

    public void setgxTv_SdtsdtAppLog_Applogsmartdevice(byte b10) {
        this.f18973a = (byte) 0;
        this.f18975c = b10;
    }

    public void setgxTv_SdtsdtAppLog_Applogsucursalid(long j10) {
        this.f18973a = (byte) 0;
        this.f18982j = j10;
    }

    public void setgxTv_SdtsdtAppLog_Applogtext(String str) {
        this.f18973a = (byte) 0;
        this.f18990r = str;
    }

    public void setgxTv_SdtsdtAppLog_Apploguser(String str) {
        this.f18973a = (byte) 0;
        this.f18991s = str;
    }

    public void setgxTv_SdtsdtAppLog_Apploguserid(long j10) {
        this.f18973a = (byte) 0;
        this.f18979g = j10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        r11.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L27;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "sdtAppLog";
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
        kVar.s("AppLogUser", this.f18991s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogAgrupa", this.f18992t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogLevel", d0.trim(d0.str(this.f18976d, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.resetTime(d0.nullDate()), d0.resetTime(this.f18987o)) && this.f18974b == 1) {
            kVar.s("AppLogNow", "");
        } else {
            this.f18985m = "";
            this.f18986n = d0.trim(d0.str(d0.year(this.f18987o), 10, 0));
            this.f18985m += d0.substring("0000", 1, 4 - d0.len(this.f18986n)) + this.f18986n;
            this.f18985m += "-";
            this.f18986n = d0.trim(d0.str(d0.month(this.f18987o), 10, 0));
            this.f18985m += d0.substring("00", 1, 2 - d0.len(this.f18986n)) + this.f18986n;
            this.f18985m += "-";
            this.f18986n = d0.trim(d0.str(d0.day(this.f18987o), 10, 0));
            String str3 = this.f18985m + d0.substring("00", 1, 2 - d0.len(this.f18986n)) + this.f18986n;
            this.f18985m = str3;
            kVar.s("AppLogNow", str3);
        }
        kVar.s("AppLogObject", this.f18993u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogText", this.f18990r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogUserId", d0.trim(d0.str(this.f18979g, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogPedidoId", d0.trim(d0.str(this.f18980h, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogCarritoId", d0.trim(d0.str(this.f18981i, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogSucursalId", d0.trim(d0.str(this.f18982j, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogDeviceId", this.f18994v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogContext", this.f18995w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogGeo", this.f18983k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogSmartDevice", d0.trim(d0.str(this.f18975c, 1, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogAppVerCode", this.f18996x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogAppVerName", this.f18997y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogAppBase", this.f18998z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogOs", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("AppLogEmail", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtsdtAppLog(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtsdtAppLog");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtsdtAppLog(u0 u0Var) {
        super(u0Var, "SdtsdtAppLog");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("AppLogUser", this.f18991s, false, false);
        AddObjectProperty("AppLogAgrupa", this.f18992t, false, false);
        AddObjectProperty("AppLogLevel", Short.valueOf(this.f18976d), false, false);
        this.f18985m = "";
        this.f18986n = d0.trim(d0.str(d0.year(this.f18987o), 10, 0));
        this.f18985m += d0.substring("0000", 1, 4 - d0.len(this.f18986n)) + this.f18986n;
        this.f18985m += "-";
        this.f18986n = d0.trim(d0.str(d0.month(this.f18987o), 10, 0));
        this.f18985m += d0.substring("00", 1, 2 - d0.len(this.f18986n)) + this.f18986n;
        this.f18985m += "-";
        this.f18986n = d0.trim(d0.str(d0.day(this.f18987o), 10, 0));
        String str = this.f18985m + d0.substring("00", 1, 2 - d0.len(this.f18986n)) + this.f18986n;
        this.f18985m = str;
        AddObjectProperty("AppLogNow", str, false, false);
        AddObjectProperty("AppLogObject", this.f18993u, false, false);
        AddObjectProperty("AppLogText", this.f18990r, false, false);
        AddObjectProperty("AppLogUserId", Long.valueOf(this.f18979g), false, false);
        AddObjectProperty("AppLogPedidoId", Long.valueOf(this.f18980h), false, false);
        AddObjectProperty("AppLogCarritoId", Long.valueOf(this.f18981i), false, false);
        AddObjectProperty("AppLogSucursalId", Long.valueOf(this.f18982j), false, false);
        AddObjectProperty("AppLogDeviceId", this.f18994v, false, false);
        AddObjectProperty("AppLogContext", this.f18995w, false, false);
        AddObjectProperty("AppLogGeo", this.f18983k, false, false);
        AddObjectProperty("AppLogSmartDevice", Byte.valueOf(this.f18975c), false, false);
        AddObjectProperty("AppLogAppVerCode", this.f18996x, false, false);
        AddObjectProperty("AppLogAppVerName", this.f18997y, false, false);
        AddObjectProperty("AppLogAppBase", this.f18998z, false, false);
        AddObjectProperty("AppLogOs", this.A, false, false);
        AddObjectProperty("AppLogEmail", this.B, false, false);
    }
}
