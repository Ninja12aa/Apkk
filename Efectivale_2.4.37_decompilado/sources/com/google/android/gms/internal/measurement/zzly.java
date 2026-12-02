package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzly {
    private static final Class zza;
    private static final zzmn zzb;
    private static final zzmn zzc;
    private static final zzmn zzd;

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
        zzd = new zzmp();
    }

    public static zzmn zzA() {
        return zzc;
    }

    public static zzmn zzB() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzC(int i6, List list, zzki zzkiVar, Object obj, zzmn zzmnVar) {
        if (zzkiVar == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                Integer num = (Integer) list.get(i8);
                int intValue = num.intValue();
                if (zzkiVar.zza(intValue)) {
                    if (i8 != i7) {
                        list.set(i7, num);
                    }
                    i7++;
                } else {
                    obj = zzD(i6, intValue, obj, zzmnVar);
                }
            }
            if (i7 == size) {
                return obj;
            }
            list.subList(i7, size).clear();
            return obj;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int intValue2 = ((Integer) it.next()).intValue();
            if (!zzkiVar.zza(intValue2)) {
                obj = zzD(i6, intValue2, obj, zzmnVar);
                it.remove();
            }
        }
        return obj;
    }

    static Object zzD(int i6, int i7, Object obj, zzmn zzmnVar) {
        if (obj == null) {
            obj = zzmnVar.zze();
        }
        zzmnVar.zzf(obj, i6, i7);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzE(zzjr zzjrVar, Object obj, Object obj2) {
        zzjrVar.zza(obj2);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzF(zzmn zzmnVar, Object obj, Object obj2) {
        zzmnVar.zzh(obj, zzmnVar.zzd(zzmnVar.zzc(obj), zzmnVar.zzc(obj2)));
    }

    public static void zzG(Class cls) {
        Class cls2;
        if (!zzke.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzH(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzc(i6, list, z6);
        }
    }

    public static void zzI(int i6, List list, zznf zznfVar) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zze(i6, list);
        }
    }

    public static void zzJ(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzg(i6, list, z6);
        }
    }

    public static void zzK(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzj(i6, list, z6);
        }
    }

    public static void zzL(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzl(i6, list, z6);
        }
    }

    public static void zzM(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzn(i6, list, z6);
        }
    }

    public static void zzN(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzp(i6, list, z6);
        }
    }

    public static void zzO(int i6, List list, zznf zznfVar, zzlw zzlwVar) {
        if (list != null && !list.isEmpty()) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((zzjm) zznfVar).zzq(i6, list.get(i7), zzlwVar);
            }
        }
    }

    public static void zzP(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzs(i6, list, z6);
        }
    }

    public static void zzQ(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzu(i6, list, z6);
        }
    }

    public static void zzR(int i6, List list, zznf zznfVar, zzlw zzlwVar) {
        if (list != null && !list.isEmpty()) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((zzjm) zznfVar).zzv(i6, list.get(i7), zzlwVar);
            }
        }
    }

    public static void zzS(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzx(i6, list, z6);
        }
    }

    public static void zzT(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzz(i6, list, z6);
        }
    }

    public static void zzU(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzB(i6, list, z6);
        }
    }

    public static void zzV(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzD(i6, list, z6);
        }
    }

    public static void zzW(int i6, List list, zznf zznfVar) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzG(i6, list);
        }
    }

    public static void zzX(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzI(i6, list, z6);
        }
    }

    public static void zzY(int i6, List list, zznf zznfVar, boolean z6) {
        if (list != null && !list.isEmpty()) {
            zznfVar.zzK(i6, list, z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzZ(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzjl.zzA(i6 << 3) + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzaa(zzlg zzlgVar, Object obj, Object obj2, long j6) {
        zzmx.zzs(obj, j6, zzlg.zzb(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6)));
    }

    private static zzmn zzab(boolean z6) {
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
            return (zzmn) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z6));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = size * zzjl.zzz(i6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            zzz += zzjl.zzt((zzjd) list.get(i7));
        }
        return zzz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkf) {
            zzkf zzkfVar = (zzkf) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += zzjl.zzv(zzkfVar.zze(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += zzjl.zzv(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzjl.zzA(i6 << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzjl.zzA(i6 << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i6, List list, zzlw zzlwVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += zzjl.zzu(i6, (zzll) list.get(i8), zzlwVar);
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkf) {
            zzkf zzkfVar = (zzkf) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += zzjl.zzv(zzkfVar.zze(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += zzjl.zzv(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(int i6, List list, boolean z6) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += zzjl.zzB(zzlaVar.zza(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += zzjl.zzB(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzo(int i6, Object obj, zzlw zzlwVar) {
        if (obj instanceof zzkr) {
            int zzA = zzjl.zzA(i6 << 3);
            int zza2 = ((zzkr) obj).zza();
            return zzA + zzjl.zzA(zza2) + zza2;
        }
        return zzjl.zzA(i6 << 3) + zzjl.zzx((zzll) obj, zzlwVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzp(int i6, List list, zzlw zzlwVar) {
        int zzx;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = zzjl.zzz(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            if (obj instanceof zzkr) {
                zzx = zzjl.zzw((zzkr) obj);
            } else {
                zzx = zzjl.zzx((zzll) obj, zzlwVar);
            }
            zzz += zzx;
        }
        return zzz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzq(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzr(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkf) {
            zzkf zzkfVar = (zzkf) list;
            int i7 = 0;
            while (i6 < size) {
                int zze = zzkfVar.zze(i6);
                i7 += zzjl.zzA((zze >> 31) ^ (zze + zze));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i8 += zzjl.zzA((intValue >> 31) ^ (intValue + intValue));
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzs(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzt(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            int i7 = 0;
            while (i6 < size) {
                long zza2 = zzlaVar.zza(i6);
                i7 += zzjl.zzB((zza2 >> 63) ^ (zza2 + zza2));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            long longValue = ((Long) list.get(i6)).longValue();
            i8 += zzjl.zzB((longValue >> 63) ^ (longValue + longValue));
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzu(int i6, List list) {
        int zzy;
        int zzy2;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        int zzz = zzjl.zzz(i6) * size;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            while (i7 < size) {
                Object zzf = zzktVar.zzf(i7);
                if (zzf instanceof zzjd) {
                    zzy2 = zzjl.zzt((zzjd) zzf);
                } else {
                    zzy2 = zzjl.zzy((String) zzf);
                }
                zzz += zzy2;
                i7++;
            }
            return zzz;
        }
        while (i7 < size) {
            Object obj = list.get(i7);
            if (obj instanceof zzjd) {
                zzy = zzjl.zzt((zzjd) obj);
            } else {
                zzy = zzjl.zzy((String) obj);
            }
            zzz += zzy;
            i7++;
        }
        return zzz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzv(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzw(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkf) {
            zzkf zzkfVar = (zzkf) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += zzjl.zzA(zzkfVar.zze(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += zzjl.zzA(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzx(int i6, List list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzjl.zzz(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzy(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += zzjl.zzB(zzlaVar.zza(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += zzjl.zzB(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static zzmn zzz() {
        return zzb;
    }
}
