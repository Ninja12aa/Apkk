package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
final class j extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f25884a;

    /* renamed from: b, reason: collision with root package name */
    private long f25885b;

    /* renamed from: c, reason: collision with root package name */
    private long f25886c;

    /* renamed from: d, reason: collision with root package name */
    private long f25887d;

    /* renamed from: e, reason: collision with root package name */
    private long f25888e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f25889f;

    /* renamed from: g, reason: collision with root package name */
    private int f25890g;

    j(InputStream inputStream) {
        this(inputStream, 4096);
    }

    private void d(long j10) {
        try {
            long j11 = this.f25886c;
            long j12 = this.f25885b;
            if (j11 >= j12 || j12 > this.f25887d) {
                this.f25886c = j12;
                this.f25884a.mark((int) (j10 - j12));
            } else {
                this.f25884a.reset();
                this.f25884a.mark((int) (j10 - this.f25886c));
                e(this.f25886c, this.f25885b);
            }
            this.f25887d = j10;
        } catch (IOException e10) {
            throw new IllegalStateException("Unable to mark: " + e10);
        }
    }

    private void e(long j10, long j11) {
        while (j10 < j11) {
            long skip = this.f25884a.skip(j11 - j10);
            if (skip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    skip = 1;
                }
            }
            j10 += skip;
        }
    }

    public void a(boolean z10) {
        this.f25889f = z10;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f25884a.available();
    }

    public void b(long j10) {
        if (this.f25885b > this.f25887d || j10 < this.f25886c) {
            throw new IOException("Cannot reset");
        }
        this.f25884a.reset();
        e(this.f25886c, j10);
        this.f25885b = j10;
    }

    public long c(int i10) {
        long j10 = this.f25885b + i10;
        if (this.f25887d < j10) {
            d(j10);
        }
        return this.f25885b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25884a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f25888e = c(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f25884a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        if (!this.f25889f) {
            long j10 = this.f25885b + 1;
            long j11 = this.f25887d;
            if (j10 > j11) {
                d(j11 + this.f25890g);
            }
        }
        int read = this.f25884a.read();
        if (read != -1) {
            this.f25885b++;
        }
        return read;
    }

    @Override // java.io.InputStream
    public void reset() {
        b(this.f25888e);
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        if (!this.f25889f) {
            long j11 = this.f25885b;
            if (j11 + j10 > this.f25887d) {
                d(j11 + j10 + this.f25890g);
            }
        }
        long skip = this.f25884a.skip(j10);
        this.f25885b += skip;
        return skip;
    }

    j(InputStream inputStream, int i10) {
        this(inputStream, i10, 1024);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        if (!this.f25889f) {
            long j10 = this.f25885b;
            if (bArr.length + j10 > this.f25887d) {
                d(j10 + bArr.length + this.f25890g);
            }
        }
        int read = this.f25884a.read(bArr);
        if (read != -1) {
            this.f25885b += read;
        }
        return read;
    }

    private j(InputStream inputStream, int i10, int i11) {
        this.f25888e = -1L;
        this.f25889f = true;
        this.f25890g = -1;
        this.f25884a = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i10);
        this.f25890g = i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (!this.f25889f) {
            long j10 = this.f25885b;
            long j11 = i11;
            if (j10 + j11 > this.f25887d) {
                d(j10 + j11 + this.f25890g);
            }
        }
        int read = this.f25884a.read(bArr, i10, i11);
        if (read != -1) {
            this.f25885b += read;
        }
        return read;
    }
}
