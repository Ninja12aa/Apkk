package com.lacomerapp.mobile;

import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.lacomerapp.lfirebasecrash;
import h2.d0;
import h2.u0;
import h2.y;
import m6.f;
import m6.n;

/* loaded from: classes3.dex */
public final class propiedadofflinebool extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19197i;

    /* renamed from: j, reason: collision with root package name */
    private String f19198j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19199k;

    /* renamed from: l, reason: collision with root package name */
    private String f19200l;

    /* renamed from: m, reason: collision with root package name */
    private String f19201m;

    /* renamed from: n, reason: collision with root package name */
    private String f19202n;

    /* renamed from: o, reason: collision with root package name */
    private String f19203o;

    /* renamed from: p, reason: collision with root package name */
    private String f19204p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f19205q;

    /* renamed from: r, reason: collision with root package name */
    private n f19206r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19207s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19208t;

    public propiedadofflinebool(int i10) {
        super(i10, new u0(propiedadofflinebool.class), "");
    }

    private void k(String str, boolean[] zArr) {
        this.f19201m = str;
        this.f19205q = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("ID_PROPIEDAD"), zArr);
        hVar.b("IsTRUE", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19205q[0] = this.f19199k;
        h();
        g();
    }

    public void j(String str, boolean[] zArr) {
        k(str, zArr);
    }

    public void l() {
        this.f19202n = "";
        this.f19207s = new String[]{""};
        this.f19208t = new String[]{""};
        this.f19203o = "";
        this.f19204p = "";
        this.f19200l = "";
        this.f19198j = "";
        this.f19206r = new f(this.f28599b, this.f28598a, new c(), new Object[]{new Object[]{this.f19207s, this.f19208t}});
        this.f19198j = "Mobile.PropiedadOfflineBool";
    }

    protected void m() {
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("HM_TAB_FCH");
        this.f19202n = k10;
        if (d0.strcmp("", k10) != 0) {
            this.f19197i = (byte) 0;
            this.f19206r.f(0, new Object[]{this.f19201m});
            if (this.f19206r.a(0) != 101) {
                this.f19203o = this.f19207s[0];
                String str = this.f19208t[0];
                this.f19204p = str;
                this.f19197i = (byte) 1;
                if (d0.strcmp(str, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0 || d0.strcmp(this.f19204p, "1.0") == 0 || d0.strcmp(d0.upper(this.f19204p), "TRUE") == 0 || d0.strcmp(d0.upper(this.f19204p), "S") == 0) {
                    this.f19199k = true;
                }
            }
            this.f19206r.c(0);
            if (this.f19197i == 0) {
                this.f19200l = "Propiedad no encontrada: " + this.f19201m;
                new lfirebasecrash(this.f28598a, this.f28599b).j(this.f19198j, this.f19200l);
            }
        }
        i();
    }

    public propiedadofflinebool(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
