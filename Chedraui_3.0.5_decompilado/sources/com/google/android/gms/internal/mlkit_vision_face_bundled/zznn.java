package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zznn;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzno;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public class zznn<MessageType extends zzno<MessageType, BuilderType>, BuilderType extends zznn<MessageType, BuilderType>> extends zznm<MessageType, BuilderType> implements zzow {
    /* JADX INFO: Access modifiers changed from: protected */
    public zznn(MessageType messagetype) {
        super(messagetype);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zznm, com.google.android.gms.internal.mlkit_vision_face_bundled.zzou
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final MessageType zzr() {
        if (this.zzb) {
            return (MessageType) this.zza;
        }
        ((zzno) this.zza).zzb.zzh();
        return (MessageType) super.zzr();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zznm
    public final void zzt() {
        super.zzt();
        zzno zznoVar = (zzno) this.zza;
        zznoVar.zzb = zznoVar.zzb.clone();
    }
}
