package io.sentry.android.core;

import B.C0006d;
import java.io.BufferedInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1117h0 extends InputStream {

    /* renamed from: H, reason: collision with root package name */
    public final BufferedInputStream f9128H;

    /* renamed from: L, reason: collision with root package name */
    public long f9129L;

    public C1117h0(BufferedInputStream bufferedInputStream, int i6) {
        this.f9128H = bufferedInputStream;
        this.f9129L = i6;
    }

    @Override // java.io.InputStream
    public final int available() {
        return Math.min(this.f9128H.available(), (int) this.f9129L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0006d.k(this.f9128H, this.f9129L);
        this.f9129L = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f9129L <= 0) {
            return -1;
        }
        int read = this.f9128H.read();
        if (read != -1) {
            this.f9129L--;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        long skip = this.f9128H.skip(Math.min(j, this.f9129L));
        this.f9129L -= skip;
        return skip;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        long j = this.f9129L;
        if (j <= 0) {
            return -1;
        }
        int read = this.f9128H.read(bArr, i6, Math.min(i7, (int) j));
        if (read > 0) {
            this.f9129L -= read;
        }
        return read;
    }
}
