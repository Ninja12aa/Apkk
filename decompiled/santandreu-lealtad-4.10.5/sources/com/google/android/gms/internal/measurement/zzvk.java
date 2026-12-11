package com.google.android.gms.internal.measurement;

import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
final class zzvk extends AbstractFuture {
    private zzvm zza;
    private final int zzb;

    /* synthetic */ zzvk(zzvm zzvmVar, int i, byte[] bArr) {
        this.zza = zzvmVar;
        this.zzb = i;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        zzvl zzvlVar;
        zzvm zzvmVar = this.zza;
        this.zza = null;
        if (zzvmVar != null && zzvmVar.zze()) {
            do {
                zzvlVar = (zzvl) zzvmVar.zzg().get();
                if (zzvlVar == null) {
                    return;
                }
                if (zzvlVar.zza() > this.zzb) {
                    return;
                } else {
                    zzvlVar.cancel(true);
                }
            } while (!LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(zzvmVar.zzg(), zzvlVar, null));
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final String pendingToString() {
        AsyncCallable zza;
        zzvm zzvmVar = this.zza;
        if (zzvmVar == null || (zza = zzvmVar.zzf().zza()) == null) {
            return null;
        }
        String obj = zza.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 11);
        sb.append("callable=[");
        sb.append(obj);
        sb.append("]");
        String sb2 = sb.toString();
        zzvl zzvlVar = (zzvl) this.zza.zzg().get();
        if (zzvlVar == null) {
            return sb2;
        }
        int length = sb2.length();
        String obj2 = zzvlVar.toString();
        StringBuilder sb3 = new StringBuilder(length + 9 + obj2.length() + 1);
        sb3.append(sb2);
        sb3.append(", trial=[");
        sb3.append(obj2);
        sb3.append("]");
        return sb3.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final boolean setFuture(ListenableFuture listenableFuture) {
        return super.setFuture(listenableFuture);
    }
}
