package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class zzpd extends zzpf {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzpd() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpf
    final void zza(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) zzra.zzn(obj, j10);
        if (list instanceof zzpb) {
            unmodifiableList = ((zzpb) list).zzh();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzpy) && (list instanceof zzot)) {
                zzot zzotVar = (zzot) list;
                if (zzotVar.zza()) {
                    zzotVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        zzra.zzo(obj, j10, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0094 A[ADDED_TO_REGION] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final <E> void zzb(Object obj, Object obj2, long j10) {
        zzpa zzpaVar;
        int size;
        List list = (List) zzra.zzn(obj2, j10);
        int size2 = list.size();
        List list2 = (List) zzra.zzn(obj, j10);
        if (!list2.isEmpty()) {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size2);
                arrayList.addAll(list2);
                zzpaVar = arrayList;
            } else {
                if (!(list2 instanceof zzqu)) {
                    if ((list2 instanceof zzpy) && (list2 instanceof zzot)) {
                        zzot zzotVar = (zzot) list2;
                        if (!zzotVar.zza()) {
                            list2 = zzotVar.zze(list2.size() + size2);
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
                    zzra.zzo(obj, j10, list);
                }
                zzpa zzpaVar2 = new zzpa(list2.size() + size2);
                zzpaVar2.addAll(zzpaVar2.size(), (zzqu) list2);
                zzpaVar = zzpaVar2;
            }
            zzra.zzo(obj, j10, zzpaVar);
            list2 = zzpaVar;
            size = list2.size();
            int size32 = list.size();
            if (size > 0) {
                list2.addAll(list);
            }
            if (size > 0) {
            }
            zzra.zzo(obj, j10, list);
        }
        list2 = list2 instanceof zzpb ? new zzpa(size2) : ((list2 instanceof zzpy) && (list2 instanceof zzot)) ? ((zzot) list2).zze(size2) : new ArrayList(size2);
        zzra.zzo(obj, j10, list2);
        size = list2.size();
        int size322 = list.size();
        if (size > 0) {
        }
        if (size > 0) {
        }
        zzra.zzo(obj, j10, list);
    }

    /* synthetic */ zzpd(zzpc zzpcVar) {
        super(null);
    }
}
