package com.google.mlkit.common.sdkinternal;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes2.dex */
public abstract class LazyInstanceMap<K, V> {
    private final Map<K, V> zza = new HashMap();

    @RecentlyNonNull
    @KeepForSdk
    protected abstract V create(@RecentlyNonNull K k10);

    @RecentlyNonNull
    @KeepForSdk
    public V get(@RecentlyNonNull K k10) {
        synchronized (this.zza) {
            try {
                if (this.zza.containsKey(k10)) {
                    return this.zza.get(k10);
                }
                V create = create(k10);
                this.zza.put(k10, create);
                return create;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
