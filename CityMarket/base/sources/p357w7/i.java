package p357w7;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p183l7.h;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f36830g = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f36831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f36834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f36835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36836f;

    /* JADX INFO: compiled from: QueueFile.java */
    public class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f36837a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ StringBuilder f36838b;

        public a(i iVar, StringBuilder sb2) {
            this.f36838b = sb2;
        }

        @Override // w7.i.d
        public final void a(c cVar, int i10) {
            boolean z10 = this.f36837a;
            StringBuilder sb2 = this.f36838b;
            if (z10) {
                this.f36837a = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(i10);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f36839c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36841b;

        public b(int i10, int i11) {
            this.f36840a = i10;
            this.f36841b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass().getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f36840a);
            sb2.append(", length = ");
            return h.g(sb2, this.f36841b, "]");
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public final class c extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36843b;

        private c(b bVar) {
            int i10 = bVar.f36840a + 4;
            Logger logger = i.f36830g;
            this.f36842a = i.this.u(i10);
            this.f36843b = bVar.f36841b;
        }

        public /* synthetic */ c(i iVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            if (this.f36843b == 0) {
                return -1;
            }
            i iVar = i.this;
            iVar.f36831a.seek(this.f36842a);
            int i10 = iVar.f36831a.read();
            this.f36842a = iVar.u(this.f36842a + 1);
            this.f36843b--;
            return i10;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            Logger logger = i.f36830g;
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f36843b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            int i13 = this.f36842a;
            i iVar = i.this;
            iVar.n(i13, bArr, i10, i11);
            this.f36842a = iVar.u(this.f36842a + i11);
            this.f36843b -= i11;
            return i11;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(c cVar, int i10);
    }

    public i(File file) throws IOException {
        this.f36836f = new byte[16];
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i10 = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    D(i10, iArr[i11], bArr);
                    i10 += 4;
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        this.f36831a = new RandomAccessFile(file, "rwd");
        k();
    }

    public i(RandomAccessFile randomAccessFile) throws IOException {
        this.f36836f = new byte[16];
        this.f36831a = randomAccessFile;
        k();
    }

    public static void D(int i10, int i11, byte[] bArr) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static int l(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public final void a(byte[] bArr) {
        int iU;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                try {
                    if (length <= bArr.length) {
                        b(length);
                        boolean zE = e();
                        if (zE) {
                            iU = 16;
                        } else {
                            b bVar = this.f36835e;
                            iU = u(bVar.f36840a + 4 + bVar.f36841b);
                        }
                        b bVar2 = new b(iU, length);
                        D(0, length, this.f36836f);
                        o(bVar2.f36840a, 4, this.f36836f);
                        o(bVar2.f36840a + 4, length, bArr);
                        w(this.f36832b, this.f36833c + 1, zE ? bVar2.f36840a : this.f36834d.f36840a, bVar2.f36840a);
                        this.f36835e = bVar2;
                        this.f36833c++;
                        if (zE) {
                            this.f36834d = bVar2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i10) throws IOException {
        int i11 = i10 + 4;
        int iR = this.f36832b - r();
        if (iR >= i11) {
            return;
        }
        int i12 = this.f36832b;
        do {
            iR += i12;
            i12 <<= 1;
        } while (iR < i11);
        RandomAccessFile randomAccessFile = this.f36831a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        b bVar = this.f36835e;
        int iU = u(bVar.f36840a + 4 + bVar.f36841b);
        if (iU < this.f36834d.f36840a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f36832b);
            long j10 = iU - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f36835e.f36840a;
        int i14 = this.f36834d.f36840a;
        if (i13 < i14) {
            int i15 = (this.f36832b + i13) - 16;
            w(i12, this.f36833c, i14, i15);
            this.f36835e = new b(i15, this.f36835e.f36841b);
        } else {
            w(i12, this.f36833c, i14, i13);
        }
        this.f36832b = i12;
    }

    public final synchronized void c(d dVar) {
        int iU = this.f36834d.f36840a;
        for (int i10 = 0; i10 < this.f36833c; i10++) {
            b bVarJ = j(iU);
            dVar.a(new c(this, bVarJ, null), bVarJ.f36841b);
            iU = u(bVarJ.f36840a + 4 + bVarJ.f36841b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f36831a.close();
    }

    public final synchronized boolean e() {
        return this.f36833c == 0;
    }

    public final b j(int i10) throws IOException {
        if (i10 == 0) {
            return b.f36839c;
        }
        RandomAccessFile randomAccessFile = this.f36831a;
        randomAccessFile.seek(i10);
        return new b(i10, randomAccessFile.readInt());
    }

    public final void k() throws IOException {
        RandomAccessFile randomAccessFile = this.f36831a;
        randomAccessFile.seek(0L);
        byte[] bArr = this.f36836f;
        randomAccessFile.readFully(bArr);
        int iL = l(0, bArr);
        this.f36832b = iL;
        if (iL > randomAccessFile.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f36832b + ", Actual length: " + randomAccessFile.length());
        }
        this.f36833c = l(4, bArr);
        int iL2 = l(8, bArr);
        int iL3 = l(12, bArr);
        this.f36834d = j(iL2);
        this.f36835e = j(iL3);
    }

    public final synchronized void m() {
        if (e()) {
            throw new NoSuchElementException();
        }
        if (this.f36833c == 1) {
            synchronized (this) {
                w(4096, 0, 0, 0);
                this.f36833c = 0;
                b bVar = b.f36839c;
                this.f36834d = bVar;
                this.f36835e = bVar;
                if (this.f36832b > 4096) {
                    RandomAccessFile randomAccessFile = this.f36831a;
                    randomAccessFile.setLength(4096);
                    randomAccessFile.getChannel().force(true);
                }
                this.f36832b = 4096;
            }
        } else {
            b bVar2 = this.f36834d;
            int iU = u(bVar2.f36840a + 4 + bVar2.f36841b);
            n(iU, this.f36836f, 0, 4);
            int iL = l(0, this.f36836f);
            w(this.f36832b, this.f36833c - 1, iU, this.f36835e.f36840a);
            this.f36833c--;
            this.f36834d = new b(iU, iL);
        }
    }

    public final void n(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iU = u(i10);
        int i13 = iU + i12;
        int i14 = this.f36832b;
        RandomAccessFile randomAccessFile = this.f36831a;
        if (i13 <= i14) {
            randomAccessFile.seek(iU);
            randomAccessFile.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iU;
        randomAccessFile.seek(iU);
        randomAccessFile.readFully(bArr, i11, i15);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i11 + i15, i12 - i15);
    }

    public final void o(int i10, int i11, byte[] bArr) throws IOException {
        int iU = u(i10);
        int i12 = iU + i11;
        int i13 = this.f36832b;
        RandomAccessFile randomAccessFile = this.f36831a;
        if (i12 <= i13) {
            randomAccessFile.seek(iU);
            randomAccessFile.write(bArr, 0, i11);
            return;
        }
        int i14 = i13 - iU;
        randomAccessFile.seek(iU);
        randomAccessFile.write(bArr, 0, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i14, i11 - i14);
    }

    public final int r() {
        if (this.f36833c == 0) {
            return 16;
        }
        b bVar = this.f36835e;
        int i10 = bVar.f36840a;
        int i11 = this.f36834d.f36840a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f36841b + 16 : (((i10 + 4) + bVar.f36841b) + this.f36832b) - i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f36832b);
        sb2.append(", size=");
        sb2.append(this.f36833c);
        sb2.append(", first=");
        sb2.append(this.f36834d);
        sb2.append(", last=");
        sb2.append(this.f36835e);
        sb2.append(", element lengths=[");
        try {
            c(new a(this, sb2));
        } catch (IOException e10) {
            f36830g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public final int u(int i10) {
        int i11 = this.f36832b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    public final void w(int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr = {i10, i11, i12, i13};
        byte[] bArr = this.f36836f;
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            D(i14, iArr[i15], bArr);
            i14 += 4;
        }
        RandomAccessFile randomAccessFile = this.f36831a;
        randomAccessFile.seek(0L);
        randomAccessFile.write(bArr);
    }
}
