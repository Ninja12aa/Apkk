package p174kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.e;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.types.AbstractC3058p;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends AbstractC3058p {

    /* JADX INFO: compiled from: KotlinTypeRefiner.kt */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f32756a = new a();

        private a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.g
        @Nullable
        public final void b(@NotNull b classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.g
        public final void c(@NotNull InterfaceC3385x moduleDescriptor) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.g
        public final void d(InterfaceC3369g descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.g
        @NotNull
        public final Collection<P> e(@NotNull InterfaceC3364b classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Collection<P> collectionN = classDescriptor.k().n();
            Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
            return collectionN;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.checker.g
        @NotNull
        /* JADX INFO: renamed from: f */
        public final P a(@NotNull e type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (P) type;
        }
    }

    @Nullable
    public abstract void b(@NotNull b bVar);

    public abstract void c(@NotNull InterfaceC3385x interfaceC3385x);

    @Nullable
    public abstract void d(@NotNull InterfaceC3369g interfaceC3369g);

    @NotNull
    public abstract Collection<P> e(@NotNull InterfaceC3364b interfaceC3364b);

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3058p
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract P a(@NotNull e eVar);
}
