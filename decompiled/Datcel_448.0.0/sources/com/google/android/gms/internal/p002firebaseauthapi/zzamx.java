package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzamx {
    private static final zzano<?, ?> zza = new zzanq();

    public static int zza(int i9, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzakg.zza(i9, true) * size;
    }

    public static int zzb(int i9, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zzb(list);
    }

    public static int zzc(int i9, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzakg.zzc(i9, 0) * size;
    }

    public static int zzd(int i9, List<?> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzakg.zza(i9, 0L) * size;
    }

    public static int zze(int i9, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zze(list);
    }

    public static int zzf(int i9, List<Long> list, boolean z8) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * list.size()) + zzf(list);
    }

    public static int zzg(int i9, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zzg(list);
    }

    public static int zzh(int i9, List<Long> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zzh(list);
    }

    public static int zzi(int i9, List<Integer> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zzi(list);
    }

    public static int zzj(int i9, List<Long> list, boolean z8) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzakg.zzi(i9) * size) + zzj(list);
    }

    public static void zzk(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzk(i9, list, z8);
    }

    public static void zzl(int i9, List<Long> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzl(i9, list, z8);
    }

    public static void zzm(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzm(i9, list, z8);
    }

    public static void zzn(int i9, List<Long> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzn(i9, list, z8);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i9, List<zzajp> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzakg.zzi(i9) * size;
        for (int i10 = 0; i10 < list.size(); i10++) {
            zzi += zzakg.zza(list.get(i10));
        }
        return zzi;
    }

    public static int zzb(List<Integer> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakz)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzc(list.get(i9).intValue());
                i9++;
            }
            return i10;
        }
        zzakz zzakzVar = (zzakz) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzc(zzakzVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static void zzc(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzc(i9, list, z8);
    }

    public static void zzd(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzd(i9, list, z8);
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakz)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zze(list.get(i9).intValue());
                i9++;
            }
            return i10;
        }
        zzakz zzakzVar = (zzakz) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zze(zzakzVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zzf(List<Long> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzalr)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzd(list.get(i9).longValue());
                i9++;
            }
            return i10;
        }
        zzalr zzalrVar = (zzalr) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzd(zzalrVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakz)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzh(list.get(i9).intValue());
                i9++;
            }
            return i10;
        }
        zzakz zzakzVar = (zzakz) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzh(zzakzVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zzh(List<Long> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzalr)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzf(list.get(i9).longValue());
                i9++;
            }
            return i10;
        }
        zzalr zzalrVar = (zzalr) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzf(zzalrVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zzi(List<Integer> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakz)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzj(list.get(i9).intValue());
                i9++;
            }
            return i10;
        }
        zzakz zzakzVar = (zzakz) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzj(zzakzVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zzj(List<Long> list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzalr)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += zzakg.zzg(list.get(i9).longValue());
                i9++;
            }
            return i10;
        }
        zzalr zzalrVar = (zzalr) list;
        int i11 = 0;
        while (i9 < size) {
            i11 += zzakg.zzg(zzalrVar.zzb(i9));
            i9++;
        }
        return i11;
    }

    public static int zza(int i9, List<zzamc> list, zzamv<?> zzamvVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += zzakg.zza(i9, list.get(i11), zzamvVar);
        }
        return i10;
    }

    public static int zzb(int i9, List<?> list, zzamv<?> zzamvVar) {
        int zza2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzakg.zzi(i9) * size;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof zzalk) {
                zza2 = zzakg.zza((zzalk) obj);
            } else {
                zza2 = zzakg.zza((zzamc) obj, zzamvVar);
            }
            zzi = zza2 + zzi;
        }
        return zzi;
    }

    public static void zze(int i9, List<Long> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zze(i9, list, z8);
    }

    public static void zzf(int i9, List<Float> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzf(i9, list, z8);
    }

    public static void zzg(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzg(i9, list, z8);
    }

    public static void zzh(int i9, List<Long> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzh(i9, list, z8);
    }

    public static void zzi(int i9, List<Integer> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzi(i9, list, z8);
    }

    public static void zzj(int i9, List<Long> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzj(i9, list, z8);
    }

    public static int zza(int i9, Object obj, zzamv<?> zzamvVar) {
        if (obj instanceof zzalk) {
            return zzakg.zzb(i9, (zzalk) obj);
        }
        return zzakg.zzb(i9, (zzamc) obj, zzamvVar);
    }

    public static zzano<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i9, List<Integer> list, zzald zzaldVar, UB ub, zzano<UT, UB> zzanoVar) {
        if (zzaldVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Integer num = list.get(i11);
                int intValue = num.intValue();
                if (zzaldVar.zza(intValue)) {
                    if (i11 != i10) {
                        list.set(i10, num);
                    }
                    i10++;
                } else {
                    ub = (UB) zza(obj, i9, intValue, ub, zzanoVar);
                }
            }
            if (i10 != size) {
                list.subList(i10, size).clear();
            }
            return ub;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int intValue2 = it.next().intValue();
            if (!zzaldVar.zza(intValue2)) {
                ub = (UB) zza(obj, i9, intValue2, ub, zzanoVar);
                it.remove();
            }
        }
        return ub;
    }

    public static int zzb(int i9, List<?> list) {
        int zza2;
        int zza3;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int zzi = zzakg.zzi(i9) * size;
        if (!(list instanceof zzaln)) {
            while (i10 < size) {
                Object obj = list.get(i10);
                if (obj instanceof zzajp) {
                    zza2 = zzakg.zza((zzajp) obj);
                } else {
                    zza2 = zzakg.zza((String) obj);
                }
                zzi = zza2 + zzi;
                i10++;
            }
            return zzi;
        }
        zzaln zzalnVar = (zzaln) list;
        while (i10 < size) {
            Object zza4 = zzalnVar.zza(i10);
            if (zza4 instanceof zzajp) {
                zza3 = zzakg.zza((zzajp) zza4);
            } else {
                zza3 = zzakg.zza((String) zza4);
            }
            zzi = zza3 + zzi;
            i10++;
        }
        return zzi;
    }

    public static <UT, UB> UB zza(Object obj, int i9, int i10, UB ub, zzano<UT, UB> zzanoVar) {
        if (ub == null) {
            ub = zzanoVar.zzc(obj);
        }
        zzanoVar.zzb(ub, i9, i10);
        return ub;
    }

    public static void zzb(int i9, List<Double> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzb(i9, list, z8);
    }

    public static <T, FT extends zzakt<FT>> void zza(zzakm<FT> zzakmVar, T t5, T t6) {
        zzakr<FT> zza2 = zzakmVar.zza(t6);
        if (zza2.zza.isEmpty()) {
            return;
        }
        zzakmVar.zzb(t5).zza(zza2);
    }

    public static void zzb(int i9, List<?> list, zzaof zzaofVar, zzamv<?> zzamvVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzb(i9, list, (zzamv) zzamvVar);
    }

    public static void zzb(int i9, List<String> list, zzaof zzaofVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zzb(i9, list);
    }

    public static <T> void zza(zzalz zzalzVar, T t5, T t6, long j9) {
        zzanp.zza(t5, j9, zzalzVar.zza(zzanp.zze(t5, j9), zzanp.zze(t6, j9)));
    }

    public static <T, UT, UB> void zza(zzano<UT, UB> zzanoVar, T t5, T t6) {
        zzanoVar.zzc(t5, zzanoVar.zza(zzanoVar.zzd(t5), zzanoVar.zzd(t6)));
    }

    public static void zza(Class<?> cls) {
        zzaky.class.isAssignableFrom(cls);
    }

    public static void zza(int i9, List<Boolean> list, zzaof zzaofVar, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zza(i9, list, z8);
    }

    public static void zza(int i9, List<zzajp> list, zzaof zzaofVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zza(i9, list);
    }

    public static void zza(int i9, List<?> list, zzaof zzaofVar, zzamv<?> zzamvVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaofVar.zza(i9, list, (zzamv) zzamvVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
