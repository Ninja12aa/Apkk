package com.google.android.gms.internal.places;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
final class zzs {
    static int zzb(int i10, byte[] bArr, int i11, int i12, zzbh<?> zzbhVar, zzr zzrVar) {
        zzbe zzbeVar = (zzbe) zzbhVar;
        int zzb = zzb(bArr, i11, zzrVar);
        while (true) {
            zzbeVar.zzac(zzrVar.zzdz);
            if (zzb >= i12) {
                break;
            }
            int zzb2 = zzb(bArr, zzb, zzrVar);
            if (i10 != zzrVar.zzdz) {
                break;
            }
            zzb = zzb(bArr, zzb2, zzrVar);
        }
        return zzb;
    }

    static int zzc(byte[] bArr, int i10, zzr zzrVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            zzrVar.zzea = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | ((b10 & Ascii.DEL) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            i13 += 7;
            j11 |= (r10 & Ascii.DEL) << i13;
            b10 = bArr[i12];
            i12 = i14;
        }
        zzrVar.zzea = j11;
        return i12;
    }

    static double zzd(byte[] bArr, int i10) {
        return Double.longBitsToDouble(zzc(bArr, i10));
    }

    static float zze(byte[] bArr, int i10) {
        return Float.intBitsToFloat(zzb(bArr, i10));
    }

    static int zzf(byte[] bArr, int i10, zzr zzrVar) {
        int zzb = zzb(bArr, i10, zzrVar);
        int i11 = zzrVar.zzdz;
        if (i11 < 0) {
            throw zzbk.zzbq();
        }
        if (i11 > bArr.length - zzb) {
            throw zzbk.zzbp();
        }
        if (i11 == 0) {
            zzrVar.zzeb = zzw.zzeg;
            return zzb;
        }
        zzrVar.zzeb = zzw.zzc(bArr, zzb, i11);
        return zzb + i11;
    }

    static int zzb(int i10, byte[] bArr, int i11, int i12, zzdr zzdrVar, zzr zzrVar) {
        if ((i10 >>> 3) == 0) {
            throw zzbk.zzbr();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int zzc = zzc(bArr, i11, zzrVar);
            zzdrVar.zzc(i10, Long.valueOf(zzrVar.zzea));
            return zzc;
        }
        if (i13 == 1) {
            zzdrVar.zzc(i10, Long.valueOf(zzc(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int zzb = zzb(bArr, i11, zzrVar);
            int i14 = zzrVar.zzdz;
            if (i14 < 0) {
                throw zzbk.zzbq();
            }
            if (i14 > bArr.length - zzb) {
                throw zzbk.zzbp();
            }
            zzdrVar.zzc(i10, i14 == 0 ? zzw.zzeg : zzw.zzc(bArr, zzb, i14));
            return zzb + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzbk.zzbr();
            }
            zzdrVar.zzc(i10, Integer.valueOf(zzb(bArr, i11)));
            return i11 + 4;
        }
        zzdr zzdi = zzdr.zzdi();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int zzb2 = zzb(bArr, i11, zzrVar);
            int i17 = zzrVar.zzdz;
            i16 = i17;
            if (i17 == i15) {
                i11 = zzb2;
                break;
            }
            int zzb3 = zzb(i16, bArr, zzb2, i12, zzdi, zzrVar);
            i16 = i17;
            i11 = zzb3;
        }
        if (i11 > i12 || i16 != i15) {
            throw zzbk.zzbt();
        }
        zzdrVar.zzc(i10, zzdi);
        return i11;
    }

    static long zzc(byte[] bArr, int i10) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    static int zzd(byte[] bArr, int i10, zzr zzrVar) {
        int zzb = zzb(bArr, i10, zzrVar);
        int i11 = zzrVar.zzdz;
        if (i11 < 0) {
            throw zzbk.zzbq();
        }
        if (i11 == 0) {
            zzrVar.zzeb = "";
            return zzb;
        }
        zzrVar.zzeb = new String(bArr, zzb, i11, zzbd.UTF_8);
        return zzb + i11;
    }

    static int zze(byte[] bArr, int i10, zzr zzrVar) {
        int zzb = zzb(bArr, i10, zzrVar);
        int i11 = zzrVar.zzdz;
        if (i11 < 0) {
            throw zzbk.zzbq();
        }
        if (i11 == 0) {
            zzrVar.zzeb = "";
            return zzb;
        }
        zzrVar.zzeb = zzea.zzh(bArr, zzb, i11);
        return zzb + i11;
    }

    static int zzb(int i10, byte[] bArr, int i11, int i12, zzr zzrVar) {
        if ((i10 >>> 3) == 0) {
            throw zzbk.zzbr();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return zzc(bArr, i11, zzrVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zzb(bArr, i11, zzrVar) + zzrVar.zzdz;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw zzbk.zzbr();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zzb(bArr, i11, zzrVar);
            i15 = zzrVar.zzdz;
            if (i15 == i14) {
                break;
            }
            i11 = zzb(i15, bArr, i11, i12, zzrVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw zzbk.zzbt();
        }
        return i11;
    }

    static int zzb(int i10, byte[] bArr, int i11, zzr zzrVar) {
        int i12;
        int i13 = i10 & j3.f23712d;
        int i14 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            i12 = b10 << 7;
        } else {
            int i15 = i13 | ((b10 & Ascii.DEL) << 7);
            int i16 = i11 + 2;
            byte b11 = bArr[i14];
            if (b11 >= 0) {
                zzrVar.zzdz = i15 | (b11 << Ascii.SO);
                return i16;
            }
            i13 = i15 | ((b11 & Ascii.DEL) << 14);
            i14 = i11 + 3;
            byte b12 = bArr[i16];
            if (b12 >= 0) {
                i12 = b12 << Ascii.NAK;
            } else {
                int i17 = i13 | ((b12 & Ascii.DEL) << 21);
                int i18 = i11 + 4;
                byte b13 = bArr[i14];
                if (b13 >= 0) {
                    zzrVar.zzdz = i17 | (b13 << Ascii.FS);
                    return i18;
                }
                int i19 = i17 | ((b13 & Ascii.DEL) << 28);
                while (true) {
                    int i20 = i18 + 1;
                    if (bArr[i18] >= 0) {
                        zzrVar.zzdz = i19;
                        return i20;
                    }
                    i18 = i20;
                }
            }
        }
        zzrVar.zzdz = i13 | i12;
        return i14;
    }

    static int zzb(zzda<?> zzdaVar, int i10, byte[] bArr, int i11, int i12, zzbh<?> zzbhVar, zzr zzrVar) {
        int zzb = zzb(zzdaVar, bArr, i11, i12, zzrVar);
        while (true) {
            zzbhVar.add(zzrVar.zzeb);
            if (zzb >= i12) {
                break;
            }
            int zzb2 = zzb(bArr, zzb, zzrVar);
            if (i10 != zzrVar.zzdz) {
                break;
            }
            zzb = zzb(zzdaVar, bArr, zzb2, i12, zzrVar);
        }
        return zzb;
    }

    static int zzb(zzda zzdaVar, byte[] bArr, int i10, int i11, int i12, zzr zzrVar) {
        zzco zzcoVar = (zzco) zzdaVar;
        Object newInstance = zzcoVar.newInstance();
        int zzb = zzcoVar.zzb((zzco) newInstance, bArr, i10, i11, i12, zzrVar);
        zzcoVar.zzd(newInstance);
        zzrVar.zzeb = newInstance;
        return zzb;
    }

    static int zzb(zzda zzdaVar, byte[] bArr, int i10, int i11, zzr zzrVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zzb(i13, bArr, i12, zzrVar);
            i13 = zzrVar.zzdz;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw zzbk.zzbp();
        }
        Object newInstance = zzdaVar.newInstance();
        int i15 = i13 + i14;
        zzdaVar.zzb(newInstance, bArr, i14, i15, zzrVar);
        zzdaVar.zzd(newInstance);
        zzrVar.zzeb = newInstance;
        return i15;
    }

    static int zzb(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16);
    }

    static int zzb(byte[] bArr, int i10, zzbh<?> zzbhVar, zzr zzrVar) {
        zzbe zzbeVar = (zzbe) zzbhVar;
        int zzb = zzb(bArr, i10, zzrVar);
        int i11 = zzrVar.zzdz + zzb;
        while (zzb < i11) {
            zzb = zzb(bArr, zzb, zzrVar);
            zzbeVar.zzac(zzrVar.zzdz);
        }
        if (zzb == i11) {
            return zzb;
        }
        throw zzbk.zzbp();
    }

    static int zzb(byte[] bArr, int i10, zzr zzrVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzb(b10, bArr, i11, zzrVar);
        }
        zzrVar.zzdz = b10;
        return i11;
    }
}
