package com.google.android.gms.internal.places;

import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class zzed extends zzec {
    zzed() {
    }

    private static int zzb(byte[] bArr, int i10, long j10, int i11) {
        int zzao;
        int zzs;
        int zzd;
        if (i11 == 0) {
            zzao = zzea.zzao(i10);
            return zzao;
        }
        if (i11 == 1) {
            zzs = zzea.zzs(i10, zzdy.zzb(bArr, j10));
            return zzs;
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        zzd = zzea.zzd(i10, zzdy.zzb(bArr, j10), zzdy.zzb(bArr, j10 + 1));
        return zzd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0060, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.places.zzec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzc(int i10, byte[] bArr, int i11, int i12) {
        int i13;
        int i14 = 2;
        if ((i11 | i12 | (bArr.length - i12)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        long j10 = i11;
        int i15 = (int) (i12 - j10);
        long j11 = 1;
        if (i15 >= 16) {
            long j12 = j10;
            i13 = 0;
            while (true) {
                if (i13 >= i15) {
                    i13 = i15;
                    break;
                }
                long j13 = j12 + 1;
                if (zzdy.zzb(bArr, j12) < 0) {
                    break;
                }
                i13++;
                j12 = j13;
            }
        } else {
            i13 = 0;
        }
        int i16 = i15 - i13;
        long j14 = j10 + i13;
        while (true) {
            byte b10 = 0;
            while (true) {
                if (i16 <= 0) {
                    break;
                }
                long j15 = j14 + j11;
                b10 = zzdy.zzb(bArr, j14);
                if (b10 < 0) {
                    j14 = j15;
                    break;
                }
                i16--;
                j14 = j15;
            }
            if (i16 == 0) {
                return 0;
            }
            int i17 = i16 - 1;
            if (b10 >= -32) {
                if (b10 >= -16) {
                    if (i17 >= 3) {
                        i16 -= 4;
                        long j16 = j14 + j11;
                        byte zzb = zzdy.zzb(bArr, j14);
                        if (zzb > -65 || (((b10 << Ascii.FS) + (zzb + 112)) >> 30) != 0) {
                            break;
                        }
                        long j17 = j14 + 2;
                        if (zzdy.zzb(bArr, j16) > -65) {
                            break;
                        }
                        j14 += 3;
                        if (zzdy.zzb(bArr, j17) > -65) {
                            break;
                        }
                    } else {
                        return zzb(bArr, b10, j14, i17);
                    }
                } else if (i17 >= i14) {
                    i16 -= 3;
                    long j18 = j14 + j11;
                    byte zzb2 = zzdy.zzb(bArr, j14);
                    if (zzb2 > -65 || ((b10 == -32 && zzb2 < -96) || (b10 == -19 && zzb2 >= -96))) {
                        break;
                    }
                    j14 += 2;
                    if (zzdy.zzb(bArr, j18) > -65) {
                        break;
                    }
                    i14 = 2;
                } else {
                    return zzb(bArr, b10, j14, i17);
                }
            } else if (i17 != 0) {
                i16 -= 2;
                if (b10 < -62) {
                    break;
                }
                long j19 = j14 + j11;
                if (zzdy.zzb(bArr, j14) > -65) {
                    break;
                }
                j14 = j19;
            } else {
                return b10;
            }
            i14 = 2;
            j11 = 1;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.places.zzec
    final String zzh(byte[] bArr, int i10, int i11) {
        boolean zze;
        boolean zze2;
        boolean zzf;
        boolean zzg;
        boolean zze3;
        if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        int i12 = i10 + i11;
        char[] cArr = new char[i11];
        int i13 = 0;
        while (i10 < i12) {
            byte zzb = zzdy.zzb(bArr, i10);
            zze3 = zzdz.zze(zzb);
            if (!zze3) {
                break;
            }
            i10++;
            zzdz.zzb(zzb, cArr, i13);
            i13++;
        }
        int i14 = i13;
        while (i10 < i12) {
            int i15 = i10 + 1;
            byte zzb2 = zzdy.zzb(bArr, i10);
            zze = zzdz.zze(zzb2);
            if (zze) {
                int i16 = i14 + 1;
                zzdz.zzb(zzb2, cArr, i14);
                while (i15 < i12) {
                    byte zzb3 = zzdy.zzb(bArr, i15);
                    zze2 = zzdz.zze(zzb3);
                    if (!zze2) {
                        break;
                    }
                    i15++;
                    zzdz.zzb(zzb3, cArr, i16);
                    i16++;
                }
                i14 = i16;
                i10 = i15;
            } else {
                zzf = zzdz.zzf(zzb2);
                if (!zzf) {
                    zzg = zzdz.zzg(zzb2);
                    if (zzg) {
                        if (i15 >= i12 - 1) {
                            throw zzbk.zzbu();
                        }
                        int i17 = i10 + 2;
                        i10 += 3;
                        zzdz.zzb(zzb2, zzdy.zzb(bArr, i15), zzdy.zzb(bArr, i17), cArr, i14);
                        i14++;
                    } else {
                        if (i15 >= i12 - 2) {
                            throw zzbk.zzbu();
                        }
                        byte zzb4 = zzdy.zzb(bArr, i15);
                        int i18 = i10 + 3;
                        byte zzb5 = zzdy.zzb(bArr, i10 + 2);
                        i10 += 4;
                        zzdz.zzb(zzb2, zzb4, zzb5, zzdy.zzb(bArr, i18), cArr, i14);
                        i14 += 2;
                    }
                } else {
                    if (i15 >= i12) {
                        throw zzbk.zzbu();
                    }
                    i10 += 2;
                    zzdz.zzb(zzb2, zzdy.zzb(bArr, i15), cArr, i14);
                    i14++;
                }
            }
        }
        return new String(cArr, 0, i14);
    }

    @Override // com.google.android.gms.internal.places.zzec
    final int zzc(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        long j10;
        String str;
        String str2;
        int i12;
        long j11;
        long j12;
        char charAt;
        long j13 = i10;
        long j14 = i11 + j13;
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
            zzdy.zzb(bArr, j13, (byte) charAt);
            i13++;
            j13 = 1 + j13;
        }
        if (i13 == length) {
            return (int) j13;
        }
        while (i13 < length) {
            char charAt3 = charSequence.charAt(i13);
            if (charAt3 >= 128 || j13 >= j14) {
                if (charAt3 >= 2048 || j13 > j14 - 2) {
                    str = str3;
                    str2 = str4;
                    if ((charAt3 >= 55296 && 57343 >= charAt3) || j13 > j14 - 3) {
                        if (j13 > j14 - 4) {
                            if (55296 <= charAt3 && charAt3 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(charAt3, charSequence.charAt(i12)))) {
                                throw new zzee(i13, length);
                            }
                            StringBuilder sb3 = new StringBuilder(46);
                            sb3.append(str2);
                            sb3.append(charAt3);
                            sb3.append(str);
                            sb3.append(j13);
                            throw new ArrayIndexOutOfBoundsException(sb3.toString());
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char charAt4 = charSequence.charAt(i14);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                j11 = 1;
                                zzdy.zzb(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                j12 = j14;
                                zzdy.zzb(bArr, j13 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                zzdy.zzb(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                zzdy.zzb(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new zzee(i13 - 1, length);
                    }
                    zzdy.zzb(bArr, j13, (byte) ((charAt3 >>> '\f') | 480));
                    long j16 = j13 + 2;
                    zzdy.zzb(bArr, j13 + 1, (byte) (((charAt3 >>> 6) & 63) | 128));
                    j13 += 3;
                    zzdy.zzb(bArr, j16, (byte) ((charAt3 & '?') | 128));
                } else {
                    str = str3;
                    str2 = str4;
                    long j17 = j13 + j10;
                    zzdy.zzb(bArr, j13, (byte) ((charAt3 >>> 6) | 960));
                    j13 += 2;
                    zzdy.zzb(bArr, j17, (byte) ((charAt3 & '?') | 128));
                }
                j12 = j14;
                j11 = 1;
            } else {
                zzdy.zzb(bArr, j13, (byte) charAt3);
                j12 = j14;
                str2 = str4;
                j11 = j10;
                j13 += j10;
                str = str3;
            }
            i13++;
            str3 = str;
            str4 = str2;
            j10 = j11;
            j14 = j12;
        }
        return (int) j13;
    }
}
