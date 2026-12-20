package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevice_001tokenrestric extends y implements b2.g {
    private h2.p A;
    private SdtSDTSeguridad B;
    private SdtSDTSeguridad C;
    private SdtSDTSeguridad[] D;
    private SdtPeticionToken E;

    /* renamed from: i, reason: collision with root package name */
    private long f18299i;

    /* renamed from: j, reason: collision with root package name */
    private String f18300j;

    /* renamed from: k, reason: collision with root package name */
    private String f18301k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f18302l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18303m;

    /* renamed from: n, reason: collision with root package name */
    private Date f18304n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18305o;

    /* renamed from: p, reason: collision with root package name */
    private String f18306p;

    /* renamed from: q, reason: collision with root package name */
    private String f18307q;

    /* renamed from: r, reason: collision with root package name */
    private String f18308r;

    /* renamed from: s, reason: collision with root package name */
    private String f18309s;

    /* renamed from: t, reason: collision with root package name */
    private String f18310t;

    /* renamed from: u, reason: collision with root package name */
    private String f18311u;

    /* renamed from: v, reason: collision with root package name */
    private String f18312v;

    /* renamed from: w, reason: collision with root package name */
    private b2.h f18313w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f18314x;

    /* renamed from: y, reason: collision with root package name */
    private b2.d f18315y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f18316z;

    public ldevice_001tokenrestric(int i10) {
        super(i10, new u0(ldevice_001tokenrestric.class), "");
    }

    private void k(String[] strArr) {
        this.f18316z = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("TokenRestric", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18316z[0] = this.f18307q;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f18307q = "";
        this.f18300j = "";
        this.f18303m = d0.resetTime(d0.nullDate());
        this.f18306p = "";
        this.B = new SdtSDTSeguridad(this.f28598a, this.f28599b);
        this.A = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f18304n = d0.resetTime(d0.nullDate());
        this.f18308r = "";
        this.f18309s = "";
        this.E = new SdtPeticionToken(this.f28598a, this.f28599b);
        this.f18310t = "";
        this.f18311u = "";
        this.C = new SdtSDTSeguridad(this.f28598a, this.f28599b);
        this.D = new SdtSDTSeguridad[1];
        this.f18312v = "";
        this.f18301k = "";
        this.f18302l = new String[1];
        this.f18300j = "lDevice_001TokenRestric";
    }

    protected void m() {
        lfirebasecrash lfirebasecrashVar;
        String str;
        String str2;
        lfirebasecrash lfirebasecrashVar2;
        String str3;
        String str4;
        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, "*****************************");
        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, "Inicia");
        long lval = d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("clieId"));
        this.f18299i = lval;
        if (lval > 0) {
            this.f18303m = d0.now();
            this.f18306p = new SdtClientStorage(this.f28598a, this.f28599b).k("ServicioRestrictec");
            SdtSDTSeguridad sdtSDTSeguridad = new SdtSDTSeguridad(this.f28598a, this.f28599b);
            this.B = sdtSDTSeguridad;
            this.f18305o = sdtSDTSeguridad.fromJSonString(this.f18306p, this.A);
            this.f18304n = this.B.getgxTv_SdtSDTSeguridad_Activohasta();
            this.f18308r = this.B.getgxTv_SdtSDTSeguridad_Token();
            new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            if (this.f18304n.before(this.f18303m) || d0.dateCompare(d0.nullDate(), this.f18304n) || d0.strcmp("", this.f18308r) == 0) {
                new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, "2");
                String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("DatosInicio");
                this.f18309s = k10;
                this.E.fromJSonString(k10, null);
                if (d0.strcmp("", this.E.getgxTv_SdtPeticionToken_Username()) == 0 || d0.strcmp("", this.E.getgxTv_SdtPeticionToken_Password()) == 0) {
                    lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                    str3 = this.f18300j;
                    str4 = "7 - Sin datos usuario";
                } else {
                    String str5 = this.f18309s;
                    this.f18301k = str5;
                    this.f18302l[0] = str5;
                    new lpem_001e(this.f28598a, this.f28599b).j(this.E.toJSonString(false, true), this.f18302l);
                    String str6 = this.f18302l[0];
                    this.f18301k = str6;
                    this.f18309s = str6;
                    new SdtClientStorage(this.f28598a, this.f28599b).m("DatosInicioE", this.f18309s);
                    new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, "3");
                    this.f18310t = new SdtClientStorage(this.f28598a, this.f28599b).k("ServicioRestrictec_firma");
                    String str7 = this.f18311u;
                    this.f18301k = str7;
                    this.f18302l[0] = str7;
                    new ldevice_001tokendevicev3(this.f28598a, this.f28599b).j(this.f18300j, "", this.f18302l);
                    String str8 = this.f18302l[0];
                    this.f18301k = str8;
                    this.f18311u = str8;
                    this.C = this.B;
                    b2.h m10 = b2.a.f5233a.m();
                    this.f18313w = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18311u));
                    this.f18313w.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18309s));
                    this.f18301k = "";
                    this.f18313w.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(""));
                    this.f18302l[0] = this.f18301k;
                    new lpem_001e(this.f28598a, this.f28599b).j("", this.f18302l);
                    String str9 = this.f18302l[0];
                    this.f18301k = str9;
                    this.f18313w.b("2", d0.trim(str9));
                    this.f18313w.b("3", d0.trim(this.f18310t));
                    this.D[0] = this.C;
                    b2.h c10 = b2.a.f5233a.c("mobile.serviceclientetokenv3", this.f18313w);
                    this.f18314x = c10;
                    if (c10 != null) {
                        b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.f18315y = dVar;
                        if (dVar != null) {
                            if (this.C == null) {
                                this.C = new SdtSDTSeguridad(this.f28598a, this.f28599b);
                            }
                            this.C.entitytosdt(this.f18315y);
                        }
                    }
                    SdtSDTSeguridad sdtSDTSeguridad2 = this.C;
                    this.B = sdtSDTSeguridad2;
                    if (d0.strcmp("", sdtSDTSeguridad2.getgxTv_SdtSDTSeguridad_Token()) != 0) {
                        String str10 = this.B.getgxTv_SdtSDTSeguridad_Firma();
                        this.f18312v = str10;
                        if (d0.strcmp(str10, this.f18310t) != 0) {
                            new SdtClientStorage(this.f28598a, this.f28599b).m("ServicioRestrictec_firma", d0.trim(this.f18312v));
                        }
                        new lfirebasecrash(this.f28598a, this.f28599b).j(this.f18300j, "4");
                        this.B.setgxTv_SdtSDTSeguridad_Now(this.f18303m);
                        SdtSDTSeguridad sdtSDTSeguridad3 = this.B;
                        sdtSDTSeguridad3.setgxTv_SdtSDTSeguridad_Activohasta(d0.dtadd(this.f18303m, sdtSDTSeguridad3.getgxTv_SdtSDTSeguridad_Seg()));
                        String str11 = this.B.getgxTv_SdtSDTSeguridad_Token();
                        this.f18307q = str11;
                        this.f18301k = str11;
                        this.f18302l[0] = str11;
                        new lpem_001e(this.f28598a, this.f28599b).j(this.f18307q, this.f18302l);
                        String str12 = this.f18302l[0];
                        this.f18301k = str12;
                        this.f18307q = str12;
                        new SdtClientStorage(this.f28598a, this.f28599b).m("ServicioRestrictec", this.B.toJSonString(false, true));
                        lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                        str3 = this.f18300j;
                        str4 = "5 - Token generado";
                    } else {
                        lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                        str3 = this.f18300j;
                        str4 = "6 - Token no generado";
                    }
                }
            } else {
                String str13 = this.f18308r;
                this.f18307q = str13;
                this.f18301k = str13;
                this.f18302l[0] = str13;
                new lpem_001e(this.f28598a, this.f28599b).j(this.f18307q, this.f18302l);
                String str14 = this.f18302l[0];
                this.f18301k = str14;
                this.f18307q = str14;
                lfirebasecrashVar2 = new lfirebasecrash(this.f28598a, this.f28599b);
                str3 = this.f18300j;
                str4 = "8 - Token valido";
            }
            lfirebasecrashVar2.j(str3, str4);
            lfirebasecrashVar = new lfirebasecrash(this.f28598a, this.f28599b);
            str = this.f18300j;
            str2 = "-->TOKEN: " + this.f18307q;
        } else {
            lfirebasecrashVar = new lfirebasecrash(this.f28598a, this.f28599b);
            str = this.f18300j;
            str2 = "9 - Sin login";
        }
        lfirebasecrashVar.j(str, str2);
        i();
    }

    public ldevice_001tokenrestric(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
