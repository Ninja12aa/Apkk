package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
abstract class zzbg<K, V> implements zzcn<K, V> {
    private transient Set<K> zza;
    private transient Map<K, Collection<V>> zzb;

    zzbg() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcn) {
            return zzq().equals(((zzcn) obj).zzq());
        }
        return false;
    }

    public final int hashCode() {
        return zzq().hashCode();
    }

    public final String toString() {
        return ((zzaw) zzq()).zza.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn
    public boolean zzd(K k10, V v10) {
        throw null;
    }

    abstract Set<K> zzh();

    abstract Map<K, Collection<V>> zzi();

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn
    public final Set<K> zzp() {
        Set<K> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<K> zzh = zzh();
        this.zza = zzh;
        return zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn
    public final Map<K, Collection<V>> zzq() {
        Map<K, Collection<V>> map = this.zzb;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> zzi = zzi();
        this.zzb = zzi;
        return zzi;
    }
}
