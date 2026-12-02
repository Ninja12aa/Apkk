package com.google.firebase.crashlytics.internal.log;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class QueueFile implements Closeable {

    /* renamed from: j, reason: collision with root package name */
    private static final Logger f10538j = Logger.getLogger(QueueFile.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private final RandomAccessFile f10539b;

    /* renamed from: e, reason: collision with root package name */
    int f10540e;

    /* renamed from: f, reason: collision with root package name */
    private int f10541f;

    /* renamed from: g, reason: collision with root package name */
    private b f10542g;

    /* renamed from: h, reason: collision with root package name */
    private b f10543h;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f10544i = new byte[16];

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ElementReader {
        void a(InputStream inputStream, int i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ElementReader {

        /* renamed from: a, reason: collision with root package name */
        boolean f10545a = true;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f10546b;

        a(StringBuilder sb) {
            this.f10546b = sb;
        }

        @Override // com.google.firebase.crashlytics.internal.log.QueueFile.ElementReader
        public void a(InputStream inputStream, int i6) {
            if (this.f10545a) {
                this.f10545a = false;
            } else {
                this.f10546b.append(", ");
            }
            this.f10546b.append(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: c, reason: collision with root package name */
        static final b f10548c = new b(0, 0);

        /* renamed from: a, reason: collision with root package name */
        final int f10549a;

        /* renamed from: b, reason: collision with root package name */
        final int f10550b;

        b(int i6, int i7) {
            this.f10549a = i6;
            this.f10550b = i7;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f10549a + ", length = " + this.f10550b + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class c extends InputStream {

        /* renamed from: b, reason: collision with root package name */
        private int f10551b;

        /* renamed from: e, reason: collision with root package name */
        private int f10552e;

        /* synthetic */ c(QueueFile queueFile, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            QueueFile.d0(bArr, "buffer");
            if ((i6 | i7) >= 0 && i7 <= bArr.length - i6) {
                int i8 = this.f10552e;
                if (i8 <= 0) {
                    return -1;
                }
                if (i7 > i8) {
                    i7 = i8;
                }
                QueueFile.this.x0(this.f10551b, bArr, i6, i7);
                this.f10551b = QueueFile.this.B0(this.f10551b + i7);
                this.f10552e -= i7;
                return i7;
            }
            throw new ArrayIndexOutOfBoundsException();
        }

        private c(b bVar) {
            this.f10551b = QueueFile.this.B0(bVar.f10549a + 4);
            this.f10552e = bVar.f10550b;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f10552e == 0) {
                return -1;
            }
            QueueFile.this.f10539b.seek(this.f10551b);
            int read = QueueFile.this.f10539b.read();
            this.f10551b = QueueFile.this.B0(this.f10551b + 1);
            this.f10552e--;
            return read;
        }
    }

    public QueueFile(File file) {
        if (!file.exists()) {
            W(file);
        }
        this.f10539b = f0(file);
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int B0(int i6) {
        int i7 = this.f10540e;
        if (i6 < i7) {
            return i6;
        }
        return (i6 + 16) - i7;
    }

    private void C0(int i6, int i7, int i8, int i9) {
        E0(this.f10544i, i6, i7, i8, i9);
        this.f10539b.seek(0L);
        this.f10539b.write(this.f10544i);
    }

    private static void D0(byte[] bArr, int i6, int i7) {
        bArr[i6] = (byte) (i7 >> 24);
        bArr[i6 + 1] = (byte) (i7 >> 16);
        bArr[i6 + 2] = (byte) (i7 >> 8);
        bArr[i6 + 3] = (byte) i7;
    }

    private static void E0(byte[] bArr, int... iArr) {
        int i6 = 0;
        for (int i7 : iArr) {
            D0(bArr, i6, i7);
            i6 += 4;
        }
    }

    private void S(int i6) {
        int i7 = i6 + 4;
        int v02 = v0();
        if (v02 >= i7) {
            return;
        }
        int i8 = this.f10540e;
        do {
            v02 += i8;
            i8 <<= 1;
        } while (v02 < i7);
        z0(i8);
        b bVar = this.f10543h;
        int B0 = B0(bVar.f10549a + 4 + bVar.f10550b);
        if (B0 < this.f10542g.f10549a) {
            FileChannel channel = this.f10539b.getChannel();
            channel.position(this.f10540e);
            long j6 = B0 - 4;
            if (channel.transferTo(16L, j6, channel) != j6) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i9 = this.f10543h.f10549a;
        int i10 = this.f10542g.f10549a;
        if (i9 < i10) {
            int i11 = (this.f10540e + i9) - 16;
            C0(i8, this.f10541f, i10, i11);
            this.f10543h = new b(i11, this.f10543h.f10550b);
        } else {
            C0(i8, this.f10541f, i10, i9);
        }
        this.f10540e = i8;
    }

    private static void W(File file) {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile f02 = f0(file2);
        try {
            f02.setLength(4096L);
            f02.seek(0L);
            byte[] bArr = new byte[16];
            E0(bArr, 4096, 0, 0, 0);
            f02.write(bArr);
            f02.close();
            if (file2.renameTo(file)) {
            } else {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            f02.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object d0(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile f0(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private b m0(int i6) {
        if (i6 == 0) {
            return b.f10548c;
        }
        this.f10539b.seek(i6);
        return new b(i6, this.f10539b.readInt());
    }

    private void t0() {
        this.f10539b.seek(0L);
        this.f10539b.readFully(this.f10544i);
        int u02 = u0(this.f10544i, 0);
        this.f10540e = u02;
        if (u02 <= this.f10539b.length()) {
            this.f10541f = u0(this.f10544i, 4);
            int u03 = u0(this.f10544i, 8);
            int u04 = u0(this.f10544i, 12);
            this.f10542g = m0(u03);
            this.f10543h = m0(u04);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f10540e + ", Actual length: " + this.f10539b.length());
    }

    private static int u0(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    private int v0() {
        return this.f10540e - A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(int i6, byte[] bArr, int i7, int i8) {
        int B0 = B0(i6);
        int i9 = B0 + i8;
        int i10 = this.f10540e;
        if (i9 <= i10) {
            this.f10539b.seek(B0);
            this.f10539b.readFully(bArr, i7, i8);
            return;
        }
        int i11 = i10 - B0;
        this.f10539b.seek(B0);
        this.f10539b.readFully(bArr, i7, i11);
        this.f10539b.seek(16L);
        this.f10539b.readFully(bArr, i7 + i11, i8 - i11);
    }

    private void y0(int i6, byte[] bArr, int i7, int i8) {
        int B0 = B0(i6);
        int i9 = B0 + i8;
        int i10 = this.f10540e;
        if (i9 <= i10) {
            this.f10539b.seek(B0);
            this.f10539b.write(bArr, i7, i8);
            return;
        }
        int i11 = i10 - B0;
        this.f10539b.seek(B0);
        this.f10539b.write(bArr, i7, i11);
        this.f10539b.seek(16L);
        this.f10539b.write(bArr, i7 + i11, i8 - i11);
    }

    private void z0(int i6) {
        this.f10539b.setLength(i6);
        this.f10539b.getChannel().force(true);
    }

    public int A0() {
        if (this.f10541f == 0) {
            return 16;
        }
        b bVar = this.f10543h;
        int i6 = bVar.f10549a;
        int i7 = this.f10542g.f10549a;
        if (i6 >= i7) {
            return (i6 - i7) + 4 + bVar.f10550b + 16;
        }
        return (((i6 + 4) + bVar.f10550b) + this.f10540e) - i7;
    }

    public synchronized void B(byte[] bArr, int i6, int i7) {
        int B0;
        int i8;
        try {
            d0(bArr, "buffer");
            if ((i6 | i7) >= 0 && i7 <= bArr.length - i6) {
                S(i7);
                boolean b02 = b0();
                if (b02) {
                    B0 = 16;
                } else {
                    b bVar = this.f10543h;
                    B0 = B0(bVar.f10549a + 4 + bVar.f10550b);
                }
                b bVar2 = new b(B0, i7);
                D0(this.f10544i, 0, i7);
                y0(bVar2.f10549a, this.f10544i, 0, 4);
                y0(bVar2.f10549a + 4, bArr, i6, i7);
                if (b02) {
                    i8 = bVar2.f10549a;
                } else {
                    i8 = this.f10542g.f10549a;
                }
                C0(this.f10540e, this.f10541f + 1, i8, bVar2.f10549a);
                this.f10543h = bVar2;
                this.f10541f++;
                if (b02) {
                    this.f10542g = bVar2;
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void R() {
        try {
            C0(4096, 0, 0, 0);
            this.f10541f = 0;
            b bVar = b.f10548c;
            this.f10542g = bVar;
            this.f10543h = bVar;
            if (this.f10540e > 4096) {
                z0(4096);
            }
            this.f10540e = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void T(ElementReader elementReader) {
        int i6 = this.f10542g.f10549a;
        for (int i7 = 0; i7 < this.f10541f; i7++) {
            b m02 = m0(i6);
            elementReader.a(new c(this, m02, null), m02.f10550b);
            i6 = B0(m02.f10549a + 4 + m02.f10550b);
        }
    }

    public synchronized boolean b0() {
        boolean z6;
        if (this.f10541f == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        return z6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f10539b.close();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f10540e);
        sb.append(", size=");
        sb.append(this.f10541f);
        sb.append(", first=");
        sb.append(this.f10542g);
        sb.append(", last=");
        sb.append(this.f10543h);
        sb.append(", element lengths=[");
        try {
            T(new a(sb));
        } catch (IOException e6) {
            f10538j.log(Level.WARNING, "read error", (Throwable) e6);
        }
        sb.append("]]");
        return sb.toString();
    }

    public synchronized void w0() {
        try {
            if (!b0()) {
                if (this.f10541f == 1) {
                    R();
                } else {
                    b bVar = this.f10542g;
                    int B0 = B0(bVar.f10549a + 4 + bVar.f10550b);
                    x0(B0, this.f10544i, 0, 4);
                    int u02 = u0(this.f10544i, 0);
                    C0(this.f10540e, this.f10541f - 1, B0, this.f10543h.f10549a);
                    this.f10541f--;
                    this.f10542g = new b(B0, u02);
                }
            } else {
                throw new NoSuchElementException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void y(byte[] bArr) {
        B(bArr, 0, bArr.length);
    }
}
