package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzjt implements zzgj {
    static final zzgj zza = new zzjt();

    private zzjt() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    public final boolean zza(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzju.PLAY_BILLING_ACTIVITY_CREATED_ACTION : zzju.IN_APP_BILLING_RESULT_UPDATE_ACTION : zzju.ALTERNATIVE_BILLING_ACTION : zzju.LOCAL_PURCHASES_UPDATED_ACTION : zzju.PURCHASES_UPDATED_ACTION : zzju.BROADCAST_ACTION_UNSPECIFIED) != null;
    }
}
