package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzim;
import com.google.android.gms.internal.measurement.zzin;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
