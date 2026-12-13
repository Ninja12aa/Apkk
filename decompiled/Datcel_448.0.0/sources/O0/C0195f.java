package O0;

import C0.C0030x;
import android.os.Handler;
import y0.AbstractC1527v;

/* renamed from: O0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0195f implements W0.k {

    /* renamed from: a, reason: collision with root package name */
    public final int f4841a;

    /* renamed from: b, reason: collision with root package name */
    public final w f4842b;

    /* renamed from: c, reason: collision with root package name */
    public final C0030x f4843c;

    /* renamed from: d, reason: collision with root package name */
    public final A0.l f4844d;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0193d f4846f;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0194e f4847t;

    /* renamed from: u, reason: collision with root package name */
    public C0196g f4848u;

    /* renamed from: v, reason: collision with root package name */
    public a1.n f4849v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f4850w;

    /* renamed from: y, reason: collision with root package name */
    public volatile long f4852y;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f4845e = AbstractC1527v.n(null);

    /* renamed from: x, reason: collision with root package name */
    public volatile long f4851x = -9223372036854775807L;

    public C0195f(int i9, w wVar, C0030x c0030x, A0.l lVar, InterfaceC0193d interfaceC0193d) {
        this.f4841a = i9;
        this.f4842b = wVar;
        this.f4843c = c0030x;
        this.f4844d = lVar;
        this.f4846f = interfaceC0193d;
    }

    @Override // W0.k
    public final void a() {
        if (this.f4850w) {
            this.f4850w = false;
        }
        try {
            if (this.f4847t == null) {
                InterfaceC0194e f9 = this.f4846f.f(this.f4841a);
                this.f4847t = f9;
                this.f4845e.post(new B2.j(this, f9.a(), this.f4847t, 4));
                InterfaceC0194e interfaceC0194e = this.f4847t;
                interfaceC0194e.getClass();
                this.f4849v = new a1.n(interfaceC0194e, 0L, -1L);
                C0196g c0196g = new C0196g(this.f4842b.f4956a, this.f4841a);
                this.f4848u = c0196g;
                c0196g.l(this.f4844d);
            }
            while (!this.f4850w) {
                if (this.f4851x != -9223372036854775807L) {
                    C0196g c0196g2 = this.f4848u;
                    c0196g2.getClass();
                    c0196g2.a(this.f4852y, this.f4851x);
                    this.f4851x = -9223372036854775807L;
                }
                C0196g c0196g3 = this.f4848u;
                c0196g3.getClass();
                a1.n nVar = this.f4849v;
                nVar.getClass();
                if (c0196g3.d(nVar, new a1.u()) == -1) {
                    break;
                }
            }
            this.f4850w = false;
            InterfaceC0194e interfaceC0194e2 = this.f4847t;
            interfaceC0194e2.getClass();
            if (interfaceC0194e2.r()) {
                D2.e.g(this.f4847t);
                this.f4847t = null;
            }
        } catch (Throwable th) {
            InterfaceC0194e interfaceC0194e3 = this.f4847t;
            interfaceC0194e3.getClass();
            if (interfaceC0194e3.r()) {
                D2.e.g(this.f4847t);
                this.f4847t = null;
            }
            throw th;
        }
    }

    @Override // W0.k
    public final void b() {
        this.f4850w = true;
    }
}
