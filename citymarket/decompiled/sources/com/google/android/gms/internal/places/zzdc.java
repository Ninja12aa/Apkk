package com.google.android.gms.internal.places;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzdc {
    private static final Class<?> zzlv = zzdc();
    private static final zzds<?, ?> zzlw = zzf(false);
    private static final zzds<?, ?> zzlx = zzf(true);
    private static final zzds<?, ?> zzly = new zzdu();

    private static <UT, UB> UB zzb(int i10, int i11, UB ub2, zzds<UT, UB> zzdsVar) {
        if (ub2 == null) {
            ub2 = zzdsVar.zzdk();
        }
        zzdsVar.zzb((zzds<UT, UB>) ub2, i10, i11);
        return ub2;
    }

    public static void zzc(int i10, List<zzw> list, zzel zzelVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzc(i10, list);
    }

    public static zzds<?, ?> zzcz() {
        return zzlw;
    }

    static int zzd(int i10, Object obj, zzda zzdaVar) {
        return obj instanceof zzbp ? zzaj.zzb(i10, (zzbp) obj) : zzaj.zzc(i10, (zzck) obj, zzdaVar);
    }

    public static zzds<?, ?> zzda() {
        return zzlx;
    }

    public static zzds<?, ?> zzdb() {
        return zzly;
    }

    private static Class<?> zzdc() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzdd() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int zze(int i10, List<zzw> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzr = size * zzaj.zzr(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzr += zzaj.zzc(list.get(i11));
        }
        return zzr;
    }

    static int zzf(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzby) {
            zzby zzbyVar = (zzby) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzg(zzbyVar.getLong(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzg(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzg(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzby) {
            zzby zzbyVar = (zzby) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzh(zzbyVar.getLong(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzh(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzh(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzbe) {
            zzbe zzbeVar = (zzbe) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzx(zzbeVar.getInt(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzx(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzi(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzbe) {
            zzbe zzbeVar = (zzbe) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzs(zzbeVar.getInt(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzs(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzj(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzbe) {
            zzbe zzbeVar = (zzbe) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzt(zzbeVar.getInt(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzt(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzk(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzbe) {
            zzbe zzbeVar = (zzbe) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzu(zzbeVar.getInt(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzu(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzl(List<?> list) {
        return list.size() << 2;
    }

    static int zzm(List<?> list) {
        return list.size() << 3;
    }

    static int zzn(List<?> list) {
        return list.size();
    }

    public static void zzo(int i10, List<Boolean> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzj(i10, list, z10);
    }

    static int zzp(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zze(list) + (list.size() * zzaj.zzr(i10));
    }

    static int zzq(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzaj.zzr(i10));
    }

    static int zzr(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzaj.zzr(i10));
    }

    static int zzs(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzaj.zzr(i10));
    }

    static int zzt(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzaj.zzr(i10));
    }

    static int zzu(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzaj.zzr(i10));
    }

    static int zzv(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzaj.zzr(i10));
    }

    static int zzw(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaj.zzk(i10, 0);
    }

    static int zzx(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaj.zzh(i10, 0L);
    }

    static int zzy(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaj.zzd(i10, true);
    }

    static <UT, UB> UB zzb(int i10, List<Integer> list, zzbf zzbfVar, UB ub2, zzds<UT, UB> zzdsVar) {
        if (zzbfVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (zzbfVar.zzad(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = (UB) zzb(i10, intValue, ub2, zzdsVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzbfVar.zzad(intValue2)) {
                    ub2 = (UB) zzb(i10, intValue2, ub2, zzdsVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    public static void zzc(int i10, List<?> list, zzel zzelVar, zzda zzdaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzc(i10, list, zzdaVar);
    }

    static int zzd(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzr = zzaj.zzr(i10) * size;
        if (list instanceof zzbr) {
            zzbr zzbrVar = (zzbr) list;
            while (i11 < size) {
                Object zzae = zzbrVar.zzae(i11);
                zzr += zzae instanceof zzw ? zzaj.zzc((zzw) zzae) : zzaj.zzk((String) zzae);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                zzr += obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzk((String) obj);
                i11++;
            }
        }
        return zzr;
    }

    static int zze(int i10, List<zzck> list, zzda zzdaVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzaj.zzd(i10, list.get(i12), zzdaVar);
        }
        return i11;
    }

    private static zzds<?, ?> zzf(boolean z10) {
        try {
            Class<?> zzdd = zzdd();
            if (zzdd == null) {
                return null;
            }
            return (zzds) zzdd.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzg(int i10, List<Long> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzf(i10, list, z10);
    }

    public static void zzh(int i10, List<Long> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzm(i10, list, z10);
    }

    public static void zzi(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzb(i10, list, z10);
    }

    public static void zzj(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzk(i10, list, z10);
    }

    public static void zzk(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzn(i10, list, z10);
    }

    public static void zzl(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzc(i10, list, z10);
    }

    public static void zzm(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzl(i10, list, z10);
    }

    public static void zzn(int i10, List<Integer> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzi(i10, list, z10);
    }

    public static void zzb(int i10, List<String> list, zzel zzelVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzb(i10, list);
    }

    public static void zzc(int i10, List<Float> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzg(i10, list, z10);
    }

    static int zzd(int i10, List<?> list, zzda zzdaVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzr = zzaj.zzr(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            zzr += obj instanceof zzbp ? zzaj.zzb((zzbp) obj) : zzaj.zzb((zzck) obj, zzdaVar);
        }
        return zzr;
    }

    static int zze(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzby) {
            zzby zzbyVar = (zzby) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzf(zzbyVar.getLong(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzaj.zzf(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static void zzf(int i10, List<Long> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzo(i10, list, z10);
    }

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzbc.class.isAssignableFrom(cls) && (cls2 = zzlv) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzb(int i10, List<?> list, zzel zzelVar, zzda zzdaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzb(i10, list, zzdaVar);
    }

    public static void zzd(int i10, List<Long> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzd(i10, list, z10);
    }

    public static void zze(int i10, List<Long> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zze(i10, list, z10);
    }

    public static void zzb(int i10, List<Double> list, zzel zzelVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzelVar.zzh(i10, list, z10);
    }

    static boolean zze(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T, FT extends zzax<FT>> void zzb(zzar<FT> zzarVar, T t10, T t11) {
        zzav<FT> zzb = zzarVar.zzb(t11);
        if (zzb.zzfj.isEmpty()) {
            return;
        }
        zzarVar.zzc(t10).zzb(zzb);
    }

    static <T> void zzb(zzcd zzcdVar, T t10, T t11, long j10) {
        zzdy.zzb(t10, j10, zzcdVar.zzc(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10)));
    }

    static <T, UT, UB> void zzb(zzds<UT, UB> zzdsVar, T t10, T t11) {
        zzdsVar.zzf(t10, zzdsVar.zzh(zzdsVar.zzr(t10), zzdsVar.zzr(t11)));
    }
}
