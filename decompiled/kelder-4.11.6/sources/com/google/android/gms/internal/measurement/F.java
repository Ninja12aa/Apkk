package com.google.android.gms.internal.measurement;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class F implements Closeable {

    /* renamed from: T, reason: collision with root package name */
    public static final F.h f6811T = new F.h(6);

    /* renamed from: S, reason: collision with root package name */
    public int f6812S;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i5 = this.f6812S;
        if (i5 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.f6812S = i5 - 1;
    }
}
