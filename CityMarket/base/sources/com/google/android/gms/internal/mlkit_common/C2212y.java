package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2212y extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19114a = 0;

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f19114a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f19114a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 < 0 || i10 > (length = bArr.length) || i11 < 0 || (i12 = i10 + i11) > length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f19114a += (long) i11;
    }
}
