package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzim;
import com.google.android.gms.internal.measurement.zzin;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class zzim<MessageType extends zzin<MessageType, BuilderType>, BuilderType extends zzim<MessageType, BuilderType>> implements zzlk {
    @Override // com.google.android.gms.internal.measurement.zzlk
    public final /* synthetic */ zzlk zzaA(byte[] bArr, zzjq zzjqVar) {
        return zzax(bArr, 0, bArr.length, zzjqVar);
    }

    @Override // 
    /* renamed from: zzau, reason: merged with bridge method [inline-methods] */
    public abstract zzim clone();

    protected abstract zzim zzav(zzin zzinVar);

    public zzim zzaw(byte[] bArr, int i6, int i7) {
        throw null;
    }

    public zzim zzax(byte[] bArr, int i6, int i7, zzjq zzjqVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final /* bridge */ /* synthetic */ zzlk zzay(zzll zzllVar) {
        if (zzbO().getClass().isInstance(zzllVar)) {
            return zzav((zzin) zzllVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final /* synthetic */ zzlk zzaz(byte[] bArr) {
        return zzaw(bArr, 0, bArr.length);
    }
}
