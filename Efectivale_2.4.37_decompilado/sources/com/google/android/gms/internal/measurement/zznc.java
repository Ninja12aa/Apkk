package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zznc {
    private static final zzmz zza;

    static {
        if (zzmx.zzx() && zzmx.zzy()) {
            int i6 = zzip.zza;
        }
        zza = new zzna();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i6, int i7) {
        byte b7 = bArr[i6 - 1];
        int i8 = i7 - i6;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    byte b8 = bArr[i6];
                    byte b9 = bArr[i6 + 1];
                    if (b7 > -12 || b8 > -65 || b9 > -65) {
                        return -1;
                    }
                    return (b9 << 16) ^ ((b8 << 8) ^ b7);
                }
                throw new AssertionError();
            }
            byte b10 = bArr[i6];
            if (b7 > -12 || b10 > -65) {
                return -1;
            }
            return (b10 << 8) ^ b7;
        }
        if (b7 > -12) {
            return -1;
        }
        return b7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        return r9 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zzb(CharSequence charSequence, byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        char charAt;
        int length = charSequence.length();
        int i10 = i7 + i6;
        int i11 = 0;
        while (i11 < length && (i9 = i11 + i6) < i10 && (charAt = charSequence.charAt(i11)) < 128) {
            bArr[i9] = (byte) charAt;
            i11++;
        }
        int i12 = i6 + i11;
        while (i11 < length) {
            char charAt2 = charSequence.charAt(i11);
            if (charAt2 < 128 && i12 < i10) {
                bArr[i12] = (byte) charAt2;
                i12++;
            } else if (charAt2 < 2048 && i12 <= i10 - 2) {
                int i13 = i12 + 1;
                bArr[i12] = (byte) ((charAt2 >>> 6) | 960);
                i12 += 2;
                bArr[i13] = (byte) ((charAt2 & '?') | 128);
            } else if ((charAt2 < 55296 || charAt2 > 57343) && i12 <= i10 - 3) {
                bArr[i12] = (byte) ((charAt2 >>> '\f') | 480);
                int i14 = i12 + 2;
                bArr[i12 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i12 += 3;
                bArr[i14] = (byte) ((charAt2 & '?') | 128);
            } else {
                if (i12 <= i10 - 4) {
                    int i15 = i11 + 1;
                    if (i15 != charSequence.length()) {
                        char charAt3 = charSequence.charAt(i15);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            bArr[i12] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i12 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i16 = i12 + 3;
                            bArr[i12 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i12 += 4;
                            bArr[i16] = (byte) ((codePoint & 63) | 128);
                            i11 = i15;
                        } else {
                            i11 = i15;
                        }
                    }
                    throw new zznb(i11 - 1, length);
                }
                if (charAt2 >= 55296 && charAt2 <= 57343 && ((i8 = i11 + 1) == charSequence.length() || !Character.isSurrogatePair(charAt2, charSequence.charAt(i8)))) {
                    throw new zznb(i11, length);
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i12);
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(CharSequence charSequence) {
        int length = charSequence.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = charSequence.length();
                while (i7 < length2) {
                    char charAt2 = charSequence.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new zznb(i7, length2);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzd(byte[] bArr, int i6, int i7) {
        int length = bArr.length;
        if ((i6 | i7 | ((length - i6) - i7)) >= 0) {
            int i8 = i6 + i7;
            char[] cArr = new char[i7];
            int i9 = 0;
            while (i6 < i8) {
                byte b7 = bArr[i6];
                if (!zzmy.zzd(b7)) {
                    break;
                }
                i6++;
                cArr[i9] = (char) b7;
                i9++;
            }
            int i10 = i9;
            while (i6 < i8) {
                int i11 = i6 + 1;
                byte b8 = bArr[i6];
                if (zzmy.zzd(b8)) {
                    cArr[i10] = (char) b8;
                    i10++;
                    i6 = i11;
                    while (i6 < i8) {
                        byte b9 = bArr[i6];
                        if (!zzmy.zzd(b9)) {
                            break;
                        }
                        i6++;
                        cArr[i10] = (char) b9;
                        i10++;
                    }
                } else if (b8 < -32) {
                    if (i11 < i8) {
                        i6 += 2;
                        zzmy.zzc(b8, bArr[i11], cArr, i10);
                        i10++;
                    } else {
                        throw zzko.zzc();
                    }
                } else if (b8 < -16) {
                    if (i11 < i8 - 1) {
                        int i12 = i6 + 2;
                        i6 += 3;
                        zzmy.zzb(b8, bArr[i11], bArr[i12], cArr, i10);
                        i10++;
                    } else {
                        throw zzko.zzc();
                    }
                } else if (i11 < i8 - 2) {
                    int i13 = i6 + 2;
                    int i14 = i6 + 3;
                    i6 += 4;
                    zzmy.zza(b8, bArr[i11], bArr[i13], bArr[i14], cArr, i10);
                    i10 += 2;
                } else {
                    throw zzko.zzc();
                }
            }
            return new String(cArr, 0, i10);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zze(byte[] bArr) {
        return zza.zzb(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzf(byte[] bArr, int i6, int i7) {
        return zza.zzb(bArr, i6, i7);
    }
}
