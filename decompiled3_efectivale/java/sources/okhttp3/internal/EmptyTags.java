package okhttp3.internal;

import kotlin.Metadata;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class EmptyTags extends Tags {

    @NotNull
    public static final EmptyTags INSTANCE = new EmptyTags();

    private EmptyTags() {
        super(null);
    }

    @Override // okhttp3.internal.Tags
    @Nullable
    public <T> T get(@NotNull KClass<T> kClass) {
        h.f(kClass, "key");
        return null;
    }

    @Override // okhttp3.internal.Tags
    @NotNull
    public <T> Tags plus(@NotNull KClass<T> kClass, @Nullable T t6) {
        h.f(kClass, "key");
        if (t6 != null) {
            return new LinkedTags(kClass, t6, this);
        }
        return this;
    }

    @NotNull
    public String toString() {
        return "{}";
    }
}
