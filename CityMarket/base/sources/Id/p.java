package Id;

import Md.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.Y;

/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface p {

    /* JADX INFO: compiled from: resolvers.kt */
    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f3247a = new a();

        private a() {
        }

        @Override // Id.p
        @Nullable
        public final Y a(@NotNull x javaTypeParameter) {
            Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
            return null;
        }
    }

    @Nullable
    Y a(@NotNull x xVar);
}
