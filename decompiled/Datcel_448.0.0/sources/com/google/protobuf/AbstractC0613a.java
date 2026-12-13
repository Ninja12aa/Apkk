package com.google.protobuf;

import java.io.IOException;

/* renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0613a {
    protected int memoizedHashCode;

    public abstract int a(InterfaceC0622e0 interfaceC0622e0);

    public final byte[] b() {
        try {
            int a2 = ((AbstractC0639w) this).a(null);
            byte[] bArr = new byte[a2];
            C0627j c0627j = new C0627j(bArr, a2);
            c(c0627j);
            if (a2 - c0627j.f11367f == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e9);
        }
    }

    public abstract void c(C0627j c0627j);
}
