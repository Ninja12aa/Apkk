package com.google.android.gms.internal.places;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class zzbw extends zzbu {
    private static final Class<?> zzkd = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzbw() {
        super();
    }

    private static <E> List<E> zzd(Object obj, long j10) {
        return (List) zzdy.zzp(obj, j10);
    }

    @Override // com.google.android.gms.internal.places.zzbu
    final void zzb(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) zzdy.zzp(obj, j10);
        if (list instanceof zzbr) {
            unmodifiableList = ((zzbr) list).zzbz();
        } else {
            if (zzkd.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzcw) && (list instanceof zzbh)) {
                zzbh zzbhVar = (zzbh) list;
                if (zzbhVar.zzaa()) {
                    zzbhVar.zzab();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        zzdy.zzb(obj, j10, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008c A[ADDED_TO_REGION] */
    @Override // com.google.android.gms.internal.places.zzbu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzbs zzbsVar;
        int size;
        List zzd = zzd(obj2, j10);
        int size2 = zzd.size();
        List zzd2 = zzd(obj, j10);
        if (!zzd2.isEmpty()) {
            if (zzkd.isAssignableFrom(zzd2.getClass())) {
                ArrayList arrayList = new ArrayList(zzd2.size() + size2);
                arrayList.addAll(zzd2);
                zzbsVar = arrayList;
            } else {
                if (!(zzd2 instanceof zzdt)) {
                    if ((zzd2 instanceof zzcw) && (zzd2 instanceof zzbh)) {
                        zzbh zzbhVar = (zzbh) zzd2;
                        if (!zzbhVar.zzaa()) {
                            zzd2 = zzbhVar.zzh(zzd2.size() + size2);
                        }
                    }
                    size = zzd2.size();
                    int size3 = zzd.size();
                    if (size > 0 && size3 > 0) {
                        zzd2.addAll(zzd);
                    }
                    if (size > 0) {
                        zzd = zzd2;
                    }
                    zzdy.zzb(obj, j10, zzd);
                }
                zzbs zzbsVar2 = new zzbs(zzd2.size() + size2);
                zzbsVar2.addAll((zzdt) zzd2);
                zzbsVar = zzbsVar2;
            }
            zzdy.zzb(obj, j10, zzbsVar);
            zzd2 = zzbsVar;
            size = zzd2.size();
            int size32 = zzd.size();
            if (size > 0) {
                zzd2.addAll(zzd);
            }
            if (size > 0) {
            }
            zzdy.zzb(obj, j10, zzd);
        }
        zzd2 = zzd2 instanceof zzbr ? new zzbs(size2) : ((zzd2 instanceof zzcw) && (zzd2 instanceof zzbh)) ? ((zzbh) zzd2).zzh(size2) : new ArrayList(size2);
        zzdy.zzb(obj, j10, zzd2);
        size = zzd2.size();
        int size322 = zzd.size();
        if (size > 0) {
        }
        if (size > 0) {
        }
        zzdy.zzb(obj, j10, zzd);
    }
}
