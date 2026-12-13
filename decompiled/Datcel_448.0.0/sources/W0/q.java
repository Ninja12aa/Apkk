package W0;

import A0.A;
import S0.B;
import android.net.Uri;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class q implements k {

    /* renamed from: a, reason: collision with root package name */
    public final long f7225a = B.f5877b.getAndIncrement();

    /* renamed from: b, reason: collision with root package name */
    public final A0.k f7226b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7227c;

    /* renamed from: d, reason: collision with root package name */
    public final A f7228d;

    /* renamed from: e, reason: collision with root package name */
    public final p f7229e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f7230f;

    public q(A0.h hVar, A0.k kVar, int i9, p pVar) {
        this.f7228d = new A(hVar);
        this.f7226b = kVar;
        this.f7227c = i9;
        this.f7229e = pVar;
    }

    @Override // W0.k
    public final void a() {
        this.f7228d.f2b = 0L;
        A0.j jVar = new A0.j(this.f7228d, this.f7226b);
        try {
            jVar.f34a.z(jVar.f35b);
            jVar.f37d = true;
            Uri s5 = this.f7228d.f1a.s();
            s5.getClass();
            this.f7230f = this.f7229e.D(s5, jVar);
        } finally {
            AbstractC1527v.g(jVar);
        }
    }

    @Override // W0.k
    public final void b() {
    }
}
