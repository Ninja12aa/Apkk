package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzab implements zzad {
    final /* synthetic */ zzs zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzab(zzs zzsVar) {
        this.zza = zzsVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad
    public final /* bridge */ /* synthetic */ Iterator zza(zzae zzaeVar, CharSequence charSequence) {
        return new zzaa(this, zzaeVar, charSequence, this.zza.zza(charSequence));
    }
}
