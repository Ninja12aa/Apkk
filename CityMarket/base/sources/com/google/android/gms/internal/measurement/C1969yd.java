package com.google.android.gms.internal.measurement;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.yd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1969yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f18501a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Thread f18502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Handler f18503c;

    public static boolean a(Thread thread) {
        if (f18502b == null) {
            f18502b = Looper.getMainLooper().getThread();
        }
        return thread == f18502b;
    }

    public static Handler b() {
        if (f18503c == null) {
            synchronized (f18501a) {
                try {
                    if (f18503c == null) {
                        f18503c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18503c;
    }

    public static InterfaceC1858s4 c(X0 x10, P6 p10, ArrayList arrayList, boolean z10) {
        InterfaceC1858s4 interfaceC1858s4A;
        C1828q7.b("reduce", 1, arrayList);
        C1828q7.c("reduce", 2, arrayList);
        InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
        if (!(interfaceC1858s4B instanceof S2)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            interfaceC1858s4A = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
            if (interfaceC1858s4A instanceof R1) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (x10.i() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC1858s4A = null;
        }
        S2 s10 = (S2) interfaceC1858s4B;
        int i10 = x10.i();
        int i11 = z10 ? 0 : i10 - 1;
        int i12 = z10 ? i10 - 1 : 0;
        int i13 = true == z10 ? 1 : -1;
        if (interfaceC1858s4A == null) {
            interfaceC1858s4A = x10.p(i11);
            i11 += i13;
        }
        while ((i12 - i11) * i13 >= 0) {
            if (x10.s(i11)) {
                interfaceC1858s4A = s10.a(p10, Arrays.asList(interfaceC1858s4A, x10.p(i11), new C1839r2(Double.valueOf(i11)), x10));
                if (interfaceC1858s4A instanceof R1) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i11 += i13;
            } else {
                i11 += i13;
            }
        }
        return interfaceC1858s4A;
    }

    public static X0 d(X0 x10, P6 p10, C1841r4 c1841r4, Boolean bool, Boolean bool2) {
        X0 x11 = new X0();
        Iterator itH = x10.h();
        while (itH.hasNext()) {
            int iIntValue = ((Integer) itH.next()).intValue();
            if (x10.s(iIntValue)) {
                InterfaceC1858s4 interfaceC1858s4A = c1841r4.a(p10, Arrays.asList(x10.p(iIntValue), new C1839r2(Double.valueOf(iIntValue)), x10));
                if (interfaceC1858s4A.zze().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC1858s4A.zze().equals(bool2)) {
                    x11.q(iIntValue, interfaceC1858s4A);
                }
            }
        }
        return x11;
    }
}
