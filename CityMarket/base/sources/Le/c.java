package Le;

import Ee.h;
import Ke.w;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"LLe/c;", "", "<init>", "()V", "LLe/b;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c {
    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void a(@NotNull w wVar);

    @Nullable
    public abstract <T> Ee.b<T> b(@NotNull p174kotlin.reflect.c<T> cVar, @NotNull List<? extends Ee.b<?>> list);

    @Nullable
    public abstract Ee.a c(@Nullable String str, @NotNull p174kotlin.reflect.c cVar);

    @Nullable
    public abstract <T> h<T> d(@NotNull p174kotlin.reflect.c<? super T> cVar, @NotNull T t10);
}
