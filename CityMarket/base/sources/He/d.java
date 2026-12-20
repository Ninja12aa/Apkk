package He;

import Ee.h;
import Ie.Y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    void B(@NotNull Y y10, int i10, boolean z10);

    void c(@NotNull Ge.f fVar);

    void f(@NotNull Ge.f fVar, int i10, @NotNull String str);

    <T> void l(@NotNull Ge.f fVar, int i10, @NotNull h<? super T> hVar, @Nullable T t10);

    void m(@NotNull Y y10, int i10, float f10);

    void o(@NotNull Y y10, int i10, short s10);

    void q(@NotNull Y y10, int i10, char c10);

    void r(int i10, int i11, @NotNull Ge.f fVar);

    void s(@NotNull Ge.f fVar, int i10, long j10);

    void t(@NotNull Y y10, int i10, double d10);

    @NotNull
    f u(@NotNull Y y10, int i10);

    <T> void v(@NotNull Ge.f fVar, int i10, @NotNull h<? super T> hVar, T t10);

    void w(@NotNull Y y10, int i10, byte b10);

    default boolean y(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }
}
