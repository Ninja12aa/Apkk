package Hd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.M;

/* JADX INFO: compiled from: JavaPropertyInitializerEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface j {

    /* JADX INFO: compiled from: JavaPropertyInitializerEvaluator.kt */
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f2894a = new a();

        private a() {
        }

        @Override // Hd.j
        @Nullable
        public final void a(@NotNull Md.n field, @NotNull M descriptor) {
            Intrinsics.checkNotNullParameter(field, "field");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        }
    }

    @Nullable
    void a(@NotNull Md.n nVar, @NotNull M m10);
}
