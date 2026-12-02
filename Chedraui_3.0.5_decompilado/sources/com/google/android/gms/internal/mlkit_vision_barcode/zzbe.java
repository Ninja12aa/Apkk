package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public abstract class zzbe<K, V> extends zzbg<K, V> implements Serializable {
    private transient Map<K, Collection<V>> zza;
    private transient int zzb;

    public zzbe(Map<K, Collection<V>> map) {
        if (map.isEmpty()) {
            this.zza = map;
            return;
        }
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ int zzd(zzbe zzbeVar) {
        int i = zzbeVar.zzb;
        zzbeVar.zzb = i + 1;
        return i;
    }

    public static /* synthetic */ int zze(zzbe zzbeVar) {
        int i = zzbeVar.zzb;
        zzbeVar.zzb = i - 1;
        return i;
    }

    public static /* synthetic */ int zzf(zzbe zzbeVar, int i) {
        int i2 = zzbeVar.zzb + i;
        zzbeVar.zzb = i2;
        return i2;
    }

    public static /* synthetic */ int zzg(zzbe zzbeVar, int i) {
        int i2 = zzbeVar.zzb - i;
        zzbeVar.zzb = i2;
        return i2;
    }

    public static /* synthetic */ Map zzj(zzbe zzbeVar) {
        return zzbeVar.zza;
    }

    public abstract Collection<V> zza();

    public Collection<V> zzb(@NullableDecl K k, Collection<V> collection) {
        throw null;
    }

    public final Collection<V> zzh(@NullableDecl K k) {
        Collection<V> collection = this.zza.get(k);
        if (collection == null) {
            collection = zza();
        }
        return zzb(k, collection);
    }

    public final List<V> zzi(@NullableDecl K k, List<V> list, @NullableDecl zzbb zzbbVar) {
        if (list instanceof RandomAccess) {
            return new zzaz(this, k, list, zzbbVar);
        }
        return new zzbd(this, k, list, zzbbVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbg
    final Map<K, Collection<V>> zzk() {
        return new zzaw(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbg
    final Set<K> zzl() {
        return new zzay(this, this.zza);
    }

    public final void zzn() {
        Iterator<Collection<V>> it = this.zza.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbg, com.google.android.gms.internal.mlkit_vision_barcode.zzcl
    public final boolean zzo(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.zza.get(k);
        if (collection == null) {
            Collection<V> zza = zza();
            if (zza.add(v)) {
                this.zzb++;
                this.zza.put(k, zza);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        }
        if (!collection.add(v)) {
            return false;
        }
        this.zzb++;
        return true;
    }

    public static /* synthetic */ void zzm(zzbe zzbeVar, Object obj) {
        Collection<V> collection;
        Map<K, Collection<V>> map = zzbeVar.zza;
        Objects.requireNonNull(map);
        try {
            collection = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            collection = null;
        }
        Collection<V> collection2 = collection;
        if (collection2 != null) {
            int size = collection2.size();
            collection2.clear();
            zzbeVar.zzb -= size;
        }
    }
}
