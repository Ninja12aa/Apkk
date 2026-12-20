package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface D {

    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f31716a = new a();

        private a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.D
        @NotNull
        public final EmptyList a(@NotNull String packageFqName) {
            Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
            return EmptyList.f31207a;
        }
    }

    @NotNull
    EmptyList a(@NotNull String str);
}
