package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zznm;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzns;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public class zznm<MessageType extends zzns<MessageType, BuilderType>, BuilderType extends zznm<MessageType, BuilderType>> extends zzlz<MessageType, BuilderType> {
    protected MessageType zza;
    protected boolean zzb = false;
    private final MessageType zzc;

    /* JADX INFO: Access modifiers changed from: protected */
    public zznm(MessageType messagetype) {
        this.zzc = messagetype;
        this.zza = (MessageType) messagetype.zzh(4, null, null);
    }

    private static final void zza(MessageType messagetype, MessageType messagetype2) {
        zzpe.zza().zzb(messagetype.getClass()).zzg(messagetype, messagetype2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlz
    protected final /* bridge */ /* synthetic */ zzlz zzl(zzma zzmaVar) {
        zzo((zzns) zzmaVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlz
    /* renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final BuilderType clone() {
        BuilderType buildertype = (BuilderType) this.zzc.zzh(5, null, null);
        buildertype.zzo(zzr());
        return buildertype;
    }

    public final BuilderType zzo(MessageType messagetype) {
        if (this.zzb) {
            zzt();
            this.zzb = false;
        }
        zza(this.zza, messagetype);
        return this;
    }

    public final MessageType zzp() {
        MessageType zzr = zzr();
        if (zzr.zzu()) {
            return zzr;
        }
        throw new zzpu(zzr);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzou
    /* renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public MessageType zzr() {
        if (this.zzb) {
            return this.zza;
        }
        MessageType messagetype = this.zza;
        zzpe.zza().zzb(messagetype.getClass()).zzf(messagetype);
        this.zzb = true;
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzow
    public final /* bridge */ /* synthetic */ zzov zzs() {
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzt() {
        MessageType messagetype = (MessageType) this.zza.zzh(4, null, null);
        zza(messagetype, this.zza);
        this.zza = messagetype;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzow
    public final boolean zzu() {
        throw null;
    }
}
