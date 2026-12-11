package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.charset.StandardCharsets;

/* renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0774a1 {
    static {
        int i5 = O.f7054a;
    }

    public static boolean a(byte[] bArr, int i5, int i6) {
        while (i5 < i6 && bArr[i5] >= 0) {
            i5++;
        }
        if (i5 >= i6) {
            return true;
        }
        while (i5 < i6) {
            int i7 = i5 + 1;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                i5 = i7;
            } else {
                if (b2 < -32) {
                    if (i7 < i6 && b2 >= -62) {
                        i5 += 2;
                        if (bArr[i7] > -65) {
                        }
                    }
                    return false;
                }
                if (b2 >= -16) {
                    if (i7 >= i6 - 2) {
                        return false;
                    }
                    int i8 = i5 + 2;
                    byte b4 = bArr[i7];
                    if (b4 <= -65) {
                        if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                            int i9 = i5 + 3;
                            if (bArr[i8] <= -65) {
                                i5 += 4;
                                if (bArr[i9] > -65) {
                                }
                            }
                        }
                    }
                    return false;
                }
                if (i7 >= i6 - 1) {
                    return false;
                }
                int i10 = i5 + 2;
                byte b6 = bArr[i7];
                if (b6 > -65 || (b2 == -32 && b6 < -96)) {
                    return false;
                }
                if (b2 == -19 && b6 >= -96) {
                    return false;
                }
                i5 += 3;
                if (bArr[i10] > -65) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int b(String str) {
        int length = str.length();
        int i5 = 0;
        int i6 = 0;
        while (i6 < length && str.charAt(i6) < 128) {
            i6++;
        }
        int i7 = length;
        while (true) {
            if (i6 >= length) {
                break;
            }
            char charAt = str.charAt(i6);
            if (charAt < 2048) {
                i7 += (127 - charAt) >>> 31;
                i6++;
            } else {
                try {
                    int length2 = str.length();
                    while (i6 < length2) {
                        char charAt2 = str.charAt(i6);
                        if (charAt2 < 2048) {
                            i5 += (127 - charAt2) >>> 31;
                        } else {
                            i5 += 2;
                            if (charAt2 >= 55296 && charAt2 <= 57343) {
                                if (Character.codePointAt(str, i6) < 65536) {
                                    throw new Z0(P.a(length2, i6, (byte) 32, "Unpaired surrogate at index ", " of "));
                                }
                                i6++;
                            }
                        }
                        i6++;
                    }
                    i7 += i5;
                } catch (Z0 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i7 >= length) {
            return i7;
        }
        long j = i7 + 4294967296L;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 34);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        return r13 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(java.lang.String r11, byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC0774a1.c(java.lang.String, byte[], int, int):int");
    }

    public static String d(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        int length = bArr.length;
        if ((((length - i5) - i6) | i5 | i6) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        int i7 = i5 + i6;
        char[] cArr = new char[i6];
        int i8 = 0;
        while (i5 < i7) {
            byte b2 = bArr[i5];
            if (b2 < 0) {
                break;
            }
            i5++;
            cArr[i8] = (char) b2;
            i8++;
        }
        while (i5 < i7) {
            int i9 = i5 + 1;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                cArr[i8] = (char) b4;
                i8++;
                i5 = i9;
                while (i5 < i7) {
                    byte b6 = bArr[i5];
                    if (b6 >= 0) {
                        i5++;
                        cArr[i8] = (char) b6;
                        i8++;
                    }
                }
            } else {
                if (b4 >= -32) {
                    if (b4 >= -16) {
                        if (i9 >= i7 - 2) {
                            throw new C0974v0("Protocol message had invalid UTF-8.");
                        }
                        byte b7 = bArr[i9];
                        int i10 = i5 + 3;
                        byte b8 = bArr[i5 + 2];
                        i5 += 4;
                        byte b9 = bArr[i10];
                        if (!AbstractC0823f0.e(b7)) {
                            if ((((b7 + 112) + (b4 << 28)) >> 30) == 0 && !AbstractC0823f0.e(b8) && !AbstractC0823f0.e(b9)) {
                                int i11 = ((b7 & 63) << 12) | ((b4 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                                cArr[i8] = (char) ((i11 >>> 10) + 55232);
                                cArr[i8 + 1] = (char) ((i11 & 1023) + 56320);
                                i8 += 2;
                            }
                        }
                        throw new C0974v0("Protocol message had invalid UTF-8.");
                    }
                    if (i9 >= i7 - 1) {
                        throw new C0974v0("Protocol message had invalid UTF-8.");
                    }
                    int i12 = i8 + 1;
                    int i13 = i5 + 2;
                    byte b10 = bArr[i9];
                    i5 += 3;
                    byte b11 = bArr[i13];
                    if (!AbstractC0823f0.e(b10)) {
                        if (b4 == -32) {
                            if (b10 >= -96) {
                                b4 = -32;
                            }
                        }
                        if (b4 == -19) {
                            if (b10 < -96) {
                                b4 = -19;
                            }
                        }
                        if (!AbstractC0823f0.e(b11)) {
                            cArr[i8] = (char) (((b10 & 63) << 6) | ((b4 & 15) << 12) | (b11 & 63));
                            i8 = i12;
                        }
                    }
                    throw new C0974v0("Protocol message had invalid UTF-8.");
                }
                if (i9 >= i7) {
                    throw new C0974v0("Protocol message had invalid UTF-8.");
                }
                int i14 = i8 + 1;
                i5 += 2;
                byte b12 = bArr[i9];
                if (b4 < -62 || AbstractC0823f0.e(b12)) {
                    throw new C0974v0("Protocol message had invalid UTF-8.");
                }
                cArr[i8] = (char) ((b12 & 63) | ((b4 & 31) << 6));
                i8 = i14;
            }
        }
        return new String(cArr, 0, i8);
    }
}
