package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
class zzae<K, V> extends zzap<K, V> implements zzbo<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    public zzae(Map<K, Collection<V>> map) {
        super(map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face.zzap
    public /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face.zzap
    public final Collection<V> zzb(K k, Collection<V> collection) {
        return zzi(k, (List) collection, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbo
    public final List<V> zzc(@NullableDecl K k) {
        return (List<V>) super.zzh(k);
    }
}
