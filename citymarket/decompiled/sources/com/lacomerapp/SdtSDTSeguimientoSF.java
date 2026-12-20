package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTSeguimientoSF extends com.genexus.xml.c {
    private static HashMap B = new HashMap();
    protected h2.p A;

    /* renamed from: a, reason: collision with root package name */
    protected byte f13844a;

    /* renamed from: b, reason: collision with root package name */
    protected byte f13845b;

    /* renamed from: c, reason: collision with root package name */
    protected byte f13846c;

    /* renamed from: d, reason: collision with root package name */
    protected short f13847d;

    /* renamed from: e, reason: collision with root package name */
    protected short f13848e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13849f;

    /* renamed from: g, reason: collision with root package name */
    protected String f13850g;

    /* renamed from: h, reason: collision with root package name */
    protected String f13851h;

    /* renamed from: i, reason: collision with root package name */
    protected Date f13852i;

    /* renamed from: j, reason: collision with root package name */
    protected Date f13853j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f13854k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f13855l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f13856m;

    /* renamed from: n, reason: collision with root package name */
    protected String f13857n;

    /* renamed from: o, reason: collision with root package name */
    protected String f13858o;

    /* renamed from: p, reason: collision with root package name */
    protected String f13859p;

    /* renamed from: q, reason: collision with root package name */
    protected String f13860q;

    /* renamed from: r, reason: collision with root package name */
    protected String f13861r;

    /* renamed from: s, reason: collision with root package name */
    protected String f13862s;

    /* renamed from: t, reason: collision with root package name */
    protected String f13863t;

    /* renamed from: u, reason: collision with root package name */
    protected String f13864u;

    /* renamed from: v, reason: collision with root package name */
    protected String f13865v;

    /* renamed from: w, reason: collision with root package name */
    protected String f13866w;

    /* renamed from: x, reason: collision with root package name */
    protected String f13867x;

    /* renamed from: y, reason: collision with root package name */
    protected String f13868y;

    /* renamed from: z, reason: collision with root package name */
    protected String f13869z;

    public SdtSDTSeguimientoSF() {
        this(new u0(SdtSDTSeguimientoSF.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) B.get(str);
    }

    public boolean getgxTv_SdtSDTSeguimientoSF_Collapse() {
        return this.f13854k;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Comentario() {
        return this.f13865v;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Estatuscaso() {
        return this.f13858o;
    }

    public Date getgxTv_SdtSDTSeguimientoSF_Fecha() {
        return this.f13852i;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Foliocaso() {
        return this.f13857n;
    }

    @k0
    public String getgxTv_SdtSDTSeguimientoSF_Img() {
        return this.f13868y;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Img_gxi() {
        return this.f13863t;
    }

    @k0
    public String getgxTv_SdtSDTSeguimientoSF_Imgtap() {
        return this.f13869z;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Imgtap_gxi() {
        return this.f13864u;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Mensaje() {
        return this.f13866w;
    }

    public h2.p getgxTv_SdtSDTSeguimientoSF_Notificaciones() {
        if (this.A == null) {
            this.A = new h2.p(SdtSDTSeguimientoSF_notificacionesItem.class, "SDTSeguimientoSF.notificacionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f13845b = (byte) 0;
        this.f13844a = (byte) 0;
        return this.A;
    }

    public boolean getgxTv_SdtSDTSeguimientoSF_Notificaciones_IsNull() {
        return this.A == null;
    }

    public byte getgxTv_SdtSDTSeguimientoSF_Notificaciones_N() {
        return this.f13845b;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Pediid() {
        return this.f13867x;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Tipificacion_1() {
        return this.f13859p;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Tipificacion_2() {
        return this.f13860q;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Tipificacion_3() {
        return this.f13861r;
    }

    public String getgxTv_SdtSDTSeguimientoSF_Tipificacion_4() {
        return this.f13862s;
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f13857n = "";
        this.f13844a = (byte) 1;
        this.f13858o = "";
        this.f13859p = "";
        this.f13860q = "";
        this.f13861r = "";
        this.f13862s = "";
        this.f13845b = (byte) 1;
        this.f13868y = "";
        this.f13863t = "";
        this.f13869z = "";
        this.f13864u = "";
        this.f13865v = "";
        this.f13866w = "";
        this.f13867x = "";
        this.f13852i = d0.resetTime(d0.nullDate());
        this.f13846c = (byte) 1;
        this.f13849f = "";
        this.f13850g = "";
        this.f13851h = "";
        this.f13853j = d0.resetTime(d0.nullDate());
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f13856m = false;
        this.f13849f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f13848e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f13849f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f13847d = (short) 0;
                this.f13855l = false;
                if (d0.strcmp2(jVar.h0(), "folioCaso")) {
                    this.f13857n = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "estatusCaso")) {
                    this.f13858o = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_1")) {
                    this.f13859p = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_2")) {
                    this.f13860q = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_3")) {
                    this.f13861r = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipificacion_4")) {
                    this.f13862s = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "notificaciones")) {
                    if (this.A == null) {
                        this.A = new h2.p(SdtSDTSeguimientoSF_notificacionesItem.class, "SDTSeguimientoSF.notificacionesItem", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0) {
                        t02 = this.A.T(jVar, "notificaciones", "notificacionesItem");
                    }
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "notificaciones")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Collapse")) {
                    this.f13854k = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img")) {
                    this.f13868y = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_GXI")) {
                    this.f13863t = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgTap")) {
                    this.f13869z = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ImgTap_GXI")) {
                    this.f13864u = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Comentario")) {
                    this.f13865v = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mensaje")) {
                    this.f13866w = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "pediId")) {
                    this.f13867x = jVar.m0();
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Fecha")) {
                    if (d0.strcmp(jVar.m0(), "") == 0 || jVar.J("xsi:nil") == 1) {
                        this.f13852i = d0.resetTime(d0.nullDate());
                        this.f13846c = (byte) 1;
                    } else {
                        this.f13846c = (byte) 0;
                        this.f13852i = com.genexus.xml.c.localUtil.ymdhmsToT((short) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 1, 4), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 6, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 9, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 12, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 15, 2), ".")), (byte) h2.k.b(h2.g.a0(d0.substring(jVar.m0(), 18, 2), ".")));
                    }
                    this.f13855l = true;
                    if (t02 > 0) {
                        this.f13847d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f13855l) {
                    this.f13847d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f13848e = (short) (this.f13848e + 1);
                if (this.f13847d == 0 || this.f13856m) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f13849f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f13848e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("folioCaso", d0.trim(this.f13857n));
        dVar.b("estatusCaso", d0.trim(this.f13858o));
        dVar.b("tipificacion_1", d0.trim(this.f13859p));
        dVar.b("tipificacion_2", d0.trim(this.f13860q));
        dVar.b("tipificacion_3", d0.trim(this.f13861r));
        dVar.b("tipificacion_4", d0.trim(this.f13862s));
        b2.e f10 = b2.a.f5233a.f();
        if (this.A != null) {
            for (int i10 = 0; i10 < this.A.size(); i10++) {
                SdtSDTSeguimientoSF_notificacionesItem sdtSDTSeguimientoSF_notificacionesItem = (SdtSDTSeguimientoSF_notificacionesItem) this.A.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSeguimientoSF.notificacionesItem", dVar, f10);
                sdtSDTSeguimientoSF_notificacionesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("notificaciones", f10);
        dVar.b("Collapse", d0.trim(d0.booltostr(this.f13854k)));
        String str = this.f13868y;
        dVar.b("Img", (str == null || str.length() != 0) ? d0.trim(this.f13868y) : h2.r.b(this.f13863t));
        String str2 = this.f13869z;
        dVar.b("ImgTap", (str2 == null || str2.length() != 0) ? d0.trim(this.f13869z) : h2.r.b(this.f13864u));
        dVar.b("Comentario", d0.trim(this.f13865v));
        dVar.b("Mensaje", d0.trim(this.f13866w));
        dVar.b("pediId", d0.trim(this.f13867x));
        dVar.b("Fecha", d0.timeToCharREST(this.f13852i));
    }

    public void setgxTv_SdtSDTSeguimientoSF_Collapse(boolean z10) {
        this.f13844a = (byte) 0;
        this.f13854k = z10;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Comentario(String str) {
        this.f13844a = (byte) 0;
        this.f13865v = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Estatuscaso(String str) {
        this.f13844a = (byte) 0;
        this.f13858o = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Fecha(Date date) {
        this.f13846c = (byte) 0;
        this.f13844a = (byte) 0;
        this.f13852i = date;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Foliocaso(String str) {
        this.f13844a = (byte) 0;
        this.f13857n = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Img(String str) {
        this.f13844a = (byte) 0;
        this.f13868y = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Img_gxi(String str) {
        this.f13844a = (byte) 0;
        this.f13863t = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Imgtap(String str) {
        this.f13844a = (byte) 0;
        this.f13869z = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Imgtap_gxi(String str) {
        this.f13844a = (byte) 0;
        this.f13864u = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Mensaje(String str) {
        this.f13844a = (byte) 0;
        this.f13866w = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Notificaciones(h2.p pVar) {
        this.f13845b = (byte) 0;
        this.f13844a = (byte) 0;
        this.A = pVar;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Notificaciones_SetNull() {
        this.f13845b = (byte) 1;
        this.A = null;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Pediid(String str) {
        this.f13844a = (byte) 0;
        this.f13867x = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Tipificacion_1(String str) {
        this.f13844a = (byte) 0;
        this.f13859p = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Tipificacion_2(String str) {
        this.f13844a = (byte) 0;
        this.f13860q = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Tipificacion_3(String str) {
        this.f13844a = (byte) 0;
        this.f13861r = str;
    }

    public void setgxTv_SdtSDTSeguimientoSF_Tipificacion_4(String str) {
        this.f13844a = (byte) 0;
        this.f13862s = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x014b, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014d, code lost:
    
        r11.p("xmlns", "LaComerApp_PerfHorario");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0303, code lost:
    
        if (h2.d0.strcmp(r13, "LaComerApp_PerfHorario") != 0) goto L67;
     */
    @Override // com.genexus.xml.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTSeguimientoSF";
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
        kVar.s("folioCaso", this.f13857n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("estatusCaso", this.f13858o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_1", this.f13859p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_2", this.f13860q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_3", this.f13861r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipificacion_4", this.f13862s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (this.A != null) {
            String str3 = d0.strcmp(str2, "LaComerApp_PerfHorario") == 0 ? "[*:nosend]LaComerApp_PerfHorario" : "LaComerApp_PerfHorario";
            this.A.f0(kVar, "notificaciones", str3, "notificacionesItem", str3);
        }
        kVar.s("Collapse", d0.booltostr(this.f13854k));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Img", this.f13868y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Img_GXI", this.f13863t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgTap", this.f13869z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("ImgTap_GXI", this.f13864u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Comentario", this.f13865v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Mensaje", this.f13866w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("pediId", this.f13867x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (d0.dateCompare(d0.nullDate(), this.f13852i) && this.f13846c == 1) {
            kVar.s("Fecha", "");
        } else {
            this.f13850g = "";
            this.f13851h = d0.trim(d0.str(d0.year(this.f13852i), 10, 0));
            this.f13850g += d0.substring("0000", 1, 4 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g += "-";
            this.f13851h = d0.trim(d0.str(d0.month(this.f13852i), 10, 0));
            this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g += "-";
            this.f13851h = d0.trim(d0.str(d0.day(this.f13852i), 10, 0));
            this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g += "T";
            this.f13851h = d0.trim(d0.str(d0.hour(this.f13852i), 10, 0));
            this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g += ":";
            this.f13851h = d0.trim(d0.str(d0.minute(this.f13852i), 10, 0));
            this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g += ":";
            this.f13851h = d0.trim(d0.str(d0.second(this.f13852i), 10, 0));
            String str4 = this.f13850g + d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
            this.f13850g = str4;
            kVar.s("Fecha", str4);
        }
        kVar.t();
    }

    public SdtSDTSeguimientoSF(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTSeguimientoSF");
        this.A = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTSeguimientoSF(u0 u0Var) {
        super(u0Var, "SdtSDTSeguimientoSF");
        this.A = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("folioCaso", this.f13857n, false, false);
        AddObjectProperty("estatusCaso", this.f13858o, false, false);
        AddObjectProperty("tipificacion_1", this.f13859p, false, false);
        AddObjectProperty("tipificacion_2", this.f13860q, false, false);
        AddObjectProperty("tipificacion_3", this.f13861r, false, false);
        AddObjectProperty("tipificacion_4", this.f13862s, false, false);
        Object obj = this.A;
        if (obj != null) {
            AddObjectProperty("notificaciones", obj, false, false);
        }
        AddObjectProperty("Collapse", Boolean.valueOf(this.f13854k), false, false);
        AddObjectProperty("Img", this.f13868y, false, false);
        AddObjectProperty("Img_GXI", this.f13863t, false, false);
        AddObjectProperty("ImgTap", this.f13869z, false, false);
        AddObjectProperty("ImgTap_GXI", this.f13864u, false, false);
        AddObjectProperty("Comentario", this.f13865v, false, false);
        AddObjectProperty("Mensaje", this.f13866w, false, false);
        AddObjectProperty("pediId", this.f13867x, false, false);
        this.f13853j = this.f13852i;
        this.f13850g = "";
        this.f13851h = d0.trim(d0.str(d0.year(r8), 10, 0));
        this.f13850g += d0.substring("0000", 1, 4 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g += "-";
        this.f13851h = d0.trim(d0.str(d0.month(this.f13853j), 10, 0));
        this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g += "-";
        this.f13851h = d0.trim(d0.str(d0.day(this.f13853j), 10, 0));
        this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g += "T";
        this.f13851h = d0.trim(d0.str(d0.hour(this.f13853j), 10, 0));
        this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g += ":";
        this.f13851h = d0.trim(d0.str(d0.minute(this.f13853j), 10, 0));
        this.f13850g += d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g += ":";
        this.f13851h = d0.trim(d0.str(d0.second(this.f13853j), 10, 0));
        String str = this.f13850g + d0.substring("00", 1, 2 - d0.len(this.f13851h)) + this.f13851h;
        this.f13850g = str;
        AddObjectProperty("Fecha", str, false, false);
    }
}
