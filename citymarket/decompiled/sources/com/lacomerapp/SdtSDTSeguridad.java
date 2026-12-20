package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSeguridad extends com.genexus.xml.c {

    /* renamed from: s, reason: collision with root package name */
    private static HashMap f13883s = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f13884a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13885b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13886c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13887d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13888e;

    /* renamed from: f, reason: collision with root package name */
    protected int f13889f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13890g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13891h;

    /* renamed from: i, reason: collision with root package name */
    protected String f13892i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f13893j;

    /* renamed from: k, reason: collision with root package name */
    protected Date f13894k;

    /* renamed from: l, reason: collision with root package name */
    protected Date f13895l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f13896m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f13897n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f13898o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13899p;

    /* renamed from: q, reason: collision with root package name */
    protected String f13900q;

    /* renamed from: r, reason: collision with root package name */
    protected String f13901r;

    public SdtSDTSeguridad() {
        this(new u0(SdtSDTSeguridad.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTSeguridad_Token(dVar.k("Token"));
        setgxTv_SdtSDTSeguridad_Activohasta(d0.charToTimeREST(dVar.k("ActivoHasta")));
        setgxTv_SdtSDTSeguridad_Usuario(dVar.k("Usuario"));
        setgxTv_SdtSDTSeguridad_Now(d0.charToTimeREST(dVar.k("Now")));
        setgxTv_SdtSDTSeguridad_Seg((int) d0.lval(dVar.k("seg")));
        setgxTv_SdtSDTSeguridad_Isbadcredentials(d0.boolval(dVar.k("IsBadCredentials")));
        setgxTv_SdtSDTSeguridad_Firma(dVar.k("Firma"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f13883s.get(str);
    }

    public Date getgxTv_SdtSDTSeguridad_Activohasta() {
        return this.f13893j;
    }

    public String getgxTv_SdtSDTSeguridad_Firma() {
        return this.f13901r;
    }

    public boolean getgxTv_SdtSDTSeguridad_Isbadcredentials() {
        return this.f13896m;
    }

    public Date getgxTv_SdtSDTSeguridad_Now() {
        return this.f13894k;
    }

    public int getgxTv_SdtSDTSeguridad_Seg() {
        return this.f13889f;
    }

    public String getgxTv_SdtSDTSeguridad_Token() {
        return this.f13899p;
    }

    public String getgxTv_SdtSDTSeguridad_Usuario() {
        return this.f13900q;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f13898o = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13899p = "";
        this.f13884a = (byte) 1;
        this.f13893j = d0.resetTime(d0.nullDate());
        this.f13885b = (byte) 1;
        this.f13900q = "";
        this.f13894k = d0.resetTime(d0.nullDate());
        this.f13886c = (byte) 1;
        this.f13901r = "";
        this.f13890g = "";
        this.f13891h = "";
        this.f13892i = "";
        this.f13895l = d0.resetTime(d0.nullDate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, short] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        String str2;
        boolean z10;
        short s10;
        ?? r22 = 0;
        this.f13898o = false;
        this.f13890g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13888e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13890g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13887d = r22;
                this.f13897n = r22;
                if (d0.strcmp2(jVar.h0(), "Token")) {
                    this.f13899p = jVar.m0();
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ActivoHasta")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        s10 = t02;
                        str2 = "xsi:nil";
                        this.f13893j = d0.resetTime(d0.nullDate());
                        this.f13885b = (byte) 1;
                    } else {
                        this.f13885b = r22;
                        str2 = "xsi:nil";
                        s10 = t02;
                        this.f13893j = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13897n = true;
                    if (s10 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                } else {
                    str2 = "xsi:nil";
                }
                if (d0.strcmp2(jVar.h0(), "Usuario")) {
                    this.f13900q = jVar.m0();
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Now")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J(str2) == 1) {
                        z10 = false;
                        this.f13894k = d0.resetTime(d0.nullDate());
                        this.f13886c = (byte) 1;
                    } else {
                        z10 = false;
                        this.f13886c = (byte) 0;
                        this.f13894k = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                    r22 = z10;
                } else {
                    r22 = 0;
                }
                if (d0.strcmp2(jVar.h0(), "seg")) {
                    this.f13889f = (int) getnumericvalue(jVar.m0());
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IsBadCredentials")) {
                    this.f13896m = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Firma")) {
                    this.f13901r = jVar.m0();
                    this.f13897n = true;
                    if (t02 > 0) {
                        this.f13887d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13897n) {
                    this.f13887d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13888e = (short) (this.f13888e + 1);
                if (this.f13887d == 0 || this.f13898o) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13890g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13888e * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtSDTSeguridad_Activohasta(Date date) {
        this.f13885b = (byte) 0;
        this.f13884a = (byte) 0;
        this.f13893j = date;
    }

    public void setgxTv_SdtSDTSeguridad_Firma(String str) {
        this.f13884a = (byte) 0;
        this.f13901r = str;
    }

    public void setgxTv_SdtSDTSeguridad_Isbadcredentials(boolean z10) {
        this.f13884a = (byte) 0;
        this.f13896m = z10;
    }

    public void setgxTv_SdtSDTSeguridad_Now(Date date) {
        this.f13886c = (byte) 0;
        this.f13884a = (byte) 0;
        this.f13894k = date;
    }

    public void setgxTv_SdtSDTSeguridad_Seg(int i10) {
        this.f13884a = (byte) 0;
        this.f13889f = i10;
    }

    public void setgxTv_SdtSDTSeguridad_Token(String str) {
        this.f13884a = (byte) 0;
        this.f13899p = str;
    }

    public void setgxTv_SdtSDTSeguridad_Usuario(String str) {
        this.f13884a = (byte) 0;
        this.f13900q = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        r17.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x024e, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0250, code lost:
    
        r17.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x03ff, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0221, code lost:
    
        if (h2.d0.strcmp(r4, "LaComerApp_PerfHorario") != 0) goto L21;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        String str3 = str;
        if (d0.strcmp("", str3) == 0) {
            str3 = "SDTSeguridad";
        }
        String str4 = str2;
        if (d0.strcmp("", str4) == 0) {
            str4 = "LaComerApp_PerfHorario";
        }
        kVar.y(str3);
        if (d0.strcmp(d0.left(str4, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str4);
        } else {
            str4 = d0.right(str4, d0.len(str4) - 10);
        }
        kVar.s("Token", this.f13899p);
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13893j) && this.f13885b == 1) {
            kVar.s("ActivoHasta", "");
        } else {
            this.f13891h = "";
            String str5 = str4;
            this.f13892i = d0.trim(d0.str(d0.year(this.f13893j), 10, 0));
            this.f13891h += d0.substring("0000", 1, 4 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "-";
            this.f13892i = d0.trim(d0.str(d0.month(this.f13893j), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "-";
            this.f13892i = d0.trim(d0.str(d0.day(this.f13893j), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "T";
            this.f13892i = d0.trim(d0.str(d0.hour(this.f13893j), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += ":";
            this.f13892i = d0.trim(d0.str(d0.minute(this.f13893j), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += ":";
            this.f13892i = d0.trim(d0.str(d0.second(this.f13893j), 10, 0));
            String str6 = this.f13891h + d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h = str6;
            kVar.s("ActivoHasta", str6);
            str4 = str5;
        }
        kVar.s("Usuario", this.f13900q);
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13894k) && this.f13886c == 1) {
            kVar.s("Now", "");
        } else {
            this.f13891h = "";
            this.f13892i = d0.trim(d0.str(d0.year(this.f13894k), 10, 0));
            this.f13891h += d0.substring("0000", 1, 4 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "-";
            this.f13892i = d0.trim(d0.str(d0.month(this.f13894k), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "-";
            this.f13892i = d0.trim(d0.str(d0.day(this.f13894k), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += "T";
            this.f13892i = d0.trim(d0.str(d0.hour(this.f13894k), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += ":";
            this.f13892i = d0.trim(d0.str(d0.minute(this.f13894k), 10, 0));
            this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h += ":";
            this.f13892i = d0.trim(d0.str(d0.second(this.f13894k), 10, 0));
            String str7 = this.f13891h + d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
            this.f13891h = str7;
            kVar.s("Now", str7);
            str4 = str4;
        }
        kVar.s("seg", d0.trim(d0.str(this.f13889f, 9, 0)));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IsBadCredentials", d0.booltostr(this.f13896m));
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Firma", this.f13901r);
        if (d0.strcmp(str4, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTSeguridad(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSeguridad");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSeguridad(u0 u0Var) {
        super(u0Var, "SdtSDTSeguridad");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Token", this.f13899p, false, false);
        this.f13895l = this.f13893j;
        this.f13891h = "";
        this.f13892i = d0.trim(d0.str(d0.year(r11), 10, 0));
        this.f13891h += d0.substring("0000", 1, 4 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "-";
        this.f13892i = d0.trim(d0.str(d0.month(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "-";
        this.f13892i = d0.trim(d0.str(d0.day(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "T";
        this.f13892i = d0.trim(d0.str(d0.hour(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += ":";
        this.f13892i = d0.trim(d0.str(d0.minute(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += ":";
        this.f13892i = d0.trim(d0.str(d0.second(this.f13895l), 10, 0));
        String str = this.f13891h + d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h = str;
        AddObjectProperty("ActivoHasta", str, false, false);
        AddObjectProperty("Usuario", this.f13900q, false, false);
        this.f13895l = this.f13894k;
        this.f13891h = "";
        this.f13892i = d0.trim(d0.str(d0.year(r1), 10, 0));
        this.f13891h += d0.substring("0000", 1, 4 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "-";
        this.f13892i = d0.trim(d0.str(d0.month(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "-";
        this.f13892i = d0.trim(d0.str(d0.day(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += "T";
        this.f13892i = d0.trim(d0.str(d0.hour(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += ":";
        this.f13892i = d0.trim(d0.str(d0.minute(this.f13895l), 10, 0));
        this.f13891h += d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h += ":";
        this.f13892i = d0.trim(d0.str(d0.second(this.f13895l), 10, 0));
        String str2 = this.f13891h + d0.substring("00", 1, 2 - d0.len(this.f13892i)) + this.f13892i;
        this.f13891h = str2;
        AddObjectProperty("Now", str2, false, false);
        AddObjectProperty("seg", Integer.valueOf(this.f13889f), false, false);
        AddObjectProperty("IsBadCredentials", Boolean.valueOf(this.f13896m), false, false);
        AddObjectProperty("Firma", this.f13901r, false, false);
    }
}
