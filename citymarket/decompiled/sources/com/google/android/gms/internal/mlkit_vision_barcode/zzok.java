package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzok;
import com.google.android.gms.internal.mlkit_vision_barcode.zzon;

/* loaded from: classes.dex */
public class zzok<MessageType extends zzon<MessageType, BuilderType>, BuilderType extends zzok<MessageType, BuilderType>> extends zznc<MessageType, BuilderType> {
    protected MessageType zza;
    protected boolean zzb = false;
    private final MessageType zzc;

    protected zzok(MessageType messagetype) {
        this.zzc = messagetype;
        this.zza = (MessageType) messagetype.zzb(4, null, null);
    }

    private static final void zzj(MessageType messagetype, MessageType messagetype2) {
        zzpz.zza().zzb(messagetype.getClass()).zzc(messagetype, messagetype2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zznc
    protected final /* bridge */ /* synthetic */ zznc zzb(zznd zzndVar) {
        zzg((zzon) zzndVar);
        return this;
    }

    protected void zzd() {
        MessageType messagetype = (MessageType) this.zza.zzb(4, null, null);
        zzj(messagetype, this.zza);
        this.zza = messagetype;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zznc
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final BuilderType clone() {
        BuilderType buildertype = (BuilderType) this.zzc.zzb(5, null, null);
        buildertype.zzg(zzh());
        return buildertype;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpq
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public MessageType zzh() {
        if (this.zzb) {
            return this.zza;
        }
        MessageType messagetype = this.zza;
        zzpz.zza().zzb(messagetype.getClass()).zze(messagetype);
        this.zzb = true;
        return this.zza;
    }

    public final BuilderType zzg(MessageType messagetype) {
        if (this.zzb) {
            zzd();
            this.zzb = false;
        }
        zzj(this.zza, messagetype);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzps
    public final /* bridge */ /* synthetic */ zzpr zzi() {
        return this.zzc;
    }
}
