package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;

/* loaded from: classes.dex */
public abstract class zznc<MessageType extends zznd<MessageType, BuilderType>, BuilderType extends zznc<MessageType, BuilderType>> implements zzpq {
    @Override // 
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    protected abstract BuilderType zzb(MessageType messagetype);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpq
    public final /* bridge */ /* synthetic */ zzpq zzc(zzpr zzprVar) {
        if (zzi().getClass().isInstance(zzprVar)) {
            return zzb((zznd) zzprVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
