package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.util.ArrayList;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.measurement.w2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0985w2 {
    static A2 o(InterfaceC0985w2 interfaceC0985w2, D2 d22, G3 g32, ArrayList arrayList) {
        String str = d22.f6784S;
        if (interfaceC0985w2.i(str)) {
            A2 f6 = interfaceC0985w2.f(str);
            if (f6 instanceof O1) {
                return ((O1) f6).d(g32, arrayList);
            }
            throw new IllegalArgumentException(AbstractC0020i.i(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(AbstractC1781v.d("Object has no function ", str));
        }
        AbstractC0801c8.c("hasOwnProperty", 1, arrayList);
        return interfaceC0985w2.i(((G2) g32.f6848U).e(g32, (A2) arrayList.get(0)).zzc()) ? A2.f6733N : A2.f6734O;
    }

    A2 f(String str);

    boolean i(String str);

    void l(String str, A2 a22);
}
