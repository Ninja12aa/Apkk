package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public abstract class zzaan {
    private static final zzaan zza;
    private static final zzaan zzb;

    static {
        zzaak zzaakVar = null;
        zza = new zzaal(zzaakVar);
        zzb = new zzaam(zzaakVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaan(zzaak zzaakVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaan zzd() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzaan zze() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> List<L> zza(Object obj, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzb(Object obj, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> void zzc(Object obj, Object obj2, long j);
}
