package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzyi {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzyh zzyhVar) throws zzaae {
        int zzj = zzj(bArr, i, zzyhVar);
        int i2 = zzyhVar.zza;
        if (i2 < 0) {
            throw zzaae.zzf();
        }
        if (i2 > bArr.length - zzj) {
            throw zzaae.zzi();
        }
        if (i2 == 0) {
            zzyhVar.zzc = zzyu.zzb;
            return zzj;
        }
        zzyhVar.zzc = zzyu.zzo(bArr, zzj, i2);
        return zzj + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzabl zzablVar, byte[] bArr, int i, int i2, int i3, zzyh zzyhVar) throws IOException {
        zzabc zzabcVar = (zzabc) zzablVar;
        Object zze = zzabcVar.zze();
        int zzc = zzabcVar.zzc(zze, bArr, i, i2, i3, zzyhVar);
        zzabcVar.zzf(zze);
        zzyhVar.zzc = zze;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(zzabl zzablVar, byte[] bArr, int i, int i2, zzyh zzyhVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzk(i4, bArr, i3, zzyhVar);
            i4 = zzyhVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzaae.zzi();
        }
        Object zze = zzablVar.zze();
        int i6 = i4 + i5;
        zzablVar.zzi(zze, bArr, i5, i6, zzyhVar);
        zzablVar.zzf(zze);
        zzyhVar.zzc = zze;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzabl<?> zzablVar, int i, byte[] bArr, int i2, int i3, zzaab<?> zzaabVar, zzyh zzyhVar) throws IOException {
        int zzd = zzd(zzablVar, bArr, i2, i3, zzyhVar);
        zzaabVar.add(zzyhVar.zzc);
        while (zzd < i3) {
            int zzj = zzj(bArr, zzd, zzyhVar);
            if (i != zzyhVar.zza) {
                break;
            }
            zzd = zzd(zzablVar, bArr, zzj, i3, zzyhVar);
            zzaabVar.add(zzyhVar.zzc);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i, zzaab<?> zzaabVar, zzyh zzyhVar) throws IOException {
        zzzx zzzxVar = (zzzx) zzaabVar;
        int zzj = zzj(bArr, i, zzyhVar);
        int i2 = zzyhVar.zza + zzj;
        while (zzj < i2) {
            zzj = zzj(bArr, zzj, zzyhVar);
            zzzxVar.zzf(zzyhVar.zza);
        }
        if (zzj == i2) {
            return zzj;
        }
        throw zzaae.zzi();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(byte[] bArr, int i, zzyh zzyhVar) throws zzaae {
        int zzj = zzj(bArr, i, zzyhVar);
        int i2 = zzyhVar.zza;
        if (i2 < 0) {
            throw zzaae.zzf();
        }
        if (i2 == 0) {
            zzyhVar.zzc = "";
            return zzj;
        }
        zzyhVar.zzc = new String(bArr, zzj, i2, zzaac.zza);
        return zzj + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(byte[] bArr, int i, zzyh zzyhVar) throws zzaae {
        int zzj = zzj(bArr, i, zzyhVar);
        int i2 = zzyhVar.zza;
        if (i2 < 0) {
            throw zzaae.zzf();
        }
        if (i2 == 0) {
            zzyhVar.zzc = "";
            return zzj;
        }
        zzyhVar.zzc = zzaco.zzd(bArr, zzj, i2);
        return zzj + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i, byte[] bArr, int i2, int i3, zzaca zzacaVar, zzyh zzyhVar) throws zzaae {
        if ((i >>> 3) == 0) {
            throw zzaae.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int zzm = zzm(bArr, i2, zzyhVar);
            zzacaVar.zzh(i, Long.valueOf(zzyhVar.zzb));
            return zzm;
        }
        if (i4 == 1) {
            zzacaVar.zzh(i, Long.valueOf(zzn(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int zzj = zzj(bArr, i2, zzyhVar);
            int i5 = zzyhVar.zza;
            if (i5 < 0) {
                throw zzaae.zzf();
            }
            if (i5 > bArr.length - zzj) {
                throw zzaae.zzi();
            }
            if (i5 == 0) {
                zzacaVar.zzh(i, zzyu.zzb);
            } else {
                zzacaVar.zzh(i, zzyu.zzo(bArr, zzj, i5));
            }
            return zzj + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzacaVar.zzh(i, Integer.valueOf(zzb(bArr, i2)));
                return i2 + 4;
            }
            throw zzaae.zzc();
        }
        int i6 = (i & (-8)) | 4;
        zzaca zze = zzaca.zze();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int zzj2 = zzj(bArr, i2, zzyhVar);
            int i8 = zzyhVar.zza;
            if (i8 == i6) {
                i7 = i8;
                i2 = zzj2;
                break;
            }
            i7 = i8;
            i2 = zzi(i8, bArr, zzj2, i3, zze, zzyhVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzaae.zzg();
        }
        zzacaVar.zzh(i, zze);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(byte[] bArr, int i, zzyh zzyhVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzk(b, bArr, i2, zzyhVar);
        }
        zzyhVar.zza = b;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, byte[] bArr, int i2, zzyh zzyhVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzyhVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzyhVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzyhVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzyhVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzyhVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(int i, byte[] bArr, int i2, int i3, zzaab<?> zzaabVar, zzyh zzyhVar) {
        zzzx zzzxVar = (zzzx) zzaabVar;
        int zzj = zzj(bArr, i2, zzyhVar);
        zzzxVar.zzf(zzyhVar.zza);
        while (zzj < i3) {
            int zzj2 = zzj(bArr, zzj, zzyhVar);
            if (i != zzyhVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzyhVar);
            zzzxVar.zzf(zzyhVar.zza);
        }
        return zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(byte[] bArr, int i, zzyh zzyhVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzyhVar.zzb = j;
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
        zzyhVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzn(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
