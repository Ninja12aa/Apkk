package B;

import D.C0091l;
import X2.AbstractC0329u;
import X2.K3;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class E0 {

    /* renamed from: p, reason: collision with root package name */
    public static final Range f79p = C0091l.f1130f;

    /* renamed from: a, reason: collision with root package name */
    public final Object f80a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final Size f81b;

    /* renamed from: c, reason: collision with root package name */
    public final E f82c;

    /* renamed from: d, reason: collision with root package name */
    public final Range f83d;

    /* renamed from: e, reason: collision with root package name */
    public final D.F f84e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f85f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.concurrent.futures.n f86g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.concurrent.futures.k f87h;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.concurrent.futures.n f88i;
    public final androidx.concurrent.futures.k j;

    /* renamed from: k, reason: collision with root package name */
    public final androidx.concurrent.futures.k f89k;

    /* renamed from: l, reason: collision with root package name */
    public final A0 f90l;

    /* renamed from: m, reason: collision with root package name */
    public C0026n f91m;

    /* renamed from: n, reason: collision with root package name */
    public D0 f92n;

    /* renamed from: o, reason: collision with root package name */
    public Executor f93o;

    public E0(Size size, D.F f6, boolean z2, E e6, Range range, M.i iVar) {
        this.f81b = size;
        this.f84e = f6;
        this.f85f = z2;
        this.f82c = e6;
        this.f83d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i5 = 0;
        androidx.concurrent.futures.n a3 = K3.a(new androidx.concurrent.futures.l() { // from class: B.x0
            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i5) {
                    case 0:
                        atomicReference.set(kVar);
                        return AbstractC0020i.m(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference.set(kVar);
                        return AbstractC0020i.m(new StringBuilder(), str, "-status");
                    default:
                        atomicReference.set(kVar);
                        return AbstractC0020i.m(new StringBuilder(), str, "-Surface");
                }
            }
        });
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) atomicReference.get();
        kVar.getClass();
        this.f89k = kVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i6 = 1;
        androidx.concurrent.futures.n a6 = K3.a(new androidx.concurrent.futures.l() { // from class: B.x0
            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar2) {
                switch (i6) {
                    case 0:
                        atomicReference2.set(kVar2);
                        return AbstractC0020i.m(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference2.set(kVar2);
                        return AbstractC0020i.m(new StringBuilder(), str, "-status");
                    default:
                        atomicReference2.set(kVar2);
                        return AbstractC0020i.m(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.f88i = a6;
        H.l.a(a6, new C0009c0(1, kVar, a3), AbstractC0329u.a());
        androidx.concurrent.futures.k kVar2 = (androidx.concurrent.futures.k) atomicReference2.get();
        kVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i7 = 2;
        androidx.concurrent.futures.n a7 = K3.a(new androidx.concurrent.futures.l() { // from class: B.x0
            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar22) {
                switch (i7) {
                    case 0:
                        atomicReference3.set(kVar22);
                        return AbstractC0020i.m(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference3.set(kVar22);
                        return AbstractC0020i.m(new StringBuilder(), str, "-status");
                    default:
                        atomicReference3.set(kVar22);
                        return AbstractC0020i.m(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.f86g = a7;
        androidx.concurrent.futures.k kVar3 = (androidx.concurrent.futures.k) atomicReference3.get();
        kVar3.getClass();
        this.f87h = kVar3;
        A0 a02 = new A0(this, size);
        this.f90l = a02;
        ListenableFuture f7 = H.l.f(a02.f1019e);
        H.l.a(a7, new B0(f7, kVar2, str, 0), AbstractC0329u.a());
        f7.addListener(new y0(this, 0), AbstractC0329u.a());
        G.b a8 = AbstractC0329u.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        H.l.a(K3.a(new A.f(3, this, atomicReference4)), new J3.c(8, iVar), a8);
        androidx.concurrent.futures.k kVar4 = (androidx.concurrent.futures.k) atomicReference4.get();
        kVar4.getClass();
        this.j = kVar4;
    }

    public final boolean a() {
        return this.f86g.f5597T.isDone();
    }

    public final void b(final Surface surface, Executor executor, final v0.a aVar) {
        if (!this.f87h.b(surface)) {
            androidx.concurrent.futures.n nVar = this.f86g;
            if (!nVar.f5597T.isCancelled()) {
                v0.e.g(nVar.f5597T.isDone(), null);
                try {
                    nVar.get();
                    final int i5 = 0;
                    executor.execute(new Runnable() { // from class: B.z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i5) {
                                case 0:
                                    aVar.accept(new C0025m(3, surface));
                                    break;
                                default:
                                    aVar.accept(new C0025m(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i6 = 1;
                    executor.execute(new Runnable() { // from class: B.z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i6) {
                                case 0:
                                    aVar.accept(new C0025m(3, surface));
                                    break;
                                default:
                                    aVar.accept(new C0025m(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        H.l.a(this.f88i, new C0009c0(2, aVar, surface), executor);
    }

    public final void c(Executor executor, D0 d02) {
        C0026n c0026n;
        synchronized (this.f80a) {
            this.f92n = d02;
            this.f93o = executor;
            c0026n = this.f91m;
        }
        if (c0026n != null) {
            executor.execute(new w0(d02, c0026n, 1));
        }
    }

    public final void d() {
        this.f87h.d(new C0028p("Surface request will not complete.", 3));
    }
}
