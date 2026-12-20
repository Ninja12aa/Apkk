package p107gc;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: gc.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2744h1 extends E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f28245e = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28247d;

    public C2744h1(InputStream inputStream, int i10) {
        super(inputStream, i10);
        if (i10 < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.f28246c = i10;
        this.f28247d = i10;
        if (i10 == 0) {
            b();
        }
    }

    @Override // p107gc.E
    public final int a() {
        return this.f28247d;
    }

    public final byte[] c() throws EOFException {
        int i10 = this.f28247d;
        if (i10 == 0) {
            return f28245e;
        }
        byte[] bArr = new byte[i10];
        int iA = i10 - C2807s.a(this.f27683a, bArr);
        this.f28247d = iA;
        if (iA == 0) {
            b();
            return bArr;
        }
        throw new EOFException("DEF length " + this.f28246c + " object truncated by " + this.f28247d);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f28247d == 0) {
            return -1;
        }
        int i10 = this.f27683a.read();
        if (i10 >= 0) {
            int i11 = this.f28247d - 1;
            this.f28247d = i11;
            if (i11 == 0) {
                b();
            }
            return i10;
        }
        throw new EOFException("DEF length " + this.f28246c + " object truncated by " + this.f28247d);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f28247d;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this.f27683a.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.f28247d - i13;
            this.f28247d = i14;
            if (i14 == 0) {
                b();
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.f28246c + " object truncated by " + this.f28247d);
    }
}
