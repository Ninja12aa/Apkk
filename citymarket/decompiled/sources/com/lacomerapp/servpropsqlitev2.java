package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class servpropsqlitev2 extends y implements b2.g {
    private h2.o A;

    /* renamed from: i, reason: collision with root package name */
    private short f22543i;

    /* renamed from: j, reason: collision with root package name */
    private short f22544j;

    /* renamed from: k, reason: collision with root package name */
    private String f22545k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f22546l;

    /* renamed from: m, reason: collision with root package name */
    private String f22547m;

    /* renamed from: n, reason: collision with root package name */
    private Date f22548n;

    /* renamed from: o, reason: collision with root package name */
    private String f22549o;

    /* renamed from: p, reason: collision with root package name */
    private String f22550p;

    /* renamed from: q, reason: collision with root package name */
    private String f22551q;

    /* renamed from: r, reason: collision with root package name */
    private String f22552r;

    /* renamed from: s, reason: collision with root package name */
    private String f22553s;

    /* renamed from: t, reason: collision with root package name */
    private String f22554t;

    /* renamed from: u, reason: collision with root package name */
    private String f22555u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f22556v;

    /* renamed from: w, reason: collision with root package name */
    private b2.h f22557w;

    /* renamed from: x, reason: collision with root package name */
    private m6.n f22558x;

    /* renamed from: y, reason: collision with root package name */
    private m6.n f22559y;

    /* renamed from: z, reason: collision with root package name */
    private h2.o f22560z;

    public servpropsqlitev2(int i10) {
        super(i10, new u0(servpropsqlitev2.class), "");
    }

    private void k(String str, String str2, String str3, String str4, Date date, String str5) {
        this.f22549o = str;
        this.f22550p = str2;
        this.f22551q = str3;
        this.f22552r = str4;
        this.f22548n = date;
        this.f22553s = str5;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        d0.nullDate();
        j(hVar.k("cBACK_TC_PROPIEDADJSON"), hVar.k("cServiciosJSON"), hVar.k("PropMD5"), hVar.k("ServMD5"), d0.charToTimeREST(hVar.k("Nows")), hVar.k("AppVersion"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, Date date, String str5) {
        k(str, str2, str3, str4, date, str5);
    }

    public void l() {
        this.f22554t = "";
        this.f22555u = "";
        this.f22545k = "";
        this.f22546l = new String[1];
        this.f22560z = new h2.o(SdtBACK_TC_PROPIEDAD.class, "BACK_TC_PROPIEDAD", "LaComerApp_PerfHorario", this.f28598a);
        this.A = new h2.o(SdtServicios.class, "Servicios", "LaComerApp_PerfHorario", this.f28598a);
        this.f22547m = "";
        this.f22559y = new m6.f(this.f28599b, this.f28598a, new s(), new Object[0]);
        this.f22558x = new m6.f(this.f28599b, this.f28598a, new r(), new Object[]{new Object[0], new Object[0]});
        this.f22547m = "ServPropSQLitev2";
    }

    protected void m() {
        String str = this.f22554t;
        this.f22545k = str;
        this.f22546l[0] = str;
        new lpem_001d(this.f28598a, this.f28599b).j(this.f22549o, this.f22546l);
        String[] strArr = this.f22546l;
        this.f22554t = strArr[0];
        String str2 = this.f22555u;
        this.f22545k = str2;
        strArr[0] = str2;
        new lpem_001d(this.f28598a, this.f28599b).j(this.f22550p, this.f22546l);
        String str3 = this.f22546l[0];
        this.f22545k = str3;
        this.f22555u = str3;
        this.f22560z.H(this.f22554t, null);
        this.A.H(this.f22555u, null);
        if (this.f22560z.size() > 0) {
            this.f22558x.b(0);
            if (this.f22560z.j0()) {
                h2.b.k(this.f28599b, this.f28598a, this.f22558x, "servpropsqlitev2");
                this.f22543i = (short) (this.f22543i + 1);
                new SdtClientStorage(this.f28598a, this.f28599b).m("PropMD5", this.f22551q);
            } else {
                h2.b.F(this.f28599b, this.f28598a, this.f22558x, "servpropsqlitev2");
                this.f22544j = (short) 95;
                b2.h m10 = b2.a.f5233a.m();
                this.f22556v = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22547m));
                this.f22556v.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error al insertar los registros BTC"));
                this.f22557w = b2.a.f5233a.c("log_guarda_error", this.f22556v);
            }
        } else if (d0.strcmp("", this.f22551q) == 0) {
            this.f22543i = (short) (this.f22543i + 1);
        }
        if (this.A.size() > 0) {
            this.f22558x.b(1);
            if (this.A.j0()) {
                h2.b.k(this.f28599b, this.f28598a, this.f22558x, "servpropsqlitev2");
                this.f22543i = (short) (this.f22543i + 1);
                new SdtClientStorage(this.f28598a, this.f28599b).m("ServMD5", this.f22552r);
            } else {
                h2.b.F(this.f28599b, this.f28598a, this.f22558x, "servpropsqlitev2");
                this.f22544j = (short) 95;
                b2.h m11 = b2.a.f5233a.m();
                this.f22556v = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22547m));
                this.f22556v.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Error al insertar los registros Servicios"));
                this.f22557w = b2.a.f5233a.c("log_guarda_error", this.f22556v);
            }
        } else if (d0.strcmp("", this.f22552r) == 0) {
            this.f22543i = (short) (this.f22543i + 1);
        }
        new SdtClientStorage(this.f28598a, this.f28599b).m("RecargaServicios", this.f28600c.ttoc(this.f22548n, 10, 12, 0, 3, o2.f23978c, ":", " "));
        new SdtClientStorage(this.f28598a, this.f28599b).m("HM_TAB_APP_VER_NAME", this.f22553s);
        new SdtClientStorage(this.f28598a, this.f28599b).m("HM_TAB_FCH", this.f28600c.ttoc(this.f22548n, 10, 12, 0, 3, o2.f23978c, ":", " "));
        i();
    }
}
