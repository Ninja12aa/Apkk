package p300se;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtomicFU.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final a a(boolean z10) {
        f.a trace = f.a.f35974a;
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new a(z10, trace);
    }

    @NotNull
    public static final c b(int i10) {
        f.a trace = f.a.f35974a;
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new c(i10, trace);
    }

    @NotNull
    public static final d c() {
        f.a trace = f.a.f35974a;
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new d(0L, trace);
    }

    @NotNull
    public static final <T> e<T> d(T t10) {
        f.a trace = f.a.f35974a;
        Intrinsics.checkNotNullParameter(trace, "trace");
        return new e<>(t10, trace);
    }
}
