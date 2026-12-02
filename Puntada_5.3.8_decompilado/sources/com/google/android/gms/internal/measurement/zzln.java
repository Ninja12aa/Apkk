package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzln {
    private static final zzmf zza = new zzmh();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzit.zzb(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = size * zzit.zzi(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzi += zzit.zzb((zzia) list.get(i2));
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjn) {
            zzjn zzjnVar = (zzjn) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzd(zzjnVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzd(((Integer) list.get(i2)).intValue());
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
        return size * zzit.zzf(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(List list) {
        return list.size() << 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzit.zzc(i, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(List list) {
        return list.size() << 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List list, zzll zzllVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzit.zzb(i, (zzkt) list.get(i3), zzllVar);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjn) {
            zzjn zzjnVar = (zzjn) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzf(zzjnVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzf(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzke) {
            zzke zzkeVar = (zzke) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzd(zzkeVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzd(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, Object obj, zzll zzllVar) {
        return zzit.zzc(i, (zzkt) obj, zzllVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List list, zzll zzllVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzit.zzi(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            zzi += zzit.zza((zzkt) list.get(i2), zzllVar);
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjn) {
            zzjn zzjnVar = (zzjn) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzh(zzjnVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzh(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzke) {
            zzke zzkeVar = (zzke) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzf(zzkeVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzf(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List list) {
        int zzb;
        int zzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int zzi = zzit.zzi(i) * size;
        if (list instanceof zzka) {
            zzka zzkaVar = (zzka) list;
            while (i2 < size) {
                Object zza2 = zzkaVar.zza(i2);
                if (zza2 instanceof zzia) {
                    zzb2 = zzit.zzb((zzia) zza2);
                } else {
                    zzb2 = zzit.zzb((String) zza2);
                }
                zzi += zzb2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzia) {
                    zzb = zzit.zzb((zzia) obj);
                } else {
                    zzb = zzit.zzb((String) obj);
                }
                zzi += zzb;
                i2++;
            }
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjn) {
            zzjn zzjnVar = (zzjn) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzj(zzjnVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzj(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzit.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzke) {
            zzke zzkeVar = (zzke) list;
            i = 0;
            while (i2 < size) {
                i += zzit.zzg(zzkeVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzit.zzg(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzmf zza() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zza(Object obj, int i, List list, zzjo zzjoVar, Object obj2, zzmf zzmfVar) {
        if (zzjoVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) list.get(i3);
                int intValue = num.intValue();
                if (zzjoVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = zza(obj, i, intValue, obj2, zzmfVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zzjoVar.zza(intValue2)) {
                    obj2 = zza(obj, i, intValue2, obj2, zzmfVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zza(Object obj, int i, int i2, Object obj2, zzmf zzmfVar) {
        if (obj2 == null) {
            obj2 = zzmfVar.zzc(obj);
        }
        zzmfVar.zzb(obj2, i, i2);
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zziz zzizVar, Object obj, Object obj2) {
        zzjd zza2 = zzizVar.zza(obj2);
        if (zza2.zza.isEmpty()) {
            return;
        }
        zzizVar.zzb(obj).zza(zza2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzkm zzkmVar, Object obj, Object obj2, long j) {
        zzmg.zza(obj, j, zzkmVar.zza(zzmg.zze(obj, j), zzmg.zze(obj2, j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzmf zzmfVar, Object obj, Object obj2) {
        zzmfVar.zzc(obj, zzmfVar.zza(zzmfVar.zzd(obj), zzmfVar.zzd(obj2)));
    }

    public static void zza(Class cls) {
        zzjk.class.isAssignableFrom(cls);
    }

    public static void zza(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zza(i, list, z);
    }

    public static void zza(int i, List list, zzna zznaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zza(i, list);
    }

    public static void zzb(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzb(i, list, z);
    }

    public static void zzc(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzc(i, list, z);
    }

    public static void zzd(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzd(i, list, z);
    }

    public static void zze(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zze(i, list, z);
    }

    public static void zzf(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzf(i, list, z);
    }

    public static void zza(int i, List list, zzna zznaVar, zzll zzllVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zza(i, list, zzllVar);
    }

    public static void zzg(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzg(i, list, z);
    }

    public static void zzh(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzh(i, list, z);
    }

    public static void zzb(int i, List list, zzna zznaVar, zzll zzllVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzb(i, list, zzllVar);
    }

    public static void zzi(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzi(i, list, z);
    }

    public static void zzj(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzj(i, list, z);
    }

    public static void zzk(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzk(i, list, z);
    }

    public static void zzl(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzl(i, list, z);
    }

    public static void zzb(int i, List list, zzna zznaVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzb(i, list);
    }

    public static void zzm(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzm(i, list, z);
    }

    public static void zzn(int i, List list, zzna zznaVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznaVar.zzn(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
