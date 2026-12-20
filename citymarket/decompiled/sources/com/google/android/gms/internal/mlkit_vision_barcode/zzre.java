package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class zzre extends zzrb {
    zzre() {
    }

    private static int zzd(byte[] bArr, int i10, long j10, int i11) {
        int zzi;
        int zzj;
        int zzk;
        if (i11 == 0) {
            zzi = zzrf.zzi(i10);
            return zzi;
        }
        if (i11 == 1) {
            zzj = zzrf.zzj(i10, zzra.zzp(bArr, j10));
            return zzj;
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        zzk = zzrf.zzk(i10, zzra.zzp(bArr, j10), zzra.zzp(bArr, j10 + 1));
        return zzk;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return zzd(r19, r1, r9, r3);
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzb(int i10, byte[] bArr, int i11, int i12) {
        int i13;
        int length = bArr.length;
        int i14 = 2;
        if (((length - i12) | i12) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(length), 0, Integer.valueOf(i12)));
        }
        int i15 = i12;
        if (i15 >= 16) {
            long j10 = 0;
            i13 = 0;
            while (true) {
                if (i13 >= i15) {
                    i13 = i15;
                    break;
                }
                long j11 = j10 + 1;
                if (zzra.zzp(bArr, j10) < 0) {
                    break;
                }
                i13++;
                j10 = j11;
            }
        } else {
            i13 = 0;
        }
        int i16 = i15 - i13;
        long j12 = i13;
        while (true) {
            byte b10 = 0;
            while (true) {
                if (i16 <= 0) {
                    break;
                }
                long j13 = j12 + 1;
                b10 = zzra.zzp(bArr, j12);
                if (b10 < 0) {
                    j12 = j13;
                    break;
                }
                i16--;
                j12 = j13;
            }
            if (i16 != 0) {
                int i17 = i16 - 1;
                if (b10 >= -32) {
                    if (b10 >= -16) {
                        if (i17 >= 3) {
                            i16 -= 4;
                            long j14 = j12 + 1;
                            byte zzp = zzra.zzp(bArr, j12);
                            if (zzp > -65 || (((b10 << Ascii.FS) + (zzp + 112)) >> 30) != 0) {
                                break;
                            }
                            long j15 = j12 + 2;
                            if (zzra.zzp(bArr, j14) > -65) {
                                break;
                            }
                            j12 += 3;
                            if (zzra.zzp(bArr, j15) > -65) {
                                break;
                            }
                            i14 = 2;
                        } else {
                            break;
                        }
                    } else if (i17 >= i14) {
                        i16 -= 3;
                        long j16 = j12 + 1;
                        byte zzp2 = zzra.zzp(bArr, j12);
                        if (zzp2 > -65 || ((b10 == -32 && zzp2 < -96) || (b10 == -19 && zzp2 >= -96))) {
                            break;
                        }
                        j12 += 2;
                        if (zzra.zzp(bArr, j16) > -65) {
                            break;
                        }
                        i14 = 2;
                    } else {
                        break;
                    }
                } else {
                    if (i17 == 0) {
                        return b10;
                    }
                    i16 -= 2;
                    if (b10 < -62) {
                        break;
                    }
                    long j17 = j12 + 1;
                    if (zzra.zzp(bArr, j12) > -65) {
                        break;
                    }
                    j12 = j17;
                    i14 = 2;
                }
            } else {
                return 0;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrb
    final int zzc(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        long j10;
        String str;
        String str2;
        long j11;
        int i12;
        char charAt;
        long j12 = i10;
        long j13 = i11 + j12;
        int length = charSequence.length();
        String str3 = " at index ";
        String str4 = "Failed writing ";
        if (length > i11 || bArr.length - i11 < i10) {
            char charAt2 = charSequence.charAt(length - 1);
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Failed writing ");
            sb2.append(charAt2);
            sb2.append(" at index ");
            sb2.append(i10 + i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        int i13 = 0;
        while (true) {
            j10 = 1;
            if (i13 >= length || (charAt = charSequence.charAt(i13)) >= 128) {
                break;
            }
            zzra.zzq(bArr, j12, (byte) charAt);
            i13++;
            j12 = 1 + j12;
        }
        if (i13 == length) {
            return (int) j12;
        }
        while (i13 < length) {
            char charAt3 = charSequence.charAt(i13);
            if (charAt3 >= 128 || j12 >= j13) {
                if (charAt3 >= 2048 || j12 > j13 - 2) {
                    str = str3;
                    str2 = str4;
                    if ((charAt3 >= 55296 && charAt3 <= 57343) || j12 > j13 - 3) {
                        if (j12 > (-4) + j13) {
                            if (charAt3 >= 55296 && charAt3 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(charAt3, charSequence.charAt(i12)))) {
                                throw new zzrd(i13, length);
                            }
                            StringBuilder sb3 = new StringBuilder(46);
                            sb3.append(str2);
                            sb3.append(charAt3);
                            sb3.append(str);
                            sb3.append(j12);
                            throw new ArrayIndexOutOfBoundsException(sb3.toString());
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char charAt4 = charSequence.charAt(i14);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                zzra.zzq(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                                zzra.zzq(bArr, j12 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j14 = 3 + j12;
                                zzra.zzq(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j12 += 4;
                                zzra.zzq(bArr, j14, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new zzrd(i13 - 1, length);
                    }
                    zzra.zzq(bArr, j12, (byte) ((charAt3 >>> '\f') | 480));
                    j11 = j12 + 2;
                    zzra.zzq(bArr, j12 + 1, (byte) (((charAt3 >>> 6) & 63) | 128));
                    j12 += 3;
                } else {
                    str = str3;
                    str2 = str4;
                    j11 = j12 + j10;
                    zzra.zzq(bArr, j12, (byte) ((charAt3 >>> 6) | 960));
                    j12 += 2;
                }
                zzra.zzq(bArr, j11, (byte) ((charAt3 & '?') | 128));
            } else {
                zzra.zzq(bArr, j12, (byte) charAt3);
                str2 = str4;
                j12 += j10;
                str = str3;
            }
            i13++;
            str3 = str;
            str4 = str2;
            j10 = 1;
        }
        return (int) j12;
    }
}
