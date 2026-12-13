package com.google.firebase.storage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class w extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public y f11076a;

    /* renamed from: b, reason: collision with root package name */
    public InputStream f11077b;

    /* renamed from: c, reason: collision with root package name */
    public v f11078c;

    /* renamed from: d, reason: collision with root package name */
    public IOException f11079d;

    /* renamed from: e, reason: collision with root package name */
    public long f11080e;

    /* renamed from: f, reason: collision with root package name */
    public long f11081f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11082t;

    public final void a() {
        y yVar = this.f11076a;
        if (yVar != null && yVar.f11069h == 32) {
            throw new C0610a("The operation was canceled.");
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        while (b()) {
            try {
                return this.f11077b.available();
            } catch (IOException e9) {
                this.f11079d = e9;
            }
        }
        throw this.f11079d;
    }

    public final boolean b() {
        a();
        if (this.f11079d != null) {
            try {
                InputStream inputStream = this.f11077b;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException unused) {
            }
            this.f11077b = null;
            if (this.f11081f == this.f11080e) {
                Log.i("StreamDownloadTask", "Encountered exception during stream operation. Aborting.", this.f11079d);
                return false;
            }
            Log.i("StreamDownloadTask", "Encountered exception during stream operation. Retrying at " + this.f11080e, this.f11079d);
            this.f11081f = this.f11080e;
            this.f11079d = null;
        }
        if (this.f11082t) {
            throw new IOException("Can't perform operation on closed stream");
        }
        if (this.f11077b != null) {
            return true;
        }
        try {
            this.f11077b = (InputStream) this.f11078c.call();
            return true;
        } catch (Exception e9) {
            if (e9 instanceof IOException) {
                throw ((IOException) e9);
            }
            throw new IOException("Unable to open stream", e9);
        }
    }

    public final void c(long j9) {
        y yVar = this.f11076a;
        if (yVar != null) {
            long j10 = yVar.f11086q + j9;
            yVar.f11086q = j10;
            if (yVar.f11087r + 262144 <= j10) {
                if (yVar.f11069h == 4) {
                    yVar.o(4, false);
                } else {
                    yVar.f11087r = yVar.f11086q;
                }
            }
        }
        this.f11080e += j9;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        N5.a aVar;
        InputStream inputStream = this.f11077b;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f11082t = true;
        y yVar = this.f11076a;
        if (yVar != null && (aVar = yVar.f11089t) != null) {
            aVar.o();
            yVar.f11089t = null;
        }
        a();
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public final int read() {
        while (b()) {
            try {
                int read = this.f11077b.read();
                if (read != -1) {
                    c(1L);
                }
                return read;
            } catch (IOException e9) {
                this.f11079d = e9;
            }
        }
        throw this.f11079d;
    }

    @Override // java.io.InputStream
    public final long skip(long j9) {
        long j10 = 0;
        while (b()) {
            while (j9 > 262144) {
                try {
                    long skip = this.f11077b.skip(262144L);
                    if (skip < 0) {
                        if (j10 == 0) {
                            return -1L;
                        }
                        return j10;
                    }
                    j10 += skip;
                    j9 -= skip;
                    c(skip);
                    a();
                } catch (IOException e9) {
                    this.f11079d = e9;
                }
            }
            if (j9 > 0) {
                long skip2 = this.f11077b.skip(j9);
                if (skip2 < 0) {
                    if (j10 == 0) {
                        return -1L;
                    }
                    return j10;
                }
                j10 += skip2;
                j9 -= skip2;
                c(skip2);
            }
            if (j9 == 0) {
                return j10;
            }
        }
        throw this.f11079d;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        int i11 = 0;
        while (b()) {
            while (i10 > 262144) {
                try {
                    int read = this.f11077b.read(bArr, i9, 262144);
                    if (read == -1) {
                        if (i11 == 0) {
                            return -1;
                        }
                        return i11;
                    }
                    i11 += read;
                    i9 += read;
                    i10 -= read;
                    c(read);
                    a();
                } catch (IOException e9) {
                    this.f11079d = e9;
                }
            }
            if (i10 > 0) {
                int read2 = this.f11077b.read(bArr, i9, i10);
                if (read2 == -1) {
                    if (i11 == 0) {
                        return -1;
                    }
                    return i11;
                }
                i9 += read2;
                i11 += read2;
                i10 -= read2;
                c(read2);
            }
            if (i10 == 0) {
                return i11;
            }
        }
        throw this.f11079d;
    }
}
