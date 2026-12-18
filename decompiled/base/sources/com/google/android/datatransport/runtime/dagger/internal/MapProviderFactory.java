package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import java.util.Map;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory implements Lazy<Map<K, Provider<V>>> {
    @Override // javax.inject.Provider
    public Map get() {
        return contributingMap();
    }
}
