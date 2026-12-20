package com.google.android.libraries.places.internal;

import java.util.List;

/* loaded from: classes2.dex */
final class zzafe {
    private static final Class zza;
    private static final zzaft zzb;
    private static final zzaft zzc;
    private static final zzaft zzd;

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
        zzd = new zzafv();
    }

    public static zzaft zzA() {
        return zzc;
    }

    public static zzaft zzB() {
        return zzd;
    }

    static void zzC(zzada zzadaVar, Object obj, Object obj2) {
        zzadaVar.zza(obj2);
        throw null;
    }

    static void zzD(zzaft zzaftVar, Object obj, Object obj2) {
        zzaftVar.zzf(obj, zzaftVar.zzd(zzaftVar.zzc(obj), zzaftVar.zzc(obj2)));
    }

    public static void zzE(Class cls) {
        Class cls2;
        if (!zzadk.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static void zzG(zzaem zzaemVar, Object obj, Object obj2, long j10) {
        zzael zzaelVar = (zzael) zzagd.zzf(obj, j10);
        zzael zzaelVar2 = (zzael) zzagd.zzf(obj2, j10);
        if (!zzaelVar2.isEmpty()) {
            if (!zzaelVar.zzd()) {
                zzaelVar = zzaelVar.zza();
            }
            zzaelVar.zzc(zzaelVar2);
        }
        zzagd.zzs(obj, j10, zzaelVar);
    }

    public static void zzH(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzc(i10, list, z10);
    }

    public static void zzI(int i10, List list, zzacy zzacyVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zze(i10, list);
    }

    public static void zzJ(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzg(i10, list, z10);
    }

    public static void zzK(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzi(i10, list, z10);
    }

    public static void zzL(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzk(i10, list, z10);
    }

    public static void zzM(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzm(i10, list, z10);
    }

    public static void zzN(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzo(i10, list, z10);
    }

    public static void zzO(int i10, List list, zzacy zzacyVar, zzafc zzafcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzacyVar.zzp(i10, list.get(i11), zzafcVar);
        }
    }

    public static void zzP(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzr(i10, list, z10);
    }

    public static void zzQ(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzt(i10, list, z10);
    }

    public static void zzR(int i10, List list, zzacy zzacyVar, zzafc zzafcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzacyVar.zzu(i10, list.get(i11), zzafcVar);
        }
    }

    public static void zzS(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzw(i10, list, z10);
    }

    public static void zzT(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzy(i10, list, z10);
    }

    public static void zzU(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzA(i10, list, z10);
    }

    public static void zzV(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzC(i10, list, z10);
    }

    public static void zzW(int i10, List list, zzacy zzacyVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzE(i10, list);
    }

    public static void zzX(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzG(i10, list, z10);
    }

    public static void zzY(int i10, List list, zzacy zzacyVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzacyVar.zzI(i10, list, z10);
    }

    private static zzaft zzZ(boolean z10) {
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
            return (zzaft) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zza(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzacx.zzA(i10 << 3) + 1);
    }

    static int zzb(List list) {
        return list.size();
    }

    static int zzc(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = size * zzacx.zzz(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzz += zzacx.zzt((zzacp) list.get(i11));
        }
        return zzz;
    }

    static int zzd(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzacx.zzz(i10));
    }

    static int zze(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzadl) {
            zzadl zzadlVar = (zzadl) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzv(zzadlVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzv(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzf(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzacx.zzA(i10 << 3) + 4);
    }

    static int zzg(List list) {
        return list.size() * 4;
    }

    static int zzh(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzacx.zzA(i10 << 3) + 8);
    }

    static int zzi(List list) {
        return list.size() * 8;
    }

    static int zzj(int i10, List list, zzafc zzafcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzacx.zzu(i10, (zzaer) list.get(i12), zzafcVar);
        }
        return i11;
    }

    static int zzk(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzacx.zzz(i10));
    }

    static int zzl(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzadl) {
            zzadl zzadlVar = (zzadl) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzv(zzadlVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzv(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzm(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzacx.zzz(i10));
    }

    static int zzn(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaeg) {
            zzaeg zzaegVar = (zzaeg) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzB(zzaegVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzo(int i10, Object obj, zzafc zzafcVar) {
        if (!(obj instanceof zzadx)) {
            return zzacx.zzA(i10 << 3) + zzacx.zzx((zzaer) obj, zzafcVar);
        }
        int zzA = zzacx.zzA(i10 << 3);
        int zza2 = ((zzadx) obj).zza();
        return zzA + zzacx.zzA(zza2) + zza2;
    }

    static int zzp(int i10, List list, zzafc zzafcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = zzacx.zzz(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            zzz += obj instanceof zzadx ? zzacx.zzw((zzadx) obj) : zzacx.zzx((zzaer) obj, zzafcVar);
        }
        return zzz;
    }

    static int zzq(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzacx.zzz(i10));
    }

    static int zzr(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzadl) {
            zzadl zzadlVar = (zzadl) list;
            i10 = 0;
            while (i11 < size) {
                int zzd2 = zzadlVar.zzd(i11);
                i10 += zzacx.zzA((zzd2 >> 31) ^ (zzd2 + zzd2));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i10 += zzacx.zzA((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzs(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzacx.zzz(i10));
    }

    static int zzt(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaeg) {
            zzaeg zzaegVar = (zzaeg) list;
            i10 = 0;
            while (i11 < size) {
                long zzd2 = zzaegVar.zzd(i11);
                i10 += zzacx.zzB((zzd2 >> 63) ^ (zzd2 + zzd2));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i10 += zzacx.zzB((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzu(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int zzz = zzacx.zzz(i10) * size;
        if (list instanceof zzadz) {
            zzadz zzadzVar = (zzadz) list;
            while (i11 < size) {
                Object zze = zzadzVar.zze(i11);
                zzz += zze instanceof zzacp ? zzacx.zzt((zzacp) zze) : zzacx.zzy((String) zze);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                zzz += obj instanceof zzacp ? zzacx.zzt((zzacp) obj) : zzacx.zzy((String) obj);
                i11++;
            }
        }
        return zzz;
    }

    static int zzv(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzacx.zzz(i10));
    }

    static int zzw(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzadl) {
            zzadl zzadlVar = (zzadl) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzA(zzadlVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzA(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzx(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzacx.zzz(i10));
    }

    static int zzy(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaeg) {
            zzaeg zzaegVar = (zzaeg) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzB(zzaegVar.zzd(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += zzacx.zzB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zzaft zzz() {
        return zzb;
    }
}
