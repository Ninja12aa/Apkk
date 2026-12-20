package p285s;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<K, b.c<K, V>> f35720e = new HashMap<>();

    @Override // p285s.b
    public final b.c<K, V> b(K k10) {
        return this.f35720e.get(k10);
    }

    @Override // p285s.b
    public final V c(@NonNull K k10) {
        V v10 = (V) super.c(k10);
        this.f35720e.remove(k10);
        return v10;
    }
}
