package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class zzat<K, V> extends zzbe<K, V> implements zzcf<K, V> {
    protected zzat(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbe
    final Collection<V> zza(K k10, Collection<V> collection) {
        return zzg(k10, (List) collection, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcf
    public final List<V> zzb(K k10) {
        return (List<V>) super.zzf(k10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbe
    /* bridge */ /* synthetic */ Collection zzc() {
        throw null;
    }
}
