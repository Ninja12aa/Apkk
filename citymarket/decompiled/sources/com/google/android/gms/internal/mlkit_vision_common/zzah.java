package com.google.android.gms.internal.mlkit_vision_common;

import java.io.OutputStream;

/* loaded from: classes.dex */
final class zzah extends OutputStream {
    private long zza = 0;

    zzah() {
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.zza++;
    }

    final long zza() {
        return this.zza;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.zza += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 < 0 || i10 > (length = bArr.length) || i11 < 0 || (i12 = i10 + i11) > length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.zza += i11;
    }
}
