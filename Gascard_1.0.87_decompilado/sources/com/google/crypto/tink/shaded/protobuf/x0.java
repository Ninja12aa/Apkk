package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f7078a;

    static {
        v0 v0Var;
        if (u0.f7070e && u0.f7069d && !AbstractC0875c.a()) {
            v0Var = new v0(1);
        } else {
            v0Var = new v0(0);
        }
        f7078a = v0Var;
    }

    public static int a(byte[] bArr, int i6, int i7) {
        byte b6 = bArr[i6 - 1];
        int i8 = i7 - i6;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    return d(b6, bArr[i6], bArr[i6 + 1]);
                }
                throw new AssertionError();
            }
            return c(b6, bArr[i6]);
        }
        if (b6 > -12) {
            return -1;
        }
        return b6;
    }

    public static int b(String str) {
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
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new w0(i7, length2);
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

    public static int c(int i6, int i7) {
        if (i6 <= -12 && i7 <= -65) {
            return i6 ^ (i7 << 8);
        }
        return -1;
    }

    public static int d(int i6, int i7, int i8) {
        if (i6 <= -12 && i7 <= -65 && i8 <= -65) {
            return (i6 ^ (i7 << 8)) ^ (i8 << 16);
        }
        return -1;
    }
}
