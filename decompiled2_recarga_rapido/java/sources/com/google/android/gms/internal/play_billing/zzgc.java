package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgc;
import com.google.android.gms.internal.play_billing.zzgg;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public class zzgc<MessageType extends zzgg<MessageType, BuilderType>, BuilderType extends zzgc<MessageType, BuilderType>> extends zzeq<MessageType, BuilderType> {
    protected zzgg zza;
    private final zzgg zzb;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzgc(MessageType messagetype) {
        this.zzb = messagetype;
        if (!messagetype.zzF()) {
            this.zza = messagetype.zzs();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object obj, Object obj2) {
        zzht.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeq
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzgc clone() {
        zzgc zzgcVar = (zzgc) this.zzb.zzd(5, null, null);
        zzgcVar.zza = zzk();
        return zzgcVar;
    }

    public final zzgc zzh(zzgg zzggVar) {
        if (!this.zzb.equals(zzggVar)) {
            if (!this.zza.zzF()) {
                zzn();
            }
            zza(this.zza, zzggVar);
        }
        return this;
    }

    public final MessageType zzi() {
        MessageType zzk = zzk();
        if (zzk.zzo()) {
            return zzk;
        }
        throw new zzik(zzk);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhl
    /* renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public MessageType zzk() {
        if (!this.zza.zzF()) {
            return (MessageType) this.zza;
        }
        this.zza.zzz();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhn
    public final /* synthetic */ zzhm zzl() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzm() {
        if (this.zza.zzF()) {
            return;
        }
        zzn();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzn() {
        zzgg zzs = this.zzb.zzs();
        zza(zzs, this.zza);
        this.zza = zzs;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhn
    public final boolean zzo() {
        return zzgg.zzE(this.zza, false);
    }
}
