package He;

import Ee.h;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface f {
    @NotNull
    f A(@NotNull Ge.f fVar);

    void C(@NotNull String str);

    @NotNull
    d a(@NotNull Ge.f fVar);

    @NotNull
    Le.c b();

    void d();

    @NotNull
    default d e(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return a(descriptor);
    }

    void g(double d10);

    void h(short s10);

    void i(byte b10);

    void j(boolean z10);

    /* JADX WARN: Multi-variable type inference failed */
    default <T> void k(@NotNull h<? super T> serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        serializer.d(this, t10);
    }

    void n(float f10);

    void p(char c10);

    void x(int i10);

    void z(long j10);
}
