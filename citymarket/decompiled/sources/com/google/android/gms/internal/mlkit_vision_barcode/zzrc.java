package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class zzrc extends zzrb {
    zzrc() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrb
    final int zzb(int i10, byte[] bArr, int i11, int i12) {
        int i13 = 0;
        while (i13 < i12 && bArr[i13] >= 0) {
            i13++;
        }
        if (i13 >= i12) {
            return 0;
        }
        while (i13 < i12) {
            int i14 = i13 + 1;
            byte b10 = bArr[i13];
            if (b10 < 0) {
                if (b10 < -32) {
                    if (i14 >= i12) {
                        return b10;
                    }
                    if (b10 >= -62) {
                        i13 += 2;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (b10 >= -16) {
                    if (i14 >= i12 - 2) {
                        return zzrf.zzg(bArr, i14, i12);
                    }
                    int i15 = i13 + 2;
                    byte b11 = bArr[i14];
                    if (b11 <= -65 && (((b10 << Ascii.FS) + (b11 + 112)) >> 30) == 0) {
                        int i16 = i13 + 3;
                        if (bArr[i15] <= -65) {
                            i13 += 4;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i14 >= i12 - 1) {
                    return zzrf.zzg(bArr, i14, i12);
                }
                int i17 = i13 + 2;
                byte b12 = bArr[i14];
                if (b12 <= -65 && ((b10 != -32 || b12 >= -96) && (b10 != -19 || b12 < -96))) {
                    i13 += 3;
                    if (bArr[i17] > -65) {
                    }
                }
                return -1;
            }
            i13 = i14;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        return r10 + r0;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzc(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        char charAt;
        int length = charSequence.length();
        int i14 = i11 + i10;
        int i15 = 0;
        while (i15 < length && (i13 = i15 + i10) < i14 && (charAt = charSequence.charAt(i15)) < 128) {
            bArr[i13] = (byte) charAt;
            i15++;
        }
        int i16 = i10 + i15;
        while (i15 < length) {
            char charAt2 = charSequence.charAt(i15);
            if (charAt2 < 128 && i16 < i14) {
                bArr[i16] = (byte) charAt2;
                i16++;
            } else if (charAt2 < 2048 && i16 <= i14 - 2) {
                int i17 = i16 + 1;
                bArr[i16] = (byte) ((charAt2 >>> 6) | 960);
                i16 += 2;
                bArr[i17] = (byte) ((charAt2 & '?') | 128);
            } else {
                if ((charAt2 >= 55296 && charAt2 <= 57343) || i16 > i14 - 3) {
                    if (i16 > i14 - 4) {
                        if (charAt2 >= 55296 && charAt2 <= 57343 && ((i12 = i15 + 1) == charSequence.length() || !Character.isSurrogatePair(charAt2, charSequence.charAt(i12)))) {
                            throw new zzrd(i15, length);
                        }
                        StringBuilder sb2 = new StringBuilder(37);
                        sb2.append("Failed writing ");
                        sb2.append(charAt2);
                        sb2.append(" at index ");
                        sb2.append(i16);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i18 = i15 + 1;
                    if (i18 != charSequence.length()) {
                        char charAt3 = charSequence.charAt(i18);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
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
                    throw new zzrd(i15 - 1, length);
                }
                bArr[i16] = (byte) ((charAt2 >>> '\f') | 480);
                int i20 = i16 + 2;
                bArr[i16 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i16 += 3;
                bArr[i20] = (byte) ((charAt2 & '?') | 128);
            }
            i15++;
        }
        return i16;
    }
}
