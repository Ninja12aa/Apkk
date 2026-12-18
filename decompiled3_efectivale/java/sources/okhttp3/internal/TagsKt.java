package okhttp3.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import r1.u;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class TagsKt {
    @NotNull
    public static final <T> T computeIfAbsent(@NotNull AtomicReference<Tags> atomicReference, @NotNull KClass<T> kClass, @NotNull Function0<? extends T> function0) {
        Tags tags;
        h.f(atomicReference, "<this>");
        h.f(kClass, "type");
        h.f(function0, "compute");
        T t6 = null;
        do {
            tags = atomicReference.get();
            T t7 = (T) tags.get(kClass);
            if (t7 != null) {
                return t7;
            }
            if (t6 == null) {
                t6 = (T) function0.invoke();
            }
        } while (!u.a(atomicReference, tags, tags.plus(kClass, t6)));
        return t6;
    }
}
