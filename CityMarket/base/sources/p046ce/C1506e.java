package p046ce;

import Qd.e;
import org.jetbrains.annotations.NotNull;
import p030be.a;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.B;
import p394yd.InterfaceC3385x;
import p409zd.c;
import p409zd.d;

/* JADX INFO: renamed from: ce.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1506e extends AbstractC1502a<c> implements InterfaceC1505d<c, g<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1507f f16784b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1506e(@NotNull InterfaceC3385x module, @NotNull B notFoundClasses, @NotNull a protocol) {
        super(protocol);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f16784b = new C1507f(module, notFoundClasses);
    }

    @Override // p046ce.InterfaceC1505d
    public final g<?> a(M container, p174kotlin.reflect.jvm.internal.impl.metadata.g proto, P expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        ProtoBuf$Annotation.Argument.Value value = (ProtoBuf$Annotation.Argument.Value) e.a(proto, this.f16776a.f16405m);
        if (value == null) {
            return null;
        }
        return this.f16784b.c(expectedType, value, container.f16744a);
    }

    @Override // p046ce.InterfaceC1505d
    public final g<?> d(M container, p174kotlin.reflect.jvm.internal.impl.metadata.g proto, P expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return null;
    }

    public final d l(ProtoBuf$Annotation proto, Qd.c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return this.f16784b.a(proto, nameResolver);
    }
}
