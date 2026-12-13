package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0585a implements S {
    protected int memoizedHashCode;

    public abstract int b(d0 d0Var);

    public final String c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract AbstractC0605v d();

    public final byte[] e() {
        try {
            int b9 = ((AbstractC0607x) this).b(null);
            byte[] bArr = new byte[b9];
            C0596l c0596l = new C0596l(bArr, b9);
            f(c0596l);
            if (b9 - c0596l.f10894f == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            throw new RuntimeException(c("byte array"), e9);
        }
    }

    public abstract void f(C0596l c0596l);
}
