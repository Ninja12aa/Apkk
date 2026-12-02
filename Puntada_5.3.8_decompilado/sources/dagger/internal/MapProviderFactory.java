package dagger.internal;

import dagger.Lazy;
import java.util.Map;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory implements Lazy<Map<K, Provider<V>>> {
    @Override // javax.inject.Provider
    public Map<K, Provider<V>> get() {
        return contributingMap();
    }
}
