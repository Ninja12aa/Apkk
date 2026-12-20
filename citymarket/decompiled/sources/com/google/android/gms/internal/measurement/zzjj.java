package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzjj {
    private static final Class<?> zza;
    private static final zzjv<?, ?> zzb;
    private static final zzjv<?, ?> zzc;
    private static final zzjv<?, ?> zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzjx();
    }

    public static zzjv<?, ?> zzA() {
        return zzb;
    }

    public static zzjv<?, ?> zzB() {
        return zzc;
    }

    public static zzjv<?, ?> zzC() {
        return zzd;
    }

    static boolean zzD(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T, FT extends zzhh<FT>> void zzE(zzhe<FT> zzheVar, T t10, T t11) {
        zzheVar.zzb(t11);
        throw null;
    }

    static <T, UT, UB> void zzF(zzjv<UT, UB> zzjvVar, T t10, T t11) {
        zzjvVar.zzc(t10, zzjvVar.zzf(zzjvVar.zzd(t10), zzjvVar.zzd(t11)));
    }

    static <UT, UB> UB zzG(int i10, List<Integer> list, zzhv zzhvVar, UB ub2, zzjv<UT, UB> zzjvVar) {
        if (zzhvVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (zzhvVar.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) zzH(i10, intValue, ub2, zzjvVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return ub2;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzhvVar.zza(intValue2)) {
                    ub2 = (UB) zzH(i10, intValue2, ub2, zzjvVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    static <UT, UB> UB zzH(int i10, int i11, UB ub2, zzjv<UT, UB> zzjvVar) {
        if (ub2 == null) {
            ub2 = zzjvVar.zzb();
        }
        zzjvVar.zza(ub2, i10, i11);
        return ub2;
    }

    static <T> void zzI(zzir zzirVar, T t10, T t11, long j10) {
        zzkf.zzo(t10, j10, zzir.zzb(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10)));
    }

    public static void zzJ(int i10, List<Double> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzB(i10, list, z10);
    }

    public static void zzK(int i10, List<Float> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzA(i10, list, z10);
    }

    public static void zzL(int i10, List<Long> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzx(i10, list, z10);
    }

    public static void zzM(int i10, List<Long> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzy(i10, list, z10);
    }

    public static void zzN(int i10, List<Long> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzK(i10, list, z10);
    }

    public static void zzO(int i10, List<Long> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzz(i10, list, z10);
    }

    public static void zzP(int i10, List<Long> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzI(i10, list, z10);
    }

    public static void zzQ(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzv(i10, list, z10);
    }

    public static void zzR(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzG(i10, list, z10);
    }

    public static void zzS(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzJ(i10, list, z10);
    }

    public static void zzT(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzw(i10, list, z10);
    }

    public static void zzU(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzH(i10, list, z10);
    }

    public static void zzV(int i10, List<Integer> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzC(i10, list, z10);
    }

    public static void zzW(int i10, List<Boolean> list, zzgz zzgzVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzD(i10, list, z10);
    }

    public static void zzX(int i10, List<String> list, zzgz zzgzVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzE(i10, list);
    }

    public static void zzY(int i10, List<zzgr> list, zzgz zzgzVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgzVar.zzF(i10, list);
    }

    public static void zzZ(int i10, List<?> list, zzgz zzgzVar, zzjh zzjhVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzgzVar.zzr(i10, list.get(i11), zzjhVar);
        }
    }

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzhr.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzaa(int i10, List<?> list, zzgz zzgzVar, zzjh zzjhVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzgzVar.zzs(i10, list.get(i11), zzjhVar);
        }
    }

    private static zzjv<?, ?> zzab(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzjv) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zzb(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzx(zzilVar.zzc(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzx(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzc(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzb(list) + (list.size() * zzgy.zzu(i10));
    }

    static int zzd(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzx(zzilVar.zzc(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzx(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zze(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzgy.zzu(i10));
    }

    static int zzf(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i10 = 0;
            while (i11 < size) {
                long zzc2 = zzilVar.zzc(i11);
                i10 += zzgy.zzx((zzc2 >> 63) ^ (zzc2 + zzc2));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = list.get(i11).longValue();
                i10 += zzgy.zzx((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzg(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzgy.zzu(i10));
    }

    static int zzh(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzv(zzhsVar.zzg(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzv(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzi(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzgy.zzu(i10));
    }

    static int zzj(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzv(zzhsVar.zzg(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzv(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzk(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzgy.zzu(i10));
    }

    static int zzl(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzw(zzhsVar.zzg(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzgy.zzw(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzm(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzgy.zzu(i10));
    }

    static int zzn(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i10 = 0;
            while (i11 < size) {
                int zzg = zzhsVar.zzg(i11);
                i10 += zzgy.zzw((zzg >> 31) ^ (zzg + zzg));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = list.get(i11).intValue();
                i10 += zzgy.zzw((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzo(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzn(list) + (size * zzgy.zzu(i10));
    }

    static int zzp(List<?> list) {
        return list.size() * 4;
    }

    static int zzq(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i10 << 3) + 4);
    }

    static int zzr(List<?> list) {
        return list.size() * 8;
    }

    static int zzs(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i10 << 3) + 8);
    }

    static int zzt(List<?> list) {
        return list.size();
    }

    static int zzu(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i10 << 3) + 1);
    }

    static int zzv(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzu = zzgy.zzu(i10) * size;
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            while (i11 < size) {
                Object zzg = zzigVar.zzg(i11);
                zzu += zzg instanceof zzgr ? zzgy.zzA((zzgr) zzg) : zzgy.zzy((String) zzg);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                zzu += obj instanceof zzgr ? zzgy.zzA((zzgr) obj) : zzgy.zzy((String) obj);
                i11++;
            }
        }
        return zzu;
    }

    static int zzw(int i10, Object obj, zzjh zzjhVar) {
        if (!(obj instanceof zzie)) {
            return zzgy.zzw(i10 << 3) + zzgy.zzB((zziw) obj, zzjhVar);
        }
        int zzw = zzgy.zzw(i10 << 3);
        int zza2 = ((zzie) obj).zza();
        return zzw + zzgy.zzw(zza2) + zza2;
    }

    static int zzx(int i10, List<?> list, zzjh zzjhVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = zzgy.zzu(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            zzu += obj instanceof zzie ? zzgy.zzz((zzie) obj) : zzgy.zzB((zziw) obj, zzjhVar);
        }
        return zzu;
    }

    static int zzy(int i10, List<zzgr> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = size * zzgy.zzu(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzu += zzgy.zzA(list.get(i11));
        }
        return zzu;
    }

    static int zzz(int i10, List<zziw> list, zzjh zzjhVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzgy.zzE(i10, list.get(i12), zzjhVar);
        }
        return i11;
    }
}
