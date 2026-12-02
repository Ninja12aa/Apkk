package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class k0 {
    public abstract l0 a(Object obj);

    public final boolean b(Object obj, C0883k c0883k) {
        int i6 = c0883k.f7039b;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4) {
                            return false;
                        }
                        if (i8 == 5) {
                            c0883k.v(5);
                            ((l0) obj).d((i7 << 3) | 5, Integer.valueOf(c0883k.f7038a.r()));
                            return true;
                        }
                        throw G.c();
                    }
                    l0 c6 = l0.c();
                    int i9 = i7 << 3;
                    int i10 = i9 | 4;
                    while (c0883k.a() != Integer.MAX_VALUE && b(c6, c0883k)) {
                    }
                    if (i10 == c0883k.f7039b) {
                        c6.f7053e = false;
                        ((l0) obj).d(i9 | 3, c6);
                        return true;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                ((l0) obj).d((i7 << 3) | 2, c0883k.e());
                return true;
            }
            c0883k.v(1);
            ((l0) obj).d((i7 << 3) | 1, Long.valueOf(c0883k.f7038a.s()));
            return true;
        }
        c0883k.v(0);
        ((l0) obj).d(i7 << 3, Long.valueOf(c0883k.f7038a.v()));
        return true;
    }
}
