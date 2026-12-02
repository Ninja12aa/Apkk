package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlz;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzma;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzlz<MessageType extends zzma<MessageType, BuilderType>, BuilderType extends zzlz<MessageType, BuilderType>> implements zzou {
    @Override // 
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    protected abstract BuilderType zzl(MessageType messagetype);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzou
    public final /* bridge */ /* synthetic */ zzou zzm(zzov zzovVar) {
        if (!zzs().getClass().isInstance(zzovVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        return zzl((zzma) zzovVar);
    }
}
