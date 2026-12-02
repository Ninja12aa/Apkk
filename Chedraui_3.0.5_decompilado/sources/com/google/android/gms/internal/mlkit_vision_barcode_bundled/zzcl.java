package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
final class zzcl extends zzcn {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzcl() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzcl(zzck zzckVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcn
    public final void zza(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) zzeh.zzf(obj, j);
        if (list instanceof zzcj) {
            unmodifiableList = ((zzcj) list).zzd();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if (!(list instanceof zzdg) || !(list instanceof zzcb)) {
                unmodifiableList = Collections.unmodifiableList(list);
            } else {
                zzcb zzcbVar = (zzcb) list;
                if (zzcbVar.zzc()) {
                    zzcbVar.zzb();
                    return;
                }
                return;
            }
        }
        zzeh.zzs(obj, j, unmodifiableList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcn
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zzci zzciVar;
        List list = (List) zzeh.zzf(obj2, j);
        int size = list.size();
        List list2 = (List) zzeh.zzf(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zzcj) {
                list2 = new zzci(size);
            } else if (!(list2 instanceof zzdg) || !(list2 instanceof zzcb)) {
                list2 = new ArrayList(size);
            } else {
                list2 = ((zzcb) list2).zze(size);
            }
            zzeh.zzs(obj, j, list2);
        } else {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                zzeh.zzs(obj, j, arrayList);
                zzciVar = arrayList;
            } else if (list2 instanceof zzec) {
                zzci zzciVar2 = new zzci(list2.size() + size);
                zzciVar2.addAll(zzciVar2.size(), (zzec) list2);
                zzeh.zzs(obj, j, zzciVar2);
                zzciVar = zzciVar2;
            } else if ((list2 instanceof zzdg) && (list2 instanceof zzcb)) {
                zzcb zzcbVar = (zzcb) list2;
                if (!zzcbVar.zzc()) {
                    list2 = zzcbVar.zze(list2.size() + size);
                    zzeh.zzs(obj, j, list2);
                }
            }
            list2 = zzciVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zzeh.zzs(obj, j, list);
    }
}
