package Ge;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;

/* JADX INFO: compiled from: SerialDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface f {
    @NotNull
    k f();

    @NotNull
    String g();

    @NotNull
    default List<Annotation> getAnnotations() {
        return EmptyList.f31207a;
    }

    default boolean h() {
        return false;
    }

    int i(@NotNull String str);

    default boolean isInline() {
        return false;
    }

    int j();

    @NotNull
    String k(int i10);

    @NotNull
    List<Annotation> l(int i10);

    @NotNull
    f m(int i10);

    boolean n(int i10);
}
