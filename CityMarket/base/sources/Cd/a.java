package Cd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.h0;
import p394yd.i0;

/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f1080c = new a();

    private a() {
        super("package", false);
    }

    @Override // p394yd.i0
    @Nullable
    public final Integer a(@NotNull i0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        h0.f38028a.getClass();
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == h0.e.f38034c || visibility == h0.f.f38035c ? 1 : -1;
    }

    @Override // p394yd.i0
    @NotNull
    public final String b() {
        return "public/*package*/";
    }

    @Override // p394yd.i0
    @NotNull
    public final i0 c() {
        return h0.g.f38036c;
    }
}
