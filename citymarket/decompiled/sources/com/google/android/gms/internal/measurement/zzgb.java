package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;

/* loaded from: classes.dex */
public abstract class zzgb<MessageType extends zzgc<MessageType, BuilderType>, BuilderType extends zzgb<MessageType, BuilderType>> implements zziv {
    @Override // 
    public abstract BuilderType zzaq();

    public BuilderType zzar(byte[] bArr, int i10, int i11) {
        throw null;
    }

    public BuilderType zzas(byte[] bArr, int i10, int i11, zzhd zzhdVar) {
        throw null;
    }

    protected abstract BuilderType zzat(MessageType messagetype);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zziv
    public final /* bridge */ /* synthetic */ zziv zzau(zziw zziwVar) {
        if (zzbK().getClass().isInstance(zziwVar)) {
            return zzat((zzgc) zziwVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.zziv
    public final /* bridge */ /* synthetic */ zziv zzav(byte[] bArr, zzhd zzhdVar) {
        return zzas(bArr, 0, bArr.length, zzhdVar);
    }

    @Override // com.google.android.gms.internal.measurement.zziv
    public final /* bridge */ /* synthetic */ zziv zzaw(byte[] bArr) {
        return zzar(bArr, 0, bArr.length);
    }
}
