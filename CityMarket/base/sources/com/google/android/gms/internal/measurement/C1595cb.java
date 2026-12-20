package com.google.android.gms.internal.measurement;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.cb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1595cb extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1805p1 f17942a;

    public C1595cb(C1612db c1612db, AbstractC1805p1 abstractC1805p1) {
        this.f17942a = abstractC1805p1;
        Objects.requireNonNull(c1612db);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (this.f17942a.f(0, 1, bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        return this.f17942a.f(i10, i11, bArr);
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        int i10 = j10 > 2147483647L ? Integer.MAX_VALUE : (int) j10;
        this.f17942a.g(i10);
        return i10;
    }
}
