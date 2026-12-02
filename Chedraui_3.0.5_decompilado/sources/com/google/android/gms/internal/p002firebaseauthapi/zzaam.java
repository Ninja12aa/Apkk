package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzaam extends zzaan {
    private zzaam() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaam(zzaak zzaakVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final <L> List<L> zza(Object obj, long j) {
        zzaab zzaabVar = (zzaab) zzacj.zzf(obj, j);
        if (zzaabVar.zzc()) {
            return zzaabVar;
        }
        int size = zzaabVar.size();
        zzaab zzd = zzaabVar.zzd(size == 0 ? 10 : size + size);
        zzacj.zzs(obj, j, zzd);
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final void zzb(Object obj, long j) {
        ((zzaab) zzacj.zzf(obj, j)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaan
    public final <E> void zzc(Object obj, Object obj2, long j) {
        zzaab zzaabVar = (zzaab) zzacj.zzf(obj, j);
        zzaab zzaabVar2 = (zzaab) zzacj.zzf(obj2, j);
        int size = zzaabVar.size();
        int size2 = zzaabVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzaabVar.zzc()) {
                zzaabVar = zzaabVar.zzd(size2 + size);
            }
            zzaabVar.addAll(zzaabVar2);
        }
        if (size > 0) {
            zzaabVar2 = zzaabVar;
        }
        zzacj.zzs(obj, j, zzaabVar2);
    }
}
