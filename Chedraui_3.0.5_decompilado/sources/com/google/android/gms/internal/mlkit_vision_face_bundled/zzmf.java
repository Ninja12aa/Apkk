package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzmf {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzme zzmeVar) throws zzoa {
        int zzj = zzj(bArr, i, zzmeVar);
        int i2 = zzmeVar.zza;
        if (i2 >= 0) {
            if (i2 > bArr.length - zzj) {
                throw zzoa.zzg();
            }
            if (i2 == 0) {
                zzmeVar.zzc = zzmr.zzb;
                return zzj;
            }
            zzmeVar.zzc = zzmr.zzl(bArr, zzj, i2);
            return zzj + i2;
        }
        throw zzoa.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzph zzphVar, byte[] bArr, int i, int i2, int i3, zzme zzmeVar) throws IOException {
        zzoy zzoyVar = (zzoy) zzphVar;
        Object zze = zzoyVar.zze();
        int zzc = zzoyVar.zzc(zze, bArr, i, i2, i3, zzmeVar);
        zzoyVar.zzf(zze);
        zzmeVar.zzc = zze;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(zzph zzphVar, byte[] bArr, int i, int i2, zzme zzmeVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzk(i4, bArr, i3, zzmeVar);
            i4 = zzmeVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzoa.zzg();
        }
        Object zze = zzphVar.zze();
        int i6 = i4 + i5;
        zzphVar.zzh(zze, bArr, i5, i6, zzmeVar);
        zzphVar.zzf(zze);
        zzmeVar.zzc = zze;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzph<?> zzphVar, int i, byte[] bArr, int i2, int i3, zznx<?> zznxVar, zzme zzmeVar) throws IOException {
        int zzd = zzd(zzphVar, bArr, i2, i3, zzmeVar);
        zznxVar.add(zzmeVar.zzc);
        while (zzd < i3) {
            int zzj = zzj(bArr, zzd, zzmeVar);
            if (i != zzmeVar.zza) {
                break;
            }
            zzd = zzd(zzphVar, bArr, zzj, i3, zzmeVar);
            zznxVar.add(zzmeVar.zzc);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i, zznx<?> zznxVar, zzme zzmeVar) throws IOException {
        zznt zzntVar = (zznt) zznxVar;
        int zzj = zzj(bArr, i, zzmeVar);
        int i2 = zzmeVar.zza + zzj;
        while (zzj < i2) {
            zzj = zzj(bArr, zzj, zzmeVar);
            zzntVar.zzf(zzmeVar.zza);
        }
        if (zzj == i2) {
            return zzj;
        }
        throw zzoa.zzg();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(byte[] bArr, int i, zzme zzmeVar) throws zzoa {
        int zzj = zzj(bArr, i, zzmeVar);
        int i2 = zzmeVar.zza;
        if (i2 < 0) {
            throw zzoa.zzd();
        }
        if (i2 == 0) {
            zzmeVar.zzc = "";
            return zzj;
        }
        zzmeVar.zzc = new String(bArr, zzj, i2, zzny.zza);
        return zzj + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(byte[] bArr, int i, zzme zzmeVar) throws zzoa {
        int zzj = zzj(bArr, i, zzmeVar);
        int i2 = zzmeVar.zza;
        if (i2 < 0) {
            throw zzoa.zzd();
        }
        if (i2 == 0) {
            zzmeVar.zzc = "";
            return zzj;
        }
        zzmeVar.zzc = zzqk.zzd(bArr, zzj, i2);
        return zzj + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i, byte[] bArr, int i2, int i3, zzpw zzpwVar, zzme zzmeVar) throws zzoa {
        if ((i >>> 3) == 0) {
            throw zzoa.zzb();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int zzm = zzm(bArr, i2, zzmeVar);
            zzpwVar.zzh(i, Long.valueOf(zzmeVar.zzb));
            return zzm;
        }
        if (i4 == 1) {
            zzpwVar.zzh(i, Long.valueOf(zzo(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int zzj = zzj(bArr, i2, zzmeVar);
            int i5 = zzmeVar.zza;
            if (i5 >= 0) {
                if (i5 > bArr.length - zzj) {
                    throw zzoa.zzg();
                }
                if (i5 == 0) {
                    zzpwVar.zzh(i, zzmr.zzb);
                } else {
                    zzpwVar.zzh(i, zzmr.zzl(bArr, zzj, i5));
                }
                return zzj + i5;
            }
            throw zzoa.zzd();
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzpwVar.zzh(i, Integer.valueOf(zzb(bArr, i2)));
                return i2 + 4;
            }
            throw zzoa.zzb();
        }
        int i6 = (i & (-8)) | 4;
        zzpw zze = zzpw.zze();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int zzj2 = zzj(bArr, i2, zzmeVar);
            int i8 = zzmeVar.zza;
            if (i8 == i6) {
                i7 = i8;
                i2 = zzj2;
                break;
            }
            i7 = i8;
            i2 = zzi(i8, bArr, zzj2, i3, zze, zzmeVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzoa.zze();
        }
        zzpwVar.zzh(i, zze);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(byte[] bArr, int i, zzme zzmeVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzk(b, bArr, i2, zzmeVar);
        }
        zzmeVar.zza = b;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, byte[] bArr, int i2, zzme zzmeVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzmeVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzmeVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzmeVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzmeVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzmeVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(int i, byte[] bArr, int i2, int i3, zznx<?> zznxVar, zzme zzmeVar) {
        zznt zzntVar = (zznt) zznxVar;
        int zzj = zzj(bArr, i2, zzmeVar);
        zzntVar.zzf(zzmeVar.zza);
        while (zzj < i3) {
            int zzj2 = zzj(bArr, zzj, zzmeVar);
            if (i != zzmeVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzmeVar);
            zzntVar.zzf(zzmeVar.zza);
        }
        return zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(byte[] bArr, int i, zzme zzmeVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzmeVar.zzb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & ByteCompanionObject.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzmeVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzo(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(int i, byte[] bArr, int i2, int i3, zzme zzmeVar) throws zzoa {
        if ((i >>> 3) == 0) {
            throw zzoa.zzb();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzm(bArr, i2, zzmeVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzj(bArr, i2, zzmeVar) + zzmeVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzoa.zzb();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zzj(bArr, i2, zzmeVar);
            i6 = zzmeVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zzn(i6, bArr, i2, i3, zzmeVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzoa.zze();
        }
        return i2;
    }
}
