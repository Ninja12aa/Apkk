package Dd;

import Ed.y;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.U;

/* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements Ld.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f1313a = new k();

    /* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
    public static final class a implements Ld.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final y f1314b;

        public a(@NotNull y javaElement) {
            Intrinsics.checkNotNullParameter(javaElement, "javaElement");
            this.f1314b = javaElement;
        }

        @Override // p394yd.T
        @NotNull
        public final U.a a() {
            U.a NO_SOURCE_FILE = U.f38019a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // Ld.a
        public final y b() {
            return this.f1314b;
        }

        @NotNull
        public final String toString() {
            return a.class.getName() + ": " + this.f1314b;
        }
    }

    private k() {
    }

    @Override // Ld.b
    @NotNull
    public final a a(@NotNull Md.l javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        return new a((y) javaElement);
    }
}
