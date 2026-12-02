package androidx.core.util;

import android.util.LruCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class LruCacheKt {
    @NotNull
    public static final <K, V> LruCache<K, V> lruCache(final int i, @NotNull final Function2<? super K, ? super V, Integer> function2, @NotNull final Function1<? super K, ? extends V> function1, @NotNull final Function4 function4) {
        return new LruCache(i, function2, function1, function4) { // from class: androidx.core.util.LruCacheKt$lruCache$4
            final /* synthetic */ Function1 $create;
            final /* synthetic */ Function2 $sizeOf;

            @Override // android.util.LruCache
            protected int sizeOf(Object obj, Object obj2) {
                return ((Number) this.$sizeOf.invoke(obj, obj2)).intValue();
            }

            @Override // android.util.LruCache
            protected Object create(Object obj) {
                return this.$create.invoke(obj);
            }

            @Override // android.util.LruCache
            protected void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
                throw null;
            }
        };
    }
}
