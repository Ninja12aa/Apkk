package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;

/* loaded from: classes.dex */
final class zzqe {
    private static final Class<?> zza;
    private static final zzqp<?, ?> zzb;
    private static final zzqp<?, ?> zzc;
    private static final zzqp<?, ?> zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzZ(false);
        zzc = zzZ(true);
        zzd = new zzqr();
    }

    public static zzqp<?, ?> zzA() {
        return zzb;
    }

    public static zzqp<?, ?> zzB() {
        return zzc;
    }

    public static zzqp<?, ?> zzC() {
        return zzd;
    }

    static boolean zzD(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T, FT extends zzof<FT>> void zzE(zzoc<FT> zzocVar, T t10, T t11) {
        zzocVar.zzb(t11);
        throw null;
    }

    static <T, UT, UB> void zzF(zzqp<UT, UB> zzqpVar, T t10, T t11) {
        zzqpVar.zza(t10, zzqpVar.zzd(zzqpVar.zzb(t10), zzqpVar.zzb(t11)));
    }

    static <T> void zzG(zzpm zzpmVar, T t10, T t11, long j10) {
        zzpl zzplVar = (zzpl) zzra.zzn(t10, j10);
        zzpl zzplVar2 = (zzpl) zzra.zzn(t11, j10);
        if (!zzplVar2.isEmpty()) {
            if (!zzplVar.zzd()) {
                zzplVar = zzplVar.zzb();
            }
            zzplVar.zza(zzplVar2);
        }
        zzra.zzo(t10, j10, zzplVar);
    }

    public static void zzH(int i10, List<Double> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzz(i10, list, z10);
    }

    public static void zzI(int i10, List<Float> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzy(i10, list, z10);
    }

    public static void zzJ(int i10, List<Long> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzv(i10, list, z10);
    }

    public static void zzK(int i10, List<Long> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzw(i10, list, z10);
    }

    public static void zzL(int i10, List<Long> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzI(i10, list, z10);
    }

    public static void zzM(int i10, List<Long> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzx(i10, list, z10);
    }

    public static void zzN(int i10, List<Long> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzG(i10, list, z10);
    }

    public static void zzO(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzt(i10, list, z10);
    }

    public static void zzP(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzE(i10, list, z10);
    }

    public static void zzQ(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzH(i10, list, z10);
    }

    public static void zzR(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzu(i10, list, z10);
    }

    public static void zzS(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzF(i10, list, z10);
    }

    public static void zzT(int i10, List<Integer> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzA(i10, list, z10);
    }

    public static void zzU(int i10, List<Boolean> list, zzoa zzoaVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzB(i10, list, z10);
    }

    public static void zzV(int i10, List<String> list, zzoa zzoaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzC(i10, list);
    }

    public static void zzW(int i10, List<zzns> list, zzoa zzoaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzoaVar.zzD(i10, list);
    }

    public static void zzX(int i10, List<?> list, zzoa zzoaVar, zzqc zzqcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzoaVar.zzr(i10, list.get(i11), zzqcVar);
        }
    }

    public static void zzY(int i10, List<?> list, zzoa zzoaVar, zzqc zzqcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzoaVar.zzs(i10, list.get(i11), zzqcVar);
        }
    }

    private static zzqp<?, ?> zzZ(boolean z10) {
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
            return (zzqp) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzon.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static int zzb(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzpg) {
            zzpg zzpgVar = (zzpg) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(zzpgVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzc(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzb(list) + (list.size() * zznz.zzu(i10));
    }

    static int zzd(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzpg) {
            zzpg zzpgVar = (zzpg) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(zzpgVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(list.get(i11).longValue());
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
        return zzd(list) + (size * zznz.zzu(i10));
    }

    static int zzf(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzpg) {
            zzpg zzpgVar = (zzpg) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(zznz.zzD(zzpgVar.zzd(i11)));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzx(zznz.zzD(list.get(i11).longValue()));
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
        return zzf(list) + (size * zznz.zzu(i10));
    }

    static int zzh(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzoo) {
            zzoo zzooVar = (zzoo) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzv(zzooVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzv(list.get(i11).intValue());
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
        return zzh(list) + (size * zznz.zzu(i10));
    }

    static int zzj(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzoo) {
            zzoo zzooVar = (zzoo) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzv(zzooVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzv(list.get(i11).intValue());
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
        return zzj(list) + (size * zznz.zzu(i10));
    }

    static int zzl(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzoo) {
            zzoo zzooVar = (zzoo) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzw(zzooVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzw(list.get(i11).intValue());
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
        return zzl(list) + (size * zznz.zzu(i10));
    }

    static int zzn(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzoo) {
            zzoo zzooVar = (zzoo) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzw(zznz.zzC(zzooVar.zzd(i11)));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zznz.zzw(zznz.zzC(list.get(i11).intValue()));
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
        return zzn(list) + (size * zznz.zzu(i10));
    }

    static int zzp(List<?> list) {
        return list.size() * 4;
    }

    static int zzq(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zznz.zzu(i10) + 4);
    }

    static int zzr(List<?> list) {
        return list.size() * 8;
    }

    static int zzs(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zznz.zzu(i10) + 8);
    }

    static int zzt(List<?> list) {
        return list.size();
    }

    static int zzu(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zznz.zzu(i10) + 1);
    }

    static int zzv(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzu = zznz.zzu(i10) * size;
        if (list instanceof zzpb) {
            zzpb zzpbVar = (zzpb) list;
            while (i11 < size) {
                Object zzf = zzpbVar.zzf(i11);
                zzu += zzf instanceof zzns ? zznz.zzA((zzns) zzf) : zznz.zzy((String) zzf);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                zzu += obj instanceof zzns ? zznz.zzA((zzns) obj) : zznz.zzy((String) obj);
                i11++;
            }
        }
        return zzu;
    }

    static int zzw(int i10, Object obj, zzqc zzqcVar) {
        if (!(obj instanceof zzoz)) {
            return zznz.zzu(i10) + zznz.zzB((zzpr) obj, zzqcVar);
        }
        int zzu = zznz.zzu(i10);
        int zza2 = ((zzoz) obj).zza();
        return zzu + zznz.zzw(zza2) + zza2;
    }

    static int zzx(int i10, List<?> list, zzqc zzqcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = zznz.zzu(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            zzu += obj instanceof zzoz ? zznz.zzz((zzoz) obj) : zznz.zzB((zzpr) obj, zzqcVar);
        }
        return zzu;
    }

    static int zzy(int i10, List<zzns> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = size * zznz.zzu(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzu += zznz.zzA(list.get(i11));
        }
        return zzu;
    }

    static int zzz(int i10, List<zzpr> list, zzqc zzqcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zznz.zzG(i10, list.get(i12), zzqcVar);
        }
        return i11;
    }
}
