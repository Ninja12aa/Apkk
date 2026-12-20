package com.lacomerapp;

import com.genexus.GxSilentTrnSdt;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtBACK_TC_PROPIEDAD extends GxSilentTrnSdt implements b2.f {

    /* renamed from: q, reason: collision with root package name */
    private static HashMap f9041q = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    protected byte f9042e;

    /* renamed from: f, reason: collision with root package name */
    protected short f9043f;

    /* renamed from: g, reason: collision with root package name */
    protected short f9044g;

    /* renamed from: h, reason: collision with root package name */
    protected short f9045h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9046i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9047j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f9048k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f9049l;

    /* renamed from: m, reason: collision with root package name */
    protected String f9050m;

    /* renamed from: n, reason: collision with root package name */
    protected String f9051n;

    /* renamed from: o, reason: collision with root package name */
    protected String f9052o;

    /* renamed from: p, reason: collision with root package name */
    protected String f9053p;

    public SdtBACK_TC_PROPIEDAD(int i10) {
        this(i10, new u0(SdtBACK_TC_PROPIEDAD.class));
    }

    @Override // b2.f
    public boolean a() {
        return p();
    }

    @Override // b2.f
    public void b(b2.d dVar) {
        q().d();
        sdttoentity(dVar);
    }

    @Override // b2.f
    public boolean c(b2.d dVar) {
        entitytosdt(dVar);
        n();
        sdttoentity(dVar);
        return p();
    }

    @Override // b2.f
    public s6.l d() {
        return q().a();
    }

    @Override // b2.f
    public boolean delete() {
        k();
        return p();
    }

    @Override // b2.f
    public String e() {
        return "BACK_TC_PROPIEDAD";
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad(dVar.k("ID_PROPIEDAD"));
        setgxTv_SdtBACK_TC_PROPIEDAD_Valor(dVar.k("VALOR"));
    }

    @Override // b2.f
    public boolean f(b2.d dVar) {
        x(dVar.k("ID_PROPIEDAD"));
        sdttoentity(dVar);
        return p();
    }

    @Override // com.genexus.GxSilentTrnSdt, com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9041q.get(str);
    }

    public String getgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad() {
        return this.f9050m;
    }

    public String getgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z() {
        return this.f9052o;
    }

    public boolean getgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z_IsNull() {
        return false;
    }

    public short getgxTv_SdtBACK_TC_PROPIEDAD_Initialized() {
        return this.f9043f;
    }

    public boolean getgxTv_SdtBACK_TC_PROPIEDAD_Initialized_IsNull() {
        return false;
    }

    public String getgxTv_SdtBACK_TC_PROPIEDAD_Mode() {
        return this.f9046i;
    }

    public boolean getgxTv_SdtBACK_TC_PROPIEDAD_Mode_IsNull() {
        return false;
    }

    public String getgxTv_SdtBACK_TC_PROPIEDAD_Valor() {
        return this.f9051n;
    }

    public String getgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z() {
        return this.f9053p;
    }

    public boolean getgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z_IsNull() {
        return false;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9049l = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.GxSilentTrnSdt, com.genexus.xml.c
    public void initialize() {
        this.f9050m = "";
        this.f9042e = (byte) 1;
        this.f9051n = "";
        this.f9046i = "";
        this.f9052o = "";
        this.f9053p = "";
        this.f9047j = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9049l = false;
        this.f9047j = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9045h = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9047j) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9044g = (short) 0;
                this.f9048k = false;
                if (d0.strcmp2(jVar.h0(), "ID_PROPIEDAD")) {
                    this.f9050m = jVar.m0();
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VALOR")) {
                    this.f9051n = jVar.m0();
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Mode")) {
                    this.f9046i = jVar.m0();
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Initialized")) {
                    this.f9043f = (short) getnumericvalue(jVar.m0());
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "ID_PROPIEDAD_Z")) {
                    this.f9052o = jVar.m0();
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "VALOR_Z")) {
                    this.f9053p = jVar.m0();
                    this.f9048k = true;
                    if (t02 > 0) {
                        this.f9044g = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9048k) {
                    this.f9044g = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9045h = (short) (this.f9045h + 1);
                if (this.f9044g == 0 || this.f9049l) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9047j);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9045h * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("ID_PROPIEDAD", d0.trim(this.f9050m));
        dVar.b("VALOR", d0.trim(this.f9051n));
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad(String str) {
        this.f9042e = (byte) 0;
        if (d0.strcmp(this.f9050m, str) != 0) {
            this.f9046i = "INS";
            setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z_SetNull();
            setgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z_SetNull();
        }
        o("Id_propiedad");
        this.f9050m = str;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z(String str) {
        this.f9042e = (byte) 0;
        o("Id_propiedad_Z");
        this.f9052o = str;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Id_propiedad_Z_SetNull() {
        this.f9052o = "";
        o("Id_propiedad_Z");
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Initialized(short s10) {
        this.f9042e = (byte) 0;
        o("Initialized");
        this.f9043f = s10;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Initialized_SetNull() {
        this.f9043f = (short) 0;
        o("Initialized");
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Mode(String str) {
        this.f9042e = (byte) 0;
        o("Mode");
        this.f9046i = str;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Mode_SetNull() {
        this.f9046i = "";
        o("Mode");
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Valor(String str) {
        this.f9042e = (byte) 0;
        o("Valor");
        this.f9051n = str;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z(String str) {
        this.f9042e = (byte) 0;
        o("Valor_Z");
        this.f9053p = str;
    }

    public void setgxTv_SdtBACK_TC_PROPIEDAD_Valor_Z_SetNull() {
        this.f9053p = "";
        o("Valor_Z");
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "BACK_TC_PROPIEDAD";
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
        kVar.s("ID_PROPIEDAD", this.f9050m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("VALOR", this.f9051n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        if (z10) {
            kVar.s("Mode", this.f9046i);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("Initialized", d0.trim(d0.str(this.f9043f, 4, 0)));
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("ID_PROPIEDAD_Z", this.f9052o);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
            kVar.s("VALOR_Z", this.f9053p);
            if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
                kVar.p("xmlns", "LaComerApp_PerfHorario");
            }
        }
        kVar.t();
    }

    public void x(String str) {
        q().c(new Object[]{str});
    }

    public SdtBACK_TC_PROPIEDAD(int i10, u0 u0Var) {
        super(u0Var, "SdtBACK_TC_PROPIEDAD");
        initialize(i10);
    }

    public void initialize(int i10) {
        initialize();
        y6.b bVar = new y6.b(i10, this.context);
        bVar.F();
        bVar.n(this, (byte) 1);
        t(bVar);
        bVar.j("INS");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("ID_PROPIEDAD", this.f9050m, false, z11);
        AddObjectProperty("VALOR", this.f9051n, false, z11);
        if (z10) {
            AddObjectProperty("Mode", this.f9046i, false, z11);
            AddObjectProperty("Initialized", Short.valueOf(this.f9043f), false, z11);
            AddObjectProperty("ID_PROPIEDAD_Z", this.f9052o, false, z11);
            AddObjectProperty("VALOR_Z", this.f9053p, false, z11);
        }
    }
}
