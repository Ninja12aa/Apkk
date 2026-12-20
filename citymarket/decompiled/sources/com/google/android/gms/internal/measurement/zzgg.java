package com.google.android.gms.internal.measurement;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
final class zzgg {
    static int zza(byte[] bArr, int i10, zzgf zzgfVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzb(b10, bArr, i11, zzgfVar);
        }
        zzgfVar.zza = b10;
        return i11;
    }

    static int zzb(int i10, byte[] bArr, int i11, zzgf zzgfVar) {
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
                zzgfVar.zza = i15 | (b11 << Ascii.SO);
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
                    zzgfVar.zza = i17 | (b13 << Ascii.FS);
                    return i18;
                }
                int i19 = i17 | ((b13 & Ascii.DEL) << 28);
                while (true) {
                    int i20 = i18 + 1;
                    if (bArr[i18] >= 0) {
                        zzgfVar.zza = i19;
                        return i20;
                    }
                    i18 = i20;
                }
            }
        }
        zzgfVar.zza = i13 | i12;
        return i14;
    }

    static int zzc(byte[] bArr, int i10, zzgf zzgfVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            zzgfVar.zzb = j10;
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
        zzgfVar.zzb = j11;
        return i12;
    }

    static int zzd(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16);
    }

    static long zze(byte[] bArr, int i10) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    static int zzf(byte[] bArr, int i10, zzgf zzgfVar) {
        int zza = zza(bArr, i10, zzgfVar);
        int i11 = zzgfVar.zza;
        if (i11 < 0) {
            throw zzib.zzb();
        }
        if (i11 == 0) {
            zzgfVar.zzc = "";
            return zza;
        }
        zzgfVar.zzc = new String(bArr, zza, i11, zzhz.zza);
        return zza + i11;
    }

    static int zzg(byte[] bArr, int i10, zzgf zzgfVar) {
        int zza = zza(bArr, i10, zzgfVar);
        int i11 = zzgfVar.zza;
        if (i11 < 0) {
            throw zzib.zzb();
        }
        if (i11 == 0) {
            zzgfVar.zzc = "";
            return zza;
        }
        zzgfVar.zzc = zzkk.zze(bArr, zza, i11);
        return zza + i11;
    }

    static int zzh(byte[] bArr, int i10, zzgf zzgfVar) {
        int zza = zza(bArr, i10, zzgfVar);
        int i11 = zzgfVar.zza;
        if (i11 < 0) {
            throw zzib.zzb();
        }
        if (i11 > bArr.length - zza) {
            throw zzib.zza();
        }
        if (i11 == 0) {
            zzgfVar.zzc = zzgr.zzb;
            return zza;
        }
        zzgfVar.zzc = zzgr.zzj(bArr, zza, i11);
        return zza + i11;
    }

    static int zzi(zzjh zzjhVar, byte[] bArr, int i10, int i11, zzgf zzgfVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zzb(i13, bArr, i12, zzgfVar);
            i13 = zzgfVar.zza;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw zzib.zza();
        }
        Object zza = zzjhVar.zza();
        int i15 = i13 + i14;
        zzjhVar.zzh(zza, bArr, i14, i15, zzgfVar);
        zzjhVar.zzi(zza);
        zzgfVar.zzc = zza;
        return i15;
    }

    static int zzj(zzjh zzjhVar, byte[] bArr, int i10, int i11, int i12, zzgf zzgfVar) {
        zziz zzizVar = (zziz) zzjhVar;
        Object zza = zzizVar.zza();
        int zzg = zzizVar.zzg(zza, bArr, i10, i11, i12, zzgfVar);
        zzizVar.zzi(zza);
        zzgfVar.zzc = zza;
        return zzg;
    }

    static int zzk(int i10, byte[] bArr, int i11, int i12, zzhy<?> zzhyVar, zzgf zzgfVar) {
        zzhs zzhsVar = (zzhs) zzhyVar;
        int zza = zza(bArr, i11, zzgfVar);
        while (true) {
            zzhsVar.zzh(zzgfVar.zza);
            if (zza >= i12) {
                break;
            }
            int zza2 = zza(bArr, zza, zzgfVar);
            if (i10 != zzgfVar.zza) {
                break;
            }
            zza = zza(bArr, zza2, zzgfVar);
        }
        return zza;
    }

    static int zzl(byte[] bArr, int i10, zzhy<?> zzhyVar, zzgf zzgfVar) {
        zzhs zzhsVar = (zzhs) zzhyVar;
        int zza = zza(bArr, i10, zzgfVar);
        int i11 = zzgfVar.zza + zza;
        while (zza < i11) {
            zza = zza(bArr, zza, zzgfVar);
            zzhsVar.zzh(zzgfVar.zza);
        }
        if (zza == i11) {
            return zza;
        }
        throw zzib.zza();
    }

    static int zzm(zzjh<?> zzjhVar, int i10, byte[] bArr, int i11, int i12, zzhy<?> zzhyVar, zzgf zzgfVar) {
        int zzi = zzi(zzjhVar, bArr, i11, i12, zzgfVar);
        while (true) {
            zzhyVar.add(zzgfVar.zzc);
            if (zzi >= i12) {
                break;
            }
            int zza = zza(bArr, zzi, zzgfVar);
            if (i10 != zzgfVar.zza) {
                break;
            }
            zzi = zzi(zzjhVar, bArr, zza, i12, zzgfVar);
        }
        return zzi;
    }

    static int zzn(int i10, byte[] bArr, int i11, int i12, zzjw zzjwVar, zzgf zzgfVar) {
        if ((i10 >>> 3) == 0) {
            throw zzib.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int zzc = zzc(bArr, i11, zzgfVar);
            zzjwVar.zzh(i10, Long.valueOf(zzgfVar.zzb));
            return zzc;
        }
        if (i13 == 1) {
            zzjwVar.zzh(i10, Long.valueOf(zze(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int zza = zza(bArr, i11, zzgfVar);
            int i14 = zzgfVar.zza;
            if (i14 < 0) {
                throw zzib.zzb();
            }
            if (i14 > bArr.length - zza) {
                throw zzib.zza();
            }
            zzjwVar.zzh(i10, i14 == 0 ? zzgr.zzb : zzgr.zzj(bArr, zza, i14));
            return zza + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzib.zzc();
            }
            zzjwVar.zzh(i10, Integer.valueOf(zzd(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        zzjw zzb = zzjw.zzb();
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int zza2 = zza(bArr, i11, zzgfVar);
            int i17 = zzgfVar.zza;
            i16 = i17;
            if (i17 == i15) {
                i11 = zza2;
                break;
            }
            int zzn = zzn(i16, bArr, zza2, i12, zzb, zzgfVar);
            i16 = i17;
            i11 = zzn;
        }
        if (i11 > i12 || i16 != i15) {
            throw zzib.zze();
        }
        zzjwVar.zzh(i10, zzb);
        return i11;
    }
}
