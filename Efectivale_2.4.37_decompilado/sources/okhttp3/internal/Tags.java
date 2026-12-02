package okhttp3.internal;

import kotlin.Metadata;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
