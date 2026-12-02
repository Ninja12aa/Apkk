package O2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import d3.InterfaceFutureC0908a;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import t2.InterfaceC1708d;
import u2.BinderC1794D;
import u4.AbstractC1814a;
import v2.AbstractBinderC1839a;
import v2.InterfaceC1845g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0225h0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2930H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f2931L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f2932M;

    public /* synthetic */ RunnableC0225h0(Object obj, int i6, Object obj2) {
        this.f2930H = i6;
        this.f2931L = obj;
        this.f2932M = obj2;
    }

    private final void a() {
        r2.l lVar = (r2.l) this.f2931L;
        IBinder iBinder = (IBinder) this.f2932M;
        synchronized (lVar) {
            if (iBinder == null) {
                lVar.a("Null service connection");
                return;
            }
            try {
                lVar.f12519c = new io.sentry.util.q(iBinder);
                lVar.f12517a = 2;
                ((ScheduledExecutorService) lVar.f12522f.f12533c).execute(new r2.j(lVar, 0));
            } catch (RemoteException e5) {
                lVar.a(e5.getMessage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [O2.L8] */
    /* JADX WARN: Type inference failed for: r1v59, types: [t2.d] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, n.H0] */
    /* JADX WARN: Type inference failed for: r5v0, types: [d3.a] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r6v7, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7, types: [v2.g] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        EnumC0241i6 enumC0241i6;
        InterfaceC1845g interfaceC1845g;
        ?? r7;
        ?? r52 = 0;
        Bundle bundle = null;
        try {
            switch (this.f2930H) {
                case 0:
                    Object obj = ((RunnableFutureC0295o0) this.f2931L).f2784H;
                    if (obj instanceof U) {
                        r52 = ((U) obj).f2647a;
                    }
                    if (r52 == 0) {
                        try {
                            RunnableFutureC0295o0 runnableFutureC0295o0 = (RunnableFutureC0295o0) this.f2931L;
                            if (runnableFutureC0295o0.isDone()) {
                                boolean z4 = false;
                                while (true) {
                                    try {
                                        Object obj2 = runnableFutureC0295o0.get();
                                        if (z4) {
                                            Thread.currentThread().interrupt();
                                        }
                                        L8 l8 = (L8) this.f2932M;
                                        Float f2 = (Float) obj2;
                                        if (f2.floatValue() >= 1.0f) {
                                            M8 m8 = l8.f2486e;
                                            float floatValue = f2.floatValue();
                                            synchronized (m8.f2502c) {
                                                m8.j = floatValue;
                                                m8.e(false);
                                            }
                                            l8.f2486e.d(l8.f2482a, l8.f2483b, f2.floatValue(), l8.f2484c);
                                        }
                                        l8.f2486e.f2501b.set(false);
                                        return;
                                    } catch (InterruptedException unused) {
                                        z4 = true;
                                    } catch (Throwable th) {
                                        if (z4) {
                                            Thread.currentThread().interrupt();
                                        }
                                        throw th;
                                    }
                                }
                            } else {
                                throw new IllegalStateException(AbstractC0246j1.a("Future was expected to be done: %s", runnableFutureC0295o0));
                            }
                        } catch (ExecutionException e5) {
                            ((L8) this.f2932M).a(e5.getCause());
                            return;
                        } catch (Throwable th2) {
                            ((L8) this.f2932M).a(th2);
                            return;
                        }
                    } else {
                        ((L8) this.f2932M).a(r52);
                        return;
                    }
                case 1:
                    try {
                        K.b bVar = (K.b) this.f2932M;
                        Object b6 = K.i.b((InterfaceFutureC0908a) this.f2931L);
                        a0.i iVar = bVar.f1600L;
                        if (iVar != null) {
                            iVar.a(b6);
                        }
                    } catch (CancellationException unused2) {
                        ((K.b) this.f2932M).cancel(false);
                    } catch (ExecutionException e6) {
                        K.b bVar2 = (K.b) this.f2932M;
                        Throwable cause = e6.getCause();
                        a0.i iVar2 = bVar2.f1600L;
                        if (iVar2 != null) {
                            iVar2.b(cause);
                        }
                    }
                    return;
                case 2:
                    if (((b3.o) ((b3.i) this.f2931L)).f6247d) {
                        ((b3.l) this.f2932M).f6239Q.q();
                        return;
                    }
                    try {
                        ((b3.l) this.f2932M).f6239Q.p(((b3.l) this.f2932M).f6238M.i((b3.i) this.f2931L));
                        return;
                    } catch (b3.g e7) {
                        if (e7.getCause() instanceof Exception) {
                            ((b3.l) this.f2932M).f6239Q.o((Exception) e7.getCause());
                            return;
                        } else {
                            ((b3.l) this.f2932M).f6239Q.o(e7);
                            return;
                        }
                    } catch (Exception e8) {
                        ((b3.l) this.f2932M).f6239Q.o(e8);
                        return;
                    }
                case 3:
                    synchronized (((b3.m) this.f2932M).f6242M) {
                        ((b3.d) ((b3.m) this.f2932M).f6243Q).h((b3.i) this.f2931L);
                    }
                    return;
                case 4:
                    synchronized (((b3.m) this.f2932M).f6242M) {
                        ((b3.f) ((b3.m) this.f2932M).f6243Q).c(((b3.i) this.f2931L).d());
                    }
                    return;
                case 5:
                    b3.o oVar = (b3.o) this.f2931L;
                    try {
                        oVar.p(((Callable) this.f2932M).call());
                        return;
                    } catch (Exception e9) {
                        oVar.o(e9);
                        return;
                    } catch (Throwable th3) {
                        oVar.o(new RuntimeException(th3));
                        return;
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    ((P.d) this.f2931L).accept(this.f2932M);
                    return;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    ReferenceQueue referenceQueue = (ReferenceQueue) this.f2931L;
                    while (!((Set) this.f2932M).isEmpty()) {
                        try {
                            o4.k kVar = (o4.k) referenceQueue.remove();
                            if (kVar.f12213a.remove(kVar)) {
                                kVar.clear();
                                kVar.f12214b.getClass();
                            }
                        } catch (InterruptedException unused3) {
                        }
                    }
                    return;
                case 8:
                    l3.e eVar = (l3.e) this.f2931L;
                    b3.j jVar = (b3.j) this.f2932M;
                    int decrementAndGet = ((AtomicInteger) eVar.f11504b).decrementAndGet();
                    if (decrementAndGet >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v2.v.j(z3);
                    if (decrementAndGet == 0) {
                        u4.f fVar = (u4.f) eVar;
                        synchronized (fVar) {
                            try {
                                fVar.f13607e.b();
                                u4.f.f13605k = true;
                                ?? obj3 = new Object();
                                if (fVar.f13611i) {
                                    enumC0241i6 = EnumC0241i6.TYPE_THICK;
                                } else {
                                    enumC0241i6 = EnumC0241i6.TYPE_THIN;
                                }
                                C8 c8 = fVar.f13608f;
                                obj3.f11849M = enumC0241i6;
                                ?? obj4 = new Object();
                                obj4.f1327L = AbstractC1814a.a(fVar.f13606d);
                                obj3.f11850Q = new C0370v6(obj4);
                                o4.l.zza.execute(new RunnableC0402y8(c8, new M4.j((n.H0) obj3, 0), EnumC0261k6.ON_DEVICE_BARCODE_CLOSE, c8.c(), 0));
                            } finally {
                            }
                        }
                        ((AtomicBoolean) eVar.f11505c).set(false);
                    }
                    N2.n.f2236H.clear();
                    N2.t.f2243a.clear();
                    jVar.b(null);
                    return;
                case 9:
                    a();
                    return;
                case 10:
                    s2.b bVar3 = (s2.b) this.f2931L;
                    u2.v vVar = (u2.v) this.f2932M;
                    InterfaceC1708d interfaceC1708d = vVar.f13569a;
                    u2.t tVar = (u2.t) vVar.f13574f.j.get(vVar.f13570b);
                    if (tVar != null) {
                        if (bVar3.b()) {
                            vVar.f13573e = true;
                            if (interfaceC1708d.m()) {
                                if (vVar.f13573e && (interfaceC1845g = vVar.f13571c) != null) {
                                    interfaceC1708d.d(interfaceC1845g, vVar.f13572d);
                                    return;
                                }
                                return;
                            }
                            try {
                                interfaceC1708d.d(null, interfaceC1708d.c());
                                return;
                            } catch (SecurityException e10) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
                                interfaceC1708d.e("Failed to get service from broker.");
                                tVar.o(new s2.b(10, null, null), null);
                                return;
                            }
                        }
                        tVar.o(bVar3, null);
                        return;
                    }
                    return;
                case 11:
                    BinderC1794D binderC1794D = (BinderC1794D) this.f2932M;
                    Z2.g gVar = (Z2.g) this.f2931L;
                    s2.b bVar4 = gVar.f5345L;
                    if (bVar4.b()) {
                        v2.s sVar = gVar.f5346M;
                        v2.v.g(sVar);
                        s2.b bVar5 = sVar.f13819M;
                        if (!bVar5.b()) {
                            Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bVar5)), new Exception());
                            binderC1794D.f13492l.b(bVar5);
                            binderC1794D.f13491k.l();
                            return;
                        }
                        u2.v vVar2 = binderC1794D.f13492l;
                        IBinder iBinder = sVar.f13818L;
                        if (iBinder == null) {
                            r7 = 0;
                        } else {
                            int i6 = AbstractBinderC1839a.f13734f;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof InterfaceC1845g) {
                                r7 = (InterfaceC1845g) queryLocalInterface;
                            } else {
                                r7 = new H2.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        Set set = binderC1794D.f13490i;
                        vVar2.getClass();
                        if (r7 != 0 && set != null) {
                            vVar2.f13571c = r7;
                            vVar2.f13572d = set;
                            if (vVar2.f13573e) {
                                vVar2.f13569a.d(r7, set);
                            }
                        } else {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            vVar2.b(new s2.b(4, null, null));
                        }
                    } else {
                        binderC1794D.f13492l.b(bVar4);
                    }
                    binderC1794D.f13491k.l();
                    return;
                default:
                    u2.r rVar = (u2.r) this.f2931L;
                    M4.j jVar2 = (M4.j) this.f2932M;
                    if (jVar2.f2151a > 0) {
                        Bundle bundle2 = (Bundle) jVar2.f2153c;
                        if (bundle2 != null) {
                            bundle = bundle2.getBundle("ConnectionlessLifecycleHelper");
                        }
                        rVar.b(bundle);
                    }
                    if (jVar2.f2151a >= 2) {
                        rVar.f13548L = true;
                        rVar.d();
                    }
                    if (jVar2.f2151a >= 3) {
                        rVar.d();
                    }
                    if (jVar2.f2151a >= 4) {
                        rVar.c();
                        return;
                    }
                    return;
            }
        } finally {
            ((K.b) this.f2932M).f1598Z = null;
        }
        ((K.b) this.f2932M).f1598Z = null;
    }

    public String toString() {
        switch (this.f2930H) {
            case 0:
                C0374w0 c0374w0 = new C0374w0(RunnableC0225h0.class.getSimpleName());
                L8 l8 = (L8) this.f2932M;
                io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(15, false);
                ((io.sentry.internal.debugmeta.b) c0374w0.f3114Q).f9934M = bVar;
                c0374w0.f3114Q = bVar;
                bVar.f9933L = l8;
                return c0374w0.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0225h0(Object obj, Object obj2, int i6, boolean z3) {
        this.f2930H = i6;
        this.f2932M = obj;
        this.f2931L = obj2;
    }
}
