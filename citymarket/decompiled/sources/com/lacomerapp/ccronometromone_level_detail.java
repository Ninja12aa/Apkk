package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.MathContext;

/* loaded from: classes3.dex */
public final class ccronometromone_level_detail extends y implements b2.g {
    private b0 A;
    private SdtcCronometroMone_Level_DetailSdt B;

    /* renamed from: i, reason: collision with root package name */
    private byte f17223i;

    /* renamed from: j, reason: collision with root package name */
    private short f17224j;

    /* renamed from: k, reason: collision with root package name */
    private short f17225k;

    /* renamed from: l, reason: collision with root package name */
    private short f17226l;

    /* renamed from: m, reason: collision with root package name */
    private int f17227m;

    /* renamed from: n, reason: collision with root package name */
    private int f17228n;

    /* renamed from: o, reason: collision with root package name */
    private int f17229o;

    /* renamed from: p, reason: collision with root package name */
    private int f17230p;

    /* renamed from: q, reason: collision with root package name */
    private String f17231q;

    /* renamed from: r, reason: collision with root package name */
    private String f17232r;

    /* renamed from: s, reason: collision with root package name */
    private String f17233s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17234t;

    /* renamed from: u, reason: collision with root package name */
    private String f17235u;

    /* renamed from: v, reason: collision with root package name */
    private String f17236v;

    /* renamed from: w, reason: collision with root package name */
    private String f17237w;

    /* renamed from: x, reason: collision with root package name */
    private String f17238x;

    /* renamed from: y, reason: collision with root package name */
    private SdtcCronometroMone_Level_DetailSdt[] f17239y;

    /* renamed from: z, reason: collision with root package name */
    private b2.b f17240z;

    public ccronometromone_level_detail(int i10) {
        super(i10, new u0(ccronometromone_level_detail.class), "");
    }

    private void l(String str, String str2, byte b10, String str3, short s10, int i10, int i11, SdtcCronometroMone_Level_DetailSdt[] sdtcCronometroMone_Level_DetailSdtArr) {
        this.f17231q = str;
        this.f17232r = str2;
        this.f17223i = b10;
        this.f17235u = str3;
        this.f17224j = s10;
        this.f17227m = i10;
        this.f17228n = i11;
        this.f17239y = sdtcCronometroMone_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcCronometroMone_Level_DetailSdt[] sdtcCronometroMone_Level_DetailSdtArr = {new SdtcCronometroMone_Level_DetailSdt()};
        k(hVar.k("Etiqueta"), hVar.k("Sombreado"), (byte) d0.lval(hVar.k("SmartDeviceType")), hVar.k("TiempoTexto"), (short) d0.lval(hVar.k("TiempoEdicion")), (int) d0.lval(hVar.k("Diferencia")), (int) d0.lval(hVar.k("gxid")), sdtcCronometroMone_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "cCronometroMone_Level_Detail", null);
        SdtcCronometroMone_Level_DetailSdt sdtcCronometroMone_Level_DetailSdt = sdtcCronometroMone_Level_DetailSdtArr[0];
        if (sdtcCronometroMone_Level_DetailSdt != null) {
            sdtcCronometroMone_Level_DetailSdt.sdttoentity(j10);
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
        this.f17234t = false;
        this.f17230p = this.f17224j - 1;
        short b10 = (short) h2.k.b(h2.k.d(r1).divide(h2.k.d(60L), MathContext.DECIMAL128));
        this.f17225k = b10;
        this.f17226l = (short) (this.f17224j % 60);
        if (b10 < 10) {
            trim = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED + d0.trim(d0.str(this.f17225k, 4, 0));
        } else {
            trim = d0.trim(d0.str(b10, 4, 0));
        }
        this.f17237w = trim;
        short s10 = this.f17226l;
        if (s10 < 10) {
            trim2 = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED + d0.trim(d0.str(this.f17226l, 4, 0));
        } else {
            trim2 = d0.trim(d0.str(s10, 4, 0));
        }
        this.f17238x = trim2;
        this.f17235u = this.f17237w + " : " + this.f17238x;
        if (this.f17226l == 0) {
            this.f17226l = (short) 60;
        }
        if (this.f17223i == 1) {
            sb2 = new StringBuilder();
            sb2.append(this.f17236v);
            sb2.append(d0.strcmp(this.f17236v, "") == 0 ? "" : ", ");
            str = "[\"&Cronometro\",\"Maxvalue\",\"1800\"]";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f17236v);
            sb2.append(d0.strcmp(this.f17236v, "") == 0 ? "" : ", ");
            sb2.append("[\"&Cronometro\",\"Maxvalue\",\"");
            sb2.append(d0.encodeJSON(d0.str(this.f17224j, 4, 0)));
            str = "\"]";
        }
        sb2.append(str);
        this.f17236v = sb2.toString();
        this.f17229o = 0;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f17236v);
        sb3.append(d0.strcmp(this.f17236v, "") == 0 ? "" : ", ");
        sb3.append("[\"&Cronometro\",\"Enabled\",\"1\"]");
        this.f17236v = sb3.toString();
        this.A = new b0(String.class, "internal", "");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f17236v);
        sb4.append(d0.strcmp(this.f17236v, "") == 0 ? "" : ", ");
        sb4.append("[\"&Cronometro\",\"reset\",");
        sb4.append(this.A.Z(false));
        sb4.append("]");
        this.f17236v = sb4.toString();
        this.A = new b0(String.class, "internal", "");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f17236v);
        sb5.append(d0.strcmp(this.f17236v, "") == 0 ? "" : ", ");
        sb5.append("[\"&Cronometro\",\"start\",");
        sb5.append(this.A.Z(false));
        sb5.append("]");
        this.f17236v = sb5.toString();
    }

    protected void j() {
        this.f17239y[0] = this.B;
        h();
        g();
    }

    public void k(String str, String str2, byte b10, String str3, short s10, int i10, int i11, SdtcCronometroMone_Level_DetailSdt[] sdtcCronometroMone_Level_DetailSdtArr) {
        l(str, str2, b10, str3, s10, i10, i11, sdtcCronometroMone_Level_DetailSdtArr);
    }

    public void m() {
        this.B = new SdtcCronometroMone_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17233s = "";
        this.f17240z = b2.a.f5233a.k();
        this.f17236v = "";
        this.f17237w = "";
        this.f17238x = "";
        this.A = new b0(String.class, "internal", "");
    }

    protected void n() {
        String str = "gxid_" + d0.str(this.f17228n, 8, 0);
        this.f17233s = str;
        if (d0.strcmp(this.f17240z.b(str), "") == 0) {
            int i10 = this.f17227m;
            if (i10 > 0) {
                this.f17224j = (short) i10;
            } else {
                this.f17224j = (short) 1;
            }
            i();
            if (this.f17234t) {
                this.f17234t = true;
                j();
            }
            this.f17240z.c(this.f17233s + "gxvar_Tiempotexto", this.f17235u);
            this.f17240z.c(this.f17233s + "gxvar_Cronometro", d0.str(this.f17229o, 6, 0));
            this.f17240z.c(this.f17233s + "gxvar_Contador", d0.str(this.f17230p, 8, 0));
            this.f17240z.c(this.f17233s + "gxvar_Minutos", d0.str(this.f17225k, 4, 0));
            this.f17240z.c(this.f17233s + "gxvar_Segundos", d0.str(this.f17226l, 4, 0));
            this.f17240z.c(this.f17233s, "true");
        } else {
            this.f17230p = (int) d0.lval(this.f17240z.b(this.f17233s + "gxvar_Contador"));
            b2.b bVar = this.f17240z;
            this.f17225k = (short) d0.lval(bVar.b(this.f17233s + "gxvar_Minutos"));
            b2.b bVar2 = this.f17240z;
            this.f17226l = (short) d0.lval(bVar2.b(this.f17233s + "gxvar_Segundos"));
            this.f17235u = this.f17240z.b(this.f17233s + "gxvar_Tiempotexto");
            this.f17229o = (int) d0.lval(this.f17240z.b(this.f17233s + "gxvar_Cronometro"));
        }
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Tiempotexto(this.f17235u);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Cronometro(this.f17229o);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Contador(this.f17230p);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Segundos(this.f17226l);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Minutos(this.f17225k);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Smartdevicetype(this.f17223i);
        this.B.setgxTv_SdtcCronometroMone_Level_DetailSdt_Gxdynprop("[ " + this.f17236v + " ]");
        this.f17236v = "";
        j();
    }
}
