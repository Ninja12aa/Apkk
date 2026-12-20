package He;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    short A();

    float B();

    double C();

    @NotNull
    c a(@NotNull Ge.f fVar);

    boolean f();

    char h();

    int o();

    default <T> T p(@NotNull Ee.a<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return deserializer.b(this);
    }

    @NotNull
    String r();

    long u();

    boolean v();

    @NotNull
    e w(@NotNull Ge.f fVar);

    byte y();
}
