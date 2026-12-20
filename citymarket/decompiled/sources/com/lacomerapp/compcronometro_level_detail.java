package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.MathContext;

/* loaded from: classes3.dex */
public final class compcronometro_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f17838i;

    /* renamed from: j, reason: collision with root package name */
    private short f17839j;

    /* renamed from: k, reason: collision with root package name */
    private short f17840k;

    /* renamed from: l, reason: collision with root package name */
    private short f17841l;

    /* renamed from: m, reason: collision with root package name */
    private int f17842m;

    /* renamed from: n, reason: collision with root package name */
    private int f17843n;

    /* renamed from: o, reason: collision with root package name */
    private int f17844o;

    /* renamed from: p, reason: collision with root package name */
    private int f17845p;

    /* renamed from: q, reason: collision with root package name */
    private String f17846q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17847r;

    /* renamed from: s, reason: collision with root package name */
    private String f17848s;

    /* renamed from: t, reason: collision with root package name */
    private String f17849t;

    /* renamed from: u, reason: collision with root package name */
    private String f17850u;

    /* renamed from: v, reason: collision with root package name */
    private String f17851v;

    /* renamed from: w, reason: collision with root package name */
    private SdtcompCronometro_Level_DetailSdt[] f17852w;

    /* renamed from: x, reason: collision with root package name */
    private b2.b f17853x;

    /* renamed from: y, reason: collision with root package name */
    private b0 f17854y;

    /* renamed from: z, reason: collision with root package name */
    private SdtcompCronometro_Level_DetailSdt f17855z;

    public compcronometro_level_detail(int i10) {
        super(i10, new u0(compcronometro_level_detail.class), "");
    }

    private void l(byte b10, short s10, int i10, int i11, SdtcompCronometro_Level_DetailSdt[] sdtcompCronometro_Level_DetailSdtArr) {
        this.f17838i = b10;
        this.f17839j = s10;
        this.f17842m = i10;
        this.f17843n = i11;
        this.f17852w = sdtcompCronometro_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcompCronometro_Level_DetailSdt[] sdtcompCronometro_Level_DetailSdtArr = {new SdtcompCronometro_Level_DetailSdt()};
        k((byte) d0.lval(hVar.k("SmartDeviceType")), (short) d0.lval(hVar.k("TiempoEdicion")), (int) d0.lval(hVar.k("Diferencia")), (int) d0.lval(hVar.k("gxid")), sdtcompCronometro_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "compCronometro_Level_Detail", null);
        SdtcompCronometro_Level_DetailSdt sdtcompCronometro_Level_DetailSdt = sdtcompCronometro_Level_DetailSdtArr[0];
        if (sdtcompCronometro_Level_DetailSdt != null) {
            sdtcompCronometro_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        String trim;
        String trim2;
        StringBuilder sb2;
        String str;
        this.f17847r = false;
        this.f17845p = this.f17839j - 1;
        short b10 = (short) h2.k.b(h2.k.d(r1).divide(h2.k.d(60L), MathContext.DECIMAL128));
        this.f17840k = b10;
        this.f17841l = (short) (this.f17839j % 60);
        if (b10 < 10) {
            trim = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED + d0.trim(d0.str(this.f17840k, 4, 0));
        } else {
            trim = d0.trim(d0.str(b10, 4, 0));
        }
        this.f17850u = trim;
        short s10 = this.f17841l;
        if (s10 < 10) {
            trim2 = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED + d0.trim(d0.str(this.f17841l, 4, 0));
        } else {
            trim2 = d0.trim(d0.str(s10, 4, 0));
        }
        this.f17851v = trim2;
        this.f17848s = this.f17850u + " : " + this.f17851v;
        if (this.f17841l == 0) {
            this.f17841l = (short) 60;
        }
        if (this.f17838i == 1) {
            sb2 = new StringBuilder();
            sb2.append(this.f17849t);
            sb2.append(d0.strcmp(this.f17849t, "") == 0 ? "" : ", ");
            str = "[\"&Cronometro\",\"Maxvalue\",\"1800\"]";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f17849t);
            sb2.append(d0.strcmp(this.f17849t, "") == 0 ? "" : ", ");
            sb2.append("[\"&Cronometro\",\"Maxvalue\",\"");
            sb2.append(d0.encodeJSON(d0.str(this.f17839j, 4, 0)));
            str = "\"]";
        }
        sb2.append(str);
        this.f17849t = sb2.toString();
        this.f17844o = 0;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f17849t);
        sb3.append(d0.strcmp(this.f17849t, "") == 0 ? "" : ", ");
        sb3.append("[\"&Cronometro\",\"Enabled\",\"1\"]");
        this.f17849t = sb3.toString();
        this.f17854y = new b0(String.class, "internal", "");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f17849t);
        sb4.append(d0.strcmp(this.f17849t, "") == 0 ? "" : ", ");
        sb4.append("[\"&Cronometro\",\"reset\",");
        sb4.append(this.f17854y.Z(false));
        sb4.append("]");
        this.f17849t = sb4.toString();
        this.f17854y = new b0(String.class, "internal", "");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f17849t);
        sb5.append(d0.strcmp(this.f17849t, "") == 0 ? "" : ", ");
        sb5.append("[\"&Cronometro\",\"start\",");
        sb5.append(this.f17854y.Z(false));
        sb5.append("]");
        this.f17849t = sb5.toString();
    }

    protected void j() {
        this.f17852w[0] = this.f17855z;
        h();
        g();
    }

    public void k(byte b10, short s10, int i10, int i11, SdtcompCronometro_Level_DetailSdt[] sdtcompCronometro_Level_DetailSdtArr) {
        l(b10, s10, i10, i11, sdtcompCronometro_Level_DetailSdtArr);
    }

    public void m() {
        this.f17855z = new SdtcompCronometro_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17846q = "";
        this.f17853x = b2.a.f5233a.k();
        this.f17848s = "";
        this.f17849t = "";
        this.f17850u = "";
        this.f17851v = "";
        this.f17854y = new b0(String.class, "internal", "");
    }

    protected void n() {
        String str = "gxid_" + d0.str(this.f17843n, 8, 0);
        this.f17846q = str;
        if (d0.strcmp(this.f17853x.b(str), "") == 0) {
            int i10 = this.f17842m;
            if (i10 > 0) {
                this.f17839j = (short) i10;
            } else {
                this.f17839j = (short) 1;
            }
            i();
            if (this.f17847r) {
                this.f17847r = true;
                j();
            }
            this.f17853x.c(this.f17846q + "gxvar_Tiempotexto", this.f17848s);
            this.f17853x.c(this.f17846q + "gxvar_Cronometro", d0.str(this.f17844o, 6, 0));
            this.f17853x.c(this.f17846q + "gxvar_Tiempoedicion", d0.str(this.f17839j, 4, 0));
            this.f17853x.c(this.f17846q + "gxvar_Contador", d0.str(this.f17845p, 8, 0));
            this.f17853x.c(this.f17846q + "gxvar_Minutos", d0.str(this.f17840k, 4, 0));
            this.f17853x.c(this.f17846q + "gxvar_Segundos", d0.str(this.f17841l, 4, 0));
            this.f17853x.c(this.f17846q, "true");
        } else {
            b2.b bVar = this.f17853x;
            this.f17839j = (short) d0.lval(bVar.b(this.f17846q + "gxvar_Tiempoedicion"));
            this.f17845p = (int) d0.lval(this.f17853x.b(this.f17846q + "gxvar_Contador"));
            b2.b bVar2 = this.f17853x;
            this.f17840k = (short) d0.lval(bVar2.b(this.f17846q + "gxvar_Minutos"));
            b2.b bVar3 = this.f17853x;
            this.f17841l = (short) d0.lval(bVar3.b(this.f17846q + "gxvar_Segundos"));
            this.f17848s = this.f17853x.b(this.f17846q + "gxvar_Tiempotexto");
            this.f17844o = (int) d0.lval(this.f17853x.b(this.f17846q + "gxvar_Cronometro"));
        }
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Tiempotexto(this.f17848s);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Cronometro(this.f17844o);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Contador(this.f17845p);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Segundos(this.f17841l);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Minutos(this.f17840k);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Smartdevicetype(this.f17838i);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Tiempoedicion(this.f17839j);
        this.f17855z.setgxTv_SdtcompCronometro_Level_DetailSdt_Gxdynprop("[ " + this.f17849t + " ]");
        this.f17849t = "";
        j();
    }
}
