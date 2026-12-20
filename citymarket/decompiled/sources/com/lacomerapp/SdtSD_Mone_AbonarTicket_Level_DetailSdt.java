package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSD_Mone_AbonarTicket_Level_DetailSdt extends com.genexus.xml.c {
    private static HashMap F = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected h2.p E;

    /* renamed from: a, reason: collision with root package name */
    protected byte f14755a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14756b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14757c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14758d;

    /* renamed from: e, reason: collision with root package name */
    protected int f14759e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14760f;

    /* renamed from: g, reason: collision with root package name */
    protected BigDecimal f14761g;

    /* renamed from: h, reason: collision with root package name */
    protected String f14762h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14763i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14764j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f14765k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14766l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14767m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14768n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14769o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14770p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14771q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14772r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14773s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14774t;

    /* renamed from: u, reason: collision with root package name */
    protected String f14775u;

    /* renamed from: v, reason: collision with root package name */
    protected String f14776v;

    /* renamed from: w, reason: collision with root package name */
    protected String f14777w;

    /* renamed from: x, reason: collision with root package name */
    protected String f14778x;

    /* renamed from: y, reason: collision with root package name */
    protected String f14779y;

    /* renamed from: z, reason: collision with root package name */
    protected String f14780z;

    public SdtSD_Mone_AbonarTicket_Level_DetailSdt() {
        this(new u0(SdtSD_Mone_AbonarTicket_Level_DetailSdt.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) F.get(str);
    }

    @k0
    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson() {
        return this.D;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson_gxi() {
        return this.f14776v;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Autbinw() {
        return this.f14779y;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Campobusqueda() {
        return this.f14774t;
    }

    public long getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clienteid() {
        return this.f14760f;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clientenombre() {
        return this.f14770p;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentaemail() {
        return this.A;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentamonedero() {
        return this.f14772r;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Descripcionmensaje() {
        return this.f14775u;
    }

    @k0
    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion() {
        return this.B;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion_gxi() {
        return this.f14767m;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Formatoseleccionado() {
        return this.f14778x;
    }

    @k0
    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket() {
        return this.C;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket_gxi() {
        return this.f14769o;
    }

    public BigDecimal getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Importetotal() {
        return this.f14761g;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Menuseccion() {
        return this.f14777w;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Pgmname() {
        return this.f14762h;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Promocion() {
        return this.f14771q;
    }

    public h2.p getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sdtsugerenciabusqueda() {
        if (this.E == null) {
            this.E = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
        }
        this.f14755a = (byte) 0;
        return this.E;
    }

    public boolean getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sdtsugerenciabusqueda_IsNull() {
        return this.E == null;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sucursalnombre() {
        return this.f14766l;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Ticket1() {
        return this.f14773s;
    }

    public int getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Timercarrito() {
        return this.f14759e;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Titulo() {
        return this.f14768n;
    }

    public String getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Tokenrestric() {
        return this.f14780z;
    }

    public int getgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Totalarticulos() {
        return this.f14758d;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14765k = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14755a = (byte) 1;
        this.f14766l = "";
        this.B = "";
        this.f14767m = "";
        this.f14761g = h2.k.f28513a;
        this.f14768n = "";
        this.C = "";
        this.f14769o = "";
        this.f14770p = "";
        this.f14771q = "";
        this.f14772r = "";
        this.f14773s = "";
        this.f14774t = "";
        this.f14775u = "";
        this.D = "";
        this.f14776v = "";
        this.f14777w = "";
        this.f14778x = "";
        this.f14762h = "";
        this.f14779y = "";
        this.f14780z = "";
        this.A = "";
        this.f14763i = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14765k = false;
        this.f14763i = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14757c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14763i) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14756b = (short) 0;
                this.f14764j = false;
                if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                    if (this.E == null) {
                        this.E = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.remoteHandle);
                    }
                    if (jVar.g0() == 0 || jVar.R() > 0) {
                        t02 = this.E.S(jVar, "Sdtsugerenciabusqueda");
                    }
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    if (d0.strcmp2(jVar.h0(), "Sdtsugerenciabusqueda")) {
                        t02 = jVar.t0();
                    }
                }
                if (d0.strcmp2(jVar.h0(), "Totalarticulos")) {
                    this.f14758d = (int) getnumericvalue(jVar.m0());
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Sucursalnombre")) {
                    this.f14766l = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion")) {
                    this.B = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Flechaseleccion_GXI")) {
                    this.f14767m = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Importetotal")) {
                    this.f14761g = h2.k.f(jVar.m0());
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Titulo")) {
                    this.f14768n = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_abonarticket")) {
                    this.C = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Img_abonarticket_GXI")) {
                    this.f14769o = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clientenombre")) {
                    this.f14770p = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Promocion")) {
                    this.f14771q = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentamonedero")) {
                    this.f14772r = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Ticket1")) {
                    this.f14773s = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Campobusqueda")) {
                    this.f14774t = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Descripcionmensaje")) {
                    this.f14775u = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson")) {
                    this.D = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Alwayson_GXI")) {
                    this.f14776v = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timercarrito")) {
                    this.f14759e = (int) getnumericvalue(jVar.m0());
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Menuseccion")) {
                    this.f14777w = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Formatoseleccionado")) {
                    this.f14778x = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Clienteid")) {
                    this.f14760f = getnumericvalue(jVar.m0());
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Pgmname")) {
                    this.f14762h = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Autbinw")) {
                    this.f14779y = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Tokenrestric")) {
                    this.f14780z = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Cuentaemail")) {
                    this.A = jVar.m0();
                    this.f14764j = true;
                    if (t02 > 0) {
                        this.f14756b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14764j) {
                    this.f14756b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14757c = (short) (this.f14757c + 1);
                if (this.f14756b == 0 || this.f14765k) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14763i);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14757c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        b2.e f10 = b2.a.f5233a.f();
        if (this.E != null) {
            for (int i10 = 0; i10 < this.E.size(); i10++) {
                SdtSDTSugerenciaBusqueda sdtSDTSugerenciaBusqueda = (SdtSDTSugerenciaBusqueda) this.E.elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTSugerenciaBusqueda", dVar, f10);
                sdtSDTSugerenciaBusqueda.sdttoentity(b10);
                f10.l(b10);
            }
        }
        dVar.b("Sdtsugerenciabusqueda", f10);
        dVar.b("Totalarticulos", d0.trim(d0.str(this.f14758d, 8, 0)));
        dVar.b("Sucursalnombre", d0.trim(this.f14766l));
        String str = this.B;
        dVar.b("Flechaseleccion", (str == null || str.length() != 0) ? d0.trim(this.B) : h2.r.b(this.f14767m));
        dVar.b("Importetotal", d0.trim(d0.str(this.f14761g, 12, 2)));
        dVar.b("Titulo", d0.trim(this.f14768n));
        String str2 = this.C;
        dVar.b("Img_abonarticket", (str2 == null || str2.length() != 0) ? d0.trim(this.C) : h2.r.b(this.f14769o));
        dVar.b("Clientenombre", d0.trim(this.f14770p));
        dVar.b("Promocion", d0.trim(this.f14771q));
        dVar.b("Cuentamonedero", d0.trim(this.f14772r));
        dVar.b("Ticket1", d0.trim(this.f14773s));
        dVar.b("Campobusqueda", d0.trim(this.f14774t));
        dVar.b("Descripcionmensaje", d0.trim(this.f14775u));
        String str3 = this.D;
        dVar.b("Alwayson", (str3 == null || str3.length() != 0) ? d0.trim(this.D) : h2.r.b(this.f14776v));
        dVar.b("Timercarrito", d0.trim(d0.str(this.f14759e, 6, 0)));
        dVar.b("Menuseccion", d0.trim(this.f14777w));
        dVar.b("Formatoseleccionado", d0.trim(this.f14778x));
        dVar.b("Clienteid", d0.trim(d0.str(this.f14760f, 10, 0)));
        dVar.b("Pgmname", d0.trim(this.f14762h));
        dVar.b("Autbinw", d0.trim(this.f14779y));
        dVar.b("Tokenrestric", d0.trim(this.f14780z));
        dVar.b("Cuentaemail", d0.trim(this.A));
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson(String str) {
        this.f14755a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Alwayson_gxi(String str) {
        this.f14755a = (byte) 0;
        this.f14776v = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Autbinw(String str) {
        this.f14755a = (byte) 0;
        this.f14779y = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Campobusqueda(String str) {
        this.f14755a = (byte) 0;
        this.f14774t = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clienteid(long j10) {
        this.f14755a = (byte) 0;
        this.f14760f = j10;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Clientenombre(String str) {
        this.f14755a = (byte) 0;
        this.f14770p = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentaemail(String str) {
        this.f14755a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Cuentamonedero(String str) {
        this.f14755a = (byte) 0;
        this.f14772r = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Descripcionmensaje(String str) {
        this.f14755a = (byte) 0;
        this.f14775u = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion(String str) {
        this.f14755a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Flechaseleccion_gxi(String str) {
        this.f14755a = (byte) 0;
        this.f14767m = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Formatoseleccionado(String str) {
        this.f14755a = (byte) 0;
        this.f14778x = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket(String str) {
        this.f14755a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Img_abonarticket_gxi(String str) {
        this.f14755a = (byte) 0;
        this.f14769o = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Importetotal(BigDecimal bigDecimal) {
        this.f14755a = (byte) 0;
        this.f14761g = bigDecimal;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Menuseccion(String str) {
        this.f14755a = (byte) 0;
        this.f14777w = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Pgmname(String str) {
        this.f14755a = (byte) 0;
        this.f14762h = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Promocion(String str) {
        this.f14755a = (byte) 0;
        this.f14771q = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sdtsugerenciabusqueda(h2.p pVar) {
        this.f14755a = (byte) 0;
        this.E = pVar;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sdtsugerenciabusqueda_SetNull() {
        this.E = null;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Sucursalnombre(String str) {
        this.f14755a = (byte) 0;
        this.f14766l = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Ticket1(String str) {
        this.f14755a = (byte) 0;
        this.f14773s = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Timercarrito(int i10) {
        this.f14755a = (byte) 0;
        this.f14759e = i10;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Titulo(String str) {
        this.f14755a = (byte) 0;
        this.f14768n = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Tokenrestric(String str) {
        this.f14755a = (byte) 0;
        this.f14780z = str;
    }

    public void setgxTv_SdtSD_Mone_AbonarTicket_Level_DetailSdt_Totalarticulos(int i10) {
        this.f14755a = (byte) 0;
        this.f14758d = i10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SD_Mone_AbonarTicket_Level_DetailSdt";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        if (this.E != null) {
            this.E.e0(kVar, "Sdtsugerenciabusqueda", d0.strcmp(str2, "http://tempuri.org/") == 0 ? "[*:nosend]http://tempuri.org/" : "http://tempuri.org/", z10);
        }
        kVar.s("Totalarticulos", d0.trim(d0.str(this.f14758d, 8, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Sucursalnombre", this.f14766l);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion", this.B);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Flechaseleccion_GXI", this.f14767m);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Importetotal", d0.trim(d0.strNoRound(this.f14761g, 12, 2)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Titulo", this.f14768n);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_abonarticket", this.C);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Img_abonarticket_GXI", this.f14769o);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clientenombre", this.f14770p);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Promocion", this.f14771q);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentamonedero", this.f14772r);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Ticket1", this.f14773s);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Campobusqueda", this.f14774t);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Descripcionmensaje", this.f14775u);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson", this.D);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Alwayson_GXI", this.f14776v);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Timercarrito", d0.trim(d0.str(this.f14759e, 6, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Menuseccion", this.f14777w);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Formatoseleccionado", this.f14778x);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Clienteid", d0.trim(d0.str(this.f14760f, 10, 0)));
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Pgmname", this.f14762h);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Autbinw", this.f14779y);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Tokenrestric", this.f14780z);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.s("Cuentaemail", this.A);
        if (d0.strcmp(str2, "http://tempuri.org/") != 0) {
            kVar.p("xmlns", "http://tempuri.org/");
        }
        kVar.t();
    }

    public SdtSD_Mone_AbonarTicket_Level_DetailSdt(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSD_Mone_AbonarTicket_Level_DetailSdt");
        this.E = null;
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSD_Mone_AbonarTicket_Level_DetailSdt(u0 u0Var) {
        super(u0Var, "SdtSD_Mone_AbonarTicket_Level_DetailSdt");
        this.E = null;
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        h2.p pVar = this.E;
        if (pVar != null) {
            AddObjectProperty("Sdtsugerenciabusqueda", pVar, false, false);
        }
        AddObjectProperty("Totalarticulos", Integer.valueOf(this.f14758d), false, false);
        AddObjectProperty("Sucursalnombre", this.f14766l, false, false);
        AddObjectProperty("Flechaseleccion", this.B, false, false);
        AddObjectProperty("Flechaseleccion_GXI", this.f14767m, false, false);
        AddObjectProperty("Importetotal", this.f14761g, false, false);
        AddObjectProperty("Titulo", this.f14768n, false, false);
        AddObjectProperty("Img_abonarticket", this.C, false, false);
        AddObjectProperty("Img_abonarticket_GXI", this.f14769o, false, false);
        AddObjectProperty("Clientenombre", this.f14770p, false, false);
        AddObjectProperty("Promocion", this.f14771q, false, false);
        AddObjectProperty("Cuentamonedero", this.f14772r, false, false);
        AddObjectProperty("Ticket1", this.f14773s, false, false);
        AddObjectProperty("Campobusqueda", this.f14774t, false, false);
        AddObjectProperty("Descripcionmensaje", this.f14775u, false, false);
        AddObjectProperty("Alwayson", this.D, false, false);
        AddObjectProperty("Alwayson_GXI", this.f14776v, false, false);
        AddObjectProperty("Timercarrito", Integer.valueOf(this.f14759e), false, false);
        AddObjectProperty("Menuseccion", this.f14777w, false, false);
        AddObjectProperty("Formatoseleccionado", this.f14778x, false, false);
        AddObjectProperty("Clienteid", Long.valueOf(this.f14760f), false, false);
        AddObjectProperty("Pgmname", this.f14762h, false, false);
        AddObjectProperty("Autbinw", this.f14779y, false, false);
        AddObjectProperty("Tokenrestric", this.f14780z, false, false);
        AddObjectProperty("Cuentaemail", this.A, false, false);
    }
}
