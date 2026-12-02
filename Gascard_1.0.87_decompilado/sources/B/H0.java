package B;

import H.C0085l;
import O2.AbstractC0161a6;
import O2.O0;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m0.AbstractC1394c;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f126a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final Size f127b;

    /* renamed from: c, reason: collision with root package name */
    public final E f128c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f129d;

    /* renamed from: e, reason: collision with root package name */
    public final a0.m f130e;

    /* renamed from: f, reason: collision with root package name */
    public final a0.i f131f;

    /* renamed from: g, reason: collision with root package name */
    public final a0.m f132g;

    /* renamed from: h, reason: collision with root package name */
    public final a0.i f133h;

    /* renamed from: i, reason: collision with root package name */
    public final a0.i f134i;
    public final E0 j;

    /* renamed from: k, reason: collision with root package name */
    public C0024m f135k;

    /* renamed from: l, reason: collision with root package name */
    public A.h f136l;

    /* renamed from: m, reason: collision with root package name */
    public J.c f137m;

    static {
        Range range = C0085l.f1337h;
    }

    public H0(Size size, boolean z3, E e5, P.g gVar) {
        this.f127b = size;
        this.f129d = z3;
        AbstractC1394c.a("SurfaceRequest's DynamicRange must always be fully specified.", e5.b());
        this.f128c = e5;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i6 = 0;
        a0.m a6 = AbstractC0161a6.a(new a0.k() { // from class: B.B0
            @Override // a0.k
            public final Object d(a0.i iVar) {
                switch (i6) {
                    case 0:
                        atomicReference.set(iVar);
                        return str + "-cancellation";
                    case 1:
                        atomicReference.set(iVar);
                        return str + "-status";
                    default:
                        atomicReference.set(iVar);
                        return str + "-Surface";
                }
            }
        });
        a0.i iVar = (a0.i) atomicReference.get();
        iVar.getClass();
        this.f134i = iVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i7 = 1;
        a0.m a7 = AbstractC0161a6.a(new a0.k() { // from class: B.B0
            @Override // a0.k
            public final Object d(a0.i iVar2) {
                switch (i7) {
                    case 0:
                        atomicReference2.set(iVar2);
                        return str + "-cancellation";
                    case 1:
                        atomicReference2.set(iVar2);
                        return str + "-status";
                    default:
                        atomicReference2.set(iVar2);
                        return str + "-Surface";
                }
            }
        });
        this.f132g = a7;
        a7.a(new K.h(a7, 0, new D(iVar, 1, a6)), O0.a());
        a0.i iVar2 = (a0.i) atomicReference2.get();
        iVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i8 = 2;
        a0.m a8 = AbstractC0161a6.a(new a0.k() { // from class: B.B0
            @Override // a0.k
            public final Object d(a0.i iVar22) {
                switch (i8) {
                    case 0:
                        atomicReference3.set(iVar22);
                        return str + "-cancellation";
                    case 1:
                        atomicReference3.set(iVar22);
                        return str + "-status";
                    default:
                        atomicReference3.set(iVar22);
                        return str + "-Surface";
                }
            }
        });
        this.f130e = a8;
        a0.i iVar3 = (a0.i) atomicReference3.get();
        iVar3.getClass();
        this.f131f = iVar3;
        E0 e02 = new E0(this, size);
        this.j = e02;
        InterfaceFutureC0908a d6 = K.i.d(e02.f1260e);
        a8.a(new K.h(a8, 0, new F0(d6, iVar2, str)), O0.a());
        d6.a(new C0(this, 0), O0.a());
        J.a a9 = O0.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        a0.m a10 = AbstractC0161a6.a(new A.h(this, 3, atomicReference4));
        a10.a(new K.h(a10, 0, new Q3.c(3, gVar)), a9);
        a0.i iVar4 = (a0.i) atomicReference4.get();
        iVar4.getClass();
        this.f133h = iVar4;
    }

    public final void a(final Surface surface, Executor executor, final InterfaceC1392a interfaceC1392a) {
        if (!surface.isValid()) {
            final int i6 = 0;
            executor.execute(new Runnable() { // from class: B.D0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i6) {
                        case 0:
                            interfaceC1392a.accept(new C0022l(2, surface));
                            return;
                        case 1:
                            interfaceC1392a.accept(new C0022l(3, surface));
                            return;
                        default:
                            interfaceC1392a.accept(new C0022l(4, surface));
                            return;
                    }
                }
            });
            return;
        }
        if (!this.f131f.a(surface)) {
            a0.m mVar = this.f130e;
            if (!mVar.isCancelled()) {
                AbstractC1394c.f(null, mVar.f5390L.isDone());
                try {
                    mVar.get();
                    final int i7 = 1;
                    executor.execute(new Runnable() { // from class: B.D0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i7) {
                                case 0:
                                    interfaceC1392a.accept(new C0022l(2, surface));
                                    return;
                                case 1:
                                    interfaceC1392a.accept(new C0022l(3, surface));
                                    return;
                                default:
                                    interfaceC1392a.accept(new C0022l(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i8 = 2;
                    executor.execute(new Runnable() { // from class: B.D0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i8) {
                                case 0:
                                    interfaceC1392a.accept(new C0022l(2, surface));
                                    return;
                                case 1:
                                    interfaceC1392a.accept(new C0022l(3, surface));
                                    return;
                                default:
                                    interfaceC1392a.accept(new C0022l(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        D d6 = new D(interfaceC1392a, 2, surface);
        a0.m mVar2 = this.f132g;
        mVar2.a(new K.h(mVar2, 0, d6), executor);
    }

    public final void b() {
        this.f131f.b(new Exception("Surface request will not complete."));
    }
}
