package g3;

import Y2.P7;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.K2;
import com.google.android.gms.internal.measurement.L2;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: g3.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1413w0 extends K2 implements J {

    /* renamed from: c, reason: collision with root package name */
    public final N1 f9794c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f9795d;

    /* renamed from: e, reason: collision with root package name */
    public String f9796e;

    public BinderC1413w0(N1 n12) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        F2.C.h(n12);
        this.f9794c = n12;
        this.f9796e = null;
    }

    @Override // g3.J
    public final void B(V1 v1) {
        F2.C.e(v1.f9349S);
        F2.C.h(v1.f9367k0);
        e(new RunnableC1401s0(this, v1, 2));
    }

    @Override // g3.J
    public final byte[] C(C1406u c1406u, String str) {
        F2.C.e(str);
        F2.C.h(c1406u);
        J(str, true);
        N1 n12 = this.f9794c;
        X f6 = n12.f();
        C1396q0 c1396q0 = n12.f9229d0;
        S s6 = c1396q0.f9717b0;
        String str2 = c1406u.f9773S;
        f6.f9402e0.b(s6.a(str2), "Log and bundle. event");
        ((L2.c) n12.o()).getClass();
        long nanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) n12.k().K(new G.c(this, c1406u, str)).get();
            if (bArr == null) {
                n12.f().f9395X.b(X.K(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ((L2.c) n12.o()).getClass();
            n12.f().f9402e0.d("Log and bundle processed. event, size, time_ms", c1396q0.f9717b0.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e6) {
            e = e6;
            X f7 = n12.f();
            f7.f9395X.d("Failed to log and bundle. appId, event, error", X.K(str), c1396q0.f9717b0.a(str2), e);
            return null;
        } catch (ExecutionException e7) {
            e = e7;
            X f72 = n12.f();
            f72.f9395X.d("Failed to log and bundle. appId, event, error", X.K(str), c1396q0.f9717b0.a(str2), e);
            return null;
        }
    }

    @Override // g3.J
    public final void D(V1 v1) {
        f(v1);
        K(new RunnableC1401s0(this, v1, 1));
    }

    @Override // g3.J
    public final void E(V1 v1) {
        F2.C.e(v1.f9349S);
        F2.C.h(v1.f9367k0);
        e(new RunnableC1398r0(this, v1, 2));
    }

    @Override // g3.J
    public final void F(C1359e c1359e, V1 v1) {
        F2.C.h(c1359e);
        F2.C.h(c1359e.f9517U);
        f(v1);
        C1359e c1359e2 = new C1359e(c1359e);
        c1359e2.f9515S = v1.f9349S;
        K(new B2.k(this, c1359e2, v1));
    }

    @Override // g3.J
    public final List G(String str, String str2, V1 v1) {
        f(v1);
        String str3 = v1.f9349S;
        F2.C.h(str3);
        N1 n12 = this.f9794c;
        try {
            return (List) n12.k().J(new CallableC1407u0(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e6) {
            n12.f().f9395X.b(e6, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    public final void J(String str, boolean z2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        N1 n12 = this.f9794c;
        if (isEmpty) {
            n12.f().f9395X.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z2) {
            try {
                if (this.f9795d == null) {
                    boolean z6 = true;
                    if (!"com.google.android.gms".equals(this.f9796e) && !L2.d.e(n12.f9229d0.f9708S, Binder.getCallingUid()) && !C2.k.a(n12.f9229d0.f9708S).b(Binder.getCallingUid())) {
                        z6 = false;
                    }
                    this.f9795d = Boolean.valueOf(z6);
                }
                if (this.f9795d.booleanValue()) {
                    return;
                }
            } catch (SecurityException e6) {
                n12.f().f9395X.b(X.K(str), "Measurement Service called with invalid calling package. appId");
                throw e6;
            }
        }
        if (this.f9796e == null) {
            Context context = n12.f9229d0.f9708S;
            int callingUid = Binder.getCallingUid();
            int i5 = C2.i.f828e;
            if (L2.d.h(callingUid, context, str)) {
                this.f9796e = str;
            }
        }
        if (str.equals(this.f9796e)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void K(Runnable runnable) {
        N1 n12 = this.f9794c;
        if (n12.k().I()) {
            runnable.run();
        } else {
            n12.k().L(runnable);
        }
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        boolean z2;
        List list;
        N1 n12 = this.f9794c;
        ArrayList arrayList = null;
        L l6 = null;
        N n4 = null;
        switch (i5) {
            case 1:
                C1406u c1406u = (C1406u) L2.a(parcel, C1406u.CREATOR);
                V1 v1 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                t(c1406u, v1);
                parcel2.writeNoException();
                return true;
            case 2:
                Q1 q12 = (Q1) L2.a(parcel, Q1.CREATOR);
                V1 v12 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                h(q12, v12);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case Build.API_LEVELS.API_28 /* 28 */:
            default:
                return false;
            case 4:
                V1 v13 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                o(v13);
                parcel2.writeNoException();
                return true;
            case 5:
                C1406u c1406u2 = (C1406u) L2.a(parcel, C1406u.CREATOR);
                String readString = parcel.readString();
                parcel.readString();
                L2.d(parcel);
                F2.C.h(c1406u2);
                F2.C.e(readString);
                J(readString, true);
                K(new B2.k(this, c1406u2, readString));
                parcel2.writeNoException();
                return true;
            case 6:
                V1 v14 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                D(v14);
                parcel2.writeNoException();
                return true;
            case 7:
                V1 v15 = (V1) L2.a(parcel, V1.CREATOR);
                z2 = parcel.readInt() != 0;
                L2.d(parcel);
                f(v15);
                String str = v15.f9349S;
                F2.C.h(str);
                try {
                    List<R1> list2 = (List) n12.k().J(new N3.e(this, str)).get();
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (R1 r12 : list2) {
                        if (!z2 && T1.g0(r12.f9301c)) {
                        }
                        arrayList2.add(new Q1(r12));
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e6) {
                    e = e6;
                    n12.f().f9395X.c(X.K(str), "Failed to get user properties. appId", e);
                    parcel2.writeNoException();
                    parcel2.writeTypedList(arrayList);
                    return true;
                } catch (ExecutionException e7) {
                    e = e7;
                    n12.f().f9395X.c(X.K(str), "Failed to get user properties. appId", e);
                    parcel2.writeNoException();
                    parcel2.writeTypedList(arrayList);
                    return true;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                C1406u c1406u3 = (C1406u) L2.a(parcel, C1406u.CREATOR);
                String readString2 = parcel.readString();
                L2.d(parcel);
                byte[] C4 = C(c1406u3, readString2);
                parcel2.writeNoException();
                parcel2.writeByteArray(C4);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                L2.d(parcel);
                r(readLong, readString3, readString4, readString5);
                parcel2.writeNoException();
                return true;
            case 11:
                V1 v16 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                String l7 = l(v16);
                parcel2.writeNoException();
                parcel2.writeString(l7);
                return true;
            case 12:
                C1359e c1359e = (C1359e) L2.a(parcel, C1359e.CREATOR);
                V1 v17 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                F(c1359e, v17);
                parcel2.writeNoException();
                return true;
            case 13:
                C1359e c1359e2 = (C1359e) L2.a(parcel, C1359e.CREATOR);
                L2.d(parcel);
                F2.C.h(c1359e2);
                F2.C.h(c1359e2.f9517U);
                F2.C.e(c1359e2.f9515S);
                J(c1359e2.f9515S, true);
                K(new H.k(this, new C1359e(c1359e2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                ClassLoader classLoader = L2.f7020a;
                z2 = parcel.readInt() != 0;
                V1 v18 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                List q2 = q(readString6, readString7, z2, v18);
                parcel2.writeNoException();
                parcel2.writeTypedList(q2);
                return true;
            case 15:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                ClassLoader classLoader2 = L2.f7020a;
                z2 = parcel.readInt() != 0;
                L2.d(parcel);
                List i6 = i(readString8, readString9, readString10, z2);
                parcel2.writeNoException();
                parcel2.writeTypedList(i6);
                return true;
            case 16:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                V1 v19 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                List G5 = G(readString11, readString12, v19);
                parcel2.writeNoException();
                parcel2.writeTypedList(G5);
                return true;
            case 17:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                L2.d(parcel);
                List z6 = z(readString13, readString14, readString15);
                parcel2.writeNoException();
                parcel2.writeTypedList(z6);
                return true;
            case IWLAN_VALUE:
                V1 v110 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                m(v110);
                parcel2.writeNoException();
                return true;
            case LTE_CA_VALUE:
                Bundle bundle = (Bundle) L2.a(parcel, Bundle.CREATOR);
                V1 v111 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                w(bundle, v111);
                parcel2.writeNoException();
                return true;
            case 20:
                V1 v112 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                B(v112);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_21 /* 21 */:
                V1 v113 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                C1371i y6 = y(v113);
                parcel2.writeNoException();
                if (y6 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                y6.writeToParcel(parcel2, 1);
                return true;
            case 24:
                V1 v114 = (V1) L2.a(parcel, V1.CREATOR);
                Bundle bundle2 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                L2.d(parcel);
                f(v114);
                String str2 = v114.f9349S;
                F2.C.h(str2);
                if (n12.e0().N(null, G.f9098T0)) {
                    try {
                        list = (List) n12.k().K(new CallableC1410v0(this, v114, bundle2, 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e8) {
                        n12.f().f9395X.c(X.K(str2), "Failed to get trigger URIs. appId", e8);
                        list = Collections.EMPTY_LIST;
                    }
                } else {
                    try {
                        list = (List) n12.k().J(new CallableC1410v0(this, v114, bundle2, 1)).get();
                    } catch (InterruptedException | ExecutionException e9) {
                        n12.f().f9395X.c(X.K(str2), "Failed to get trigger URIs. appId", e9);
                        list = Collections.EMPTY_LIST;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 25:
                V1 v115 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                j(v115);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_26 /* 26 */:
                V1 v116 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                E(v116);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_27 /* 27 */:
                V1 v117 = (V1) L2.a(parcel, V1.CREATOR);
                L2.d(parcel);
                v(v117);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_29 /* 29 */:
                V1 v118 = (V1) L2.a(parcel, V1.CREATOR);
                E1 e12 = (E1) L2.a(parcel, E1.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    n4 = queryLocalInterface instanceof N ? (N) queryLocalInterface : new M(readStrongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 5);
                }
                L2.d(parcel);
                s(v118, e12, n4);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_30 /* 30 */:
                V1 v119 = (V1) L2.a(parcel, V1.CREATOR);
                C1356d c1356d = (C1356d) L2.a(parcel, C1356d.CREATOR);
                L2.d(parcel);
                g(v119, c1356d);
                parcel2.writeNoException();
                return true;
            case Build.API_LEVELS.API_31 /* 31 */:
                V1 v120 = (V1) L2.a(parcel, V1.CREATOR);
                Bundle bundle3 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    l6 = queryLocalInterface2 instanceof L ? (L) queryLocalInterface2 : new K(readStrongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 5);
                }
                L2.d(parcel);
                p(v120, bundle3, l6);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void e(Runnable runnable) {
        N1 n12 = this.f9794c;
        if (n12.k().I()) {
            runnable.run();
        } else {
            n12.k().N(runnable);
        }
    }

    public final void f(V1 v1) {
        F2.C.h(v1);
        String str = v1.f9349S;
        F2.C.e(str);
        J(str, false);
        this.f9794c.k0().I(v1.f9350T);
    }

    @Override // g3.J
    public final void g(V1 v1, C1356d c1356d) {
        f(v1);
        K(new B2.k(this, v1, c1356d, 8));
    }

    @Override // g3.J
    public final void h(Q1 q12, V1 v1) {
        F2.C.h(q12);
        f(v1);
        K(new B2.k(this, q12, v1));
    }

    @Override // g3.J
    public final List i(String str, String str2, String str3, boolean z2) {
        J(str, true);
        N1 n12 = this.f9794c;
        try {
            List<R1> list = (List) n12.k().J(new CallableC1407u0(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (R1 r12 : list) {
                if (!z2 && T1.g0(r12.f9301c)) {
                }
                arrayList.add(new Q1(r12));
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            Object obj = e;
            X f6 = n12.f();
            f6.f9395X.c(X.K(str), "Failed to get user properties as. appId", obj);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            Object obj2 = e;
            X f62 = n12.f();
            f62.f9395X.c(X.K(str), "Failed to get user properties as. appId", obj2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // g3.J
    public final void j(V1 v1) {
        F2.C.e(v1.f9349S);
        F2.C.h(v1.f9367k0);
        e(new RunnableC1401s0(this, v1, 3));
    }

    @Override // g3.J
    public final String l(V1 v1) {
        f(v1);
        N1 n12 = this.f9794c;
        try {
            return (String) n12.k().J(new N3.e(n12, v1)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            X f6 = n12.f();
            f6.f9395X.c(X.K(v1.f9349S), "Failed to get app instance id. appId", e6);
            return null;
        }
    }

    @Override // g3.J
    public final void m(V1 v1) {
        String str = v1.f9349S;
        F2.C.e(str);
        J(str, false);
        K(new RunnableC1398r0(this, v1, 1));
    }

    @Override // g3.J
    public final void o(V1 v1) {
        f(v1);
        K(new RunnableC1398r0(this, v1, 0));
    }

    @Override // g3.J
    public final void p(V1 v1, Bundle bundle, L l6) {
        f(v1);
        String str = v1.f9349S;
        F2.C.h(str);
        this.f9794c.k().L(new K3.r(this, v1, bundle, l6, str, 1));
    }

    @Override // g3.J
    public final List q(String str, String str2, boolean z2, V1 v1) {
        f(v1);
        String str3 = v1.f9349S;
        F2.C.h(str3);
        N1 n12 = this.f9794c;
        try {
            List<R1> list = (List) n12.k().J(new CallableC1407u0(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (R1 r12 : list) {
                if (!z2 && T1.g0(r12.f9301c)) {
                }
                arrayList.add(new Q1(r12));
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            Object obj = e;
            X f6 = n12.f();
            f6.f9395X.c(X.K(str3), "Failed to query user properties. appId", obj);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            Object obj2 = e;
            X f62 = n12.f();
            f62.f9395X.c(X.K(str3), "Failed to query user properties. appId", obj2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // g3.J
    public final void r(long j, String str, String str2, String str3) {
        K(new RunnableC1404t0(this, str2, str3, str, j));
    }

    @Override // g3.J
    public final void s(V1 v1, E1 e12, N n4) {
        f(v1);
        String str = v1.f9349S;
        F2.C.h(str);
        this.f9794c.k().L(new P7(this, str, e12, n4));
    }

    @Override // g3.J
    public final void t(C1406u c1406u, V1 v1) {
        F2.C.h(c1406u);
        f(v1);
        K(new B2.k(this, c1406u, v1));
    }

    @Override // g3.J
    public final void v(V1 v1) {
        f(v1);
        K(new RunnableC1401s0(this, v1, 0));
    }

    @Override // g3.J
    public final void w(Bundle bundle, V1 v1) {
        f(v1);
        String str = v1.f9349S;
        F2.C.h(str);
        K(new P7(this, bundle, str, v1));
    }

    @Override // g3.J
    public final C1371i y(V1 v1) {
        f(v1);
        String str = v1.f9349S;
        F2.C.e(str);
        N1 n12 = this.f9794c;
        try {
            return (C1371i) n12.k().K(new N3.e(this, v1)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            X f6 = n12.f();
            f6.f9395X.c(X.K(str), "Failed to get consent. appId", e6);
            return new C1371i(null);
        }
    }

    @Override // g3.J
    public final List z(String str, String str2, String str3) {
        J(str, true);
        N1 n12 = this.f9794c;
        try {
            return (List) n12.k().J(new CallableC1407u0(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e6) {
            n12.f().f9395X.b(e6, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }
}
