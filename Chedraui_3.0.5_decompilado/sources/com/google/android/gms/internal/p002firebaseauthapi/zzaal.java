package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzaal extends zzaan {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzaal() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaal(zzaak zzaakVar) {
        super(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zzf(Object obj, long j, int i) {
        zzaai zzaaiVar;
        List<L> arrayList;
        List<L> list = (List) zzacj.zzf(obj, j);
        if (list.isEmpty()) {
            if (list instanceof zzaaj) {
                arrayList = new zzaai(i);
            } else if (!(list instanceof zzabg) || !(list instanceof zzaab)) {
                arrayList = new ArrayList<>(i);
            } else {
                arrayList = ((zzaab) list).zzd(i);
            }
            zzacj.zzs(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList2 = new ArrayList(list.size() + i);
            arrayList2.addAll(list);
            zzacj.zzs(obj, j, arrayList2);
            zzaaiVar = arrayList2;
        } else if (list instanceof zzace) {
            zzaai zzaaiVar2 = new zzaai(list.size() + i);
            zzaaiVar2.addAll(zzaaiVar2.size(), (zzace) list);
            zzacj.zzs(obj, j, zzaaiVar2);
            zzaaiVar = zzaaiVar2;
        } else {
            if (!(list instanceof zzabg) || !(list instanceof zzaab)) {
                return list;
            }
            zzaab zzaabVar = (zzaab) list;
            if (zzaabVar.zzc()) {
                return list;
            }
            zzaab zzd = zzaabVar.zzd(list.size() + i);
            zzacj.zzs(obj, j, zzd);
            return zzd;
        }
        return zzaaiVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final <L> List<L> zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final void zzb(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) zzacj.zzf(obj, j);
        if (list instanceof zzaaj) {
            unmodifiableList = ((zzaaj) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if (!(list instanceof zzabg) || !(list instanceof zzaab)) {
                unmodifiableList = Collections.unmodifiableList(list);
            } else {
                zzaab zzaabVar = (zzaab) list;
                if (zzaabVar.zzc()) {
                    zzaabVar.zzb();
                    return;
                }
                return;
            }
        }
        zzacj.zzs(obj, j, unmodifiableList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final <E> void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzacj.zzf(obj2, j);
        List zzf = zzf(obj, j, list.size());
        int size = zzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            zzf.addAll(list);
        }
        if (size > 0) {
            list = zzf;
        }
        zzacj.zzs(obj, j, list);
    }
}
