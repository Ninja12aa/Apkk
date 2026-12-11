package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import B.AbstractC0020i;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1032b5 {
    protected int zba;

    public abstract int a(X5 x52);

    public final byte[] b() {
        try {
            AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) this;
            int j = abstractC1208y5.j();
            byte[] bArr = new byte[j];
            C1104k5 c1104k5 = new C1104k5(bArr, j);
            abstractC1208y5.h(c1104k5);
            if (j - c1104k5.f7900d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e6) {
            throw new RuntimeException(AbstractC0020i.j("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e6);
        }
    }
}
