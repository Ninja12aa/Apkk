package io.sentry.cache.tape;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements Closeable, Iterable {

    /* renamed from: e0, reason: collision with root package name */
    public static final byte[] f9835e0 = new byte[RecognitionOptions.AZTEC];

    /* renamed from: H, reason: collision with root package name */
    public RandomAccessFile f9836H;

    /* renamed from: L, reason: collision with root package name */
    public final File f9837L;

    /* renamed from: M, reason: collision with root package name */
    public long f9838M;

    /* renamed from: Q, reason: collision with root package name */
    public int f9839Q;

    /* renamed from: X, reason: collision with root package name */
    public f f9840X;

    /* renamed from: Y, reason: collision with root package name */
    public f f9841Y;

    /* renamed from: Z, reason: collision with root package name */
    public final byte[] f9842Z = new byte[32];

    /* renamed from: a0, reason: collision with root package name */
    public int f9843a0 = 0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f9844b0;

    /* renamed from: c0, reason: collision with root package name */
    public final boolean f9845c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f9846d0;

    public h(File file, RandomAccessFile randomAccessFile, int i6, boolean z3) {
        this.f9837L = file;
        this.f9836H = randomAccessFile;
        this.f9844b0 = i6;
        this.f9845c0 = z3;
        R();
    }

    public static RandomAccessFile P(File file, boolean z3) {
        String str = "rwd";
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(-2147483647);
                randomAccessFile.writeLong(4096L);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        if (!z3) {
            str = "rw";
        }
        return new RandomAccessFile(file, str);
    }

    public static int S(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    public static long T(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 56) + ((bArr[i6 + 1] & 255) << 48) + ((bArr[i6 + 2] & 255) << 40) + ((bArr[i6 + 3] & 255) << 32) + ((bArr[i6 + 4] & 255) << 24) + ((bArr[i6 + 5] & 255) << 16) + ((bArr[i6 + 6] & 255) << 8) + (bArr[i6 + 7] & 255);
    }

    public static void a0(byte[] bArr, int i6, int i7) {
        bArr[i6] = (byte) (i7 >> 24);
        bArr[i6 + 1] = (byte) (i7 >> 16);
        bArr[i6 + 2] = (byte) (i7 >> 8);
        bArr[i6 + 3] = (byte) i7;
    }

    public static void b0(int i6, long j, byte[] bArr) {
        bArr[i6] = (byte) (j >> 56);
        bArr[i6 + 1] = (byte) (j >> 48);
        bArr[i6 + 2] = (byte) (j >> 40);
        bArr[i6 + 3] = (byte) (j >> 32);
        bArr[i6 + 4] = (byte) (j >> 24);
        bArr[i6 + 5] = (byte) (j >> 16);
        bArr[i6 + 6] = (byte) (j >> 8);
        bArr[i6 + 7] = (byte) j;
    }

    public final f Q(long j) {
        if (j != 0) {
            byte[] bArr = this.f9842Z;
            if (W(4, j, bArr)) {
                return new f(j, S(bArr, 0));
            }
        }
        return f.f9828c;
    }

    public final void R() {
        this.f9836H.seek(0L);
        RandomAccessFile randomAccessFile = this.f9836H;
        byte[] bArr = this.f9842Z;
        randomAccessFile.readFully(bArr);
        this.f9838M = T(bArr, 4);
        this.f9839Q = S(bArr, 12);
        long T6 = T(bArr, 16);
        long T7 = T(bArr, 24);
        if (this.f9838M <= this.f9836H.length()) {
            if (this.f9838M > 32) {
                this.f9840X = Q(T6);
                this.f9841Y = Q(T7);
                return;
            } else {
                throw new IOException("File is corrupt; length stored in header (" + this.f9838M + ") is invalid.");
            }
        }
        throw new IOException("File is truncated. Expected length: " + this.f9838M + ", Actual length: " + this.f9836H.length());
    }

    public final void U(int i6) {
        if (i6 >= 0) {
            if (i6 != 0) {
                int i7 = this.f9839Q;
                if (i6 == i7) {
                    clear();
                    return;
                }
                if (i7 != 0) {
                    if (i6 <= i7) {
                        f fVar = this.f9840X;
                        long j = fVar.f9829a;
                        int i8 = fVar.f9830b;
                        long j6 = j;
                        long j7 = 0;
                        for (int i9 = 0; i9 < i6; i9++) {
                            j7 += i8 + 4;
                            j6 = Y(j6 + 4 + i8);
                            byte[] bArr = this.f9842Z;
                            if (W(4, j6, bArr)) {
                                i8 = S(bArr, 0);
                            } else {
                                return;
                            }
                        }
                        Z(this.f9838M, this.f9839Q - i6, j6, this.f9841Y.f9829a);
                        this.f9839Q -= i6;
                        this.f9843a0++;
                        this.f9840X = new f(j6, i8);
                        while (j7 > 0) {
                            int min = (int) Math.min(j7, RecognitionOptions.AZTEC);
                            X(min, j, f9835e0);
                            long j8 = min;
                            j7 -= j8;
                            j += j8;
                        }
                        return;
                    }
                    throw new IllegalArgumentException(AbstractC0025m0.n(AbstractC0025m0.p("Cannot remove more elements (", i6, ") than present in queue ("), this.f9839Q, ")."));
                }
                throw new NoSuchElementException();
            }
            return;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Cannot remove negative (", i6, ") number of elements."));
    }

    public final void V() {
        this.f9836H.close();
        File file = this.f9837L;
        file.delete();
        this.f9836H = P(file, this.f9845c0);
        R();
    }

    public final boolean W(int i6, long j, byte[] bArr) {
        try {
            long Y6 = Y(j);
            long j6 = i6 + Y6;
            long j7 = this.f9838M;
            if (j6 <= j7) {
                this.f9836H.seek(Y6);
                this.f9836H.readFully(bArr, 0, i6);
                return true;
            }
            int i7 = (int) (j7 - Y6);
            this.f9836H.seek(Y6);
            this.f9836H.readFully(bArr, 0, i7);
            this.f9836H.seek(32L);
            this.f9836H.readFully(bArr, i7, i6 - i7);
            return true;
        } catch (EOFException unused) {
            V();
            return false;
        } catch (IOException e5) {
            throw e5;
        } catch (Throwable unused2) {
            V();
            return false;
        }
    }

    public final void X(int i6, long j, byte[] bArr) {
        long Y6 = Y(j);
        long j6 = i6 + Y6;
        long j7 = this.f9838M;
        if (j6 <= j7) {
            this.f9836H.seek(Y6);
            this.f9836H.write(bArr, 0, i6);
            return;
        }
        int i7 = (int) (j7 - Y6);
        this.f9836H.seek(Y6);
        this.f9836H.write(bArr, 0, i7);
        this.f9836H.seek(32L);
        this.f9836H.write(bArr, i7, i6 - i7);
    }

    public final long Y(long j) {
        long j6 = this.f9838M;
        if (j < j6) {
            return j;
        }
        return (j + 32) - j6;
    }

    public final void Z(long j, int i6, long j6, long j7) {
        this.f9836H.seek(0L);
        byte[] bArr = this.f9842Z;
        a0(bArr, 0, -2147483647);
        b0(4, j, bArr);
        a0(bArr, 12, i6);
        b0(16, j6, bArr);
        b0(24, j7, bArr);
        this.f9836H.write(bArr, 0, 32);
    }

    public final void clear() {
        if (!this.f9846d0) {
            Z(4096L, 0, 0L, 0L);
            this.f9836H.seek(32L);
            this.f9836H.write(f9835e0, 0, 4064);
            this.f9839Q = 0;
            f fVar = f.f9828c;
            this.f9840X = fVar;
            this.f9841Y = fVar;
            if (this.f9838M > 4096) {
                this.f9836H.setLength(4096L);
                this.f9836H.getChannel().force(true);
            }
            this.f9838M = 4096L;
            this.f9843a0++;
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9846d0 = true;
        this.f9836H.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this);
    }

    public final String toString() {
        return "QueueFile{file=" + this.f9837L + ", zero=true, length=" + this.f9838M + ", size=" + this.f9839Q + ", first=" + this.f9840X + ", last=" + this.f9841Y + '}';
    }
}
