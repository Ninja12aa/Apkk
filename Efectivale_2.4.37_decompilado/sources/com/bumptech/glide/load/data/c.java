package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.OutputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: b, reason: collision with root package name */
    private final OutputStream f6019b;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f6020e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayPool f6021f;

    /* renamed from: g, reason: collision with root package name */
    private int f6022g;

    public c(OutputStream outputStream, ArrayPool arrayPool) {
        this(outputStream, arrayPool, 65536);
    }

    private void b() {
        int i6 = this.f6022g;
        if (i6 > 0) {
            this.f6019b.write(this.f6020e, 0, i6);
            this.f6022g = 0;
        }
    }

    private void c() {
        if (this.f6022g == this.f6020e.length) {
            b();
        }
    }

    private void j() {
        byte[] bArr = this.f6020e;
        if (bArr != null) {
            this.f6021f.put(bArr);
            this.f6020e = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f6019b.close();
            j();
        } catch (Throwable th) {
            this.f6019b.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        b();
        this.f6019b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i6) {
        byte[] bArr = this.f6020e;
        int i7 = this.f6022g;
        this.f6022g = i7 + 1;
        bArr[i7] = (byte) i6;
        c();
    }

    c(OutputStream outputStream, ArrayPool arrayPool, int i6) {
        this.f6019b = outputStream;
        this.f6021f = arrayPool;
        this.f6020e = (byte[]) arrayPool.d(i6, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) {
        int i8 = 0;
        do {
            int i9 = i7 - i8;
            int i10 = i6 + i8;
            int i11 = this.f6022g;
            if (i11 == 0 && i9 >= this.f6020e.length) {
                this.f6019b.write(bArr, i10, i9);
                return;
            }
            int min = Math.min(i9, this.f6020e.length - i11);
            System.arraycopy(bArr, i10, this.f6020e, this.f6022g, min);
            this.f6022g += min;
            i8 += min;
            c();
        } while (i8 < i7);
    }
}
