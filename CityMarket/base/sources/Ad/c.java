package Ad;

import org.jetbrains.annotations.NotNull;
import p078ee.G;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f183a = new a();

        private a() {
        }

        @Override // Ad.c
        public final boolean c(@NotNull InterfaceC3364b classDescriptor, @NotNull G functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f184a = new b();

        private b() {
        }

        @Override // Ad.c
        public final boolean c(@NotNull InterfaceC3364b classDescriptor, @NotNull G functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().M0(d.f185a);
        }
    }

    boolean c(@NotNull InterfaceC3364b interfaceC3364b, @NotNull G g10);
}
