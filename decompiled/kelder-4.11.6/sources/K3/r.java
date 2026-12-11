package K3;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Y2;
import g3.BinderC1413w0;
import g3.C1391o1;
import g3.C1396q0;
import g3.J;
import g3.L;
import g3.N1;
import g3.T1;
import g3.V1;
import g3.X;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import k3.C1488a;
import k3.C1498k;
import k3.C1504q;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2310S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f2311T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f2312U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f2313V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f2314W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f2315X;

    public /* synthetic */ r(C1391o1 c1391o1, Serializable serializable, String str, Object obj, Object obj2, int i5) {
        this.f2310S = i5;
        this.f2311T = serializable;
        this.f2312U = str;
        this.f2313V = obj;
        this.f2314W = obj2;
        this.f2315X = c1391o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C1391o1 c1391o1;
        J j;
        T1 t12;
        J j6;
        switch (this.f2310S) {
            case 0:
                f fVar = (f) this.f2311T;
                i1.n nVar = (i1.n) this.f2312U;
                C1488a c1488a = (C1488a) this.f2313V;
                Callable callable = (Callable) this.f2314W;
                C1498k c1498k = (C1498k) this.f2315X;
                fVar.getClass();
                try {
                    if (((C1504q) nVar.f9994T).j()) {
                        c1488a.a();
                        return;
                    }
                    try {
                        if (!fVar.f2280c.get()) {
                            Q3.a aVar = (Q3.a) fVar;
                            synchronized (aVar) {
                                aVar.f2948d.b();
                            }
                            fVar.f2280c.set(true);
                        }
                        if (((C1504q) nVar.f9994T).j()) {
                            c1488a.a();
                            return;
                        }
                        Object call = callable.call();
                        if (((C1504q) nVar.f9994T).j()) {
                            c1488a.a();
                            return;
                        } else {
                            c1498k.b(call);
                            return;
                        }
                    } catch (RuntimeException e6) {
                        throw new G3.a("Internal error has occurred when executing ML Kit tasks", e6);
                    }
                } catch (Exception e7) {
                    if (((C1504q) nVar.f9994T).j()) {
                        c1488a.a();
                        return;
                    } else {
                        c1498k.a(e7);
                        return;
                    }
                }
            case 1:
                L l6 = (L) this.f2314W;
                N1 n12 = ((BinderC1413w0) this.f2311T).f9794c;
                n12.V();
                try {
                    l6.A(n12.d0((Bundle) this.f2313V, (V1) this.f2312U));
                    return;
                } catch (RemoteException e8) {
                    n12.f().f9395X.c((String) this.f2315X, "Failed to return trigger URIs for app", e8);
                    return;
                }
            case 2:
                AtomicReference atomicReference2 = (AtomicReference) this.f2311T;
                synchronized (atomicReference2) {
                    try {
                        try {
                            c1391o1 = (C1391o1) this.f2315X;
                            j = c1391o1.f9685V;
                        } catch (RemoteException e9) {
                            X x6 = ((C1396q0) ((C1391o1) this.f2315X).f2277S).f9713X;
                            C1396q0.i(x6);
                            x6.f9395X.d("(legacy) Failed to get conditional properties; remote exception", null, (String) this.f2312U, e9);
                            ((AtomicReference) this.f2311T).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f2311T;
                        }
                        if (j == null) {
                            X x7 = ((C1396q0) c1391o1.f2277S).f9713X;
                            C1396q0.i(x7);
                            x7.f9395X.d("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.f2312U, (String) this.f2313V);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(j.G((String) this.f2312U, (String) this.f2313V, (V1) this.f2314W));
                        } else {
                            atomicReference2.set(j.z(null, (String) this.f2312U, (String) this.f2313V));
                        }
                        c1391o1.P();
                        atomicReference = (AtomicReference) this.f2311T;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th) {
                        ((AtomicReference) this.f2311T).notify();
                        throw th;
                    }
                }
            default:
                Y2 y22 = (Y2) this.f2314W;
                String str = (String) this.f2312U;
                String str2 = (String) this.f2311T;
                C1391o1 c1391o12 = (C1391o1) this.f2315X;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        j6 = c1391o12.f9685V;
                    } catch (Throwable th2) {
                        T1 t13 = ((C1396q0) c1391o12.f2277S).f9716a0;
                        C1396q0.g(t13);
                        t13.v0(y22, arrayList);
                        throw th2;
                    }
                } catch (RemoteException e10) {
                    X x8 = ((C1396q0) c1391o12.f2277S).f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.d("Failed to get conditional properties; remote exception", str2, str, e10);
                }
                if (j6 != null) {
                    arrayList = T1.w0(j6.G(str2, str, (V1) this.f2313V));
                    c1391o12.P();
                    t12 = ((C1396q0) c1391o12.f2277S).f9716a0;
                    C1396q0.g(t12);
                    t12.v0(y22, arrayList);
                    return;
                }
                C1396q0 c1396q0 = (C1396q0) c1391o12.f2277S;
                X x9 = c1396q0.f9713X;
                C1396q0.i(x9);
                x9.f9395X.c(str2, "Failed to get conditional properties; not connected to service", str);
                t12 = c1396q0.f9716a0;
                C1396q0.g(t12);
                t12.v0(y22, arrayList);
                return;
        }
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i5) {
        this.f2310S = i5;
        this.f2311T = obj;
        this.f2312U = obj2;
        this.f2313V = obj3;
        this.f2314W = obj4;
        this.f2315X = obj5;
    }
}
