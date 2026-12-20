package com.lacomerapp;

import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTTarjetaPrincipal extends com.genexus.xml.c {

    /* renamed from: p, reason: collision with root package name */
    private static HashMap f14134p = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14135a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14136b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14137c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14138d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14139e;

    /* renamed from: f, reason: collision with root package name */
    protected String f14140f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f14141g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14142h;

    /* renamed from: i, reason: collision with root package name */
    protected String f14143i;

    /* renamed from: j, reason: collision with root package name */
    protected String f14144j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14145k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14146l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14147m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14148n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14149o;

    public SdtSDTTarjetaPrincipal() {
        this(new u0(SdtSDTTarjetaPrincipal.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTTarjetaPrincipal_Tarjetaid((int) d0.lval(dVar.k("tarjetaId")));
        setgxTv_SdtSDTTarjetaPrincipal_Tokenid(dVar.k("tokenId"));
        setgxTv_SdtSDTTarjetaPrincipal_Tipo(dVar.k("tipo"));
        setgxTv_SdtSDTTarjetaPrincipal_Titular(dVar.k("titular"));
        setgxTv_SdtSDTTarjetaPrincipal_Notarjeta(dVar.k("noTarjeta"));
        setgxTv_SdtSDTTarjetaPrincipal_Logo(dVar.k("logo"));
        setgxTv_SdtSDTTarjetaPrincipal_Idtipo(d0.lval(dVar.k("idtipo")));
        setgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato(dVar.k("noTarjetaFormato"));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14134p.get(str);
    }

    public long getgxTv_SdtSDTTarjetaPrincipal_Idtipo() {
        return this.f14139e;
    }

    @k0
    public String getgxTv_SdtSDTTarjetaPrincipal_Logo() {
        return this.f14149o;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Logo_gxi() {
        return this.f14147m;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Notarjeta() {
        return this.f14146l;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato() {
        return this.f14148n;
    }

    public int getgxTv_SdtSDTTarjetaPrincipal_Tarjetaid() {
        return this.f14138d;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Tipo() {
        return this.f14144j;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Titular() {
        return this.f14145k;
    }

    public String getgxTv_SdtSDTTarjetaPrincipal_Tokenid() {
        return this.f14143i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14142h = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14135a = (byte) 1;
        this.f14143i = "";
        this.f14144j = "";
        this.f14145k = "";
        this.f14146l = "";
        this.f14149o = "";
        this.f14147m = "";
        this.f14148n = "";
        this.f14140f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14142h = false;
        this.f14140f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14137c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14140f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14136b = (short) 0;
                this.f14141g = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f14138d = (int) getnumericvalue(jVar.m0());
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tokenId")) {
                    this.f14143i = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f14144j = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f14145k = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f14146l = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo")) {
                    this.f14149o = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo_GXI")) {
                    this.f14147m = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idtipo")) {
                    this.f14139e = getnumericvalue(jVar.m0());
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjetaFormato")) {
                    this.f14148n = jVar.m0();
                    this.f14141g = true;
                    if (t02 > 0) {
                        this.f14136b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14141g) {
                    this.f14136b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14137c = (short) (this.f14137c + 1);
                if (this.f14136b == 0 || this.f14142h) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14140f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14137c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tarjetaId", d0.trim(d0.str(this.f14138d, 8, 0)));
        dVar.b("tokenId", d0.trim(this.f14143i));
        dVar.b("tipo", d0.trim(this.f14144j));
        dVar.b("titular", d0.trim(this.f14145k));
        dVar.b("noTarjeta", d0.trim(this.f14146l));
        String str = this.f14149o;
        dVar.b("logo", (str == null || str.length() != 0) ? d0.trim(this.f14149o) : h2.r.b(this.f14147m));
        dVar.b("idtipo", d0.trim(d0.str(this.f14139e, 10, 0)));
        dVar.b("noTarjetaFormato", d0.trim(this.f14148n));
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Idtipo(long j10) {
        this.f14135a = (byte) 0;
        this.f14139e = j10;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Logo(String str) {
        this.f14135a = (byte) 0;
        this.f14149o = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Logo_gxi(String str) {
        this.f14135a = (byte) 0;
        this.f14147m = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Notarjeta(String str) {
        this.f14135a = (byte) 0;
        this.f14146l = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato(String str) {
        this.f14135a = (byte) 0;
        this.f14148n = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Tarjetaid(int i10) {
        this.f14135a = (byte) 0;
        this.f14138d = i10;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Tipo(String str) {
        this.f14135a = (byte) 0;
        this.f14144j = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Titular(String str) {
        this.f14135a = (byte) 0;
        this.f14145k = str;
    }

    public void setgxTv_SdtSDTTarjetaPrincipal_Tokenid(String str) {
        this.f14135a = (byte) 0;
        this.f14143i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    public void writexml(com.genexus.xml.k kVar, String str, String str2) {
        writexml(kVar, str, str2, true);
    }

    public SdtSDTTarjetaPrincipal(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTTarjetaPrincipal");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTTarjetaPrincipal";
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
        kVar.s("tarjetaId", d0.trim(d0.str(this.f14138d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tokenId", this.f14143i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f14144j);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f14145k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f14146l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo", this.f14149o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo_GXI", this.f14147m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idtipo", d0.trim(d0.str(this.f14139e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjetaFormato", this.f14148n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTTarjetaPrincipal(u0 u0Var) {
        super(u0Var, "SdtSDTTarjetaPrincipal");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f14138d), false, false);
        AddObjectProperty("tokenId", this.f14143i, false, false);
        AddObjectProperty("tipo", this.f14144j, false, false);
        AddObjectProperty("titular", this.f14145k, false, false);
        AddObjectProperty("noTarjeta", this.f14146l, false, false);
        AddObjectProperty("logo", this.f14149o, false, false);
        AddObjectProperty("logo_GXI", this.f14147m, false, false);
        AddObjectProperty("idtipo", Long.valueOf(this.f14139e), false, false);
        AddObjectProperty("noTarjetaFormato", this.f14148n, false, false);
    }
}
