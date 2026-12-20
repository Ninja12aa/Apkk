package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.f0;
import h2.k0;
import h2.u0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class SdtSDTListaArticuloTimbres_Item extends com.genexus.xml.c {
    private static HashMap O = new HashMap();
    protected String A;
    protected String B;
    protected String C;
    protected String D;
    protected String E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected String J;
    protected String K;
    protected String L;
    protected String M;
    protected String N;

    /* renamed from: a, reason: collision with root package name */
    protected byte f12966a;

    /* renamed from: b, reason: collision with root package name */
    protected short f12967b;

    /* renamed from: c, reason: collision with root package name */
    protected short f12968c;

    /* renamed from: d, reason: collision with root package name */
    protected short f12969d;

    /* renamed from: e, reason: collision with root package name */
    protected short f12970e;

    /* renamed from: f, reason: collision with root package name */
    protected String f12971f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f12972g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f12973h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f12974i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f12975j;

    /* renamed from: k, reason: collision with root package name */
    protected String f12976k;

    /* renamed from: l, reason: collision with root package name */
    protected String f12977l;

    /* renamed from: m, reason: collision with root package name */
    protected String f12978m;

    /* renamed from: n, reason: collision with root package name */
    protected String f12979n;

    /* renamed from: o, reason: collision with root package name */
    protected String f12980o;

    /* renamed from: p, reason: collision with root package name */
    protected String f12981p;

    /* renamed from: q, reason: collision with root package name */
    protected String f12982q;

    /* renamed from: r, reason: collision with root package name */
    protected String f12983r;

    /* renamed from: s, reason: collision with root package name */
    protected String f12984s;

    /* renamed from: t, reason: collision with root package name */
    protected String f12985t;

    /* renamed from: u, reason: collision with root package name */
    protected String f12986u;

    /* renamed from: v, reason: collision with root package name */
    protected String f12987v;

    /* renamed from: w, reason: collision with root package name */
    protected String f12988w;

    /* renamed from: x, reason: collision with root package name */
    protected String f12989x;

    /* renamed from: y, reason: collision with root package name */
    protected String f12990y;

    /* renamed from: z, reason: collision with root package name */
    protected String f12991z;

    public SdtSDTListaArticuloTimbres_Item() {
        this(new u0(SdtSDTListaArticuloTimbres_Item.class));
    }

    public void entitytosdt(b2.d dVar) {
        setgxTv_SdtSDTListaArticuloTimbres_Item_Id(dVar.k("Id"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Codigobarras(dVar.k("CodigoBarras"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(dVar.k("Imagen"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(dVar.k("Precio"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(dVar.k("PrecioQuince"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(dVar.k("PrecioTreinta"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(dVar.k("Icono"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(dVar.k("IconoQuince"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(dVar.k("IconoTreinta"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres((short) d0.lval(dVar.k("Timbres")));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Texto(dVar.k("Texto"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquince(dVar.k("TextoQuince"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreinta(dVar.k("TextoTreinta"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(dVar.k("TextoNaranja"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(dVar.k("TextoQuinceNaranja"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(dVar.k("TextoTreintaNaranja"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(dVar.k("TextoVerde"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(dVar.k("TextoQuinceVerde"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(dVar.k("TextoTreintaVerde"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(dVar.k("TextoVino"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(dVar.k("TextoQuinceVino"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(dVar.k("TextoTreintaVino"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Preciogris(dVar.k("PrecioGris"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquincegris(dVar.k("PrecioQuinceGris"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreintagris(dVar.k("PrecioTreintaGris"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(d0.boolval(dVar.k("Editable")));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar(dVar.k("IcoEliminar"));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(d0.boolval(dVar.k("Elimina")));
        setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla((short) d0.lval(dVar.k("Casilla")));
    }

    @Override // com.genexus.xml.c
    public String getJsonMap(String str) {
        return (String) O.get(str);
    }

    public short getgxTv_SdtSDTListaArticuloTimbres_Item_Casilla() {
        return this.f12968c;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Codigobarras() {
        return this.f12977l;
    }

    public boolean getgxTv_SdtSDTListaArticuloTimbres_Item_Editable() {
        return this.f12972g;
    }

    public boolean getgxTv_SdtSDTListaArticuloTimbres_Item_Elimina() {
        return this.f12973h;
    }

    @k0
    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar() {
        return this.N;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar_gxi() {
        return this.I;
    }

    @k0
    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Icono() {
        return this.K;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi() {
        return this.f12982q;
    }

    @k0
    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince() {
        return this.L;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi() {
        return this.f12983r;
    }

    @k0
    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta() {
        return this.M;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi() {
        return this.f12984s;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Id() {
        return this.f12976k;
    }

    @k0
    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Imagen() {
        return this.J;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi() {
        return this.f12978m;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Precio() {
        return this.f12979n;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Preciogris() {
        return this.F;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince() {
        return this.f12980o;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Precioquincegris() {
        return this.G;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta() {
        return this.f12981p;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreintagris() {
        return this.H;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Texto() {
        return this.f12985t;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja() {
        return this.f12988w;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textoquince() {
        return this.f12986u;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja() {
        return this.f12989x;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde() {
        return this.A;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino() {
        return this.D;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textotreinta() {
        return this.f12987v;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja() {
        return this.f12990y;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde() {
        return this.B;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino() {
        return this.E;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde() {
        return this.f12991z;
    }

    public String getgxTv_SdtSDTListaArticuloTimbres_Item_Textovino() {
        return this.C;
    }

    public short getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres() {
        return this.f12967b;
    }

    public long getnumericvalue(String str) {
        if (d0.notNumeric(str)) {
            this.f12975j = true;
        }
        return d0.lval(str);
    }

    @Override // com.genexus.xml.c
    public void initialize() {
        this.f12976k = "";
        this.f12966a = (byte) 1;
        this.f12977l = "";
        this.J = "";
        this.f12978m = "";
        this.f12979n = "";
        this.f12980o = "";
        this.f12981p = "";
        this.K = "";
        this.f12982q = "";
        this.L = "";
        this.f12983r = "";
        this.M = "";
        this.f12984s = "";
        this.f12985t = "";
        this.f12986u = "";
        this.f12987v = "";
        this.f12988w = "";
        this.f12989x = "";
        this.f12990y = "";
        this.f12991z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.N = "";
        this.I = "";
        this.f12971f = "";
    }

    @Override // com.genexus.xml.c
    public short readxml(com.genexus.xml.j jVar, String str) {
        this.f12975j = false;
        this.f12971f = jVar.i0();
        if (jVar.g0() != 0) {
            return (short) 1;
        }
        short t02 = jVar.t0();
        this.f12970e = (short) 0;
        while (true) {
            if ((d0.strcmp(jVar.i0(), this.f12971f) != 0 || jVar.k0() == 1) && t02 > 0) {
                this.f12969d = (short) 0;
                this.f12974i = false;
                if (d0.strcmp2(jVar.h0(), "Id")) {
                    this.f12976k = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "CodigoBarras")) {
                    this.f12977l = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen")) {
                    this.J = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Imagen_GXI")) {
                    this.f12978m = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Precio")) {
                    this.f12979n = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioQuince")) {
                    this.f12980o = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioTreinta")) {
                    this.f12981p = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono")) {
                    this.K = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Icono_GXI")) {
                    this.f12982q = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoQuince")) {
                    this.L = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoQuince_GXI")) {
                    this.f12983r = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoTreinta")) {
                    this.M = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IconoTreinta_GXI")) {
                    this.f12984s = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Timbres")) {
                    this.f12967b = (short) getnumericvalue(jVar.m0());
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Texto")) {
                    this.f12985t = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoQuince")) {
                    this.f12986u = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoTreinta")) {
                    this.f12987v = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoNaranja")) {
                    this.f12988w = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoQuinceNaranja")) {
                    this.f12989x = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoTreintaNaranja")) {
                    this.f12990y = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoVerde")) {
                    this.f12991z = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoQuinceVerde")) {
                    this.A = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoTreintaVerde")) {
                    this.B = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoVino")) {
                    this.C = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoQuinceVino")) {
                    this.D = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "TextoTreintaVino")) {
                    this.E = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioGris")) {
                    this.F = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioQuinceGris")) {
                    this.G = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "PrecioTreintaGris")) {
                    this.H = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Editable")) {
                    this.f12972g = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoEliminar")) {
                    this.N = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "IcoEliminar_GXI")) {
                    this.I = jVar.m0();
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Elimina")) {
                    this.f12973h = d0.strcmp(jVar.m0(), "true") == 0 || d0.strcmp(jVar.m0(), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0;
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (d0.strcmp2(jVar.h0(), "Casilla")) {
                    this.f12968c = (short) getnumericvalue(jVar.m0());
                    this.f12974i = true;
                    if (t02 > 0) {
                        this.f12969d = (short) 1;
                    }
                    t02 = jVar.t0();
                }
                if (!this.f12974i) {
                    this.f12969d = (short) 1;
                    t02 = jVar.t0();
                }
                this.f12970e = (short) (this.f12970e + 1);
                if (this.f12969d == 0 || this.f12975j) {
                    StringBuilder sb2 = new StringBuilder();
                    f0 f0Var = this.context.f30175b;
                    sb2.append(f0Var.f28486n);
                    sb2.append("Error reading ");
                    sb2.append(this.f12971f);
                    sb2.append(d0.newLine());
                    f0Var.f28486n = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    f0 f0Var2 = this.context.f30175b;
                    sb3.append(f0Var2.f28486n);
                    sb3.append("Message: ");
                    sb3.append(jVar.v0());
                    f0Var2.f28486n = sb3.toString();
                    t02 = (short) (this.f12970e * (-1));
                }
            }
        }
        return t02;
    }

    public void sdttoentity(b2.d dVar) {
        dVar.b("Id", d0.trim(this.f12976k));
        dVar.b("CodigoBarras", d0.trim(this.f12977l));
        String str = this.J;
        dVar.b("Imagen", (str == null || str.length() != 0) ? d0.trim(this.J) : h2.r.b(this.f12978m));
        dVar.b("Precio", d0.trim(this.f12979n));
        dVar.b("PrecioQuince", d0.trim(this.f12980o));
        dVar.b("PrecioTreinta", d0.trim(this.f12981p));
        String str2 = this.K;
        dVar.b("Icono", (str2 == null || str2.length() != 0) ? d0.trim(this.K) : h2.r.b(this.f12982q));
        String str3 = this.L;
        dVar.b("IconoQuince", (str3 == null || str3.length() != 0) ? d0.trim(this.L) : h2.r.b(this.f12983r));
        String str4 = this.M;
        dVar.b("IconoTreinta", (str4 == null || str4.length() != 0) ? d0.trim(this.M) : h2.r.b(this.f12984s));
        dVar.b("Timbres", d0.trim(d0.str(this.f12967b, 4, 0)));
        dVar.b("Texto", d0.trim(this.f12985t));
        dVar.b("TextoQuince", d0.trim(this.f12986u));
        dVar.b("TextoTreinta", d0.trim(this.f12987v));
        dVar.b("TextoNaranja", d0.trim(this.f12988w));
        dVar.b("TextoQuinceNaranja", d0.trim(this.f12989x));
        dVar.b("TextoTreintaNaranja", d0.trim(this.f12990y));
        dVar.b("TextoVerde", d0.trim(this.f12991z));
        dVar.b("TextoQuinceVerde", d0.trim(this.A));
        dVar.b("TextoTreintaVerde", d0.trim(this.B));
        dVar.b("TextoVino", d0.trim(this.C));
        dVar.b("TextoQuinceVino", d0.trim(this.D));
        dVar.b("TextoTreintaVino", d0.trim(this.E));
        dVar.b("PrecioGris", d0.trim(this.F));
        dVar.b("PrecioQuinceGris", d0.trim(this.G));
        dVar.b("PrecioTreintaGris", d0.trim(this.H));
        dVar.b("Editable", d0.trim(d0.booltostr(this.f12972g)));
        String str5 = this.N;
        dVar.b("IcoEliminar", (str5 == null || str5.length() != 0) ? d0.trim(this.N) : h2.r.b(this.I));
        dVar.b("Elimina", d0.trim(d0.booltostr(this.f12973h)));
        dVar.b("Casilla", d0.trim(d0.str(this.f12968c, 4, 0)));
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(short s10) {
        this.f12966a = (byte) 0;
        this.f12968c = s10;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Codigobarras(String str) {
        this.f12966a = (byte) 0;
        this.f12977l = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(boolean z10) {
        this.f12966a = (byte) 0;
        this.f12972g = z10;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(boolean z10) {
        this.f12966a = (byte) 0;
        this.f12973h = z10;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar(String str) {
        this.f12966a = (byte) 0;
        this.N = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar_gxi(String str) {
        this.f12966a = (byte) 0;
        this.I = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(String str) {
        this.f12966a = (byte) 0;
        this.K = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(String str) {
        this.f12966a = (byte) 0;
        this.f12982q = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(String str) {
        this.f12966a = (byte) 0;
        this.L = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(String str) {
        this.f12966a = (byte) 0;
        this.f12983r = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(String str) {
        this.f12966a = (byte) 0;
        this.M = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(String str) {
        this.f12966a = (byte) 0;
        this.f12984s = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Id(String str) {
        this.f12966a = (byte) 0;
        this.f12976k = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(String str) {
        this.f12966a = (byte) 0;
        this.J = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi(String str) {
        this.f12966a = (byte) 0;
        this.f12978m = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(String str) {
        this.f12966a = (byte) 0;
        this.f12979n = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Preciogris(String str) {
        this.f12966a = (byte) 0;
        this.F = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(String str) {
        this.f12966a = (byte) 0;
        this.f12980o = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquincegris(String str) {
        this.f12966a = (byte) 0;
        this.G = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(String str) {
        this.f12966a = (byte) 0;
        this.f12981p = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreintagris(String str) {
        this.f12966a = (byte) 0;
        this.H = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Texto(String str) {
        this.f12966a = (byte) 0;
        this.f12985t = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(String str) {
        this.f12966a = (byte) 0;
        this.f12988w = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquince(String str) {
        this.f12966a = (byte) 0;
        this.f12986u = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(String str) {
        this.f12966a = (byte) 0;
        this.f12989x = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(String str) {
        this.f12966a = (byte) 0;
        this.A = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(String str) {
        this.f12966a = (byte) 0;
        this.D = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreinta(String str) {
        this.f12966a = (byte) 0;
        this.f12987v = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(String str) {
        this.f12966a = (byte) 0;
        this.f12990y = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(String str) {
        this.f12966a = (byte) 0;
        this.B = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(String str) {
        this.f12966a = (byte) 0;
        this.E = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(String str) {
        this.f12966a = (byte) 0;
        this.f12991z = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(String str) {
        this.f12966a = (byte) 0;
        this.C = str;
    }

    public void setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(short s10) {
        this.f12966a = (byte) 0;
        this.f12967b = s10;
    }

    @Override // com.genexus.xml.c
    public void tojson() {
        tojson(true);
    }

    @Override // com.genexus.xml.c
    public void writexml(com.genexus.xml.k kVar, String str, String str2, boolean z10) {
        if (d0.strcmp("", str) == 0) {
            str = "SDTListaArticuloTimbres.Item";
        }
        kVar.y(str);
        if (d0.strcmp(d0.left(str2, 10), "[*:nosend]") != 0) {
            kVar.p("xmlns", str2);
        } else {
            str2 = d0.right(str2, d0.len(str2) - 10);
        }
        kVar.s("Id", this.f12976k);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("CodigoBarras", this.f12977l);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen", this.J);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Imagen_GXI", this.f12978m);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Precio", this.f12979n);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioQuince", this.f12980o);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioTreinta", this.f12981p);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Icono", this.K);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Icono_GXI", this.f12982q);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoQuince", this.L);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoQuince_GXI", this.f12983r);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoTreinta", this.M);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IconoTreinta_GXI", this.f12984s);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Timbres", d0.trim(d0.str(this.f12967b, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Texto", this.f12985t);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoQuince", this.f12986u);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoTreinta", this.f12987v);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoNaranja", this.f12988w);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoQuinceNaranja", this.f12989x);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoTreintaNaranja", this.f12990y);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoVerde", this.f12991z);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoQuinceVerde", this.A);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoTreintaVerde", this.B);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoVino", this.C);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoQuinceVino", this.D);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("TextoTreintaVino", this.E);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioGris", this.F);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioQuinceGris", this.G);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("PrecioTreintaGris", this.H);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Editable", d0.booltostr(this.f12972g));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoEliminar", this.N);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("IcoEliminar_GXI", this.I);
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Elimina", d0.booltostr(this.f12973h));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.s("Casilla", d0.trim(d0.str(this.f12968c, 4, 0)));
        if (d0.strcmp(str2, "LaComerApp_PerfHorario") != 0) {
            kVar.p("xmlns", "LaComerApp_PerfHorario");
        }
        kVar.t();
    }

    public SdtSDTListaArticuloTimbres_Item(int i10, u0 u0Var) {
        super(i10, u0Var, "SdtSDTListaArticuloTimbres_Item");
    }

    public void tojson(boolean z10) {
        tojson(z10, true);
    }

    public SdtSDTListaArticuloTimbres_Item(u0 u0Var) {
        super(u0Var, "SdtSDTListaArticuloTimbres_Item");
    }

    @Override // com.genexus.xml.c
    public void tojson(boolean z10, boolean z11) {
        AddObjectProperty("Id", this.f12976k, false, false);
        AddObjectProperty("CodigoBarras", this.f12977l, false, false);
        AddObjectProperty("Imagen", this.J, false, false);
        AddObjectProperty("Imagen_GXI", this.f12978m, false, false);
        AddObjectProperty("Precio", this.f12979n, false, false);
        AddObjectProperty("PrecioQuince", this.f12980o, false, false);
        AddObjectProperty("PrecioTreinta", this.f12981p, false, false);
        AddObjectProperty("Icono", this.K, false, false);
        AddObjectProperty("Icono_GXI", this.f12982q, false, false);
        AddObjectProperty("IconoQuince", this.L, false, false);
        AddObjectProperty("IconoQuince_GXI", this.f12983r, false, false);
        AddObjectProperty("IconoTreinta", this.M, false, false);
        AddObjectProperty("IconoTreinta_GXI", this.f12984s, false, false);
        AddObjectProperty("Timbres", Short.valueOf(this.f12967b), false, false);
        AddObjectProperty("Texto", this.f12985t, false, false);
        AddObjectProperty("TextoQuince", this.f12986u, false, false);
        AddObjectProperty("TextoTreinta", this.f12987v, false, false);
        AddObjectProperty("TextoNaranja", this.f12988w, false, false);
        AddObjectProperty("TextoQuinceNaranja", this.f12989x, false, false);
        AddObjectProperty("TextoTreintaNaranja", this.f12990y, false, false);
        AddObjectProperty("TextoVerde", this.f12991z, false, false);
        AddObjectProperty("TextoQuinceVerde", this.A, false, false);
        AddObjectProperty("TextoTreintaVerde", this.B, false, false);
        AddObjectProperty("TextoVino", this.C, false, false);
        AddObjectProperty("TextoQuinceVino", this.D, false, false);
        AddObjectProperty("TextoTreintaVino", this.E, false, false);
        AddObjectProperty("PrecioGris", this.F, false, false);
        AddObjectProperty("PrecioQuinceGris", this.G, false, false);
        AddObjectProperty("PrecioTreintaGris", this.H, false, false);
        AddObjectProperty("Editable", Boolean.valueOf(this.f12972g), false, false);
        AddObjectProperty("IcoEliminar", this.N, false, false);
        AddObjectProperty("IcoEliminar_GXI", this.I, false, false);
        AddObjectProperty("Elimina", Boolean.valueOf(this.f12973h), false, false);
        AddObjectProperty("Casilla", Short.valueOf(this.f12968c), false, false);
    }
}
