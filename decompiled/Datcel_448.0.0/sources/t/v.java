package t;

import android.os.Looper;
import androidx.lifecycle.V;
import java.util.concurrent.Executor;
import l0.C0938V;
import o4.C1035e;

/* loaded from: classes.dex */
public class v extends V {

    /* renamed from: b, reason: collision with root package name */
    public Executor f16101b;

    /* renamed from: c, reason: collision with root package name */
    public D3.c f16102c;

    /* renamed from: d, reason: collision with root package name */
    public L0.d f16103d;

    /* renamed from: e, reason: collision with root package name */
    public C0938V f16104e;

    /* renamed from: f, reason: collision with root package name */
    public C1035e f16105f;

    /* renamed from: g, reason: collision with root package name */
    public l5.g f16106g;

    /* renamed from: h, reason: collision with root package name */
    public u f16107h;

    /* renamed from: i, reason: collision with root package name */
    public String f16108i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16110k;
    public boolean l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16111n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16112o;

    /* renamed from: p, reason: collision with root package name */
    public androidx.lifecycle.B f16113p;

    /* renamed from: q, reason: collision with root package name */
    public androidx.lifecycle.B f16114q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.lifecycle.B f16115r;

    /* renamed from: s, reason: collision with root package name */
    public androidx.lifecycle.B f16116s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.lifecycle.B f16117t;

    /* renamed from: v, reason: collision with root package name */
    public androidx.lifecycle.B f16119v;

    /* renamed from: x, reason: collision with root package name */
    public androidx.lifecycle.B f16121x;

    /* renamed from: y, reason: collision with root package name */
    public androidx.lifecycle.B f16122y;

    /* renamed from: j, reason: collision with root package name */
    public int f16109j = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16118u = true;

    /* renamed from: w, reason: collision with root package name */
    public int f16120w = 0;

    public static void h(androidx.lifecycle.B b9, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            b9.j(obj);
        } else {
            b9.h(obj);
        }
    }

    public final int c() {
        L0.d dVar = this.f16103d;
        if (dVar == null) {
            return 0;
        }
        C0938V c0938v = this.f16104e;
        int i9 = dVar.f4148b;
        return i9 != 0 ? i9 : c0938v != null ? 15 : 255;
    }

    public final void d(C1254e c1254e) {
        if (this.f16114q == null) {
            this.f16114q = new androidx.lifecycle.B();
        }
        h(this.f16114q, c1254e);
    }

    public final void e(CharSequence charSequence) {
        if (this.f16122y == null) {
            this.f16122y = new androidx.lifecycle.B();
        }
        h(this.f16122y, charSequence);
    }

    public final void f(int i9) {
        if (this.f16121x == null) {
            this.f16121x = new androidx.lifecycle.B();
        }
        h(this.f16121x, Integer.valueOf(i9));
    }

    public final void g(boolean z8) {
        if (this.f16117t == null) {
            this.f16117t = new androidx.lifecycle.B();
        }
        h(this.f16117t, Boolean.valueOf(z8));
    }
}
