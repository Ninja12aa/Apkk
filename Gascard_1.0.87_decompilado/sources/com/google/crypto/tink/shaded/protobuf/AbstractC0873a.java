package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0873a implements V {
    protected int memoizedHashCode;

    public abstract int b(h0 h0Var);

    public final String c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract AbstractC0895x d();

    public final byte[] e() {
        try {
            int b6 = ((A) this).b(null);
            byte[] bArr = new byte[b6];
            C0884l c0884l = new C0884l(bArr, b6);
            f(c0884l);
            if (b6 - c0884l.f7047d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e5) {
            throw new RuntimeException(c("byte array"), e5);
        }
    }

    public abstract void f(C0884l c0884l);
}
