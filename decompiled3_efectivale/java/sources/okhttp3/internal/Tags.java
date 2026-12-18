package okhttp3.internal;

import kotlin.Metadata;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public abstract class Tags {
    public /* synthetic */ Tags(f fVar) {
        this();
    }

    @Nullable
    public abstract <T> T get(@NotNull KClass<T> kClass);

    @NotNull
    public abstract <T> Tags plus(@NotNull KClass<T> kClass, @Nullable T t6);

    private Tags() {
    }
}
