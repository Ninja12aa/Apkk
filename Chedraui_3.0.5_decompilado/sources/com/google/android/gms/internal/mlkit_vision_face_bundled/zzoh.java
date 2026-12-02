package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zzoh extends zzoj {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzoh() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzoh(zzog zzogVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzoj
    public final void zza(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) zzqf.zzf(obj, j);
        if (list instanceof zzof) {
            unmodifiableList = ((zzof) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if (!(list instanceof zzpd) || !(list instanceof zznx)) {
                unmodifiableList = Collections.unmodifiableList(list);
            } else {
                zznx zznxVar = (zznx) list;
                if (zznxVar.zzc()) {
                    zznxVar.zzb();
                    return;
                }
                return;
            }
        }
        zzqf.zzs(obj, j, unmodifiableList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzoj
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zzoe zzoeVar;
        List list = (List) zzqf.zzf(obj2, j);
        int size = list.size();
        List list2 = (List) zzqf.zzf(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zzof) {
                list2 = new zzoe(size);
            } else if (!(list2 instanceof zzpd) || !(list2 instanceof zznx)) {
                list2 = new ArrayList(size);
            } else {
                list2 = ((zznx) list2).zzd(size);
            }
            zzqf.zzs(obj, j, list2);
        } else {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                zzqf.zzs(obj, j, arrayList);
                zzoeVar = arrayList;
            } else if (list2 instanceof zzqa) {
                zzoe zzoeVar2 = new zzoe(list2.size() + size);
                zzoeVar2.addAll(zzoeVar2.size(), (zzqa) list2);
                zzqf.zzs(obj, j, zzoeVar2);
                zzoeVar = zzoeVar2;
            } else if ((list2 instanceof zzpd) && (list2 instanceof zznx)) {
                zznx zznxVar = (zznx) list2;
                if (!zznxVar.zzc()) {
                    list2 = zznxVar.zzd(list2.size() + size);
                    zzqf.zzs(obj, j, list2);
                }
            }
            list2 = zzoeVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zzqf.zzs(obj, j, list);
    }
}
