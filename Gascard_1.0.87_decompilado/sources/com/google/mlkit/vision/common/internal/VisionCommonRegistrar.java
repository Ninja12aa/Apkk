package com.google.mlkit.vision.common.internal;

import B.AbstractC0025m0;
import M4.i;
import P2.S4;
import P2.U4;
import P2.W4;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import w3.C1870a;
import w3.h;
import w4.AbstractC1874d;
import w4.C1875e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        i a6 = C1870a.a(C1875e.class);
        a6.d(new h(2, 0, AbstractC1874d.class));
        a6.f2149f = C1875e.f13995L;
        Object[] objArr = {a6.e()};
        for (int i6 = 0; i6 < 1; i6++) {
            S4 s42 = U4.f3487L;
            if (objArr[i6] == null) {
                throw new NullPointerException(AbstractC0025m0.i(i6, "at index "));
            }
        }
        S4 s43 = U4.f3487L;
        return new W4(1, objArr);
    }
}
