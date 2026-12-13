package com.google.android.recaptcha.internal;

import U4.e;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzoy {
    public static final /* synthetic */ int zza = 0;
    private static final zzpl zzb;

    static {
        int i9 = zzos.zza;
        zzb = new zzpn();
    }

    public static void zzA(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzA(i9, list, z8);
    }

    public static void zzB(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzC(i9, list, z8);
    }

    public static void zzC(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzE(i9, list, z8);
    }

    public static void zzD(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzJ(i9, list, z8);
    }

    public static void zzE(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzL(i9, list, z8);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzne)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzln.zzB(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        zzne zzneVar = (zzne) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzln.zzB(zzneVar.zze(i9));
            i9++;
        }
        return i11;
    }

    public static int zzb(int i9, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzln.zzA(i9 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i9, List list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzln.zzA(i9 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzne)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzln.zzB(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        zzne zzneVar = (zzne) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzln.zzB(zzneVar.zze(i9));
            i9++;
        }
        return i11;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zznx)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzln.zzB(((Long) list.get(i9)).longValue());
                i9++;
            }
            return i10;
        }
        zznx zznxVar = (zznx) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzln.zzB(zznxVar.zze(i9));
            i9++;
        }
        return i11;
    }

    public static int zzh(int i9, Object obj, zzow zzowVar) {
        int i10 = i9 << 3;
        if (!(obj instanceof zznt)) {
            return zzln.zzy((zzoi) obj, zzowVar) + zzln.zzA(i10);
        }
        int zzA = zzln.zzA(i10);
        int zza2 = ((zznt) obj).zza();
        return e.d(zza2, zza2, zzA);
    }

    public static int zzi(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzne)) {
            int i10 = 0;
            while (i9 < size) {
                int intValue = ((Integer) list.get(i9)).intValue();
                i10 += zzln.zzA((intValue >> 31) ^ (intValue + intValue));
                i9++;
            }
            return i10;
        }
        zzne zzneVar = (zzne) list;
        int i11 = 0;
        while (i9 < size) {
            int zze = zzneVar.zze(i9);
            i11 += zzln.zzA((zze >> 31) ^ (zze + zze));
            i9++;
        }
        return i11;
    }

    public static int zzj(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zznx)) {
            int i10 = 0;
            while (i9 < size) {
                long longValue = ((Long) list.get(i9)).longValue();
                i10 += zzln.zzB((longValue >> 63) ^ (longValue + longValue));
                i9++;
            }
            return i10;
        }
        zznx zznxVar = (zznx) list;
        int i11 = 0;
        while (i9 < size) {
            long zze = zznxVar.zze(i9);
            i11 += zzln.zzB((zze >> 63) ^ (zze + zze));
            i9++;
        }
        return i11;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzne)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzln.zzA(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        zzne zzneVar = (zzne) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzln.zzA(zzneVar.zze(i9));
            i9++;
        }
        return i11;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zznx)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzln.zzB(((Long) list.get(i9)).longValue());
                i9++;
            }
            return i10;
        }
        zznx zznxVar = (zznx) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzln.zzB(zznxVar.zze(i9));
            i9++;
        }
        return i11;
    }

    public static zzpl zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i9, List list, zznh zznhVar, Object obj2, zzpl zzplVar) {
        if (zznhVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!zznhVar.zza(intValue)) {
                    obj2 = zzo(obj, i9, intValue, obj2, zzplVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = (Integer) list.get(i11);
            int intValue2 = num.intValue();
            if (zznhVar.zza(intValue2)) {
                if (i11 != i10) {
                    list.set(i10, num);
                }
                i10++;
            } else {
                obj2 = zzo(obj, i9, intValue2, obj2, zzplVar);
            }
        }
        if (i10 != size) {
            list.subList(i10, size).clear();
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i9, int i10, Object obj2, zzpl zzplVar) {
        if (obj2 == null) {
            obj2 = zzplVar.zza(obj);
        }
        zzplVar.zzh(obj2, i9, i10);
        return obj2;
    }

    public static void zzp(zzmp zzmpVar, Object obj, Object obj2) {
        zzmt zzmtVar = ((zzna) obj2).zzb;
        if (zzmtVar.zza.isEmpty()) {
            return;
        }
        ((zzna) obj).zzi().zzh(zzmtVar);
    }

    public static void zzq(zzpl zzplVar, Object obj, Object obj2) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        zzpm zzpmVar2 = ((zznd) obj2).zzc;
        if (!zzpm.zzc().equals(zzpmVar2)) {
            if (zzpm.zzc().equals(zzpmVar)) {
                zzpmVar = zzpm.zze(zzpmVar, zzpmVar2);
            } else {
                zzpmVar.zzd(zzpmVar2);
            }
        }
        zzndVar.zzc = zzpmVar;
    }

    public static void zzr(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzc(i9, list, z8);
    }

    public static void zzs(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzg(i9, list, z8);
    }

    public static void zzt(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzj(i9, list, z8);
    }

    public static void zzu(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzl(i9, list, z8);
    }

    public static void zzv(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzn(i9, list, z8);
    }

    public static void zzw(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzp(i9, list, z8);
    }

    public static void zzx(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzs(i9, list, z8);
    }

    public static void zzy(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzu(i9, list, z8);
    }

    public static void zzz(int i9, List list, zzpy zzpyVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzpyVar.zzy(i9, list, z8);
    }
}
