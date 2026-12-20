package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.sd.SdtNetwork;
import com.lacomerapp.mobile.propiedadoffline;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class autbinwtoken extends y implements b2.g {
    private boolean A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private SdtPeticionToken K;
    private String[] L;
    private h2.p M;
    private SdtsdtTokenDevice N;

    /* renamed from: i, reason: collision with root package name */
    private short f17173i;

    /* renamed from: j, reason: collision with root package name */
    private short f17174j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f17175k;

    /* renamed from: l, reason: collision with root package name */
    private short f17176l;

    /* renamed from: m, reason: collision with root package name */
    private int f17177m;

    /* renamed from: n, reason: collision with root package name */
    private int f17178n;

    /* renamed from: o, reason: collision with root package name */
    private String f17179o;

    /* renamed from: p, reason: collision with root package name */
    private String f17180p;

    /* renamed from: q, reason: collision with root package name */
    private String f17181q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f17182r;

    /* renamed from: s, reason: collision with root package name */
    private Date f17183s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17184t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f17185u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17186v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f17187w;

    /* renamed from: x, reason: collision with root package name */
    private boolean[] f17188x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f17189y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f17190z;

    public autbinwtoken(int i10) {
        super(i10, new u0(autbinwtoken.class), "");
    }

    private void k(String str, String str2, String[] strArr) {
        this.C = str;
        this.D = str2;
        this.L = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("cObjName"), hVar.k("Flujo"), strArr);
        hVar.b("AutBinW", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.L[0] = this.E;
        h();
        g();
    }

    public void j(String str, String str2, String[] strArr) {
        k(str, str2, strArr);
    }

    public void l() {
        this.E = "";
        this.f17183s = d0.resetTime(d0.nullDate());
        this.f17179o = "";
        this.B = "";
        this.N = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f17175k = new short[1];
        this.f17180p = "";
        this.f17188x = new boolean[1];
        this.f17189y = new boolean[1];
        this.f17190z = new boolean[1];
        this.F = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.M = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.K = new SdtPeticionToken(this.f28598a, this.f28599b);
        this.J = "";
        this.f17181q = "";
        this.f17182r = new String[1];
        this.f17180p = "AutBinwToken";
    }

    protected void m() {
        String str;
        this.f17183s = d0.now();
        short s10 = this.f17173i;
        this.f17174j = s10;
        this.f17175k[0] = s10;
        new lentorno_001(this.f28598a, this.f28599b).j(this.f17175k);
        short s11 = this.f17175k[0];
        this.f17174j = s11;
        this.f17173i = s11;
        this.f17179o = "AUTBINW_TOKEN";
        this.f17190z[0] = this.f17184t;
        this.f17182r[0] = this.B;
        new ldevicestoreget(this.f28598a, this.f28599b).j("", 0L, this.f17179o, this.f17190z, this.f17182r);
        boolean z10 = this.f17190z[0];
        this.f17184t = z10;
        String str2 = this.f17182r[0];
        this.B = str2;
        if (z10) {
            this.N.fromJSonString(str2, null);
        } else {
            this.N = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
            this.f17174j = (short) 0;
            this.f17175k[0] = 0;
            new lstoreapp_001(this.f28598a, this.f28599b).j(this.f17175k);
            short s12 = this.f17175k[0];
            this.f17174j = s12;
            this.N.setgxTv_SdtsdtTokenDevice_Storeapp(s12);
            this.N.setgxTv_SdtsdtTokenDevice_Origen(this.f17180p);
            this.N.setgxTv_SdtsdtTokenDevice_Ver("9");
            this.f17181q = "";
            this.f17182r[0] = "";
            new propiedadoffline(this.f28598a, this.f28599b).j("FINGER_CACHE_DEVICE", this.f17182r);
            String str3 = this.f17182r[0];
            this.f17181q = str3;
            this.N.setgxTv_SdtsdtTokenDevice_Finger(str3);
            this.f17181q = "";
            this.f17190z[0] = this.f17185u;
            this.f17189y[0] = this.f17186v;
            this.f17188x[0] = this.f17187w;
            this.f17182r[0] = "";
            new ldevicelocationv3(this.f28598a, this.f28599b).j("TA", (short) 0, false, this.f17190z, this.f17189y, this.f17188x, this.f17182r);
            this.f17185u = this.f17190z[0];
            this.f17186v = this.f17189y[0];
            this.f17187w = this.f17188x[0];
            String str4 = this.f17182r[0];
            this.f17181q = str4;
            this.N.setgxTv_SdtsdtTokenDevice_Localizacion(str4);
            this.N.setgxTv_SdtsdtTokenDevice_Appid(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Applicationid());
            this.N.setgxTv_SdtsdtTokenDevice_Dispositivo(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Id());
            this.N.setgxTv_SdtsdtTokenDevice_Osversion(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Osversion());
            this.N.setgxTv_SdtsdtTokenDevice_Osname(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Osname());
            this.N.setgxTv_SdtsdtTokenDevice_Language(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Language());
            this.N.setgxTv_SdtsdtTokenDevice_Smartdevicetype(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype());
            if (d0.strSearch(d0.upper(this.N.getgxTv_SdtsdtTokenDevice_Appid()), "COM.FRESKO", 1) > 0) {
                this.N.setgxTv_SdtsdtTokenDevice_Appbase("FRESKO");
            } else if (d0.strSearch(d0.upper(this.N.getgxTv_SdtsdtTokenDevice_Appid()), "COM.CITY", 1) > 0) {
                this.N.setgxTv_SdtsdtTokenDevice_Appbase("CITY");
            } else {
                this.N.setgxTv_SdtsdtTokenDevice_Appbase("LACOMER");
            }
            new SdtClientStorage(this.f28598a, this.f28599b).l("AppGallery");
            if (this.N.getgxTv_SdtsdtTokenDevice_Smartdevicetype() == 1) {
                if (this.N.getgxTv_SdtsdtTokenDevice_Storeapp() == 3) {
                    this.N.setgxTv_SdtsdtTokenDevice_Subsys("Huawei");
                    new SdtClientStorage(this.f28598a, this.f28599b).m("AppGallery", "S");
                } else {
                    this.N.setgxTv_SdtsdtTokenDevice_Subsys("Android");
                }
                this.N.setgxTv_SdtsdtTokenDevice_Sys("Android");
            } else {
                this.N.setgxTv_SdtsdtTokenDevice_Sys("iOS");
                this.N.setgxTv_SdtsdtTokenDevice_Subsys("iOS");
            }
        }
        if (d0.strcmp("", this.N.getgxTv_SdtsdtTokenDevice_Localizacion()) == 0) {
            this.f17181q = "";
            this.f17188x[0] = this.f17185u;
            this.f17189y[0] = this.f17186v;
            this.f17190z[0] = this.f17187w;
            this.f17182r[0] = "";
            new ldevicelocationv3(this.f28598a, this.f28599b).j("TA", (short) 0, false, this.f17188x, this.f17189y, this.f17190z, this.f17182r);
            this.f17185u = this.f17188x[0];
            this.f17186v = this.f17189y[0];
            this.f17187w = this.f17190z[0];
            String str5 = this.f17182r[0];
            this.f17181q = str5;
            this.N.setgxTv_SdtsdtTokenDevice_Localizacion(str5);
        }
        this.f17177m = (int) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("succId"), "."));
        this.f17178n = (int) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("succIdVirtual"), "."));
        this.F = new SdtClientStorage(this.f28598a, this.f28599b).k("Formato");
        this.f17176l = (short) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("succFmt"), "."));
        if (this.f17177m == 0) {
            if (d0.strcmp(this.N.getgxTv_SdtsdtTokenDevice_Appbase(), "CITY") == 0) {
                this.F = "CM";
                this.f17177m = 380;
                this.f17178n = 0;
                this.f17176l = (short) 200;
                str = "CITY MARKET SAN JERÓNIMO";
            } else if (d0.strcmp(this.N.getgxTv_SdtsdtTokenDevice_Appbase(), "FRESKO") == 0) {
                this.F = "F";
                this.f17177m = 137;
                this.f17178n = 0;
                this.f17176l = (short) 100;
                str = "FRESKO PABELLÓN BOSQUES";
            } else {
                this.F = "LC";
                this.f17177m = 287;
                this.f17178n = 0;
                this.f17176l = (short) 100;
                str = "LA COMER COYOACÁN";
            }
            this.G = str;
            new SdtClientStorage(this.f28598a, this.f28599b).m("succFmt", d0.str(this.f17176l, 4, 0));
            new SdtClientStorage(this.f28598a, this.f28599b).m("succId", d0.str(this.f17177m, 8, 0));
            new SdtClientStorage(this.f28598a, this.f28599b).m("succIdVirtual", d0.str(this.f17178n, 8, 0));
            new SdtClientStorage(this.f28598a, this.f28599b).m("Formato", this.F);
            new SdtClientStorage(this.f28598a, this.f28599b).m("succDes", this.G);
        }
        this.N.setgxTv_SdtsdtTokenDevice_Carritoid((long) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("CarritoId"), ".")));
        this.N.setgxTv_SdtsdtTokenDevice_Pedidoid((long) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId"), ".")));
        this.N.setgxTv_SdtsdtTokenDevice_Sucursalid(this.f17177m);
        this.N.setgxTv_SdtsdtTokenDevice_Sucursalidvirtual(this.f17178n);
        this.N.setgxTv_SdtsdtTokenDevice_Formatoid(this.F);
        this.N.setgxTv_SdtsdtTokenDevice_Sucursalfmt(this.f17176l);
        this.N.setgxTv_SdtsdtTokenDevice_Clienteid((long) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("clieId"), ".")));
        if (this.N.getgxTv_SdtsdtTokenDevice_Clienteid() > 0) {
            this.H = new SdtClientStorage(this.f28598a, this.f28599b).k("clieEmail");
            String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("DatosInicio");
            this.I = k10;
            this.A = this.K.fromJSonString(k10, this.M);
            if (d0.strcmp("", this.H) == 0 || d0.strcmp(this.H, " ") == 0) {
                this.J = "41F3EA98D401B6BFF105BFC7C713BBB8";
                String str6 = this.K.getgxTv_SdtPeticionToken_Username();
                this.H = str6;
                this.H = this.f28602e.i(str6, this.J);
                new SdtClientStorage(this.f28598a, this.f28599b).m("clieEmail", this.H);
            }
            this.N.setgxTv_SdtsdtTokenDevice_Email(this.H);
            this.N.setgxTv_SdtsdtTokenDevice_Pass(this.K.getgxTv_SdtPeticionToken_Password());
        }
        this.N.setgxTv_SdtsdtTokenDevice_Plataformname(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Platformname());
        this.N.setgxTv_SdtsdtTokenDevice_Versioncode(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Appversioncode());
        this.N.setgxTv_SdtsdtTokenDevice_Versionname(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Appversionname());
        this.N.setgxTv_SdtsdtTokenDevice_Networkurlservice(new SdtNetwork(this.f28598a, this.f28599b).getgxTv_SdtNetwork_Applicationserverurl());
        this.N.setgxTv_SdtsdtTokenDevice_Networktype(new SdtNetwork(this.f28598a, this.f28599b).k());
        this.N.setgxTv_SdtsdtTokenDevice_Objeto(d0.strcmp("", this.C) == 0 ? "TD" : this.C);
        this.N.setgxTv_SdtsdtTokenDevice_Flujo(d0.strcmp("", this.D) == 0 ? "GR" : d0.upper(this.D));
        this.N.setgxTv_SdtsdtTokenDevice_Fechahora(this.f17183s);
        this.E = this.N.toJSonString(false, true);
        new lfirebasecrashv3(this.f28598a, this.f28599b).j("GR", (short) 5, this.f17180p, this.E);
        new ldevicestoreset(this.f28598a, this.f28599b).j("", 0L, this.f17179o, this.E, (short) 10);
        String str7 = this.E;
        this.f17181q = str7;
        this.f17182r[0] = str7;
        new lpem_001e(this.f28598a, this.f28599b).j(this.E, this.f17182r);
        String str8 = this.f17182r[0];
        this.f17181q = str8;
        this.E = str8;
        new SdtClientStorage(this.f28598a, this.f28599b).m("AutBinW", this.E);
        new SdtClientStorage(this.f28598a, this.f28599b).m("FORMATOAPP", this.N.getgxTv_SdtsdtTokenDevice_Appbase());
        new SdtClientStorage(this.f28598a, this.f28599b).m("@@APP_ENTORNO", d0.str(this.f17173i, 4, 0));
        i();
    }

    public autbinwtoken(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
