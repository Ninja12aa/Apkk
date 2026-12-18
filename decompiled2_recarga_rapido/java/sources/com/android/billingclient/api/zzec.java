package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.billingclient.api.BillingResult;
import java.util.Objects;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
final class zzec extends BroadcastReceiver {
    private BillingResult zza;
    private boolean zzb = false;
    private final zzcz zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzec(zzcz zzczVar) {
        this.zzc = zzczVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingReceiver", "Null intent!");
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        if (Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION")) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
                zzcz zzczVar = this.zzc;
                if (zzczVar != null) {
                    zzczVar.zzj(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            BillingResult.Builder newBuilder = BillingResult.newBuilder();
            newBuilder.setResponseCode(intent.getIntExtra("RESPONSE_CODE", 0));
            newBuilder.setDebugMessage(com.google.android.gms.internal.play_billing.zzbo.zzc(intent.getStringExtra("DEBUG_MESSAGE")));
            BillingResult build = newBuilder.build();
            this.zza = build;
            zzcz zzczVar2 = this.zzc;
            if (zzczVar2 != null) {
                zzczVar2.zzj(build, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            com.google.android.gms.internal.play_billing.zzc.zzo("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
            return;
        }
        this.zzb = true;
        zzcz zzczVar3 = this.zzc;
        if (zzczVar3 != null) {
            zzczVar3.zzk(intent.getLongExtra("billingClientTransactionId", 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final BillingResult zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb() {
        this.zza = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzc() {
        return this.zzb;
    }
}
