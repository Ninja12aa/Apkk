package com.lacomerapp;

import com.google.android.gms.common.internal.ImagesContract;
import h2.d0;
import h2.f0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtConsultaImagenArticulo_articuloImagenVOItem extends com.genexus.xml.c {

    /* renamed from: j, reason: collision with root package name */
    private static HashMap f9502j = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    protected byte f9503a;

    /* renamed from: b, reason: collision with root package name */
    protected short f9504b;

    /* renamed from: c, reason: collision with root package name */
    protected short f9505c;

    /* renamed from: d, reason: collision with root package name */
    protected short f9506d;

    /* renamed from: e, reason: collision with root package name */
    protected String f9507e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f9508f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f9509g;

    /* renamed from: h, reason: collision with root package name */
    protected String f9510h;

    /* renamed from: i, reason: collision with root package name */
    protected String f9511i;

    public SdtConsultaImagenArticulo_articuloImagenVOItem() {
        this(new u0(SdtConsultaImagenArticulo_articuloImagenVOItem.class));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) f9502j.get(str);
    }

    public String getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Artean() {
        return this.f9510h;
    }

    public short getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Perfil() {
        return this.f9504b;
    }

    public String getgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Url() {
        return this.f9511i;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f9509g = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f9510h = "";
        this.f9503a = (byte) 1;
        this.f9511i = "";
        this.f9507e = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f9509g = false;
        this.f9507e = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f9506d = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f9507e) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f9505c = (short) 0;
                this.f9508f = false;
                if (d0.strcmp2(jVar.h0(), "artEan")) {
                    this.f9510h = jVar.m0();
                    this.f9508f = true;
                    if (t02 > 0) {
                        this.f9505c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "perfil")) {
                    this.f9504b = (short) getnumericvalue(jVar.m0());
                    this.f9508f = true;
                    if (t02 > 0) {
                        this.f9505c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), ImagesContract.URL)) {
                    this.f9511i = jVar.m0();
                    this.f9508f = true;
                    if (t02 > 0) {
                        this.f9505c = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f9508f) {
                    this.f9505c = (short) 1;
                    t02 = jVar.t0();
                }
                this.f9506d = (short) (this.f9506d + 1);
                if (this.f9505c == 0 || this.f9509g) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f9507e);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f9506d * (-1));
                }
            }
        }
        return t02;
    }

    public void setgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Artean(String str) {
        this.f9503a = (byte) 0;
        this.f9510h = str;
    }

    public void setgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Perfil(short s10) {
        this.f9503a = (byte) 0;
        this.f9504b = s10;
    }

    public void setgxTv_SdtConsultaImagenArticulo_articuloImagenVOItem_Url(String str) {
        this.f9503a = (byte) 0;
        this.f9511i = str;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "ConsultaImagenArticulo.articuloImagenVOItem";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("artEan", this.f9510h);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("perfil", d0.trim(d0.str(this.f9504b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s(ImagesContract.URL, this.f9511i);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtConsultaImagenArticulo_articuloImagenVOItem(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtConsultaImagenArticulo_articuloImagenVOItem");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtConsultaImagenArticulo_articuloImagenVOItem(u0 u0Var) {
        super(u0Var, "SdtConsultaImagenArticulo_articuloImagenVOItem");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("artEan", this.f9510h, false, false);
        AddObjectProperty("perfil", Short.valueOf(this.f9504b), false, false);
        AddObjectProperty(ImagesContract.URL, this.f9511i, false, false);
    }
}
