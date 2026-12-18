package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzby extends zzbs {
    private final zzca zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzby(zzca zzcaVar, int i) {
        super(zzcaVar.size(), i);
        this.zza = zzcaVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbs
    final Object zza(int i) {
        return this.zza.get(i);
    }
}
