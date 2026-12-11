package g3;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Y2;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: g3.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1364f1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9546S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f9547T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f9548U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ V1 f9549V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ boolean f9550W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C1391o1 f9551X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f9552Y;

    public RunnableC1364f1(C1391o1 c1391o1, String str, String str2, V1 v1, boolean z2, Y2 y22) {
        this.f9547T = str;
        this.f9548U = str2;
        this.f9549V = v1;
        this.f9550W = z2;
        this.f9552Y = y22;
        this.f9551X = c1391o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        RemoteException e6;
        T1 t12;
        J j;
        String str;
        C1396q0 c1396q0;
        AtomicReference atomicReference;
        C1391o1 c1391o1;
        J j6;
        switch (this.f9546S) {
            case 0:
                String str2 = this.f9547T;
                Y2 y22 = (Y2) this.f9552Y;
                C1391o1 c1391o12 = this.f9551X;
                Bundle bundle2 = new Bundle();
                try {
                    try {
                        j = c1391o12.f9685V;
                        str = this.f9548U;
                        c1396q0 = (C1396q0) c1391o12.f2277S;
                    } catch (Throwable th) {
                        th = th;
                        bundle2 = bundle;
                        T1 t13 = ((C1396q0) c1391o12.f2277S).f9716a0;
                        C1396q0.g(t13);
                        t13.u0(y22, bundle2);
                        throw th;
                    }
                } catch (RemoteException e7) {
                    bundle = bundle2;
                    e6 = e7;
                } catch (Throwable th2) {
                    th = th2;
                    T1 t132 = ((C1396q0) c1391o12.f2277S).f9716a0;
                    C1396q0.g(t132);
                    t132.u0(y22, bundle2);
                    throw th;
                }
                if (j == null) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.c(str2, "Failed to get user properties; not connected to service", str);
                    T1 t14 = c1396q0.f9716a0;
                    C1396q0.g(t14);
                    t14.u0(y22, bundle2);
                    return;
                }
                List<Q1> q2 = j.q(str2, str, this.f9550W, this.f9549V);
                bundle = new Bundle();
                if (q2 != null) {
                    for (Q1 q12 : q2) {
                        String str3 = q12.f9295W;
                        String str4 = q12.f9292T;
                        if (str3 != null) {
                            bundle.putString(str4, str3);
                        } else {
                            Long l6 = q12.f9294V;
                            if (l6 != null) {
                                bundle.putLong(str4, l6.longValue());
                            } else {
                                Double d4 = q12.f9297Y;
                                if (d4 != null) {
                                    bundle.putDouble(str4, d4.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    c1391o12.P();
                    t12 = c1396q0.f9716a0;
                } catch (RemoteException e8) {
                    e6 = e8;
                    X x7 = ((C1396q0) c1391o12.f2277S).f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.c(str2, "Failed to get user properties; remote exception", e6);
                    t12 = ((C1396q0) c1391o12.f2277S).f9716a0;
                    C1396q0.g(t12);
                    t12.u0(y22, bundle);
                    return;
                }
                C1396q0.g(t12);
                t12.u0(y22, bundle);
                return;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.f9552Y;
                synchronized (atomicReference2) {
                    try {
                        try {
                            c1391o1 = this.f9551X;
                            j6 = c1391o1.f9685V;
                        } catch (RemoteException e9) {
                            X x8 = ((C1396q0) this.f9551X.f2277S).f9713X;
                            C1396q0.i(x8);
                            x8.f9395X.d("(legacy) Failed to get user properties; remote exception", null, this.f9547T, e9);
                            ((AtomicReference) this.f9552Y).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f9552Y;
                        }
                        if (j6 == null) {
                            X x9 = ((C1396q0) c1391o1.f2277S).f9713X;
                            C1396q0.i(x9);
                            x9.f9395X.d("(legacy) Failed to get user properties; not connected to service", null, this.f9547T, this.f9548U);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(j6.q(this.f9547T, this.f9548U, this.f9550W, this.f9549V));
                        } else {
                            atomicReference2.set(j6.i(null, this.f9547T, this.f9548U, this.f9550W));
                        }
                        c1391o1.P();
                        atomicReference = (AtomicReference) this.f9552Y;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f9552Y).notify();
                        throw th3;
                    }
                }
        }
    }

    public RunnableC1364f1(C1391o1 c1391o1, AtomicReference atomicReference, String str, String str2, V1 v1, boolean z2) {
        this.f9552Y = atomicReference;
        this.f9547T = str;
        this.f9548U = str2;
        this.f9549V = v1;
        this.f9550W = z2;
        this.f9551X = c1391o1;
    }
}
