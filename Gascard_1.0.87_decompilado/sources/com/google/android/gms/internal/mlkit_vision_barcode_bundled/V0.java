package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class V0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0826c0 f6783a;

    static {
        if (T0.f6774e && T0.f6773d) {
            int i6 = L.f6739a;
        }
        f6783a = new C0826c0(7);
    }

    public static int a(byte[] bArr, int i6, int i7) {
        int i8 = i7 - i6;
        byte b6 = bArr[i6 - 1];
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    byte b7 = bArr[i6];
                    byte b8 = bArr[i6 + 1];
                    if (b6 > -12 || b7 > -65 || b8 > -65) {
                        return -1;
                    }
                    return (b8 << 16) ^ ((b7 << 8) ^ b6);
                }
                throw new AssertionError();
            }
            return d(b6, bArr[i6]);
        }
        if (b6 > -12) {
            return -1;
        }
        return b6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        return r10 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str, byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        char charAt;
        int length = str.length();
        int i11 = 0;
        while (true) {
            i8 = i6 + i7;
            if (i11 >= length || (i10 = i11 + i6) >= i8 || (charAt = str.charAt(i11)) >= 128) {
                break;
            }
            bArr[i10] = (byte) charAt;
            i11++;
        }
        int i12 = i6 + i11;
        while (i11 < length) {
            char charAt2 = str.charAt(i11);
            if (charAt2 < 128 && i12 < i8) {
                bArr[i12] = (byte) charAt2;
                i12++;
            } else if (charAt2 < 2048 && i12 <= i8 - 2) {
                bArr[i12] = (byte) ((charAt2 >>> 6) | 960);
                bArr[i12 + 1] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                i12 += 2;
            } else if ((charAt2 < 55296 || charAt2 > 57343) && i12 <= i8 - 3) {
                bArr[i12] = (byte) ((charAt2 >>> '\f') | 480);
                bArr[i12 + 1] = (byte) (((charAt2 >>> 6) & 63) | RecognitionOptions.ITF);
                bArr[i12 + 2] = (byte) ((charAt2 & '?') | RecognitionOptions.ITF);
                i12 += 3;
            } else {
                if (i12 <= i8 - 4) {
                    int i13 = i11 + 1;
                    if (i13 != str.length()) {
                        char charAt3 = str.charAt(i13);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int i14 = i12 + 3;
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            bArr[i12] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i12 + 1] = (byte) (((codePoint >>> 12) & 63) | RecognitionOptions.ITF);
                            bArr[i12 + 2] = (byte) (((codePoint >>> 6) & 63) | RecognitionOptions.ITF);
                            i12 += 4;
                            bArr[i14] = (byte) ((codePoint & 63) | RecognitionOptions.ITF);
                            i11 = i13;
                        } else {
                            i11 = i13;
                        }
                    }
                    throw new U0(i11 - 1, length);
                }
                if (charAt2 >= 55296 && charAt2 <= 57343 && ((i9 = i11 + 1) == str.length() || !Character.isSurrogatePair(charAt2, str.charAt(i9)))) {
                    throw new U0(i11, length);
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i12);
            }
            i11++;
        }
        return i12;
    }

    public static int c(String str) {
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && str.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = str.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = str.length();
                while (i7 < length2) {
                    char charAt2 = str.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new U0(i7, length2);
                            }
                        }
                    }
                    i7++;
                }
                i8 += i6;
            }
        }
        if (i8 >= length) {
            return i8;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i8 + 4294967296L));
    }

    public static int d(int i6, int i7) {
        if (i6 <= -12 && i7 <= -65) {
            return i6 ^ (i7 << 8);
        }
        return -1;
    }
}
