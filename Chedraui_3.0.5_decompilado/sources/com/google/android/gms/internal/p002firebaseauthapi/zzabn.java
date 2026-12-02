package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzabn {
    private static final Class<?> zza;
    private static final zzabz<?, ?> zzb;
    private static final zzabz<?, ?> zzc;
    private static final zzabz<?, ?> zzd;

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
        zzd = new zzacb();
    }

    public static zzabz<?, ?> zzA() {
        return zzc;
    }

    public static zzabz<?, ?> zzB() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB zzC(int i, List<Integer> list, zzaaa zzaaaVar, UB ub, zzabz<UT, UB> zzabzVar) {
        if (zzaaaVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue = list.get(i3).intValue();
                if (zzaaaVar.zza()) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zzD(i, intValue, ub, zzabzVar);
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
                if (!zzaaaVar.zza()) {
                    ub = (UB) zzD(i, intValue2, ub, zzabzVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB zzD(int i, int i2, UB ub, zzabz<UT, UB> zzabzVar) {
        if (ub == null) {
            ub = zzabzVar.zzf();
        }
        zzabzVar.zzl(ub, i, i2);
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, FT extends zzzn<FT>> void zzE(zzzk<FT> zzzkVar, T t, T t2) {
        zzzkVar.zza(t2);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, UT, UB> void zzF(zzabz<UT, UB> zzabzVar, T t, T t2) {
        zzabzVar.zzo(t, zzabzVar.zze(zzabzVar.zzd(t), zzabzVar.zzd(t2)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzzw.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzH(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void zzI(zzaau zzaauVar, T t, T t2, long j) {
        zzacj.zzs(t, j, zzaau.zzc(zzacj.zzf(t, j), zzacj.zzf(t2, j)));
    }

    public static void zzJ(int i, List<Boolean> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzc(i, list, z);
    }

    public static void zzK(int i, List<zzyu> list, zzzf zzzfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zze(i, list);
    }

    public static void zzL(int i, List<Double> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzg(i, list, z);
    }

    public static void zzM(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzj(i, list, z);
    }

    public static void zzN(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzl(i, list, z);
    }

    public static void zzO(int i, List<Long> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzn(i, list, z);
    }

    public static void zzP(int i, List<Float> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzp(i, list, z);
    }

    public static void zzQ(int i, List<?> list, zzzf zzzfVar, zzabl zzablVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzzfVar.zzq(i, list.get(i2), zzablVar);
        }
    }

    public static void zzR(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzs(i, list, z);
    }

    public static void zzS(int i, List<Long> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzu(i, list, z);
    }

    public static void zzT(int i, List<?> list, zzzf zzzfVar, zzabl zzablVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzzfVar.zzv(i, list.get(i2), zzablVar);
        }
    }

    public static void zzU(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzx(i, list, z);
    }

    public static void zzV(int i, List<Long> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzz(i, list, z);
    }

    public static void zzW(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzB(i, list, z);
    }

    public static void zzX(int i, List<Long> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzD(i, list, z);
    }

    public static void zzY(int i, List<String> list, zzzf zzzfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzG(i, list);
    }

    public static void zzZ(int i, List<Integer> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzI(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzze.zzE(i << 3) + 1);
    }

    public static void zzaa(int i, List<Long> list, zzzf zzzfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzzfVar.zzK(i, list, z);
    }

    private static zzabz<?, ?> zzab(boolean z) {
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
            return (zzabz) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List<?> list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i, List<zzyu> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzD = size * zzze.zzD(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzD += zzze.zzw(list.get(i2));
        }
        return zzD;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            i = 0;
            while (i2 < size) {
                i += zzze.zzy(zzzxVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzze.zzy(list.get(i2).intValue());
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
        return size * (zzze.zzE(i << 3) + 4);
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
        return size * (zzze.zzE(i << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, List<zzaaz> list, zzabl zzablVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzze.zzx(i, list.get(i3), zzablVar);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            i = 0;
            while (i2 < size) {
                i += zzze.zzy(zzzxVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzze.zzy(list.get(i2).intValue());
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
        return zzn(list) + (list.size() * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            i = 0;
            while (i2 < size) {
                i += zzze.zzF(zzaaoVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzze.zzF(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzo(int i, Object obj, zzabl zzablVar) {
        if (obj instanceof zzaah) {
            int zzE = zzze.zzE(i << 3);
            int zza2 = ((zzaah) obj).zza();
            return zzE + zzze.zzE(zza2) + zza2;
        }
        return zzze.zzE(i << 3) + zzze.zzA((zzaaz) obj, zzablVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzp(int i, List<?> list, zzabl zzablVar) {
        int zzA;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzD = zzze.zzD(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzaah) {
                zzA = zzze.zzz((zzaah) obj);
            } else {
                zzA = zzze.zzA((zzaaz) obj, zzablVar);
            }
            zzD += zzA;
        }
        return zzD;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzq(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzr(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            i = 0;
            while (i2 < size) {
                int zze = zzzxVar.zze(i2);
                i += zzze.zzE((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = list.get(i2).intValue();
                i += zzze.zzE((intValue >> 31) ^ (intValue + intValue));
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
        return zzt(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzt(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            i = 0;
            while (i2 < size) {
                long zze = zzaaoVar.zze(i2);
                i += zzze.zzF((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = list.get(i2).longValue();
                i += zzze.zzF((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzu(int i, List<?> list) {
        int zzC;
        int zzC2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int zzD = zzze.zzD(i) * size;
        if (list instanceof zzaaj) {
            zzaaj zzaajVar = (zzaaj) list;
            while (i2 < size) {
                Object zzf = zzaajVar.zzf(i2);
                if (zzf instanceof zzyu) {
                    zzC2 = zzze.zzw((zzyu) zzf);
                } else {
                    zzC2 = zzze.zzC((String) zzf);
                }
                zzD += zzC2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzyu) {
                    zzC = zzze.zzw((zzyu) obj);
                } else {
                    zzC = zzze.zzC((String) obj);
                }
                zzD += zzC;
                i2++;
            }
        }
        return zzD;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzv(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzw(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            i = 0;
            while (i2 < size) {
                i += zzze.zzE(zzzxVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzze.zzE(list.get(i2).intValue());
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
        return zzy(list) + (size * zzze.zzD(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzy(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            i = 0;
            while (i2 < size) {
                i += zzze.zzF(zzaaoVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzze.zzF(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzabz<?, ?> zzz() {
        return zzb;
    }
}
