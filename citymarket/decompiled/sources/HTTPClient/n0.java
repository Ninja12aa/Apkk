package HTTPClient;

import com.google.common.net.HttpHeaders;
import java.io.IOException;

/* loaded from: classes.dex */
final class n0 {

    /* renamed from: a, reason: collision with root package name */
    l0 f186a;

    /* renamed from: b, reason: collision with root package name */
    m0 f187b;

    /* renamed from: c, reason: collision with root package name */
    k0 f188c;

    /* renamed from: d, reason: collision with root package name */
    boolean f189d = false;

    /* renamed from: e, reason: collision with root package name */
    IOException f190e = null;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f191f = null;

    /* renamed from: g, reason: collision with root package name */
    private int[] f192g = null;

    n0(m0 m0Var, k0 k0Var, x0 x0Var) {
        this.f187b = m0Var;
        this.f188c = k0Var;
        this.f186a = new l0(x0Var, this);
        b0.c(4, "Demux: Opening stream " + this.f186a.hashCode() + " for demux (" + x0Var.hashCode() + ")");
    }

    byte[] a(e eVar) {
        if (this.f191f == null) {
            c(eVar);
        }
        return this.f191f;
    }

    int[] b(e eVar) {
        if (this.f192g == null) {
            c(eVar);
        }
        return this.f192g;
    }

    void c(e eVar) {
        byte[] bytes = ("--" + b1.h("boundary", this.f187b.a(HttpHeaders.CONTENT_TYPE)) + "--\r\n").getBytes("8859_1");
        this.f191f = bytes;
        this.f192g = b1.b(bytes);
        eVar.b();
    }
}
