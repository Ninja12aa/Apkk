package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.WeakHashMap;
import n3.AbstractC1650a;
import n3.C1653d;

/* loaded from: classes.dex */
public abstract class G7 {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f6856a = new WeakHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f6857b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable th2;
        C0833g0 c0833g0;
        Closeable closeable;
        WeakHashMap weakHashMap = f6857b;
        synchronized (weakHashMap) {
            th2 = th;
            while (th2 != null) {
                try {
                    if (weakHashMap.containsKey(th2)) {
                        break;
                    } else {
                        th2 = th2.getCause();
                    }
                } finally {
                }
            }
            weakHashMap.put(th, Boolean.valueOf(th2 != null));
        }
        if (th2 != null) {
            return;
        }
        WeakHashMap weakHashMap2 = f6856a;
        synchronized (weakHashMap2) {
            Throwable th3 = th;
            while (th3 != null) {
                try {
                    if (weakHashMap2.containsKey(th3)) {
                        break;
                    } else {
                        th3 = th3.getCause();
                    }
                } finally {
                }
            }
            if (th3 == null) {
                c0833g0 = null;
            } else {
                weakHashMap2.put(th, (D7) weakHashMap2.get(th3));
                c0833g0 = new C0833g0(20);
            }
        }
        if (c0833g0 != null || (closeable = I7.c().f7165b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (closeable = I7.c().f7165b; closeable != null; closeable = ((C7) closeable).f6770S) {
            arrayList.add(closeable);
        }
        UUID uuid = ((C7) ((W7) arrayList.get(0))).f6771T;
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        ((W7) arrayList.get(0)).getClass();
        int size = arrayList.size();
        C1653d c1653d = n3.h.f11355T;
        Y2.Q.b(size, "expectedSize");
        Y2.Q.b(size, "initialCapacity");
        Object[] objArr = new Object[size];
        int size2 = arrayList.size();
        Y2.Q.b(size2, "expectedSize");
        Y2.Q.b(size2, "initialCapacity");
        Object[] objArr2 = new Object[size2];
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        boolean z6 = false;
        for (W7 w7 : Y2.V.a(arrayList)) {
            String str = ((C7) w7).f6773V;
            str.getClass();
            int d4 = AbstractC1650a.d(objArr2.length, i6 + 1);
            if (d4 > objArr2.length || z6) {
                objArr2 = Arrays.copyOf(objArr2, d4);
                z6 = false;
            }
            int i7 = i6 + 1;
            objArr2[i6] = str;
            S7 zzh = w7.zzh();
            zzh.getClass();
            int d6 = AbstractC1650a.d(objArr.length, i5 + 1);
            if (d6 > objArr.length || z2) {
                objArr = Arrays.copyOf(objArr, d6);
                z2 = false;
            }
            objArr[i5] = zzh;
            i5++;
            i6 = i7;
        }
        WeakHashMap weakHashMap3 = f6856a;
        synchronized (weakHashMap3) {
            try {
                n3.w o6 = n3.h.o(i6, objArr2);
                if (o6 == null) {
                    throw new NullPointerException("Null spansNames");
                }
                n3.w o7 = n3.h.o(i5, objArr);
                if (o7 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th, new D7(o6, o7, uuid));
            } finally {
            }
        }
    }
}
