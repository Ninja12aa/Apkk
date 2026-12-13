package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class l0 extends AbstractC1192f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8987a;

    public /* synthetic */ l0(int i9) {
        this.f8987a = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // r2.AbstractC1192f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(byte[] bArr, int i9, int i10) {
        switch (this.f8987a) {
            case 0:
                if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i9), Integer.valueOf(i10)));
                }
                int i11 = i9 + i10;
                char[] cArr = new char[i10];
                int i12 = 0;
                while (i9 < i11) {
                    byte b9 = bArr[i9];
                    if (b9 < 0) {
                        while (i9 < i11) {
                            int i13 = i9 + 1;
                            byte b10 = bArr[i9];
                            if (b10 >= 0) {
                                int i14 = i12 + 1;
                                cArr[i12] = (char) b10;
                                while (i13 < i11) {
                                    byte b11 = bArr[i13];
                                    if (b11 >= 0) {
                                        i13++;
                                        cArr[i14] = (char) b11;
                                        i14++;
                                    } else {
                                        i12 = i14;
                                        i9 = i13;
                                    }
                                }
                                i12 = i14;
                                i9 = i13;
                            } else if (b10 < -32) {
                                if (i13 >= i11) {
                                    throw B.a();
                                }
                                i9 += 2;
                                byte b12 = bArr[i13];
                                int i15 = i12 + 1;
                                if (b10 < -62 || p8.a.p(b12)) {
                                    throw B.a();
                                }
                                cArr[i12] = (char) ((b12 & 63) | ((b10 & 31) << 6));
                                i12 = i15;
                            } else {
                                if (b10 >= -16) {
                                    if (i13 >= i11 - 2) {
                                        throw B.a();
                                    }
                                    byte b13 = bArr[i13];
                                    int i16 = i9 + 3;
                                    byte b14 = bArr[i9 + 2];
                                    i9 += 4;
                                    byte b15 = bArr[i16];
                                    int i17 = i12 + 1;
                                    if (!p8.a.p(b13)) {
                                        if ((((b13 + 112) + (b10 << 28)) >> 30) == 0 && !p8.a.p(b14) && !p8.a.p(b15)) {
                                            int i18 = ((b13 & 63) << 12) | ((b10 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                                            cArr[i12] = (char) ((i18 >>> 10) + 55232);
                                            cArr[i17] = (char) ((i18 & 1023) + 56320);
                                            i12 += 2;
                                        }
                                    }
                                    throw B.a();
                                }
                                if (i13 >= i11 - 1) {
                                    throw B.a();
                                }
                                int i19 = i9 + 2;
                                byte b16 = bArr[i13];
                                i9 += 3;
                                byte b17 = bArr[i19];
                                int i20 = i12 + 1;
                                if (p8.a.p(b16) || ((b10 == -32 && b16 < -96) || ((b10 == -19 && b16 >= -96) || p8.a.p(b17)))) {
                                    throw B.a();
                                }
                                cArr[i12] = (char) (((b16 & 63) << 6) | ((b10 & 15) << 12) | (b17 & 63));
                                i12 = i20;
                            }
                        }
                        return new String(cArr, 0, i12);
                    }
                    i9++;
                    cArr[i12] = (char) b9;
                    i12++;
                }
                while (i9 < i11) {
                }
                return new String(cArr, 0, i12);
            default:
                Charset charset = AbstractC0389z.f9030a;
                String str = new String(bArr, i9, i10, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i9, i10 + i9))) {
                    throw B.a();
                }
                return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    @Override // r2.AbstractC1192f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(String str, byte[] bArr, int i9, int i10) {
        int i11;
        int i12;
        char charAt;
        long j9;
        char c3;
        long j10;
        long j11;
        char c9;
        int i13;
        char charAt2;
        switch (this.f8987a) {
            case 0:
                int length = str.length();
                int i14 = i10 + i9;
                int i15 = 0;
                while (i15 < length && (i12 = i15 + i9) < i14 && (charAt = str.charAt(i15)) < 128) {
                    bArr[i12] = (byte) charAt;
                    i15++;
                }
                int i16 = i9 + i15;
                while (i15 < length) {
                    char charAt3 = str.charAt(i15);
                    if (charAt3 < 128 && i16 < i14) {
                        bArr[i16] = (byte) charAt3;
                        i16++;
                    } else if (charAt3 < 2048 && i16 <= i14 - 2) {
                        int i17 = i16 + 1;
                        bArr[i16] = (byte) ((charAt3 >>> 6) | 960);
                        i16 += 2;
                        bArr[i17] = (byte) ((charAt3 & '?') | 128);
                    } else {
                        if ((charAt3 >= 55296 && 57343 >= charAt3) || i16 > i14 - 3) {
                            if (i16 > i14 - 4) {
                                if (55296 <= charAt3 && charAt3 <= 57343 && ((i11 = i15 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i11)))) {
                                    throw new m0(i15, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i16);
                            }
                            int i18 = i15 + 1;
                            if (i18 != str.length()) {
                                char charAt4 = str.charAt(i18);
                                if (Character.isSurrogatePair(charAt3, charAt4)) {
                                    int codePoint = Character.toCodePoint(charAt3, charAt4);
                                    bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i19 = i16 + 3;
                                    bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i16 += 4;
                                    bArr[i19] = (byte) ((codePoint & 63) | 128);
                                    i15 = i18;
                                } else {
                                    i15 = i18;
                                }
                            }
                            throw new m0(i15 - 1, length);
                        }
                        bArr[i16] = (byte) ((charAt3 >>> '\f') | 480);
                        int i20 = i16 + 2;
                        bArr[i16 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                        i16 += 3;
                        bArr[i20] = (byte) ((charAt3 & '?') | 128);
                    }
                    i15++;
                }
                return i16;
            default:
                long j12 = i9;
                long j13 = i10 + j12;
                int length2 = str.length();
                if (length2 > i10 || bArr.length - i10 < i9) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i9 + i10));
                }
                int i21 = 0;
                while (true) {
                    j9 = 1;
                    c3 = 128;
                    if (i21 < length2 && (charAt2 = str.charAt(i21)) < 128) {
                        k0.j(bArr, j12, (byte) charAt2);
                        i21++;
                        j12 = 1 + j12;
                    }
                }
                if (i21 == length2) {
                    return (int) j12;
                }
                while (i21 < length2) {
                    char charAt5 = str.charAt(i21);
                    if (charAt5 < c3 && j12 < j13) {
                        k0.j(bArr, j12, (byte) charAt5);
                        c9 = c3;
                        j10 = j9;
                        j11 = j12 + j9;
                    } else if (charAt5 >= 2048 || j12 > j13 - 2) {
                        j10 = j9;
                        if ((charAt5 >= 55296 && 57343 >= charAt5) || j12 > j13 - 3) {
                            long j14 = j12;
                            if (j14 > j13 - 4) {
                                if (55296 <= charAt5 && charAt5 <= 57343 && ((i13 = i21 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i13)))) {
                                    throw new m0(i21, length2);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j14);
                            }
                            int i22 = i21 + 1;
                            if (i22 != length2) {
                                char charAt6 = str.charAt(i22);
                                if (Character.isSurrogatePair(charAt5, charAt6)) {
                                    int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                    k0.j(bArr, j14, (byte) ((codePoint2 >>> 18) | 240));
                                    c9 = 128;
                                    k0.j(bArr, j14 + j10, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    k0.j(bArr, j14 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    k0.j(bArr, j14 + 3, (byte) ((codePoint2 & 63) | 128));
                                    j11 = j14 + 4;
                                    i21 = i22;
                                } else {
                                    i21 = i22;
                                }
                            }
                            throw new m0(i21 - 1, length2);
                        }
                        k0.j(bArr, j12, (byte) ((charAt5 >>> '\f') | 480));
                        long j15 = j12;
                        k0.j(bArr, j12 + j10, (byte) (((charAt5 >>> 6) & 63) | 128));
                        j11 = j15 + 3;
                        k0.j(bArr, j15 + 2, (byte) ((charAt5 & '?') | 128));
                        c9 = 128;
                    } else {
                        j10 = j9;
                        k0.j(bArr, j12, (byte) ((charAt5 >>> 6) | 960));
                        k0.j(bArr, j12 + j10, (byte) ((charAt5 & '?') | c3));
                        j11 = j12 + 2;
                        c9 = c3;
                    }
                    i21++;
                    c3 = c9;
                    j12 = j11;
                    j9 = j10;
                }
                return (int) j12;
        }
    }
}
