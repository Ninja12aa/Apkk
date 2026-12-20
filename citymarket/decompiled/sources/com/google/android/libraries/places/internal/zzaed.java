package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzaed extends zzaef {
    private zzaed() {
        super(null);
    }

    @Override // com.google.android.libraries.places.internal.zzaef
    final void zza(Object obj, long j10) {
        ((zzadr) zzagd.zzf(obj, j10)).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzaef
    final void zzb(Object obj, Object obj2, long j10) {
        zzadr zzadrVar = (zzadr) zzagd.zzf(obj, j10);
        zzadr zzadrVar2 = (zzadr) zzagd.zzf(obj2, j10);
        int size = zzadrVar.size();
        int size2 = zzadrVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzadrVar.zzc()) {
                zzadrVar = zzadrVar.zzf(size2 + size);
            }
            zzadrVar.addAll(zzadrVar2);
        }
        if (size > 0) {
            zzadrVar2 = zzadrVar;
        }
        zzagd.zzs(obj, j10, zzadrVar2);
    }

    /* synthetic */ zzaed(zzaec zzaecVar) {
        super(null);
    }
}
