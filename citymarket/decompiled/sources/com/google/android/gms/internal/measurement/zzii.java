package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class zzii extends zzik {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzii() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    final void zza(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) zzkf.zzn(obj, j10);
        if (list instanceof zzig) {
            unmodifiableList = ((zzig) list).zzi();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzjd) && (list instanceof zzhy)) {
                zzhy zzhyVar = (zzhy) list;
                if (zzhyVar.zza()) {
                    zzhyVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        zzkf.zzo(obj, j10, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0094 A[ADDED_TO_REGION] */
    @Override // com.google.android.gms.internal.measurement.zzik
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzif zzifVar;
        int size;
        List list = (List) zzkf.zzn(obj2, j10);
        int size2 = list.size();
        List list2 = (List) zzkf.zzn(obj, j10);
        if (!list2.isEmpty()) {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size2);
                arrayList.addAll(list2);
                zzifVar = arrayList;
            } else {
                if (!(list2 instanceof zzka)) {
                    if ((list2 instanceof zzjd) && (list2 instanceof zzhy)) {
                        zzhy zzhyVar = (zzhy) list2;
                        if (!zzhyVar.zza()) {
                            list2 = zzhyVar.zze(list2.size() + size2);
                        }
                    }
                    size = list2.size();
                    int size3 = list.size();
                    if (size > 0 && size3 > 0) {
                        list2.addAll(list);
                    }
                    if (size > 0) {
                        list = list2;
                    }
                    zzkf.zzo(obj, j10, list);
                }
                zzif zzifVar2 = new zzif(list2.size() + size2);
                zzifVar2.addAll(zzifVar2.size(), (zzka) list2);
                zzifVar = zzifVar2;
            }
            zzkf.zzo(obj, j10, zzifVar);
            list2 = zzifVar;
            size = list2.size();
            int size32 = list.size();
            if (size > 0) {
                list2.addAll(list);
            }
            if (size > 0) {
            }
            zzkf.zzo(obj, j10, list);
        }
        list2 = list2 instanceof zzig ? new zzif(size2) : ((list2 instanceof zzjd) && (list2 instanceof zzhy)) ? ((zzhy) list2).zze(size2) : new ArrayList(size2);
        zzkf.zzo(obj, j10, list2);
        size = list2.size();
        int size322 = list.size();
        if (size > 0) {
        }
        if (size > 0) {
        }
        zzkf.zzo(obj, j10, list);
    }

    /* synthetic */ zzii(zzih zzihVar) {
        super(null);
    }
}
