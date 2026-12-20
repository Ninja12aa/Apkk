package com.genexus.android.websockets;

import a3.j;
import android.app.Activity;
import com.genexus.android.websockets.a;
import java.net.UnknownServiceException;
import u3.g0;
import u3.q;
import va.b0;
import va.d0;
import va.h0;
import va.i0;
import va.v;
import va.z;

/* loaded from: classes.dex */
class e extends i0 implements a.b, j {

    /* renamed from: a, reason: collision with root package name */
    private final b f7808a;

    /* renamed from: b, reason: collision with root package name */
    private final z f7809b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7810c;

    /* renamed from: d, reason: collision with root package name */
    private v f7811d;

    /* renamed from: f, reason: collision with root package name */
    private int f7813f;

    /* renamed from: g, reason: collision with root package name */
    private h0 f7814g;

    /* renamed from: e, reason: collision with root package name */
    private a f7812e = a.DISCONNECTED;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7815h = false;

    enum a {
        DISCONNECTED,
        CONNECTED
    }

    interface b {
        void a(String str);

        void b();

        void c();

        void d();
    }

    public e(b bVar, z zVar, int i10, String str) {
        this.f7808a = bVar;
        this.f7809b = zVar;
        this.f7810c = i10;
        this.f7811d = n(str);
    }

    private v n(String str) {
        String str2;
        String str3 = "ws://";
        if (!str.startsWith("ws://")) {
            str3 = "wss://";
            str2 = str.startsWith("wss://") ? "https://" : "http://";
            return v.l(str);
        }
        str = str.replaceFirst(str3, str2);
        return v.l(str);
    }

    private void o(v vVar) {
        this.f7814g = this.f7809b.y(new b0.a().n(vVar).b(), this);
        g0.f34465j.h(getClass().getSimpleName(), "Attempting to connect to " + vVar.toString());
        this.f7813f = this.f7813f + 1;
    }

    @Override // com.genexus.android.websockets.a.b
    public void a(Activity activity) {
        if (this.f7815h) {
            this.f7815h = false;
            this.f7813f = 0;
            o(this.f7811d);
        }
    }

    @Override // a3.j
    public void b(s4.j jVar) {
        com.genexus.android.websockets.a.f().h(this);
        com.genexus.android.websockets.a.f().e(this);
        if (c.c(jVar.getDefinition()) && this.f7814g == null) {
            this.f7813f = 0;
            o(this.f7811d);
        }
    }

    @Override // com.genexus.android.websockets.a.b
    public void c() {
        if (this.f7814g != null) {
            this.f7815h = true;
        }
        k();
    }

    @Override // va.i0
    public void d(h0 h0Var, int i10, String str) {
        g0.f34465j.h(getClass().getSimpleName(), "Connection has been closed gracefully");
        this.f7814g = null;
        this.f7812e = a.DISCONNECTED;
        this.f7808a.b();
    }

    @Override // va.i0
    public void f(h0 h0Var, Throwable th, d0 d0Var) {
        q qVar;
        String str;
        g0.f34465j.h(getClass().getSimpleName(), "Connection has been lost to " + h0Var.a().j());
        this.f7814g = null;
        this.f7812e = a.DISCONNECTED;
        if (th instanceof UnknownServiceException) {
            g0.f34465j.f("Clear text not permitted", th);
        } else {
            if (th.getMessage() != null && th.getMessage().contains("Socket close")) {
                qVar = g0.f34465j;
                str = "The connection was closed by this client on purpose";
            } else if (this.f7813f <= this.f7810c) {
                o(this.f7811d);
                return;
            } else {
                qVar = g0.f34465j;
                str = "Max connection attempts has been reached";
            }
            qVar.b(str);
        }
        this.f7808a.d();
    }

    @Override // va.i0
    public void g(h0 h0Var, String str) {
        g0.f34465j.h(getClass().getSimpleName(), "Message received: '" + str + "' from " + h0Var.a().j());
        this.f7808a.a(str);
    }

    @Override // va.i0
    public void i(h0 h0Var, d0 d0Var) {
        g0.f34465j.h(getClass().getSimpleName(), "Connection has been opened to " + d0Var.C().j());
        this.f7813f = 0;
        this.f7812e = a.CONNECTED;
        this.f7808a.c();
    }

    public boolean j(String str) {
        v n10 = n(str);
        if (n10 != null) {
            this.f7811d = n10;
            this.f7813f = 0;
            o(n10);
            return true;
        }
        g0.f34465j.h(getClass().getSimpleName(), "Invalid endpoint URL: " + str);
        return false;
    }

    public void k() {
        h0 h0Var = this.f7814g;
        if (h0Var == null) {
            return;
        }
        h0Var.cancel();
        this.f7814g = null;
    }

    public void l() {
        h0 h0Var = this.f7814g;
        if (h0Var == null) {
            return;
        }
        h0Var.f(1000, "");
        this.f7814g = null;
    }

    public a m() {
        return this.f7812e;
    }

    public void p(String str) {
        h0 h0Var = this.f7814g;
        if (h0Var == null) {
            return;
        }
        h0Var.c(str);
    }
}
