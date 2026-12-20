package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servvalidarexiscorreozerobounce extends y implements b2.g {
    private SdtSDTService A;

    /* renamed from: i, reason: collision with root package name */
    private short f22597i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f22598j;

    /* renamed from: k, reason: collision with root package name */
    private String f22599k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f22600l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22601m;

    /* renamed from: n, reason: collision with root package name */
    private String f22602n;

    /* renamed from: o, reason: collision with root package name */
    private String f22603o;

    /* renamed from: p, reason: collision with root package name */
    private String f22604p;

    /* renamed from: q, reason: collision with root package name */
    private String f22605q;

    /* renamed from: r, reason: collision with root package name */
    private String f22606r;

    /* renamed from: s, reason: collision with root package name */
    private String f22607s;

    /* renamed from: t, reason: collision with root package name */
    private b2.h f22608t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f22609u;

    /* renamed from: v, reason: collision with root package name */
    private s6.c f22610v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDT_RequestZeroBounce f22611w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f22612x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f22613y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDT_Response_zeroBounce f22614z;

    public servvalidarexiscorreozerobounce(int i10) {
        super(i10, new u0(servvalidarexiscorreozerobounce.class), "");
    }

    private void k(String str, String[] strArr, boolean[] zArr) {
        this.f22602n = str;
        this.f22612x = strArr;
        this.f22613y = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        boolean[] zArr = {false};
        j(hVar.k("CorreoElectronico"), strArr, zArr);
        hVar.b("Mensaje", d0.trim(strArr[0]));
        hVar.b("correoValido", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22612x[0] = this.f22603o;
        this.f22613y[0] = this.f22600l;
        h();
        g();
    }

    public void j(String str, String[] strArr, boolean[] zArr) {
        k(str, strArr, zArr);
    }

    public void l() {
        this.f22603o = "";
        this.f22604p = "";
        this.f22605q = "";
        this.f22598j = new String[1];
        this.A = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22606r = "";
        this.f22610v = new s6.c();
        this.f22611w = new SdtSDT_RequestZeroBounce(this.f28598a, this.f28599b);
        this.f22607s = "";
        this.f22614z = new SdtSDT_Response_zeroBounce(this.f28598a, this.f28599b);
        this.f22599k = "servValidarExisCorreoZeroBounce";
    }

    protected void m() {
        b2.h hVar;
        StringBuilder sb2;
        int h10;
        String sb3;
        this.f22598j[0] = this.f22604p;
        new prc_obtpropiedad_local(this.f28598a, this.f28599b).j("ACT_VALIDACION_CORREO_EXI", this.f22598j);
        this.f22604p = this.f22598j[0];
        short lval = (short) d0.lval(d0.trim(r0));
        this.f22597i = lval;
        if (lval == 1) {
            this.f22598j[0] = this.f22605q;
            new prc_servicioslocal(this.f28598a, this.f28599b).j("validarcorreoexistente", this.f22598j);
            String str = this.f22598j[0];
            this.f22605q = str;
            this.A.fromJSonString(str, null);
            this.f22606r = this.A.getgxTv_SdtSDTService_Servicioname();
            this.f22610v.q(this.A.getgxTv_SdtSDTService_Serviciohost());
            this.f22610v.s(this.A.getgxTv_SdtSDTService_Servicioport());
            this.f22610v.v(this.A.getgxTv_SdtSDTService_Serviciosecure());
            this.f22610v.p(this.A.getgxTv_SdtSDTService_Serviciobaseurl());
            this.f22610v.b(HttpHeaders.CACHE_CONTROL, "no-cache");
            this.f22611w.setgxTv_SdtSDT_RequestZeroBounce_Correoelectronico(this.f22602n);
            String jSonString = this.f22611w.toJSonString(false, true);
            this.f22607s = jSonString;
            this.f22610v.d(jSonString);
            this.f22610v.f(HttpMethods.POST, this.f22606r);
            this.f22607s = this.f22610v.o();
            if (this.f22610v.h() != 0) {
                this.f22603o = "*Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                this.f22601m = true;
                this.f22600l = false;
                b2.h m10 = b2.a.f5233a.m();
                this.f22608t = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22599k));
                hVar = this.f22608t;
                sb2 = new StringBuilder();
                h10 = this.f22610v.h();
            } else if (this.f22610v.n() == 200) {
                String o10 = this.f22610v.o();
                this.f22607s = o10;
                this.f22614z.fromJSonString(o10, null);
                this.f22601m = this.f22614z.getgxTv_SdtSDT_Response_zeroBounce_Error();
                this.f22603o = this.f22614z.getgxTv_SdtSDT_Response_zeroBounce_Message();
                this.f22600l = this.f22614z.getgxTv_SdtSDT_Response_zeroBounce_Valid();
                if (this.f22601m) {
                    this.f22600l = false;
                    this.f22603o = "Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                    b2.h m11 = b2.a.f5233a.m();
                    this.f22608t = m11;
                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22599k));
                    hVar = this.f22608t;
                    sb3 = this.f22611w.toJSonString(false, true) + " Response: " + this.f22607s;
                    hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb3));
                    this.f22609u = b2.a.f5233a.c("log_guarda_error", this.f22608t);
                }
            } else {
                this.f22601m = true;
                this.f22603o = "-Ocurrió un error al validar su correo electrónico, favor de intentar mas tarde.";
                b2.h m12 = b2.a.f5233a.m();
                this.f22608t = m12;
                m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22599k));
                hVar = this.f22608t;
                sb2 = new StringBuilder();
                h10 = this.f22610v.n();
            }
            sb2.append(d0.str(h10, 10, 2));
            sb2.append(" ");
            sb2.append(this.f22610v.i());
            sb3 = sb2.toString();
            hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb3));
            this.f22609u = b2.a.f5233a.c("log_guarda_error", this.f22608t);
        } else {
            this.f22600l = true;
        }
        i();
    }
}
