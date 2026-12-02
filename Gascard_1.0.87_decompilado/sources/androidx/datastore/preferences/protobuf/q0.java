package androidx.datastore.preferences.protobuf;

import O2.AbstractC0201e6;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5960a;

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(byte[] bArr, int i6, int i7) {
        switch (this.f5960a) {
            case 0:
                if ((i6 | i7 | ((bArr.length - i6) - i7)) >= 0) {
                    int i8 = i6 + i7;
                    char[] cArr = new char[i7];
                    int i9 = 0;
                    while (i6 < i8) {
                        byte b6 = bArr[i6];
                        if (b6 >= 0) {
                            i6++;
                            cArr[i9] = (char) b6;
                            i9++;
                        } else {
                            while (i6 < i8) {
                                int i10 = i6 + 1;
                                byte b7 = bArr[i6];
                                if (b7 >= 0) {
                                    int i11 = i9 + 1;
                                    cArr[i9] = (char) b7;
                                    while (i10 < i8) {
                                        byte b8 = bArr[i10];
                                        if (b8 >= 0) {
                                            i10++;
                                            cArr[i11] = (char) b8;
                                            i11++;
                                        } else {
                                            i9 = i11;
                                            i6 = i10;
                                        }
                                    }
                                    i9 = i11;
                                    i6 = i10;
                                } else if (b7 < -32) {
                                    if (i10 < i8) {
                                        i6 += 2;
                                        byte b9 = bArr[i10];
                                        int i12 = i9 + 1;
                                        if (b7 >= -62 && !AbstractC0201e6.a(b9)) {
                                            cArr[i9] = (char) ((b9 & 63) | ((b7 & 31) << 6));
                                            i9 = i12;
                                        } else {
                                            throw E.a();
                                        }
                                    } else {
                                        throw E.a();
                                    }
                                } else if (b7 < -16) {
                                    if (i10 < i8 - 1) {
                                        int i13 = i6 + 2;
                                        byte b10 = bArr[i10];
                                        i6 += 3;
                                        byte b11 = bArr[i13];
                                        int i14 = i9 + 1;
                                        if (!AbstractC0201e6.a(b10) && ((b7 != -32 || b10 >= -96) && ((b7 != -19 || b10 < -96) && !AbstractC0201e6.a(b11)))) {
                                            cArr[i9] = (char) (((b10 & 63) << 6) | ((b7 & 15) << 12) | (b11 & 63));
                                            i9 = i14;
                                        } else {
                                            throw E.a();
                                        }
                                    } else {
                                        throw E.a();
                                    }
                                } else {
                                    if (i10 < i8 - 2) {
                                        byte b12 = bArr[i10];
                                        int i15 = i6 + 3;
                                        byte b13 = bArr[i6 + 2];
                                        i6 += 4;
                                        byte b14 = bArr[i15];
                                        int i16 = i9 + 1;
                                        if (!AbstractC0201e6.a(b12)) {
                                            if ((((b12 + 112) + (b7 << 28)) >> 30) == 0 && !AbstractC0201e6.a(b13) && !AbstractC0201e6.a(b14)) {
                                                int i17 = ((b12 & 63) << 12) | ((b7 & 7) << 18) | ((b13 & 63) << 6) | (b14 & 63);
                                                cArr[i9] = (char) ((i17 >>> 10) + 55232);
                                                cArr[i16] = (char) ((i17 & 1023) + 56320);
                                                i9 += 2;
                                            }
                                        }
                                        throw E.a();
                                    }
                                    throw E.a();
                                }
                            }
                            return new String(cArr, 0, i9);
                        }
                    }
                    while (i6 < i8) {
                    }
                    return new String(cArr, 0, i9);
                }
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i6), Integer.valueOf(i7)));
            default:
                Charset charset = D.f5836a;
                String str = new String(bArr, i6, i7, charset);
                if (str.indexOf(65533) < 0 || Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i6, i7 + i6))) {
                    return str;
                }
                throw E.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(String str, byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        char charAt;
        long j;
        char c6;
        long j6;
        long j7;
        char c7;
        int i10;
        char charAt2;
        switch (this.f5960a) {
            case 0:
                int length = str.length();
                int i11 = i7 + i6;
                int i12 = 0;
                while (i12 < length && (i9 = i12 + i6) < i11 && (charAt = str.charAt(i12)) < 128) {
                    bArr[i9] = (byte) charAt;
                    i12++;
                }
                int i13 = i6 + i12;
                while (i12 < length) {
                    char charAt3 = str.charAt(i12);
                    if (charAt3 < 128 && i13 < i11) {
                        bArr[i13] = (byte) charAt3;
                        i13++;
                    } else if (charAt3 < 2048 && i13 <= i11 - 2) {
                        int i14 = i13 + 1;
                        bArr[i13] = (byte) ((charAt3 >>> 6) | 960);
                        i13 += 2;
                        bArr[i14] = (byte) ((charAt3 & '?') | RecognitionOptions.ITF);
                    } else if ((charAt3 < 55296 || 57343 < charAt3) && i13 <= i11 - 3) {
                        bArr[i13] = (byte) ((charAt3 >>> '\f') | 480);
                        int i15 = i13 + 2;
                        bArr[i13 + 1] = (byte) (((charAt3 >>> 6) & 63) | RecognitionOptions.ITF);
                        i13 += 3;
                        bArr[i15] = (byte) ((charAt3 & '?') | RecognitionOptions.ITF);
                    } else {
                        if (i13 <= i11 - 4) {
                            int i16 = i12 + 1;
                            if (i16 != str.length()) {
                                char charAt4 = str.charAt(i16);
                                if (Character.isSurrogatePair(charAt3, charAt4)) {
                                    int codePoint = Character.toCodePoint(charAt3, charAt4);
                                    bArr[i13] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i13 + 1] = (byte) (((codePoint >>> 12) & 63) | RecognitionOptions.ITF);
                                    int i17 = i13 + 3;
                                    bArr[i13 + 2] = (byte) (((codePoint >>> 6) & 63) | RecognitionOptions.ITF);
                                    i13 += 4;
                                    bArr[i17] = (byte) ((codePoint & 63) | RecognitionOptions.ITF);
                                    i12 = i16;
                                } else {
                                    i12 = i16;
                                }
                            }
                            throw new r0(i12 - 1, length);
                        }
                        if (55296 <= charAt3 && charAt3 <= 57343 && ((i8 = i12 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i8)))) {
                            throw new r0(i12, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i13);
                    }
                    i12++;
                }
                return i13;
            default:
                long j8 = i6;
                long j9 = i7 + j8;
                int length2 = str.length();
                if (length2 <= i7 && bArr.length - i7 >= i6) {
                    int i18 = 0;
                    while (true) {
                        j = 1;
                        c6 = 128;
                        if (i18 < length2 && (charAt2 = str.charAt(i18)) < 128) {
                            p0.j(bArr, j8, (byte) charAt2);
                            i18++;
                            j8 = 1 + j8;
                        }
                    }
                    if (i18 == length2) {
                        return (int) j8;
                    }
                    while (i18 < length2) {
                        char charAt5 = str.charAt(i18);
                        if (charAt5 < c6 && j8 < j9) {
                            p0.j(bArr, j8, (byte) charAt5);
                            c7 = c6;
                            j6 = j;
                            j7 = j8 + j;
                        } else if (charAt5 < 2048 && j8 <= j9 - 2) {
                            j6 = j;
                            p0.j(bArr, j8, (byte) ((charAt5 >>> 6) | 960));
                            p0.j(bArr, j8 + j6, (byte) ((charAt5 & '?') | c6));
                            j7 = j8 + 2;
                            c7 = c6;
                        } else {
                            j6 = j;
                            if ((charAt5 >= 55296 && 57343 >= charAt5) || j8 > j9 - 3) {
                                long j10 = j8;
                                if (j10 <= j9 - 4) {
                                    int i19 = i18 + 1;
                                    if (i19 != length2) {
                                        char charAt6 = str.charAt(i19);
                                        if (Character.isSurrogatePair(charAt5, charAt6)) {
                                            int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                            p0.j(bArr, j10, (byte) ((codePoint2 >>> 18) | 240));
                                            c7 = 128;
                                            p0.j(bArr, j10 + j6, (byte) (((codePoint2 >>> 12) & 63) | RecognitionOptions.ITF));
                                            p0.j(bArr, j10 + 2, (byte) (((codePoint2 >>> 6) & 63) | RecognitionOptions.ITF));
                                            p0.j(bArr, j10 + 3, (byte) ((codePoint2 & 63) | RecognitionOptions.ITF));
                                            j7 = j10 + 4;
                                            i18 = i19;
                                        } else {
                                            i18 = i19;
                                        }
                                    }
                                    throw new r0(i18 - 1, length2);
                                }
                                if (55296 <= charAt5 && charAt5 <= 57343 && ((i10 = i18 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i10)))) {
                                    throw new r0(i18, length2);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j10);
                            }
                            p0.j(bArr, j8, (byte) ((charAt5 >>> '\f') | 480));
                            long j11 = j8;
                            p0.j(bArr, j8 + j6, (byte) (((charAt5 >>> 6) & 63) | RecognitionOptions.ITF));
                            j7 = j11 + 3;
                            p0.j(bArr, j11 + 2, (byte) ((charAt5 & '?') | RecognitionOptions.ITF));
                            c7 = 128;
                        }
                        i18++;
                        c6 = c7;
                        j8 = j7;
                        j = j6;
                    }
                    return (int) j8;
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i6 + i7));
        }
    }
}
