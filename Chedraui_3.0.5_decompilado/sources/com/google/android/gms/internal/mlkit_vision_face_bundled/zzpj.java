package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzpj {
    private static final Class<?> zza;
    private static final zzpv<?, ?> zzb;
    private static final zzpv<?, ?> zzc;
    private static final zzpv<?, ?> zzd;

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
        zzd = new zzpx();
    }

    public static zzpv<?, ?> zzA() {
        return zzc;
    }

    public static zzpv<?, ?> zzB() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB zzC(int i, List<Integer> list, zznw zznwVar, UB ub, zzpv<UT, UB> zzpvVar) {
        if (zznwVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue = list.get(i3).intValue();
                if (zznwVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zzD(i, intValue, ub, zzpvVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return ub;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zznwVar.zza(intValue2)) {
                    ub = (UB) zzD(i, intValue2, ub, zzpvVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB zzD(int i, int i2, UB ub, zzpv<UT, UB> zzpvVar) {
        if (ub == null) {
            ub = zzpvVar.zze();
        }
        zzpvVar.zzf(ub, i, i2);
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, FT extends zznh<FT>> void zzE(zzne<FT> zzneVar, T t, T t2) {
        zzni<FT> zzb2 = zzneVar.zzb(t2);
        if (zzb2.zza.isEmpty()) {
            return;
        }
        zzneVar.zzc(t).zzi(zzb2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, UT, UB> void zzF(zzpv<UT, UB> zzpvVar, T t, T t2) {
        zzpvVar.zzh(t, zzpvVar.zzd(zzpvVar.zzc(t), zzpvVar.zzc(t2)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzns.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzH(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void zzI(zzoq zzoqVar, T t, T t2, long j) {
        zzqf.zzs(t, j, zzoq.zzb(zzqf.zzf(t, j), zzqf.zzf(t2, j)));
    }

    public static void zzJ(int i, List<Boolean> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzc(i, list, z);
    }

    public static void zzK(int i, List<zzmr> list, zzmz zzmzVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zze(i, list);
    }

    public static void zzL(int i, List<Double> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzg(i, list, z);
    }

    public static void zzM(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzj(i, list, z);
    }

    public static void zzN(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzl(i, list, z);
    }

    public static void zzO(int i, List<Long> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzn(i, list, z);
    }

    public static void zzP(int i, List<Float> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzp(i, list, z);
    }

    public static void zzQ(int i, List<?> list, zzmz zzmzVar, zzph zzphVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzmzVar.zzq(i, list.get(i2), zzphVar);
        }
    }

    public static void zzR(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzs(i, list, z);
    }

    public static void zzS(int i, List<Long> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzu(i, list, z);
    }

    public static void zzT(int i, List<?> list, zzmz zzmzVar, zzph zzphVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzmzVar.zzv(i, list.get(i2), zzphVar);
        }
    }

    public static void zzU(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzy(i, list, z);
    }

    public static void zzV(int i, List<Long> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzA(i, list, z);
    }

    public static void zzW(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzC(i, list, z);
    }

    public static void zzX(int i, List<Long> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzE(i, list, z);
    }

    public static void zzY(int i, List<String> list, zzmz zzmzVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzH(i, list);
    }

    public static void zzZ(int i, List<Integer> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzJ(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzmy.zzD(i << 3) + 1);
    }

    public static void zzaa(int i, List<Long> list, zzmz zzmzVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzmzVar.zzL(i, list, z);
    }

    private static zzpv<?, ?> zzab(boolean z) {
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
            return (zzpv) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List<?> list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i, List<zzmr> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzC = size * zzmy.zzC(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzC += zzmy.zzu(list.get(i2));
        }
        return zzC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznt) {
            zznt zzntVar = (zznt) list;
            i = 0;
            while (i2 < size) {
                i += zzmy.zzx(zzntVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzmy.zzx(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzmy.zzD(i << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzmy.zzD(i << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, List<zzov> list, zzph zzphVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzmy.zzv(i, list.get(i3), zzphVar);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznt) {
            zznt zzntVar = (zznt) list;
            i = 0;
            while (i2 < size) {
                i += zzmy.zzx(zzntVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzmy.zzx(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzok) {
            zzok zzokVar = (zzok) list;
            i = 0;
            while (i2 < size) {
                i += zzmy.zzE(zzokVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzmy.zzE(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzo(int i, Object obj, zzph zzphVar) {
        if (obj instanceof zzod) {
            int zzD = zzmy.zzD(i << 3);
            int zza2 = ((zzod) obj).zza();
            return zzD + zzmy.zzD(zza2) + zza2;
        }
        return zzmy.zzD(i << 3) + zzmy.zzA((zzov) obj, zzphVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzp(int i, List<?> list, zzph zzphVar) {
        int zzA;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzC = zzmy.zzC(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzod) {
                zzA = zzmy.zzy((zzod) obj);
            } else {
                zzA = zzmy.zzA((zzov) obj, zzphVar);
            }
            zzC += zzA;
        }
        return zzC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzq(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzr(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznt) {
            zznt zzntVar = (zznt) list;
            i = 0;
            while (i2 < size) {
                int zze = zzntVar.zze(i2);
                i += zzmy.zzD((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = list.get(i2).intValue();
                i += zzmy.zzD((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzs(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzt(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzok) {
            zzok zzokVar = (zzok) list;
            i = 0;
            while (i2 < size) {
                long zze = zzokVar.zze(i2);
                i += zzmy.zzE((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = list.get(i2).longValue();
                i += zzmy.zzE((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzu(int i, List<?> list) {
        int zzB;
        int zzB2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int zzC = zzmy.zzC(i) * size;
        if (list instanceof zzof) {
            zzof zzofVar = (zzof) list;
            while (i2 < size) {
                Object zzf = zzofVar.zzf(i2);
                if (zzf instanceof zzmr) {
                    zzB2 = zzmy.zzu((zzmr) zzf);
                } else {
                    zzB2 = zzmy.zzB((String) zzf);
                }
                zzC += zzB2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzmr) {
                    zzB = zzmy.zzu((zzmr) obj);
                } else {
                    zzB = zzmy.zzB((String) obj);
                }
                zzC += zzB;
                i2++;
            }
        }
        return zzC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzv(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzw(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznt) {
            zznt zzntVar = (zznt) list;
            i = 0;
            while (i2 < size) {
                i += zzmy.zzD(zzntVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzmy.zzD(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzx(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzmy.zzC(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzy(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzok) {
            zzok zzokVar = (zzok) list;
            i = 0;
            while (i2 < size) {
                i += zzmy.zzE(zzokVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzmy.zzE(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzpv<?, ?> zzz() {
        return zzb;
    }
}
