package B2;

import X2.M4;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.RunnableC0858i5;
import com.google.android.gms.internal.measurement.Y2;
import g3.B0;
import g3.BinderC1413w0;
import g3.C1359e;
import g3.C1366g0;
import g3.C1391o1;
import g3.C1396q0;
import g3.C1406u;
import g3.J;
import g3.Q1;
import g3.T0;
import g3.T1;
import g3.V1;
import g3.X;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f346S;

    /* renamed from: T, reason: collision with root package name */
    public Object f347T;

    /* renamed from: U, reason: collision with root package name */
    public Object f348U;

    /* renamed from: V, reason: collision with root package name */
    public Object f349V;

    public /* synthetic */ k() {
        this.f346S = 13;
    }

    private final void a() {
        C1396q0 c1396q0;
        boolean i5;
        C1396q0 c1396q02;
        C1366g0 c1366g0;
        X x6;
        Y2 y22 = (Y2) this.f348U;
        C1391o1 c1391o1 = (C1391o1) this.f349V;
        String str = null;
        try {
            try {
                c1396q0 = (C1396q0) c1391o1.f2277S;
                C1366g0 c1366g02 = c1396q0.f9712W;
                C1396q0.g(c1366g02);
                i5 = c1366g02.J().i(B0.ANALYTICS_STORAGE);
                c1396q02 = (C1396q0) c1391o1.f2277S;
                c1366g0 = c1396q0.f9712W;
                x6 = c1396q0.f9713X;
            } catch (RemoteException e6) {
                X x7 = ((C1396q0) c1391o1.f2277S).f9713X;
                C1396q0.i(x7);
                x7.f9395X.b(e6, "Failed to get app instance id");
            }
            if (i5) {
                J j = c1391o1.f9685V;
                if (j != null) {
                    str = j.l((V1) this.f347T);
                    if (str != null) {
                        T0 t02 = c1396q02.f9720e0;
                        C1396q0.h(t02);
                        t02.f9313Y.set(str);
                        C1396q0.g(c1366g0);
                        c1366g0.f9562Y.f(str);
                    }
                    c1391o1.P();
                    T1 t12 = ((C1396q0) c1391o1.f2277S).f9716a0;
                    C1396q0.g(t12);
                    t12.p0(str, y22);
                    return;
                }
                C1396q0.i(x6);
                x6.f9395X.a("Failed to get app instance id");
            } else {
                C1396q0.i(x6);
                x6.f9400c0.a("Analytics storage consent denied; will not get app instance id");
                T0 t03 = c1396q02.f9720e0;
                C1396q0.h(t03);
                t03.f9313Y.set(null);
                C1396q0.g(c1366g0);
                c1366g0.f9562Y.f(null);
            }
            T1 t13 = c1396q0.f9716a0;
            C1396q0.g(t13);
            t13.p0(null, y22);
        } catch (Throwable th) {
            T1 t14 = ((C1396q0) c1391o1.f2277S).f9716a0;
            C1396q0.g(t14);
            t14.p0(null, y22);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x058a, code lost:
    
        if (r4.isEmpty() == false) goto L207;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.k.run():void");
    }

    public String toString() {
        switch (this.f346S) {
            case 3:
                RunnableC0858i5 runnableC0858i5 = (RunnableC0858i5) this.f349V;
                StringBuilder sb = new StringBuilder(runnableC0858i5.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(runnableC0858i5);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ k(M4 m42, U.g gVar, String str) {
        this.f346S = 1;
        this.f347T = m42;
        this.f348U = gVar;
        this.f349V = str;
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i5) {
        this.f346S = i5;
        this.f347T = obj;
        this.f348U = obj2;
        this.f349V = obj3;
    }

    public k(BinderC1413w0 binderC1413w0, C1359e c1359e, V1 v1) {
        this.f346S = 4;
        this.f347T = c1359e;
        this.f348U = v1;
        Objects.requireNonNull(binderC1413w0);
        this.f349V = binderC1413w0;
    }

    public k(BinderC1413w0 binderC1413w0, C1406u c1406u, V1 v1) {
        this.f346S = 5;
        this.f347T = c1406u;
        this.f348U = v1;
        Objects.requireNonNull(binderC1413w0);
        this.f349V = binderC1413w0;
    }

    public k(BinderC1413w0 binderC1413w0, C1406u c1406u, String str) {
        this.f346S = 6;
        this.f347T = c1406u;
        this.f348U = str;
        Objects.requireNonNull(binderC1413w0);
        this.f349V = binderC1413w0;
    }

    public k(BinderC1413w0 binderC1413w0, Q1 q12, V1 v1) {
        this.f346S = 7;
        this.f347T = q12;
        this.f348U = v1;
        Objects.requireNonNull(binderC1413w0);
        this.f349V = binderC1413w0;
    }

    public k(C1391o1 c1391o1, V1 v1, Y2 y22) {
        this.f346S = 10;
        this.f347T = v1;
        this.f348U = y22;
        this.f349V = c1391o1;
    }

    public k(C1391o1 c1391o1, AtomicReference atomicReference, V1 v1) {
        this.f346S = 9;
        this.f347T = atomicReference;
        this.f348U = v1;
        Objects.requireNonNull(c1391o1);
        this.f349V = c1391o1;
    }
}
