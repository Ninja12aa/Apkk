package p174kotlin.reflect.jvm.internal;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmptyContainerForLocal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/k;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3070k extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C3070k f32861d = new C3070k();

    private C3070k() {
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<M> A(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new W0("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2983h
    @NotNull
    public final Class<?> k() {
        throw new W0("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<c> v() {
        throw new W0("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<e> w(@NotNull f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new W0("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override // p174kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    public final M x(int i10) {
        return null;
    }
}
