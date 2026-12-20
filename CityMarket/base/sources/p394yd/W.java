package p394yd;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.C3054l;
import p174kotlin.reflect.jvm.internal.impl.types.C3055m;
import p174kotlin.reflect.jvm.internal.impl.types.p0;

/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface W {

    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class a implements W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f38020a = new a();

        private a() {
        }

        @Override // p394yd.W
        @NotNull
        public final Collection a(@NotNull p0 currentTypeConstructor, @NotNull Collection superTypes, @NotNull C3054l neighbors, @NotNull C3055m reportLoop) {
            Intrinsics.checkNotNullParameter(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.checkNotNullParameter(superTypes, "superTypes");
            Intrinsics.checkNotNullParameter(neighbors, "neighbors");
            Intrinsics.checkNotNullParameter(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    @NotNull
    Collection a(@NotNull p0 p0Var, @NotNull Collection collection, @NotNull C3054l c3054l, @NotNull C3055m c3055m);
}
