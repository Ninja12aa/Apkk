package com.google.android.gms.internal.measurement;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S0 f17703b = new S0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17704a = 0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f17704a;
        if (i10 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.f17704a = i10 - 1;
    }
}
