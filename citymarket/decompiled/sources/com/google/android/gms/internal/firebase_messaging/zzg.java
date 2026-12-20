package com.google.android.gms.internal.firebase_messaging;

import java.io.OutputStream;

/* loaded from: classes.dex */
final class zzg extends OutputStream {
    zzg() {
    }

    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        zze.zza(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        zze.zza(bArr);
    }
}
