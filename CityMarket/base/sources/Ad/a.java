package Ad;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: Ad.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
    public static final class C0007a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0007a f182a = new C0007a();

        private C0007a() {
        }

        @Override // Ad.a
        @NotNull
        public final Collection<g> a(@NotNull f name, @NotNull InterfaceC3364b classDescriptor) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return EmptyList.f31207a;
        }

        @Override // Ad.a
        @NotNull
        public final Collection<P> b(@NotNull InterfaceC3364b classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return EmptyList.f31207a;
        }

        @Override // Ad.a
        @NotNull
        public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> d(@NotNull InterfaceC3364b classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return EmptyList.f31207a;
        }

        @Override // Ad.a
        @NotNull
        public final Collection<f> e(@NotNull InterfaceC3364b classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return EmptyList.f31207a;
        }
    }

    @NotNull
    Collection<g> a(@NotNull f fVar, @NotNull InterfaceC3364b interfaceC3364b);

    @NotNull
    Collection<P> b(@NotNull InterfaceC3364b interfaceC3364b);

    @NotNull
    Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> d(@NotNull InterfaceC3364b interfaceC3364b);

    @NotNull
    Collection<f> e(@NotNull InterfaceC3364b interfaceC3364b);
}
