package com.android.billingclient.api;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzkr;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzdo {
    private boolean zza;
    private Transport zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdo(Context context) {
        try {
            TransportRuntime.initialize(context);
            this.zzb = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE).getTransport("PLAY_BILLING_LIBRARY", zzkr.class, Encoding.of("proto"), new Transformer() { // from class: com.android.billingclient.api.zzdn
                @Override // com.google.android.datatransport.Transformer
                public final Object apply(Object obj) {
                    return ((zzkr) obj).zzQ();
                }
            });
        } catch (Throwable unused) {
            this.zza = true;
        }
    }

    public final void zza(zzkr zzkrVar) {
        if (this.zza) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.zzb.send(Event.ofData(zzkrVar));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingLogger", "logging failed.");
        }
    }
}
