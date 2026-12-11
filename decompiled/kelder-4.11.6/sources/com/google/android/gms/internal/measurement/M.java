package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class M {
    protected transient int zza;

    public static void d(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof J0) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof L0) {
                L0 l02 = (L0) list;
                int i5 = ((L0) list).f7019U + size;
                int length = l02.f7018T.length;
                if (i5 > length) {
                    if (length != 0) {
                        while (length < i5) {
                            length = Math.max(((length * 3) / 2) + 1, 10);
                        }
                        l02.f7018T = Arrays.copyOf(l02.f7018T, length);
                    } else {
                        l02.f7018T = new Object[Math.max(i5, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    AbstractC0843h0.b(list, size2);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i6 = 0; i6 < size3; i6++) {
            Object obj2 = list2.get(i6);
            if (obj2 == null) {
                AbstractC0843h0.b(list, size2);
                throw null;
            }
            list.add(obj2);
        }
    }

    public final byte[] a() {
        try {
            AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) this;
            int m6 = abstractC0863j0.m();
            byte[] bArr = new byte[m6];
            boolean z2 = AbstractC0773a0.f7233d;
            Y y6 = new Y(bArr, m6);
            abstractC0863j0.f(y6);
            if (y6.L() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (y6.L() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e6) {
            String name = getClass().getName();
            throw new RuntimeException(AbstractC1781v.f(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e6);
        }
    }

    public final void b(OutputStream outputStream) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) this;
        int m6 = abstractC0863j0.m();
        boolean z2 = AbstractC0773a0.f7233d;
        if (m6 > 4096) {
            m6 = 4096;
        }
        Z z6 = new Z(outputStream, m6);
        abstractC0863j0.f(z6);
        if (z6.f7222g > 0) {
            z6.P();
        }
    }

    public abstract int c(N0 n02);
}
