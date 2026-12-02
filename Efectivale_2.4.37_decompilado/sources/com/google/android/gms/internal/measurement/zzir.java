package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzir {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i6, zziq zziqVar) {
        int zzj = zzj(bArr, i6, zziqVar);
        int i7 = zziqVar.zza;
        if (i7 >= 0) {
            if (i7 <= bArr.length - zzj) {
                if (i7 == 0) {
                    zziqVar.zzc = zzjd.zzb;
                    return zzj;
                }
                zziqVar.zzc = zzjd.zzl(bArr, zzj, i7);
                return zzj + i7;
            }
            throw zzko.zzf();
        }
        throw zzko.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i6) {
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzlw zzlwVar, byte[] bArr, int i6, int i7, int i8, zziq zziqVar) {
        zzlo zzloVar = (zzlo) zzlwVar;
        Object zze = zzloVar.zze();
        int zzc = zzloVar.zzc(zze, bArr, i6, i7, i8, zziqVar);
        zzloVar.zzf(zze);
        zziqVar.zzc = zze;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(zzlw zzlwVar, byte[] bArr, int i6, int i7, zziq zziqVar) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = zzk(i9, bArr, i8, zziqVar);
            i9 = zziqVar.zza;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            Object zze = zzlwVar.zze();
            int i11 = i10 + i9;
            zzlwVar.zzh(zze, bArr, i10, i11, zziqVar);
            zzlwVar.zzf(zze);
            zziqVar.zzc = zze;
            return i11;
        }
        throw zzko.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzlw zzlwVar, int i6, byte[] bArr, int i7, int i8, zzkl zzklVar, zziq zziqVar) {
        int zzd = zzd(zzlwVar, bArr, i7, i8, zziqVar);
        zzklVar.add(zziqVar.zzc);
        while (zzd < i8) {
            int zzj = zzj(bArr, zzd, zziqVar);
            if (i6 != zziqVar.zza) {
                break;
            }
            zzd = zzd(zzlwVar, bArr, zzj, i8, zziqVar);
            zzklVar.add(zziqVar.zzc);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i6, zzkl zzklVar, zziq zziqVar) {
        zzkf zzkfVar = (zzkf) zzklVar;
        int zzj = zzj(bArr, i6, zziqVar);
        int i7 = zziqVar.zza + zzj;
        while (zzj < i7) {
            zzj = zzj(bArr, zzj, zziqVar);
            zzkfVar.zzh(zziqVar.zza);
        }
        if (zzj == i7) {
            return zzj;
        }
        throw zzko.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(byte[] bArr, int i6, zziq zziqVar) {
        int zzj = zzj(bArr, i6, zziqVar);
        int i7 = zziqVar.zza;
        if (i7 >= 0) {
            if (i7 == 0) {
                zziqVar.zzc = "";
                return zzj;
            }
            zziqVar.zzc = new String(bArr, zzj, i7, zzkm.zzb);
            return zzj + i7;
        }
        throw zzko.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(byte[] bArr, int i6, zziq zziqVar) {
        int zzj = zzj(bArr, i6, zziqVar);
        int i7 = zziqVar.zza;
        if (i7 >= 0) {
            if (i7 == 0) {
                zziqVar.zzc = "";
                return zzj;
            }
            zziqVar.zzc = zznc.zzd(bArr, zzj, i7);
            return zzj + i7;
        }
        throw zzko.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i6, byte[] bArr, int i7, int i8, zzmo zzmoVar, zziq zziqVar) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                zzmoVar.zzh(i6, Integer.valueOf(zzb(bArr, i7)));
                                return i7 + 4;
                            }
                            throw zzko.zzb();
                        }
                        int i10 = (i6 & (-8)) | 4;
                        zzmo zze = zzmo.zze();
                        int i11 = 0;
                        while (true) {
                            if (i7 >= i8) {
                                break;
                            }
                            int zzj = zzj(bArr, i7, zziqVar);
                            i11 = zziqVar.zza;
                            if (i11 == i10) {
                                i7 = zzj;
                                break;
                            }
                            i7 = zzi(i11, bArr, zzj, i8, zze, zziqVar);
                        }
                        if (i7 <= i8 && i11 == i10) {
                            zzmoVar.zzh(i6, zze);
                            return i7;
                        }
                        throw zzko.zze();
                    }
                    int zzj2 = zzj(bArr, i7, zziqVar);
                    int i12 = zziqVar.zza;
                    if (i12 >= 0) {
                        if (i12 <= bArr.length - zzj2) {
                            if (i12 == 0) {
                                zzmoVar.zzh(i6, zzjd.zzb);
                            } else {
                                zzmoVar.zzh(i6, zzjd.zzl(bArr, zzj2, i12));
                            }
                            return zzj2 + i12;
                        }
                        throw zzko.zzf();
                    }
                    throw zzko.zzd();
                }
                zzmoVar.zzh(i6, Long.valueOf(zzn(bArr, i7)));
                return i7 + 8;
            }
            int zzm = zzm(bArr, i7, zziqVar);
            zzmoVar.zzh(i6, Long.valueOf(zziqVar.zzb));
            return zzm;
        }
        throw zzko.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(byte[] bArr, int i6, zziq zziqVar) {
        int i7 = i6 + 1;
        byte b7 = bArr[i6];
        if (b7 >= 0) {
            zziqVar.zza = b7;
            return i7;
        }
        return zzk(b7, bArr, i7, zziqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i6, byte[] bArr, int i7, zziq zziqVar) {
        int i8 = i6 & 127;
        int i9 = i7 + 1;
        byte b7 = bArr[i7];
        if (b7 >= 0) {
            zziqVar.zza = i8 | (b7 << 7);
            return i9;
        }
        int i10 = i8 | ((b7 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b8 = bArr[i9];
        if (b8 >= 0) {
            zziqVar.zza = i10 | (b8 << 14);
            return i11;
        }
        int i12 = i10 | ((b8 & Byte.MAX_VALUE) << 14);
        int i13 = i7 + 3;
        byte b9 = bArr[i11];
        if (b9 >= 0) {
            zziqVar.zza = i12 | (b9 << 21);
            return i13;
        }
        int i14 = i12 | ((b9 & Byte.MAX_VALUE) << 21);
        int i15 = i7 + 4;
        byte b10 = bArr[i13];
        if (b10 >= 0) {
            zziqVar.zza = i14 | (b10 << 28);
            return i15;
        }
        int i16 = i14 | ((b10 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] < 0) {
                i15 = i17;
            } else {
                zziqVar.zza = i16;
                return i17;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(int i6, byte[] bArr, int i7, int i8, zzkl zzklVar, zziq zziqVar) {
        zzkf zzkfVar = (zzkf) zzklVar;
        int zzj = zzj(bArr, i7, zziqVar);
        zzkfVar.zzh(zziqVar.zza);
        while (zzj < i8) {
            int zzj2 = zzj(bArr, zzj, zziqVar);
            if (i6 != zziqVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zziqVar);
            zzkfVar.zzh(zziqVar.zza);
        }
        return zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(byte[] bArr, int i6, zziq zziqVar) {
        int i7 = i6 + 1;
        long j6 = bArr[i6];
        if (j6 >= 0) {
            zziqVar.zzb = j6;
            return i7;
        }
        int i8 = i6 + 2;
        byte b7 = bArr[i7];
        long j7 = (j6 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i9 = 7;
        while (b7 < 0) {
            int i10 = i8 + 1;
            i9 += 7;
            j7 |= (r10 & Byte.MAX_VALUE) << i9;
            b7 = bArr[i8];
            i8 = i10;
        }
        zziqVar.zzb = j7;
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzn(byte[] bArr, int i6) {
        return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
    }
}
