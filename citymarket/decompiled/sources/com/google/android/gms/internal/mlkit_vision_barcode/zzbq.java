package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzbq extends AbstractCollection {
    final /* synthetic */ zzbr zza;

    zzbq(zzbr zzbrVar) {
        this.zza = zzbrVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzbr zzbrVar = this.zza;
        Map zzc = zzbrVar.zzc();
        return zzc != null ? zzc.values().iterator() : new zzbl(zzbrVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.size();
    }
}
