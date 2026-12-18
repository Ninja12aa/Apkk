package com.android.billingclient.api;

import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzjn;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzcs implements com.google.android.gms.internal.play_billing.zzdd {
    final /* synthetic */ Consumer zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzcw zzc;
    final /* synthetic */ int zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcs(zzcw zzcwVar, int i, Consumer consumer, Runnable runnable) {
        this.zzd = i;
        this.zza = consumer;
        this.zzb = runnable;
        Objects.requireNonNull(zzcwVar);
        this.zzc = zzcwVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.zzc.zzaR(zzjn.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, zzdc.zzF);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.zzc.zzaR(zzjn.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, zzdc.zzF);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.zzb.run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        boolean zzaO;
        BillingResult zzaP;
        Integer num = (Integer) obj;
        int intValue = num.intValue();
        zzcw zzcwVar = this.zzc;
        zzaO = zzcw.zzaO(intValue);
        if (zzaO) {
            zzaP = zzcwVar.zzaP(this.zzd, num.intValue());
            this.zza.accept(zzaP);
        } else {
            this.zzb.run();
        }
    }
}
