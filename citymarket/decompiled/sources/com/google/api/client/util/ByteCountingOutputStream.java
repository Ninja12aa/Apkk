package com.google.api.client.util;

import java.io.OutputStream;

/* loaded from: classes2.dex */
final class ByteCountingOutputStream extends OutputStream {
    long count;

    ByteCountingOutputStream() {
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.count++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.count += i11;
    }
}
