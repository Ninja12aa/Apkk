package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface P3 {
    static InterfaceC1858s4 e(P3 p10, C1926w4 c1926w4, P6 p11, ArrayList arrayList) {
        String str = c1926w4.f18440a;
        if (p10.f(str)) {
            InterfaceC1858s4 interfaceC1858s4B = p10.b(str);
            if (interfaceC1858s4B instanceof S2) {
                return ((S2) interfaceC1858s4B).a(p11, arrayList);
            }
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.l(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(B.l.k("Object has no function ", str));
        }
        C1828q7.a("hasOwnProperty", 1, arrayList);
        return p10.f(p11.f17634b.b(p11, (InterfaceC1858s4) arrayList.get(0)).zzc()) ? InterfaceC1858s4.f18332c3 : InterfaceC1858s4.f18333d3;
    }

    InterfaceC1858s4 b(String str);

    void c(String str, InterfaceC1858s4 interfaceC1858s4);

    boolean f(String str);
}
