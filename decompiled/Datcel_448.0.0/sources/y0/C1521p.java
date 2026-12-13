package y0;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;
import x4.AbstractC1461W;

/* renamed from: y0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1521p {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f17714d = {'\r', '\n'};

    /* renamed from: e, reason: collision with root package name */
    public static final char[] f17715e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC1461W f17716f = AbstractC1461W.C(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* renamed from: a, reason: collision with root package name */
    public byte[] f17717a;

    /* renamed from: b, reason: collision with root package name */
    public int f17718b;

    /* renamed from: c, reason: collision with root package name */
    public int f17719c;

    public C1521p() {
        this.f17717a = AbstractC1527v.f17732b;
    }

    public static int b(int i9, int i10, int i11, int i12) {
        byte b9 = (byte) i11;
        return D3.c.D((byte) 0, P7.i.d(((i9 & 7) << 2) | ((i10 & 48) >> 4)), P7.i.d(((((byte) i10) & 15) << 4) | ((b9 & 60) >> 2)), P7.i.d(((b9 & 3) << 6) | (((byte) i12) & 63)));
    }

    public static int d(Charset charset) {
        AbstractC1506a.b("Unsupported charset: " + charset, f17716f.contains(charset));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean e(byte b9) {
        return (b9 & 192) == 128;
    }

    public final int A() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = (bArr[i9] & ForkServer.ERROR) << 16;
        int i12 = i9 + 2;
        this.f17718b = i12;
        int i13 = ((bArr[i10] & ForkServer.ERROR) << 8) | i11;
        this.f17718b = i9 + 3;
        return (bArr[i12] & ForkServer.ERROR) | i13;
    }

    public final int B() {
        int k2 = k();
        if (k2 >= 0) {
            return k2;
        }
        throw new IllegalStateException(h.e.i(k2, "Top bit not zero: "));
    }

    public final long C() {
        long r9 = r();
        if (r9 >= 0) {
            return r9;
        }
        throw new IllegalStateException("Top bit not zero: " + r9);
    }

    public final int D() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = (bArr[i9] & ForkServer.ERROR) << 8;
        this.f17718b = i9 + 2;
        return (bArr[i10] & ForkServer.ERROR) | i11;
    }

    public final long E() {
        int i9;
        int i10;
        long j9 = this.f17717a[this.f17718b];
        int i11 = 7;
        while (true) {
            if (i11 < 0) {
                break;
            }
            if (((1 << i11) & j9) != 0) {
                i11--;
            } else if (i11 < 6) {
                j9 &= r6 - 1;
                i10 = 7 - i11;
            } else if (i11 == 7) {
                i10 = 1;
            }
        }
        i10 = 0;
        if (i10 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j9);
        }
        for (i9 = 1; i9 < i10; i9++) {
            if ((this.f17717a[this.f17718b + i9] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j9);
            }
            j9 = (j9 << 6) | (r3 & 63);
        }
        this.f17718b += i10;
        return j9;
    }

    public final Charset F() {
        if (a() >= 3) {
            byte[] bArr = this.f17717a;
            int i9 = this.f17718b;
            if (bArr[i9] == -17 && bArr[i9 + 1] == -69 && bArr[i9 + 2] == -65) {
                this.f17718b = i9 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f17717a;
        int i10 = this.f17718b;
        byte b9 = bArr2[i10];
        if (b9 == -2 && bArr2[i10 + 1] == -1) {
            this.f17718b = i10 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b9 != -1 || bArr2[i10 + 1] != -2) {
            return null;
        }
        this.f17718b = i10 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void G(int i9) {
        byte[] bArr = this.f17717a;
        if (bArr.length < i9) {
            bArr = new byte[i9];
        }
        H(bArr, i9);
    }

    public final void H(byte[] bArr, int i9) {
        this.f17717a = bArr;
        this.f17719c = i9;
        this.f17718b = 0;
    }

    public final void I(int i9) {
        AbstractC1506a.c(i9 >= 0 && i9 <= this.f17717a.length);
        this.f17719c = i9;
    }

    public final void J(int i9) {
        AbstractC1506a.c(i9 >= 0 && i9 <= this.f17719c);
        this.f17718b = i9;
    }

    public final void K(int i9) {
        J(this.f17718b + i9);
    }

    public final int a() {
        return Math.max(this.f17719c - this.f17718b, 0);
    }

    public final void c(int i9) {
        byte[] bArr = this.f17717a;
        if (i9 > bArr.length) {
            this.f17717a = Arrays.copyOf(bArr, i9);
        }
    }

    public final char f(int i9, ByteOrder byteOrder) {
        byte b9;
        byte b10;
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f17717a;
            int i10 = this.f17718b + i9;
            b9 = bArr[i10];
            b10 = bArr[i10 + 1];
        } else {
            byte[] bArr2 = this.f17717a;
            int i11 = this.f17718b + i9;
            b9 = bArr2[i11 + 1];
            b10 = bArr2[i11];
        }
        return (char) ((b9 << 8) | (b10 & ForkServer.ERROR));
    }

    public final int g(Charset charset) {
        int i9;
        int i10;
        AbstractC1506a.b("Unsupported charset: " + charset, f17716f.contains(charset));
        if (a() < d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f17718b + ", limit=" + this.f17719c);
        }
        int i11 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b9 = this.f17717a[this.f17718b];
            if ((b9 & 128) == 0) {
                i9 = b9 & ForkServer.ERROR;
                return (i9 << 8) | i11;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b10 = this.f17717a[this.f17718b];
            int i12 = (b10 & 128) == 0 ? 1 : ((b10 & 224) == 192 && a() >= 2 && e(this.f17717a[this.f17718b + 1])) ? 2 : ((this.f17717a[this.f17718b] & 240) == 224 && a() >= 3 && e(this.f17717a[this.f17718b + 1]) && e(this.f17717a[this.f17718b + 2])) ? 3 : ((this.f17717a[this.f17718b] & 248) == 240 && a() >= 4 && e(this.f17717a[this.f17718b + 1]) && e(this.f17717a[this.f17718b + 2]) && e(this.f17717a[this.f17718b + 3])) ? 4 : 0;
            if (i12 == 1) {
                i10 = this.f17717a[this.f17718b] & ForkServer.ERROR;
            } else if (i12 == 2) {
                byte[] bArr = this.f17717a;
                int i13 = this.f17718b;
                i10 = b(0, 0, bArr[i13], bArr[i13 + 1]);
            } else {
                if (i12 != 3) {
                    if (i12 == 4) {
                        byte[] bArr2 = this.f17717a;
                        int i14 = this.f17718b;
                        i10 = b(bArr2[i14], bArr2[i14 + 1], bArr2[i14 + 2], bArr2[i14 + 3]);
                    }
                    return 0;
                }
                byte[] bArr3 = this.f17717a;
                int i15 = this.f17718b;
                i10 = b(0, bArr3[i15] & 15, bArr3[i15 + 1], bArr3[i15 + 2]);
            }
            i11 = i12;
            i9 = i10;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char f9 = f(0, byteOrder);
            if (!Character.isHighSurrogate(f9) || a() < 4) {
                i9 = f9;
                i11 = 2;
            } else {
                i9 = Character.toCodePoint(f9, f(2, byteOrder));
                i11 = 4;
            }
        }
        return (i9 << 8) | i11;
    }

    public final int h() {
        return this.f17717a[this.f17718b] & ForkServer.ERROR;
    }

    public final void i(byte[] bArr, int i9, int i10) {
        System.arraycopy(this.f17717a, this.f17718b, bArr, i9, i10);
        this.f17718b += i10;
    }

    public final char j(Charset charset, char[] cArr) {
        int g2;
        if (a() >= d(charset) && (g2 = g(charset)) != 0) {
            long j9 = g2 >>> 8;
            u2.i.i((j9 >> 32) == 0, "out of range: %s", j9);
            int i9 = (int) j9;
            if (!Character.isSupplementaryCodePoint(i9)) {
                long j10 = i9;
                char c3 = (char) j10;
                u2.i.i(((long) c3) == j10, "Out of range: %s", j10);
                for (char c9 : cArr) {
                    if (c9 == c3) {
                        this.f17718b = D3.c.l(g2 & 255) + this.f17718b;
                        return c3;
                    }
                }
            }
        }
        return (char) 0;
    }

    public final int k() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = (bArr[i9] & ForkServer.ERROR) << 24;
        int i12 = i9 + 2;
        this.f17718b = i12;
        int i13 = ((bArr[i10] & ForkServer.ERROR) << 16) | i11;
        int i14 = i9 + 3;
        this.f17718b = i14;
        int i15 = i13 | ((bArr[i12] & ForkServer.ERROR) << 8);
        this.f17718b = i9 + 4;
        return (bArr[i14] & ForkServer.ERROR) | i15;
    }

    public final String l(Charset charset) {
        int i9;
        AbstractC1506a.b("Unsupported charset: " + charset, f17716f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            F();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i9 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i9 = 2;
        }
        int i10 = this.f17718b;
        while (true) {
            int i11 = this.f17719c;
            if (i10 >= i11 - (i9 - 1)) {
                i10 = i11;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && AbstractC1527v.I(this.f17717a[i10])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f17717a;
                if (bArr[i10] == 0 && AbstractC1527v.I(bArr[i10 + 1])) {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f17717a;
                if (bArr2[i10 + 1] == 0 && AbstractC1527v.I(bArr2[i10])) {
                    break;
                }
            }
            i10 += i9;
        }
        String v9 = v(i10 - this.f17718b, charset);
        if (this.f17718b != this.f17719c && j(charset, f17714d) == '\r') {
            j(charset, f17715e);
        }
        return v9;
    }

    public final int m() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = bArr[i9] & ForkServer.ERROR;
        int i12 = i9 + 2;
        this.f17718b = i12;
        int i13 = ((bArr[i10] & ForkServer.ERROR) << 8) | i11;
        int i14 = i9 + 3;
        this.f17718b = i14;
        int i15 = i13 | ((bArr[i12] & ForkServer.ERROR) << 16);
        this.f17718b = i9 + 4;
        return ((bArr[i14] & ForkServer.ERROR) << 24) | i15;
    }

    public final long n() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        this.f17718b = i9 + 1;
        this.f17718b = i9 + 2;
        this.f17718b = i9 + 3;
        long j9 = (bArr[i9] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f17718b = i9 + 4;
        long j10 = j9 | ((bArr[r8] & 255) << 24);
        this.f17718b = i9 + 5;
        long j11 = j10 | ((bArr[r7] & 255) << 32);
        this.f17718b = i9 + 6;
        long j12 = j11 | ((bArr[r8] & 255) << 40);
        this.f17718b = i9 + 7;
        long j13 = j12 | ((bArr[r7] & 255) << 48);
        this.f17718b = i9 + 8;
        return ((bArr[r8] & 255) << 56) | j13;
    }

    public final long o() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        this.f17718b = i9 + 1;
        this.f17718b = i9 + 2;
        this.f17718b = i9 + 3;
        long j9 = (bArr[i9] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f17718b = i9 + 4;
        return ((bArr[r4] & 255) << 24) | j9;
    }

    public final int p() {
        int m = m();
        if (m >= 0) {
            return m;
        }
        throw new IllegalStateException(h.e.i(m, "Top bit not zero: "));
    }

    public final int q() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = bArr[i9] & ForkServer.ERROR;
        this.f17718b = i9 + 2;
        return ((bArr[i10] & ForkServer.ERROR) << 8) | i11;
    }

    public final long r() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        this.f17718b = i9 + 1;
        this.f17718b = i9 + 2;
        this.f17718b = i9 + 3;
        long j9 = ((bArr[i9] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.f17718b = i9 + 4;
        long j10 = j9 | ((bArr[r4] & 255) << 32);
        this.f17718b = i9 + 5;
        long j11 = j10 | ((bArr[r7] & 255) << 24);
        this.f17718b = i9 + 6;
        long j12 = j11 | ((bArr[r4] & 255) << 16);
        this.f17718b = i9 + 7;
        long j13 = j12 | ((bArr[r7] & 255) << 8);
        this.f17718b = i9 + 8;
        return (bArr[r4] & 255) | j13;
    }

    public final String s() {
        if (a() == 0) {
            return null;
        }
        int i9 = this.f17718b;
        while (i9 < this.f17719c && this.f17717a[i9] != 0) {
            i9++;
        }
        byte[] bArr = this.f17717a;
        int i10 = this.f17718b;
        String str = AbstractC1527v.f17731a;
        String str2 = new String(bArr, i10, i9 - i10, StandardCharsets.UTF_8);
        this.f17718b = i9;
        if (i9 < this.f17719c) {
            this.f17718b = i9 + 1;
        }
        return str2;
    }

    public final String t(int i9) {
        if (i9 == 0) {
            return StringUtils.EMPTY;
        }
        int i10 = this.f17718b;
        int i11 = (i10 + i9) - 1;
        int i12 = (i11 >= this.f17719c || this.f17717a[i11] != 0) ? i9 : i9 - 1;
        byte[] bArr = this.f17717a;
        String str = AbstractC1527v.f17731a;
        String str2 = new String(bArr, i10, i12, StandardCharsets.UTF_8);
        this.f17718b += i9;
        return str2;
    }

    public final short u() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = (bArr[i9] & ForkServer.ERROR) << 8;
        this.f17718b = i9 + 2;
        return (short) ((bArr[i10] & ForkServer.ERROR) | i11);
    }

    public final String v(int i9, Charset charset) {
        String str = new String(this.f17717a, this.f17718b, i9, charset);
        this.f17718b += i9;
        return str;
    }

    public final int w() {
        return (x() << 21) | (x() << 14) | (x() << 7) | x();
    }

    public final int x() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        this.f17718b = i9 + 1;
        return bArr[i9] & ForkServer.ERROR;
    }

    public final int y() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        int i10 = i9 + 1;
        this.f17718b = i10;
        int i11 = (bArr[i9] & ForkServer.ERROR) << 8;
        this.f17718b = i9 + 2;
        int i12 = (bArr[i10] & ForkServer.ERROR) | i11;
        this.f17718b = i9 + 4;
        return i12;
    }

    public final long z() {
        byte[] bArr = this.f17717a;
        int i9 = this.f17718b;
        this.f17718b = i9 + 1;
        this.f17718b = i9 + 2;
        this.f17718b = i9 + 3;
        long j9 = ((bArr[i9] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.f17718b = i9 + 4;
        return (bArr[r4] & 255) | j9;
    }

    public C1521p(int i9) {
        this.f17717a = new byte[i9];
        this.f17719c = i9;
    }

    public C1521p(byte[] bArr) {
        this.f17717a = bArr;
        this.f17719c = bArr.length;
    }

    public C1521p(byte[] bArr, int i9) {
        this.f17717a = bArr;
        this.f17719c = i9;
    }
}
