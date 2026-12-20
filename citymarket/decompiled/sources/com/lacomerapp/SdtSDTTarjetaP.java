package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTTarjetaP extends com.genexus.xml.c {

    /* renamed from: t, reason: collision with root package name */
    private static HashMap f14114t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f14115a;

    /* renamed from: b, reason: collision with root package name */
    protected short f14116b;

    /* renamed from: c, reason: collision with root package name */
    protected short f14117c;

    /* renamed from: d, reason: collision with root package name */
    protected int f14118d;

    /* renamed from: e, reason: collision with root package name */
    protected long f14119e;

    /* renamed from: f, reason: collision with root package name */
    protected long f14120f;

    /* renamed from: g, reason: collision with root package name */
    protected String f14121g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f14122h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f14123i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f14124j;

    /* renamed from: k, reason: collision with root package name */
    protected String f14125k;

    /* renamed from: l, reason: collision with root package name */
    protected String f14126l;

    /* renamed from: m, reason: collision with root package name */
    protected String f14127m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14128n;

    /* renamed from: o, reason: collision with root package name */
    protected String f14129o;

    /* renamed from: p, reason: collision with root package name */
    protected String f14130p;

    /* renamed from: q, reason: collision with root package name */
    protected String f14131q;

    /* renamed from: r, reason: collision with root package name */
    protected String f14132r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14133s;

    public SdtSDTTarjetaP() {
        this(new u0(SdtSDTTarjetaP.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTTarjetaP_Tarjetaid((int) d0.lval(dVar.k("tarjetaId")));
        setgxTv_SdtSDTTarjetaP_Tokenid(dVar.k("tokenId"));
        setgxTv_SdtSDTTarjetaP_Tipo(dVar.k("tipo"));
        setgxTv_SdtSDTTarjetaP_Titular(dVar.k("titular"));
        setgxTv_SdtSDTTarjetaP_Notarjeta(dVar.k("noTarjeta"));
        setgxTv_SdtSDTTarjetaP_Notarjetaformato(dVar.k("noTarjetaFormato"));
        setgxTv_SdtSDTTarjetaP_Logo(dVar.k("logo"));
        setgxTv_SdtSDTTarjetaP_Idtipo(d0.lval(dVar.k("idTipo")));
        setgxTv_SdtSDTTarjetaP_Clieid(d0.lval(dVar.k("clieId")));
        setgxTv_SdtSDTTarjetaP_Check(dVar.k("Check"));
        setgxTv_SdtSDTTarjetaP_Agregado(d0.boolval(dVar.k("Agregado")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f14114t.get(str);
    }

    public boolean getgxTv_SdtSDTTarjetaP_Agregado() {
        return this.f14122h;
    }

    @k0
    public String getgxTv_SdtSDTTarjetaP_Check() {
        return this.f14133s;
    }

    public String getgxTv_SdtSDTTarjetaP_Check_gxi() {
        return this.f14131q;
    }

    public long getgxTv_SdtSDTTarjetaP_Clieid() {
        return this.f14120f;
    }

    public long getgxTv_SdtSDTTarjetaP_Idtipo() {
        return this.f14119e;
    }

    @k0
    public String getgxTv_SdtSDTTarjetaP_Logo() {
        return this.f14132r;
    }

    public String getgxTv_SdtSDTTarjetaP_Logo_gxi() {
        return this.f14130p;
    }

    public String getgxTv_SdtSDTTarjetaP_Notarjeta() {
        return this.f14128n;
    }

    public String getgxTv_SdtSDTTarjetaP_Notarjetaformato() {
        return this.f14129o;
    }

    public int getgxTv_SdtSDTTarjetaP_Tarjetaid() {
        return this.f14118d;
    }

    public String getgxTv_SdtSDTTarjetaP_Tipo() {
        return this.f14126l;
    }

    public String getgxTv_SdtSDTTarjetaP_Titular() {
        return this.f14127m;
    }

    public String getgxTv_SdtSDTTarjetaP_Tokenid() {
        return this.f14125k;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f14124j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f14115a = (byte) 1;
        this.f14125k = "";
        this.f14126l = "";
        this.f14127m = "";
        this.f14128n = "";
        this.f14129o = "";
        this.f14132r = "";
        this.f14130p = "";
        this.f14133s = "";
        this.f14131q = "";
        this.f14121g = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f14124j = false;
        this.f14121g = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f14117c = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f14121g) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f14116b = (short) 0;
                this.f14123i = false;
                if (d0.strcmp2(jVar.h0(), "tarjetaId")) {
                    this.f14118d = (int) getnumericvalue(jVar.m0());
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tokenId")) {
                    this.f14125k = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "tipo")) {
                    this.f14126l = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "titular")) {
                    this.f14127m = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjeta")) {
                    this.f14128n = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "noTarjetaFormato")) {
                    this.f14129o = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo")) {
                    this.f14132r = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "logo_GXI")) {
                    this.f14130p = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "idTipo")) {
                    this.f14119e = getnumericvalue(jVar.m0());
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "clieId")) {
                    this.f14120f = getnumericvalue(jVar.m0());
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check")) {
                    this.f14133s = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Check_GXI")) {
                    this.f14131q = jVar.m0();
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Agregado")) {
                    this.f14122h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f14123i = true;
                    if (t02 > 0) {
                        this.f14116b = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f14123i) {
                    this.f14116b = (short) 1;
                    t02 = jVar.t0();
                }
                this.f14117c = (short) (this.f14117c + 1);
                if (this.f14116b == 0 || this.f14124j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f14121g);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f14117c * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("tarjetaId", d0.trim(d0.str(this.f14118d, 8, 0)));
        dVar.b("tokenId", d0.trim(this.f14125k));
        dVar.b("tipo", d0.trim(this.f14126l));
        dVar.b("titular", d0.trim(this.f14127m));
        dVar.b("noTarjeta", d0.trim(this.f14128n));
        dVar.b("noTarjetaFormato", d0.trim(this.f14129o));
        String str = this.f14132r;
        dVar.b("logo", (str == null || str.length() != 0) ? d0.trim(this.f14132r) : h2.r.b(this.f14130p));
        dVar.b("idTipo", d0.trim(d0.str(this.f14119e, 10, 0)));
        dVar.b("clieId", d0.trim(d0.str(this.f14120f, 10, 0)));
        String str2 = this.f14133s;
        dVar.b("Check", (str2 == null || str2.length() != 0) ? d0.trim(this.f14133s) : h2.r.b(this.f14131q));
        dVar.b("Agregado", d0.trim(d0.booltostr(this.f14122h)));
    }

    public void setgxTv_SdtSDTTarjetaP_Agregado(boolean z10) {
        this.f14115a = (byte) 0;
        this.f14122h = z10;
    }

    public void setgxTv_SdtSDTTarjetaP_Check(String str) {
        this.f14115a = (byte) 0;
        this.f14133s = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Check_gxi(String str) {
        this.f14115a = (byte) 0;
        this.f14131q = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Clieid(long j10) {
        this.f14115a = (byte) 0;
        this.f14120f = j10;
    }

    public void setgxTv_SdtSDTTarjetaP_Idtipo(long j10) {
        this.f14115a = (byte) 0;
        this.f14119e = j10;
    }

    public void setgxTv_SdtSDTTarjetaP_Logo(String str) {
        this.f14115a = (byte) 0;
        this.f14132r = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Logo_gxi(String str) {
        this.f14115a = (byte) 0;
        this.f14130p = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Notarjeta(String str) {
        this.f14115a = (byte) 0;
        this.f14128n = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Notarjetaformato(String str) {
        this.f14115a = (byte) 0;
        this.f14129o = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Tarjetaid(int i10) {
        this.f14115a = (byte) 0;
        this.f14118d = i10;
    }

    public void setgxTv_SdtSDTTarjetaP_Tipo(String str) {
        this.f14115a = (byte) 0;
        this.f14126l = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Titular(String str) {
        this.f14115a = (byte) 0;
        this.f14127m = str;
    }

    public void setgxTv_SdtSDTTarjetaP_Tokenid(String str) {
        this.f14115a = (byte) 0;
        this.f14125k = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTTarjetaP";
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
        kVar.s("tarjetaId", d0.trim(d0.str(this.f14118d, 8, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tokenId", this.f14125k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("tipo", this.f14126l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("titular", this.f14127m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjeta", this.f14128n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("noTarjetaFormato", this.f14129o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo", this.f14132r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("logo_GXI", this.f14130p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("idTipo", d0.trim(d0.str(this.f14119e, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("clieId", d0.trim(d0.str(this.f14120f, 10, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check", this.f14133s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Check_GXI", this.f14131q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Agregado", d0.booltostr(this.f14122h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTTarjetaP(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTTarjetaP");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTTarjetaP(u0 u0Var) {
        super(u0Var, "SdtSDTTarjetaP");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("tarjetaId", Integer.valueOf(this.f14118d), false, false);
        AddObjectProperty("tokenId", this.f14125k, false, false);
        AddObjectProperty("tipo", this.f14126l, false, false);
        AddObjectProperty("titular", this.f14127m, false, false);
        AddObjectProperty("noTarjeta", this.f14128n, false, false);
        AddObjectProperty("noTarjetaFormato", this.f14129o, false, false);
        AddObjectProperty("logo", this.f14132r, false, false);
        AddObjectProperty("logo_GXI", this.f14130p, false, false);
        AddObjectProperty("idTipo", Long.valueOf(this.f14119e), false, false);
        AddObjectProperty("clieId", Long.valueOf(this.f14120f), false, false);
        AddObjectProperty("Check", this.f14133s, false, false);
        AddObjectProperty("Check_GXI", this.f14131q, false, false);
        AddObjectProperty("Agregado", Boolean.valueOf(this.f14122h), false, false);
    }
}
