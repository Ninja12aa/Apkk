package x5;

import G4.j;
import Y2.U4;
import a5.AbstractC0617a;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class a implements Closeable, Flushable, WritableByteChannel, Cloneable, ByteChannel, ReadableByteChannel {

    /* renamed from: S, reason: collision with root package name */
    public c f12615S;

    /* renamed from: T, reason: collision with root package name */
    public long f12616T;

    public final Object clone() {
        a aVar = new a();
        if (this.f12616T == 0) {
            return aVar;
        }
        c cVar = this.f12615S;
        l.c(cVar);
        c c6 = cVar.c();
        aVar.f12615S = c6;
        c6.f12627g = c6;
        c6.f12626f = c6;
        for (c cVar2 = cVar.f12626f; cVar2 != cVar; cVar2 = cVar2.f12626f) {
            c cVar3 = c6.f12627g;
            l.c(cVar3);
            l.c(cVar2);
            cVar3.b(cVar2.c());
        }
        aVar.f12616T = this.f12616T;
        return aVar;
    }

    public final boolean equals(Object obj) {
        boolean z2 = true;
        if (this == obj) {
            return true;
        }
        boolean z6 = false;
        if (!(obj instanceof a)) {
            return false;
        }
        long j = this.f12616T;
        a aVar = (a) obj;
        if (j != aVar.f12616T) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        c cVar = this.f12615S;
        l.c(cVar);
        c cVar2 = aVar.f12615S;
        l.c(cVar2);
        int i5 = cVar.f12622b;
        int i6 = cVar2.f12622b;
        long j6 = 0;
        while (j6 < this.f12616T) {
            long min = Math.min(cVar.f12623c - i5, cVar2.f12623c - i6);
            long j7 = 0;
            while (j7 < min) {
                int i7 = i5 + 1;
                boolean z7 = z2;
                byte b2 = cVar.f12621a[i5];
                int i8 = i6 + 1;
                boolean z8 = z6;
                if (b2 != cVar2.f12621a[i6]) {
                    return z8;
                }
                j7++;
                i6 = i8;
                i5 = i7;
                z2 = z7;
                z6 = z8;
            }
            boolean z9 = z2;
            boolean z10 = z6;
            if (i5 == cVar.f12623c) {
                c cVar3 = cVar.f12626f;
                l.c(cVar3);
                i5 = cVar3.f12622b;
                cVar = cVar3;
            }
            if (i6 == cVar2.f12623c) {
                cVar2 = cVar2.f12626f;
                l.c(cVar2);
                i6 = cVar2.f12622b;
            }
            j6 += min;
            z2 = z9;
            z6 = z10;
        }
        return z2;
    }

    public final byte f() {
        if (this.f12616T == 0) {
            throw new EOFException();
        }
        c cVar = this.f12615S;
        l.c(cVar);
        int i5 = cVar.f12622b;
        int i6 = cVar.f12623c;
        int i7 = i5 + 1;
        byte b2 = cVar.f12621a[i5];
        this.f12616T--;
        if (i7 != i6) {
            cVar.f12622b = i7;
            return b2;
        }
        this.f12615S = cVar.a();
        d.a(cVar);
        return b2;
    }

    public final int hashCode() {
        c cVar = this.f12615S;
        if (cVar == null) {
            return 0;
        }
        int i5 = 1;
        do {
            int i6 = cVar.f12623c;
            for (int i7 = cVar.f12622b; i7 < i6; i7++) {
                i5 = (i5 * 31) + cVar.f12621a[i7];
            }
            cVar = cVar.f12626f;
            l.c(cVar);
        } while (cVar != this.f12615S);
        return i5;
    }

    public final String i() {
        int min;
        long j = this.f12616T;
        Charset charset = AbstractC0617a.f5265a;
        l.f(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f12616T < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        c cVar = this.f12615S;
        l.c(cVar);
        int i5 = cVar.f12622b;
        if (i5 + j <= cVar.f12623c) {
            int i6 = (int) j;
            String str = new String(cVar.f12621a, i5, i6, charset);
            int i7 = cVar.f12622b + i6;
            cVar.f12622b = i7;
            this.f12616T -= j;
            if (i7 == cVar.f12623c) {
                this.f12615S = cVar.a();
                d.a(cVar);
            }
            return str;
        }
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f12616T < j) {
            throw new EOFException();
        }
        int i8 = (int) j;
        byte[] bArr = new byte[i8];
        int i9 = 0;
        while (i9 < i8) {
            int i10 = i8 - i9;
            U4.b(i8, i9, i10);
            c cVar2 = this.f12615S;
            if (cVar2 == null) {
                min = -1;
            } else {
                min = Math.min(i10, cVar2.f12623c - cVar2.f12622b);
                int i11 = cVar2.f12622b;
                j.d(i9, i11, i11 + min, cVar2.f12621a, bArr);
                int i12 = cVar2.f12622b + min;
                cVar2.f12622b = i12;
                this.f12616T -= min;
                if (i12 == cVar2.f12623c) {
                    this.f12615S = cVar2.a();
                    d.a(cVar2);
                }
            }
            if (min == -1) {
                throw new EOFException();
            }
            i9 += min;
        }
        return new String(bArr, charset);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final c k(int i5) {
        if (i5 < 1 || i5 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        c cVar = this.f12615S;
        if (cVar == null) {
            c b2 = d.b();
            this.f12615S = b2;
            b2.f12627g = b2;
            b2.f12626f = b2;
            return b2;
        }
        c cVar2 = cVar.f12627g;
        l.c(cVar2);
        if (cVar2.f12623c + i5 <= 8192 && cVar2.f12625e) {
            return cVar2;
        }
        c b4 = d.b();
        cVar2.b(b4);
        return b4;
    }

    public final void m(a aVar) {
        long j;
        c b2;
        loop0: do {
            long j6 = aVar.f12616T;
            long j7 = 0;
            if (j6 != 0) {
                j = 8192 > j6 ? j6 : 8192L;
                if (aVar == this) {
                    throw new IllegalArgumentException("source == this");
                }
                U4.b(j6, 0L, j);
                long j8 = j;
                while (true) {
                    if (j8 <= j7) {
                        break;
                    }
                    c cVar = aVar.f12615S;
                    l.c(cVar);
                    int i5 = cVar.f12623c;
                    c cVar2 = aVar.f12615S;
                    l.c(cVar2);
                    long j9 = i5 - cVar2.f12622b;
                    int i6 = 0;
                    if (j8 < j9) {
                        c cVar3 = this.f12615S;
                        c cVar4 = cVar3 != null ? cVar3.f12627g : null;
                        if (cVar4 != null && cVar4.f12625e) {
                            if ((cVar4.f12623c + j8) - (cVar4.f12624d ? 0 : cVar4.f12622b) <= 8192) {
                                c cVar5 = aVar.f12615S;
                                l.c(cVar5);
                                cVar5.d(cVar4, (int) j8);
                                aVar.f12616T -= j8;
                                this.f12616T += j8;
                                break;
                            }
                        }
                        c cVar6 = aVar.f12615S;
                        l.c(cVar6);
                        int i7 = (int) j8;
                        if (i7 <= 0 || i7 > cVar6.f12623c - cVar6.f12622b) {
                            break loop0;
                        }
                        if (i7 >= 1024) {
                            b2 = cVar6.c();
                        } else {
                            b2 = d.b();
                            int i8 = cVar6.f12622b;
                            j.d(0, i8, i8 + i7, cVar6.f12621a, b2.f12621a);
                        }
                        b2.f12623c = b2.f12622b + i7;
                        cVar6.f12622b += i7;
                        c cVar7 = cVar6.f12627g;
                        l.c(cVar7);
                        cVar7.b(b2);
                        aVar.f12615S = b2;
                    }
                    c cVar8 = aVar.f12615S;
                    l.c(cVar8);
                    long j10 = cVar8.f12623c - cVar8.f12622b;
                    aVar.f12615S = cVar8.a();
                    c cVar9 = this.f12615S;
                    if (cVar9 == null) {
                        this.f12615S = cVar8;
                        cVar8.f12627g = cVar8;
                        cVar8.f12626f = cVar8;
                    } else {
                        c cVar10 = cVar9.f12627g;
                        l.c(cVar10);
                        cVar10.b(cVar8);
                        c cVar11 = cVar8.f12627g;
                        if (cVar11 == cVar8) {
                            throw new IllegalStateException("cannot compact");
                        }
                        l.c(cVar11);
                        if (cVar11.f12625e) {
                            int i9 = cVar8.f12623c - cVar8.f12622b;
                            c cVar12 = cVar8.f12627g;
                            l.c(cVar12);
                            int i10 = 8192 - cVar12.f12623c;
                            c cVar13 = cVar8.f12627g;
                            l.c(cVar13);
                            if (!cVar13.f12624d) {
                                c cVar14 = cVar8.f12627g;
                                l.c(cVar14);
                                i6 = cVar14.f12622b;
                            }
                            if (i9 <= i10 + i6) {
                                c cVar15 = cVar8.f12627g;
                                l.c(cVar15);
                                cVar8.d(cVar15, i9);
                                cVar8.a();
                                d.a(cVar8);
                            }
                        }
                    }
                    aVar.f12616T -= j10;
                    this.f12616T += j10;
                    j8 -= j10;
                    j7 = 0;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            j = -1;
        } while (j != -1);
    }

    public final void n(int i5) {
        c k6 = k(1);
        int i6 = k6.f12623c;
        k6.f12623c = i6 + 1;
        k6.f12621a[i6] = (byte) i5;
        this.f12616T++;
    }

    public final void p(int i5) {
        c k6 = k(4);
        int i6 = k6.f12623c;
        byte b2 = (byte) ((i5 >>> 24) & Constants.MAX_HOST_LENGTH);
        byte[] bArr = k6.f12621a;
        bArr[i6] = b2;
        bArr[i6 + 1] = (byte) ((i5 >>> 16) & Constants.MAX_HOST_LENGTH);
        bArr[i6 + 2] = (byte) ((i5 >>> 8) & Constants.MAX_HOST_LENGTH);
        bArr[i6 + 3] = (byte) (i5 & Constants.MAX_HOST_LENGTH);
        k6.f12623c = i6 + 4;
        this.f12616T += 4;
    }

    public final void q(int i5, String string, int i6) {
        char charAt;
        l.f(string, "string");
        if (i5 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "beginIndex < 0: ").toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(i6, i5, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i6 > string.length()) {
            StringBuilder g2 = AbstractC1781v.g(i6, "endIndex > string.length: ", " > ");
            g2.append(string.length());
            throw new IllegalArgumentException(g2.toString().toString());
        }
        while (i5 < i6) {
            char charAt2 = string.charAt(i5);
            if (charAt2 < 128) {
                c k6 = k(1);
                int i7 = k6.f12623c - i5;
                int min = Math.min(i6, 8192 - i7);
                int i8 = i5 + 1;
                byte[] bArr = k6.f12621a;
                bArr[i5 + i7] = (byte) charAt2;
                while (true) {
                    i5 = i8;
                    if (i5 >= min || (charAt = string.charAt(i5)) >= 128) {
                        break;
                    }
                    i8 = i5 + 1;
                    bArr[i5 + i7] = (byte) charAt;
                }
                int i9 = k6.f12623c;
                int i10 = (i7 + i5) - i9;
                k6.f12623c = i9 + i10;
                this.f12616T += i10;
            } else {
                if (charAt2 < 2048) {
                    c k7 = k(2);
                    int i11 = k7.f12623c;
                    byte[] bArr2 = k7.f12621a;
                    bArr2[i11] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i11 + 1] = (byte) ((charAt2 & '?') | 128);
                    k7.f12623c = i11 + 2;
                    this.f12616T += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    c k8 = k(3);
                    int i12 = k8.f12623c;
                    byte[] bArr3 = k8.f12621a;
                    bArr3[i12] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i12 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i12 + 2] = (byte) ((charAt2 & '?') | 128);
                    k8.f12623c = i12 + 3;
                    this.f12616T += 3;
                } else {
                    int i13 = i5 + 1;
                    char charAt3 = i13 < i6 ? string.charAt(i13) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        n(63);
                        i5 = i13;
                    } else {
                        int i14 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        c k9 = k(4);
                        int i15 = k9.f12623c;
                        byte[] bArr4 = k9.f12621a;
                        bArr4[i15] = (byte) ((i14 >> 18) | 240);
                        bArr4[i15 + 1] = (byte) (((i14 >> 12) & 63) | 128);
                        bArr4[i15 + 2] = (byte) (((i14 >> 6) & 63) | 128);
                        bArr4[i15 + 3] = (byte) ((i14 & 63) | 128);
                        k9.f12623c = i15 + 4;
                        this.f12616T += 4;
                        i5 += 2;
                    }
                }
                i5++;
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        l.f(sink, "sink");
        c cVar = this.f12615S;
        if (cVar == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), cVar.f12623c - cVar.f12622b);
        sink.put(cVar.f12621a, cVar.f12622b, min);
        int i5 = cVar.f12622b + min;
        cVar.f12622b = i5;
        this.f12616T -= min;
        if (i5 == cVar.f12623c) {
            this.f12615S = cVar.a();
            d.a(cVar);
        }
        return min;
    }

    public final String toString() {
        b eVar;
        long j = this.f12616T;
        if (j > 2147483647L) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f12616T).toString());
        }
        int i5 = (int) j;
        if (i5 == 0) {
            eVar = b.f12617V;
        } else {
            U4.b(j, 0L, i5);
            c cVar = this.f12615S;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i7 < i5) {
                l.c(cVar);
                int i9 = cVar.f12623c;
                int i10 = cVar.f12622b;
                if (i9 == i10) {
                    throw new AssertionError("s.limit == s.pos");
                }
                i7 += i9 - i10;
                i8++;
                cVar = cVar.f12626f;
            }
            byte[][] bArr = new byte[i8][];
            int[] iArr = new int[i8 * 2];
            c cVar2 = this.f12615S;
            int i11 = 0;
            while (i6 < i5) {
                l.c(cVar2);
                bArr[i11] = cVar2.f12621a;
                i6 += cVar2.f12623c - cVar2.f12622b;
                iArr[i11] = Math.min(i6, i5);
                iArr[i11 + i8] = cVar2.f12622b;
                cVar2.f12624d = true;
                i11++;
                cVar2 = cVar2.f12626f;
            }
            eVar = new e(bArr, iArr);
        }
        return eVar.toString();
    }

    public final void u(int i5) {
        String str;
        int i6 = 0;
        if (i5 < 128) {
            n(i5);
            return;
        }
        if (i5 < 2048) {
            c k6 = k(2);
            int i7 = k6.f12623c;
            byte[] bArr = k6.f12621a;
            bArr[i7] = (byte) ((i5 >> 6) | 192);
            bArr[1 + i7] = (byte) ((i5 & 63) | 128);
            k6.f12623c = i7 + 2;
            this.f12616T += 2;
            return;
        }
        if (55296 <= i5 && i5 < 57344) {
            n(63);
            return;
        }
        if (i5 < 65536) {
            c k7 = k(3);
            int i8 = k7.f12623c;
            byte[] bArr2 = k7.f12621a;
            bArr2[i8] = (byte) ((i5 >> 12) | 224);
            bArr2[1 + i8] = (byte) (((i5 >> 6) & 63) | 128);
            bArr2[2 + i8] = (byte) ((i5 & 63) | 128);
            k7.f12623c = i8 + 3;
            this.f12616T += 3;
            return;
        }
        if (i5 <= 1114111) {
            c k8 = k(4);
            int i9 = k8.f12623c;
            byte[] bArr3 = k8.f12621a;
            bArr3[i9] = (byte) ((i5 >> 18) | 240);
            bArr3[1 + i9] = (byte) (((i5 >> 12) & 63) | 128);
            bArr3[2 + i9] = (byte) (((i5 >> 6) & 63) | 128);
            bArr3[3 + i9] = (byte) ((i5 & 63) | 128);
            k8.f12623c = i9 + 4;
            this.f12616T += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i5 != 0) {
            char[] cArr = y5.b.f12672a;
            char[] cArr2 = {cArr[(i5 >> 28) & 15], cArr[(i5 >> 24) & 15], cArr[(i5 >> 20) & 15], cArr[(i5 >> 16) & 15], cArr[(i5 >> 12) & 15], cArr[(i5 >> 8) & 15], cArr[(i5 >> 4) & 15], cArr[i5 & 15]};
            while (i6 < 8 && cArr2[i6] == '0') {
                i6++;
            }
            if (i6 < 0) {
                throw new IndexOutOfBoundsException(AbstractC1781v.c(i6, "startIndex: ", ", endIndex: 8, size: 8"));
            }
            if (i6 > 8) {
                throw new IllegalArgumentException(AbstractC1781v.c(i6, "startIndex: ", " > endIndex: 8"));
            }
            str = new String(cArr2, i6, 8 - i6);
        } else {
            str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        l.f(source, "source");
        int remaining = source.remaining();
        int i5 = remaining;
        while (i5 > 0) {
            c k6 = k(1);
            int min = Math.min(i5, 8192 - k6.f12623c);
            source.get(k6.f12621a, k6.f12623c, min);
            i5 -= min;
            k6.f12623c += min;
        }
        this.f12616T += remaining;
        return remaining;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
