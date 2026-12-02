package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends w {
    private androidx.lifecycle.l A;

    /* renamed from: b, reason: collision with root package name */
    private Executor f1747b;

    /* renamed from: e, reason: collision with root package name */
    private BiometricPrompt.a f1748e;

    /* renamed from: f, reason: collision with root package name */
    private BiometricPrompt.d f1749f;

    /* renamed from: g, reason: collision with root package name */
    private BiometricPrompt.c f1750g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.biometric.a f1751h;

    /* renamed from: i, reason: collision with root package name */
    private CancellationSignalProvider f1752i;

    /* renamed from: j, reason: collision with root package name */
    private DialogInterface.OnClickListener f1753j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f1754k;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1756m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1757n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1758o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1759p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1760q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.lifecycle.l f1761r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.lifecycle.l f1762s;

    /* renamed from: t, reason: collision with root package name */
    private androidx.lifecycle.l f1763t;

    /* renamed from: u, reason: collision with root package name */
    private androidx.lifecycle.l f1764u;

    /* renamed from: v, reason: collision with root package name */
    private androidx.lifecycle.l f1765v;

    /* renamed from: x, reason: collision with root package name */
    private androidx.lifecycle.l f1767x;

    /* renamed from: z, reason: collision with root package name */
    private androidx.lifecycle.l f1769z;

    /* renamed from: l, reason: collision with root package name */
    private int f1755l = 0;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1766w = true;

    /* renamed from: y, reason: collision with root package name */
    private int f1768y = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends BiometricPrompt.a {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends a.d {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f1771a;

        b(e eVar) {
            this.f1771a = new WeakReference(eVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i6, CharSequence charSequence) {
            if (this.f1771a.get() != null && !((e) this.f1771a.get()).A() && ((e) this.f1771a.get()).y()) {
                ((e) this.f1771a.get()).J(new androidx.biometric.c(i6, charSequence));
            }
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f1771a.get() != null && ((e) this.f1771a.get()).y()) {
                ((e) this.f1771a.get()).K(true);
            }
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f1771a.get() != null) {
                ((e) this.f1771a.get()).L(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f1771a.get() != null && ((e) this.f1771a.get()).y()) {
                if (bVar.a() == -1) {
                    bVar = new BiometricPrompt.b(bVar.b(), ((e) this.f1771a.get()).s());
                }
                ((e) this.f1771a.get()).M(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements Executor {

        /* renamed from: b, reason: collision with root package name */
        private final Handler f1772b = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1772b.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d implements DialogInterface.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f1773b;

        d(e eVar) {
            this.f1773b = new WeakReference(eVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            if (this.f1773b.get() != null) {
                ((e) this.f1773b.get()).e0(true);
            }
        }
    }

    private static void j0(androidx.lifecycle.l lVar, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            lVar.k(obj);
        } else {
            lVar.i(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f1758o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f1759p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData D() {
        if (this.f1767x == null) {
            this.f1767x = new androidx.lifecycle.l();
        }
        return this.f1767x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        return this.f1766w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        return this.f1760q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData G() {
        if (this.f1765v == null) {
            this.f1765v = new androidx.lifecycle.l();
        }
        return this.f1765v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean H() {
        return this.f1756m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        this.f1748e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(androidx.biometric.c cVar) {
        if (this.f1762s == null) {
            this.f1762s = new androidx.lifecycle.l();
        }
        j0(this.f1762s, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z6) {
        if (this.f1764u == null) {
            this.f1764u = new androidx.lifecycle.l();
        }
        j0(this.f1764u, Boolean.valueOf(z6));
    }

    void L(CharSequence charSequence) {
        if (this.f1763t == null) {
            this.f1763t = new androidx.lifecycle.l();
        }
        j0(this.f1763t, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(BiometricPrompt.b bVar) {
        if (this.f1761r == null) {
            this.f1761r = new androidx.lifecycle.l();
        }
        j0(this.f1761r, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z6) {
        this.f1757n = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(int i6) {
        this.f1755l = i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(BiometricPrompt.a aVar) {
        this.f1748e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(Executor executor) {
        this.f1747b = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(boolean z6) {
        this.f1758o = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(BiometricPrompt.c cVar) {
        this.f1750g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(boolean z6) {
        this.f1759p = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(boolean z6) {
        if (this.f1767x == null) {
            this.f1767x = new androidx.lifecycle.l();
        }
        j0(this.f1767x, Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(boolean z6) {
        this.f1766w = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(CharSequence charSequence) {
        if (this.A == null) {
            this.A = new androidx.lifecycle.l();
        }
        j0(this.A, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(int i6) {
        this.f1768y = i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(int i6) {
        if (this.f1769z == null) {
            this.f1769z = new androidx.lifecycle.l();
        }
        j0(this.f1769z, Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f1750g);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(boolean z6) {
        this.f1760q = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.biometric.a e() {
        if (this.f1751h == null) {
            this.f1751h = new androidx.biometric.a(new b(this));
        }
        return this.f1751h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(boolean z6) {
        if (this.f1765v == null) {
            this.f1765v = new androidx.lifecycle.l();
        }
        j0(this.f1765v, Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.l f() {
        if (this.f1762s == null) {
            this.f1762s = new androidx.lifecycle.l();
        }
        return this.f1762s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData g() {
        if (this.f1763t == null) {
            this.f1763t = new androidx.lifecycle.l();
        }
        return this.f1763t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g0(CharSequence charSequence) {
        this.f1754k = charSequence;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData h() {
        if (this.f1761r == null) {
            this.f1761r = new androidx.lifecycle.l();
        }
        return this.f1761r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h0(BiometricPrompt.d dVar) {
        this.f1749f = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f1755l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i0(boolean z6) {
        this.f1756m = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CancellationSignalProvider j() {
        if (this.f1752i == null) {
            this.f1752i = new CancellationSignalProvider();
        }
        return this.f1752i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.a k() {
        if (this.f1748e == null) {
            this.f1748e = new a();
        }
        return this.f1748e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Executor l() {
        Executor executor = this.f1747b;
        if (executor != null) {
            return executor;
        }
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.c n() {
        return this.f1750g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence o() {
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData p() {
        if (this.A == null) {
            this.A = new androidx.lifecycle.l();
        }
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        return this.f1768y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData r() {
        if (this.f1769z == null) {
            this.f1769z = new androidx.lifecycle.l();
        }
        return this.f1769z;
    }

    int s() {
        int d6 = d();
        if (androidx.biometric.b.d(d6) && !androidx.biometric.b.c(d6)) {
            return 2;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface.OnClickListener t() {
        if (this.f1753j == null) {
            this.f1753j = new d(this);
        }
        return this.f1753j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence u() {
        CharSequence charSequence = this.f1754k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence v() {
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData x() {
        if (this.f1764u == null) {
            this.f1764u = new androidx.lifecycle.l();
        }
        return this.f1764u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return this.f1757n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        BiometricPrompt.d dVar = this.f1749f;
        if (dVar != null && !dVar.f()) {
            return false;
        }
        return true;
    }
}
