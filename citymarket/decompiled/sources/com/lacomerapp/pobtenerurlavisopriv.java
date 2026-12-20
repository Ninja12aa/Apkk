package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.common.SdtLog;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class pobtenerurlavisopriv extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19387i;

    /* renamed from: j, reason: collision with root package name */
    private byte f19388j;

    /* renamed from: k, reason: collision with root package name */
    private String f19389k;

    /* renamed from: l, reason: collision with root package name */
    private String f19390l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19391m;

    /* renamed from: n, reason: collision with root package name */
    private Date f19392n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19393o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19394p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19395q;

    /* renamed from: r, reason: collision with root package name */
    private boolean[] f19396r;

    /* renamed from: s, reason: collision with root package name */
    private String f19397s;

    /* renamed from: t, reason: collision with root package name */
    private String f19398t;

    /* renamed from: u, reason: collision with root package name */
    private String f19399u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f19400v;

    public pobtenerurlavisopriv(int i10) {
        super(i10, new u0(pobtenerurlavisopriv.class), "");
    }

    private void k(String[] strArr) {
        this.f19400v = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(strArr);
        hVar.b("BaseURL", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19400v[0] = this.f19397s;
        h();
        g();
    }

    public void j(String[] strArr) {
        k(strArr);
    }

    public void l() {
        this.f19397s = "";
        this.f19396r = new boolean[1];
        this.f19392n = d0.nullDate();
        this.f19398t = "";
        this.f19389k = "";
        this.f19399u = "";
        this.f19390l = "";
        this.f19391m = new String[1];
        this.f19389k = d0.time();
        this.f19392n = d0.today();
        this.f19389k = d0.time();
        this.f19392n = d0.today();
    }

    protected void m() {
        String str;
        String str2;
        boolean z10 = this.f19393o;
        this.f19395q = z10;
        this.f19396r[0] = z10;
        new lpropiedad_001bool(this.f28598a, this.f28599b).j("B_AVISO_PRIVACIDAD_APPV2", this.f19396r);
        boolean z11 = this.f19396r[0];
        this.f19395q = z11;
        this.f19393o = z11;
        if (z11) {
            String str3 = this.f19397s;
            this.f19390l = str3;
            this.f19391m[0] = str3;
            new lpropiedad_001(this.f28598a, this.f28599b).j("URL_AVISO_PRIVACIDAD_APP", false, this.f19391m);
            String str4 = this.f19391m[0];
            this.f19390l = str4;
            this.f19397s = str4;
            boolean z12 = this.f19394p;
            this.f19395q = z12;
            this.f19396r[0] = z12;
            new lpropiedad_001bool(this.f28598a, this.f28599b).j("B_AVISO_PRIVACIDAD_STAMP", this.f19396r);
            boolean z13 = this.f19396r[0];
            this.f19395q = z13;
            this.f19394p = z13;
            if (z13) {
                this.f19387i = (byte) d0.month(this.f19392n);
                this.f19388j = (byte) d0.day(this.f19392n);
                this.f19398t = d0.trim(d0.str(d0.year(this.f19392n), 10, 0)) + this.f28600c.format(h2.k.d(this.f19387i), "99") + this.f28600c.format(h2.k.d(this.f19388j), "99") + d0.substring(this.f19389k, 1, 2) + d0.substring(this.f19389k, 4, 2) + d0.substring(this.f19389k, 7, 2);
                StringBuilder sb2 = new StringBuilder();
                if (d0.endsWith(d0.trim(this.f19397s), "?")) {
                    str2 = d0.trim(this.f19397s);
                } else {
                    str2 = d0.trim(this.f19397s) + "?";
                }
                sb2.append(str2);
                sb2.append(this.f19398t);
                this.f19397s = sb2.toString();
            }
            if (new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype() == 1) {
                String str5 = this.f19399u;
                this.f19390l = str5;
                this.f19391m[0] = str5;
                new lpropiedad_001(this.f28598a, this.f28599b).j("URL_AVISO_PRIVACIDAD_VIEW", false, this.f19391m);
                String str6 = this.f19391m[0];
                this.f19390l = str6;
                this.f19399u = str6;
                if (d0.strcmp("", str6) != 0) {
                    str = this.f19399u + this.f19397s;
                }
            }
            new SdtLog(this.f28598a, this.f28599b).l("URL AVISO DE PRIVACIDAD:" + this.f19397s, "AVISO_PRIVACIDAD");
            i();
        }
        String str7 = this.f19397s;
        this.f19390l = str7;
        this.f19391m[0] = str7;
        new lpropiedad_001(this.f28598a, this.f28599b).j("URL_AVISO_PRIVACIDAD_ORI", false, this.f19391m);
        str = this.f19391m[0];
        this.f19390l = str;
        this.f19397s = str;
        new SdtLog(this.f28598a, this.f28599b).l("URL AVISO DE PRIVACIDAD:" + this.f19397s, "AVISO_PRIVACIDAD");
        i();
    }
}
