package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import B.C0028p;
import android.app.ActivityManager;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C0630m;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;

/* renamed from: com.google.android.gms.internal.measurement.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0833g0 implements D0, E2.i, m3.j, InterfaceC1489b, InterfaceC0921p0 {

    /* renamed from: T, reason: collision with root package name */
    public static final C0833g0 f7331T = new C0833g0(0);

    /* renamed from: U, reason: collision with root package name */
    public static final C0833g0 f7332U = new C0833g0(2);

    /* renamed from: V, reason: collision with root package name */
    public static final C0833g0 f7333V = new C0833g0(3);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ C0833g0 f7334W = new C0833g0(10);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ C0833g0 f7335X = new C0833g0(12);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ C0833g0 f7336Y = new C0833g0(16);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7337S;

    public /* synthetic */ C0833g0(int i5) {
        this.f7337S = i5;
    }

    public static final InterfaceC0956t0 b(long j, Object obj) {
        InterfaceC0956t0 interfaceC0956t0 = (InterfaceC0956t0) Y0.h(j, obj);
        if (((N) interfaceC0956t0).f7042S) {
            return interfaceC0956t0;
        }
        int size = interfaceC0956t0.size();
        InterfaceC0956t0 k6 = interfaceC0956t0.k(size == 0 ? 10 : size + size);
        Y0.i(j, obj, k6);
        return k6;
    }

    public static P7 d(String str) {
        boolean z2;
        W7 r6;
        S7 s7 = R7.f7109e;
        V7 c6 = I7.c();
        W7 w7 = c6.f7165b;
        if (w7 == O7.f7060Y) {
            w7 = null;
            I7.b(c6, null);
            z2 = true;
        } else {
            z2 = false;
        }
        if (w7 == null) {
            UUID b2 = J7.f6989c.b();
            String a3 = C7.a(b2);
            C0028p c0028p = M7.f7039Y;
            n3.m mVar = (n3.m) I7.f6891a.get();
            if (!mVar.isEmpty()) {
                mVar.forEach(new L7(1));
            }
            r6 = new N7(b2, a3, str, s7, c0028p, c6);
        } else {
            r6 = w7 instanceof E7 ? ((E7) w7).r(str, s7, false, c6) : w7.t(str, s7, c6);
        }
        I7.b(c6, r6);
        return new P7(r6, z2);
    }

    public static final A0 e(Object obj, Object obj2) {
        A0 a02 = (A0) obj;
        A0 a03 = (A0) obj2;
        if (!a03.isEmpty()) {
            if (!a02.f6725S) {
                a02 = a02.b();
            }
            a02.f();
            if (!a03.isEmpty()) {
                a02.putAll(a03);
            }
        }
        return a02;
    }

    public static /* bridge */ T0 f(Object obj) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) obj;
        T0 t02 = abstractC0863j0.zzc;
        if (t02 != T0.f7121f) {
            return t02;
        }
        T0 a3 = T0.a();
        abstractC0863j0.zzc = a3;
        return a3;
    }

    public static boolean h(int i5, C0630m c0630m, Object obj) {
        int i6 = c0630m.f5766b;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        X x6 = (X) c0630m.f5769e;
        if (i8 == 0) {
            c0630m.m0(0);
            ((T0) obj).d(i7 << 3, Long.valueOf(x6.s()));
            return true;
        }
        if (i8 == 1) {
            c0630m.m0(1);
            ((T0) obj).d((i7 << 3) | 1, Long.valueOf(x6.u()));
            return true;
        }
        if (i8 == 2) {
            ((T0) obj).d((i7 << 3) | 2, c0630m.u0());
            return true;
        }
        if (i8 != 3) {
            if (i8 == 4) {
                if (i5 != 0) {
                    return false;
                }
                throw new C0974v0("Protocol message end-group tag did not match expected tag.");
            }
            if (i8 != 5) {
                throw new C0965u0();
            }
            c0630m.m0(5);
            ((T0) obj).d(5 | (i7 << 3), Integer.valueOf(x6.v()));
            return true;
        }
        T0 a3 = T0.a();
        int i9 = i7 << 3;
        int i10 = i5 + 1;
        if (i10 >= 100) {
            throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0630m.t0() != Integer.MAX_VALUE && h(i10, c0630m, a3)) {
        }
        if ((i9 | 4) != c0630m.f5766b) {
            throw new C0974v0("Protocol message end-group tag did not match expected tag.");
        }
        if (a3.f7126e) {
            a3.f7126e = false;
        }
        ((T0) obj).d(i9 | 3, a3);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.D0
    public boolean a(Class cls) {
        switch (this.f7337S) {
            case 0:
                return AbstractC0863j0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.measurement.D0
    public M0 c(Class cls) {
        switch (this.f7337S) {
            case 0:
                if (!AbstractC0863j0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (M0) AbstractC0863j0.n(cls.asSubclass(AbstractC0863j0.class)).s(3);
                } catch (Exception e6) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC0863j0 h6;
        V4 v4 = (V4) abstractC1497j.i();
        C5 z2 = D5.z();
        String str = v4.f7155S;
        z2.e();
        ((D5) z2.f7348T).A(str);
        z2.e();
        ((D5) z2.f7348T).C(v4.f7157U);
        z2.e();
        ((D5) z2.f7348T).F(v4.f7160X);
        z2.e();
        ((D5) z2.f7348T).G(v4.f7161Y);
        byte[] bArr = v4.f7156T;
        if (bArr != null) {
            T o6 = U.o(bArr, 0, bArr.length);
            z2.e();
            ((D5) z2.f7348T).B(o6);
        }
        for (U4 u42 : v4.f7158V) {
            for (Y4 y42 : u42.f7140T) {
                int i5 = y42.f7212Y;
                String str2 = y42.f7206S;
                if (i5 == 1) {
                    E5 z6 = F5.z();
                    z6.k(str2);
                    if (i5 != 1) {
                        throw new IllegalArgumentException("Not a long type");
                    }
                    z6.e();
                    ((F5) z6.f7348T).C(y42.f7207T);
                    h6 = z6.h();
                } else if (i5 == 2) {
                    E5 z7 = F5.z();
                    z7.k(str2);
                    if (i5 != 2) {
                        throw new IllegalArgumentException("Not a boolean type");
                    }
                    z7.e();
                    ((F5) z7.f7348T).D(y42.f7208U);
                    h6 = z7.h();
                } else if (i5 == 3) {
                    E5 z8 = F5.z();
                    z8.k(str2);
                    if (i5 != 3) {
                        throw new IllegalArgumentException("Not a double type");
                    }
                    z8.e();
                    ((F5) z8.f7348T).E(y42.f7209V);
                    h6 = z8.h();
                } else if (i5 == 4) {
                    E5 z9 = F5.z();
                    z9.k(str2);
                    if (i5 != 4) {
                        throw new IllegalArgumentException("Not a String type");
                    }
                    String str3 = y42.f7210W;
                    F2.C.h(str3);
                    z9.e();
                    ((F5) z9.f7348T).F(str3);
                    h6 = z9.h();
                } else {
                    if (i5 != 5) {
                        throw new IllegalArgumentException(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 24), "Unrecognized flag type: ", i5));
                    }
                    E5 z10 = F5.z();
                    z10.k(str2);
                    if (i5 != 5) {
                        throw new IllegalArgumentException("Not a bytes type");
                    }
                    byte[] bArr2 = y42.f7211X;
                    F2.C.h(bArr2);
                    T o7 = U.o(bArr2, 0, bArr2.length);
                    z10.e();
                    ((F5) z10.f7348T).G(o7);
                    h6 = z10.h();
                }
                z2.e();
                ((D5) z2.f7348T).D((F5) h6);
            }
            String[] strArr = u42.f7141U;
            if (strArr != null) {
                for (String str4 : strArr) {
                    z2.e();
                    ((D5) z2.f7348T).E(str4);
                }
            }
        }
        return (D5) z2.h();
    }

    @Override // m3.j
    public Object get() {
        switch (this.f7337S) {
            case 12:
                Object obj = C0952s5.j;
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(ThreadFactoryC0970u5.f7594a);
                return newSingleThreadScheduledExecutor instanceof r3.S ? (r3.S) newSingleThreadScheduledExecutor : new r3.W(newSingleThreadScheduledExecutor);
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                boolean z2 = false;
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    int i5 = runningAppProcessInfo.importance;
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 17);
                    sb.append("Memory state is: ");
                    sb.append(i5);
                    Log.i("PhenotypeProcessReaper", sb.toString());
                    if (runningAppProcessInfo.importance >= 400) {
                        z2 = true;
                    }
                } catch (RuntimeException e6) {
                    Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e6);
                }
                return new Boolean(z2);
        }
    }

    @Override // E2.i
    public /* synthetic */ void v(Object obj, Object obj2) {
        int i5 = C0818e5.f7311k;
    }
}
