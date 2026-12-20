package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
abstract class zzcl<K, V> extends AbstractMap<K, V> {
    private transient Set<Map.Entry<K, V>> zza;
    private transient Set<K> zzb;
    private transient Collection<V> zzc;

    zzcl() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> zza = zza();
        this.zza = zza;
        return zza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.zzb;
        if (set != null) {
            return set;
        }
        zzcj zzcjVar = new zzcj(this);
        this.zzb = zzcjVar;
        return zzcjVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.zzc;
        if (collection != null) {
            return collection;
        }
        zzck zzckVar = new zzck(this);
        this.zzc = zzckVar;
        return zzckVar;
    }

    abstract Set<Map.Entry<K, V>> zza();
}
