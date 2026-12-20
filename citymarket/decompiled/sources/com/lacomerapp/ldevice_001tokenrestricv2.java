package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevice_001tokenrestricv2 extends y implements b2.g {
    private h2.p A;
    private SdtSDTSeguridad B;
    private SdtSDTSeguridad C;
    private SdtSDTSeguridad[] D;
    private SdtPeticionToken E;

    /* renamed from: i, reason: collision with root package name */
    private long f18317i;

    /* renamed from: j, reason: collision with root package name */
    private String f18318j;

    /* renamed from: k, reason: collision with root package name */
    private String f18319k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f18320l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18321m;

    /* renamed from: n, reason: collision with root package name */
    private Date f18322n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18323o;

    /* renamed from: p, reason: collision with root package name */
    private String f18324p;

    /* renamed from: q, reason: collision with root package name */
    private String f18325q;

    /* renamed from: r, reason: collision with root package name */
    private String f18326r;

    /* renamed from: s, reason: collision with root package name */
    private String f18327s;

    /* renamed from: t, reason: collision with root package name */
    private String f18328t;

    /* renamed from: u, reason: collision with root package name */
    private String f18329u;

    /* renamed from: v, reason: collision with root package name */
    private String f18330v;

    /* renamed from: w, reason: collision with root package name */
    private b2.h f18331w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f18332x;

    /* renamed from: y, reason: collision with root package name */
    private b2.d f18333y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f18334z;

    public ldevice_001tokenrestricv2(int i10) {
        super(i10, new u0(ldevice_001tokenrestricv2.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f18325q = str;
        this.f18334z = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("AutBinW"), strArr);
        hVar.b("TokenRestric", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18334z[0] = this.f18326r;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f18326r = "";
        this.f18318j = "";
        this.f18321m = d0.resetTime(d0.nullDate());
        this.f18324p = "";
        this.B = new SdtSDTSeguridad(this.f28598a, this.f28599b);
        this.A = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f18322n = d0.resetTime(d0.nullDate());
        this.f18327s = "";
        this.f18328t = "";
        this.E = new SdtPeticionToken(this.f28598a, this.f28599b);
        this.f18329u = "";
        this.C = new SdtSDTSeguridad(this.f28598a, this.f28599b);
        this.D = new SdtSDTSeguridad[1];
        this.f18330v = "";
        this.f18319k = "";
        this.f18320l = new String[1];
        this.f18318j = "lDevice_001TokenRestricV2";
    }

    protected void m() {
        lfirebasecrash lfirebasecrashVar;
        String str;
        String str2;
        lfirebasecrash lfirebasecrashVar2;
        String str3;
        String str4;
        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, "*****************************");
        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, "Inicia");
        long lval = d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("clieId"));
        this.f18317i = lval;
        if (lval > 0) {
            this.f18321m = d0.now();
            this.f18324p = new SdtClientStorage(this.f28598a, this.f28599b).k("ServicioRestrictec");
            SdtSDTSeguridad sdtSDTSeguridad = new SdtSDTSeguridad(this.f28598a, this.f28599b);
            this.B = sdtSDTSeguridad;
            this.f18323o = sdtSDTSeguridad.fromJSonString(this.f18324p, this.A);
            this.f18322n = this.B.getgxTv_SdtSDTSeguridad_Activohasta();
            this.f18327s = this.B.getgxTv_SdtSDTSeguridad_Token();
            new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            if (this.f18322n.before(this.f18321m) || d0.dateCompare(d0.nullDate(), this.f18322n) || d0.strcmp("", this.f18327s) == 0) {
                new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, "2");
                String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("DatosInicio");
                this.f18328t = k10;
                this.E.fromJSonString(k10, null);
                if (d0.strcmp("", this.E.getgxTv_SdtPeticionToken_Username()) == 0 || d0.strcmp("", this.E.getgxTv_SdtPeticionToken_Password()) == 0) {
                    lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                    str3 = this.f18318j;
                    str4 = "7 - Sin datos usuario";
                } else {
                    String str5 = this.f18328t;
                    this.f18319k = str5;
                    this.f18320l[0] = str5;
                    new lpem_001e(this.f28598a, this.f28599b).j(this.E.toJSonString(false, true), this.f18320l);
                    String str6 = this.f18320l[0];
                    this.f18319k = str6;
                    this.f18328t = str6;
                    new SdtClientStorage(this.f28598a, this.f28599b).m("DatosInicioE", this.f18328t);
                    new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, "3");
                    this.f18329u = new SdtClientStorage(this.f28598a, this.f28599b).k("ServicioRestrictec_firma");
                    this.C = this.B;
                    b2.h m10 = b2.a.f5233a.m();
                    this.f18331w = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18325q));
                    this.f18331w.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18328t));
                    this.f18319k = "";
                    this.f18331w.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(""));
                    this.f18320l[0] = this.f18319k;
                    new lpem_001e(this.f28598a, this.f28599b).j("", this.f18320l);
                    String str7 = this.f18320l[0];
                    this.f18319k = str7;
                    this.f18331w.b("2", d0.trim(str7));
                    this.f18331w.b("3", d0.trim(this.f18329u));
                    this.D[0] = this.C;
                    b2.h c10 = b2.a.f5233a.c("mobile.serviceclientetokenv3", this.f18331w);
                    this.f18332x = c10;
                    if (c10 != null) {
                        b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.f18333y = dVar;
                        if (dVar != null) {
                            if (this.C == null) {
                                this.C = new SdtSDTSeguridad(this.f28598a, this.f28599b);
                            }
                            this.C.entitytosdt(this.f18333y);
                        }
                    }
                    SdtSDTSeguridad sdtSDTSeguridad2 = this.C;
                    this.B = sdtSDTSeguridad2;
                    if (d0.strcmp("", sdtSDTSeguridad2.getgxTv_SdtSDTSeguridad_Token()) != 0) {
                        String str8 = this.B.getgxTv_SdtSDTSeguridad_Firma();
                        this.f18330v = str8;
                        if (d0.strcmp(str8, this.f18329u) != 0) {
                            new SdtClientStorage(this.f28598a, this.f28599b).m("ServicioRestrictec_firma", d0.trim(this.f18330v));
                        }
                        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18318j, "4");
                        this.B.setgxTv_SdtSDTSeguridad_Now(this.f18321m);
                        SdtSDTSeguridad sdtSDTSeguridad3 = this.B;
                        sdtSDTSeguridad3.setgxTv_SdtSDTSeguridad_Activohasta(d0.dtadd(this.f18321m, sdtSDTSeguridad3.getgxTv_SdtSDTSeguridad_Seg()));
                        String str9 = this.B.getgxTv_SdtSDTSeguridad_Token();
                        this.f18326r = str9;
                        this.f18319k = str9;
                        this.f18320l[0] = str9;
                        new lpem_001e(this.f28598a, this.f28599b).j(this.f18326r, this.f18320l);
                        String str10 = this.f18320l[0];
                        this.f18319k = str10;
                        this.f18326r = str10;
                        new SdtClientStorage(this.f28598a, this.f28599b).m("ServicioRestrictec", this.B.toJSonString(false, true));
                        lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                        str3 = this.f18318j;
                        str4 = "5 - Token generado";
                    } else {
                        lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                        str3 = this.f18318j;
                        str4 = "6 - Token no generado";
                    }
                }
            } else {
                String str11 = this.f18327s;
                this.f18326r = str11;
                this.f18319k = str11;
                this.f18320l[0] = str11;
                new lpem_001e(this.f28598a, this.f28599b).j(this.f18326r, this.f18320l);
                String str12 = this.f18320l[0];
                this.f18319k = str12;
                this.f18326r = str12;
                lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                str3 = this.f18318j;
                str4 = "8 - Token valido";
            }
            lfirebasecrashVar2.j(str3, str4);
            lfirebasecrashVar = new lfirebasecrash(this.f28598a, this.f28599b);
            str = this.f18318j;
            str2 = "-->TOKEN: " + this.f18326r;
        } else {
            lfirebasecrashVar = new lfirebasecrash(this.f28598a, this.f28599b);
            str = this.f18318j;
            str2 = "9 - Sin login";
        }
        lfirebasecrashVar.j(str, str2);
        i();
    }
}
