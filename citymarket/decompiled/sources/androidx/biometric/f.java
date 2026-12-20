package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.i0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class f extends i0 {

    /* renamed from: a, reason: collision with root package name */
    private Executor f2100a;

    /* renamed from: b, reason: collision with root package name */
    private BiometricPrompt.a f2101b;

    /* renamed from: c, reason: collision with root package name */
    private BiometricPrompt.d f2102c;

    /* renamed from: d, reason: collision with root package name */
    private BiometricPrompt.c f2103d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.biometric.a f2104e;

    /* renamed from: f, reason: collision with root package name */
    private g f2105f;

    /* renamed from: g, reason: collision with root package name */
    private DialogInterface.OnClickListener f2106g;

    /* renamed from: h, reason: collision with root package name */
    private CharSequence f2107h;

    /* renamed from: j, reason: collision with root package name */
    private boolean f2109j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2110k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2111l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2112m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2113n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.lifecycle.t f2114o;

    /* renamed from: p, reason: collision with root package name */
    private androidx.lifecycle.t f2115p;

    /* renamed from: q, reason: collision with root package name */
    private androidx.lifecycle.t f2116q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.lifecycle.t f2117r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.lifecycle.t f2118s;

    /* renamed from: u, reason: collision with root package name */
    private androidx.lifecycle.t f2120u;

    /* renamed from: w, reason: collision with root package name */
    private androidx.lifecycle.t f2122w;

    /* renamed from: x, reason: collision with root package name */
    private androidx.lifecycle.t f2123x;

    /* renamed from: i, reason: collision with root package name */
    private int f2108i = 0;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2119t = true;

    /* renamed from: v, reason: collision with root package name */
    private int f2121v = 0;

    class a extends BiometricPrompt.a {
        a() {
        }
    }

    private static final class b extends a.d {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2125a;

        b(f fVar) {
            this.f2125a = new WeakReference(fVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i10, CharSequence charSequence) {
            if (this.f2125a.get() == null || ((f) this.f2125a.get()).x() || !((f) this.f2125a.get()).v()) {
                return;
            }
            ((f) this.f2125a.get()).F(new androidx.biometric.c(i10, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f2125a.get() == null || !((f) this.f2125a.get()).v()) {
                return;
            }
            ((f) this.f2125a.get()).G(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f2125a.get() != null) {
                ((f) this.f2125a.get()).H(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f2125a.get() == null || !((f) this.f2125a.get()).v()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), ((f) this.f2125a.get()).p());
            }
            ((f) this.f2125a.get()).I(bVar);
        }
    }

    private static class c implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f2126a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f2126a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2127a;

        d(f fVar) {
            this.f2127a = new WeakReference(fVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f2127a.get() != null) {
                ((f) this.f2127a.get()).W(true);
            }
        }
    }

    private static void a0(androidx.lifecycle.t tVar, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            tVar.n(obj);
        } else {
            tVar.l(obj);
        }
    }

    boolean A() {
        return this.f2119t;
    }

    boolean B() {
        return this.f2113n;
    }

    LiveData C() {
        if (this.f2118s == null) {
            this.f2118s = new androidx.lifecycle.t();
        }
        return this.f2118s;
    }

    boolean D() {
        return this.f2109j;
    }

    void E() {
        this.f2101b = null;
    }

    void F(androidx.biometric.c cVar) {
        if (this.f2115p == null) {
            this.f2115p = new androidx.lifecycle.t();
        }
        a0(this.f2115p, cVar);
    }

    void G(boolean z10) {
        if (this.f2117r == null) {
            this.f2117r = new androidx.lifecycle.t();
        }
        a0(this.f2117r, Boolean.valueOf(z10));
    }

    void H(CharSequence charSequence) {
        if (this.f2116q == null) {
            this.f2116q = new androidx.lifecycle.t();
        }
        a0(this.f2116q, charSequence);
    }

    void I(BiometricPrompt.b bVar) {
        if (this.f2114o == null) {
            this.f2114o = new androidx.lifecycle.t();
        }
        a0(this.f2114o, bVar);
    }

    void J(boolean z10) {
        this.f2110k = z10;
    }

    void K(int i10) {
        this.f2108i = i10;
    }

    void L(BiometricPrompt.a aVar) {
        this.f2101b = aVar;
    }

    void M(Executor executor) {
        this.f2100a = executor;
    }

    void N(boolean z10) {
        this.f2111l = z10;
    }

    void O(BiometricPrompt.c cVar) {
        this.f2103d = cVar;
    }

    void P(boolean z10) {
        this.f2112m = z10;
    }

    void Q(boolean z10) {
        if (this.f2120u == null) {
            this.f2120u = new androidx.lifecycle.t();
        }
        a0(this.f2120u, Boolean.valueOf(z10));
    }

    void R(boolean z10) {
        this.f2119t = z10;
    }

    void S(CharSequence charSequence) {
        if (this.f2123x == null) {
            this.f2123x = new androidx.lifecycle.t();
        }
        a0(this.f2123x, charSequence);
    }

    void T(int i10) {
        this.f2121v = i10;
    }

    void U(int i10) {
        if (this.f2122w == null) {
            this.f2122w = new androidx.lifecycle.t();
        }
        a0(this.f2122w, Integer.valueOf(i10));
    }

    void V(boolean z10) {
        this.f2113n = z10;
    }

    void W(boolean z10) {
        if (this.f2118s == null) {
            this.f2118s = new androidx.lifecycle.t();
        }
        a0(this.f2118s, Boolean.valueOf(z10));
    }

    void X(CharSequence charSequence) {
        this.f2107h = charSequence;
    }

    void Y(BiometricPrompt.d dVar) {
        this.f2102c = dVar;
    }

    void Z(boolean z10) {
        this.f2109j = z10;
    }

    int b() {
        BiometricPrompt.d dVar = this.f2102c;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f2103d);
        }
        return 0;
    }

    androidx.biometric.a c() {
        if (this.f2104e == null) {
            this.f2104e = new androidx.biometric.a(new b(this));
        }
        return this.f2104e;
    }

    androidx.lifecycle.t d() {
        if (this.f2115p == null) {
            this.f2115p = new androidx.lifecycle.t();
        }
        return this.f2115p;
    }

    LiveData e() {
        if (this.f2116q == null) {
            this.f2116q = new androidx.lifecycle.t();
        }
        return this.f2116q;
    }

    LiveData f() {
        if (this.f2114o == null) {
            this.f2114o = new androidx.lifecycle.t();
        }
        return this.f2114o;
    }

    int g() {
        return this.f2108i;
    }

    g h() {
        if (this.f2105f == null) {
            this.f2105f = new g();
        }
        return this.f2105f;
    }

    BiometricPrompt.a i() {
        if (this.f2101b == null) {
            this.f2101b = new a();
        }
        return this.f2101b;
    }

    Executor j() {
        Executor executor = this.f2100a;
        return executor != null ? executor : new c();
    }

    BiometricPrompt.c k() {
        return this.f2103d;
    }

    CharSequence l() {
        BiometricPrompt.d dVar = this.f2102c;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    LiveData m() {
        if (this.f2123x == null) {
            this.f2123x = new androidx.lifecycle.t();
        }
        return this.f2123x;
    }

    int n() {
        return this.f2121v;
    }

    LiveData o() {
        if (this.f2122w == null) {
            this.f2122w = new androidx.lifecycle.t();
        }
        return this.f2122w;
    }

    int p() {
        int b10 = b();
        return (!androidx.biometric.b.d(b10) || androidx.biometric.b.c(b10)) ? -1 : 2;
    }

    DialogInterface.OnClickListener q() {
        if (this.f2106g == null) {
            this.f2106g = new d(this);
        }
        return this.f2106g;
    }

    CharSequence r() {
        CharSequence charSequence = this.f2107h;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f2102c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence s() {
        BiometricPrompt.d dVar = this.f2102c;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence t() {
        BiometricPrompt.d dVar = this.f2102c;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    LiveData u() {
        if (this.f2117r == null) {
            this.f2117r = new androidx.lifecycle.t();
        }
        return this.f2117r;
    }

    boolean v() {
        return this.f2110k;
    }

    boolean w() {
        BiometricPrompt.d dVar = this.f2102c;
        return dVar == null || dVar.f();
    }

    boolean x() {
        return this.f2111l;
    }

    boolean y() {
        return this.f2112m;
    }

    LiveData z() {
        if (this.f2120u == null) {
            this.f2120u = new androidx.lifecycle.t();
        }
        return this.f2120u;
    }
}
