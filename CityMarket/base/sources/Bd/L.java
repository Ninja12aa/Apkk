package Bd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.C3384w;

/* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f662a = a.f663a;

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f663a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C3384w<L> f664b = new C3384w<>("PackageViewDescriptorFactory");

        private a() {
        }
    }

    /* JADX INFO: compiled from: PackageViewDescriptorFactory.kt */
    public static final class b implements L {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f665b = new b();

        private b() {
        }

        @Override // Bd.L
        @NotNull
        public final C a(@NotNull I module, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager) {
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            return new C(module, fqName, storageManager);
        }
    }

    @NotNull
    C a(@NotNull I i10, @NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar);
}
