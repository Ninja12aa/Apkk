package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1216a extends FilterInputStream {

    /* renamed from: S, reason: collision with root package name */
    public int f8322S;

    public C1216a(InputStream inputStream, int i5) {
        super(inputStream);
        this.f8322S = i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return Math.min(super.available(), this.f8322S);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f8322S <= 0) {
            return -1;
        }
        int read = super.read();
        if (read >= 0) {
            this.f8322S--;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        int skip = (int) super.skip(Math.min(j, this.f8322S));
        if (skip >= 0) {
            this.f8322S -= skip;
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int i7 = this.f8322S;
        if (i7 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i5, Math.min(i6, i7));
        if (read >= 0) {
            this.f8322S -= read;
        }
        return read;
    }
}
