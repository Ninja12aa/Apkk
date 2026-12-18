package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzhx {
    public static final /* synthetic */ int zza = 0;
    private static final zzil zzb;

    static {
        int i = zzet.zza;
        zzb = new zzin();
    }

    public static void zzA(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzD(i, list, z);
    }

    public static void zzB(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzF(i, list, z);
    }

    public static void zzC(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzK(i, list, z);
    }

    public static void zzD(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzM(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int zza(int i, zzhm zzhmVar, zzhw zzhwVar) {
        int zzy = zzfo.zzy(i << 3);
        return zzy + zzy + ((zzer) zzhmVar).zzi(zzhwVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgh) {
            zzgh zzghVar = (zzgh) list;
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(zzghVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzfo.zzy(i << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzfo.zzy(i << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgh) {
            zzgh zzghVar = (zzgh) list;
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(zzghVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzha) {
            zzha zzhaVar = (zzha) list;
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(zzhaVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgh) {
            zzgh zzghVar = (zzgh) list;
            i = 0;
            while (i2 < size) {
                int zze = zzghVar.zze(i2);
                i += zzfo.zzy((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += zzfo.zzy((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzha) {
            zzha zzhaVar = (zzha) list;
            i = 0;
            while (i2 < size) {
                long zze = zzhaVar.zze(i2);
                i += zzfo.zzz((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = ((Long) list.get(i2)).longValue();
                i += zzfo.zzz((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgh) {
            zzgh zzghVar = (zzgh) list;
            i = 0;
            while (i2 < size) {
                i += zzfo.zzy(zzghVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzfo.zzy(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzha) {
            zzha zzhaVar = (zzha) list;
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(zzhaVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzfo.zzz(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzil zzm() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzn(Object obj, int i, int i2, Object obj2, zzil zzilVar) {
        if (obj2 == null) {
            obj2 = zzilVar.zza(obj);
        }
        ((zzim) obj2).zzj(i << 3, Long.valueOf(i2));
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzo(zzfu zzfuVar, Object obj, Object obj2) {
        if (((zzgd) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzp(zzil zzilVar, Object obj, Object obj2) {
        zzgg zzggVar = (zzgg) obj;
        zzim zzimVar = zzggVar.zzc;
        zzim zzimVar2 = ((zzgg) obj2).zzc;
        if (!zzim.zzc().equals(zzimVar2)) {
            if (zzim.zzc().equals(zzimVar)) {
                zzimVar = zzim.zze(zzimVar, zzimVar2);
            } else {
                zzimVar.zzd(zzimVar2);
            }
        }
        zzggVar.zzc = zzimVar;
    }

    public static void zzq(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzc(i, list, z);
    }

    public static void zzr(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzg(i, list, z);
    }

    public static void zzs(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzj(i, list, z);
    }

    public static void zzt(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzl(i, list, z);
    }

    public static void zzu(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzn(i, list, z);
    }

    public static void zzv(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzp(i, list, z);
    }

    public static void zzw(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzs(i, list, z);
    }

    public static void zzx(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzu(i, list, z);
    }

    public static void zzy(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzz(i, list, z);
    }

    public static void zzz(int i, List list, zzjd zzjdVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjdVar.zzB(i, list, z);
    }
}
