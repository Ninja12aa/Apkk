package p174kotlin.reflect.jvm.internal;

import Bd.C0549q;
import Bd.N;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/j;", "LBd/q;", "Lkotlin/reflect/jvm/internal/z;", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "Lyd/M;", "descriptor", "data", "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lkotlin/Unit;)Lkotlin/reflect/jvm/internal/z;", "Lkotlin/reflect/jvm/internal/impl/descriptors/e;", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/Unit;)Lkotlin/reflect/jvm/internal/z;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C3068j extends C0549q<AbstractC3099z<?>, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final KDeclarationContainerImpl f32857a;

    public C3068j(@NotNull KDeclarationContainerImpl container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f32857a = container;
    }

    @Override // Bd.C0549q, p394yd.InterfaceC3371i
    public final Object b(N descriptor, Object obj) {
        Unit data = (Unit) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        int i10 = (descriptor.f687u != null ? 1 : 0) + (descriptor.f688v != null ? 1 : 0);
        boolean z10 = descriptor.f742f;
        KDeclarationContainerImpl kDeclarationContainerImpl = this.f32857a;
        if (z10) {
            if (i10 == 0) {
                return new C3069j0(kDeclarationContainerImpl, descriptor);
            }
            if (i10 == 1) {
                return new C3073l0(kDeclarationContainerImpl, descriptor);
            }
            if (i10 == 2) {
                return new C3077n0(kDeclarationContainerImpl, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new C3100z0(kDeclarationContainerImpl, descriptor);
            }
            if (i10 == 1) {
                return new C0(kDeclarationContainerImpl, descriptor);
            }
            if (i10 == 2) {
                return new F0(kDeclarationContainerImpl, descriptor);
            }
        }
        throw new W0("Unsupported property: " + descriptor);
    }

    @Override // Bd.C0549q, p394yd.InterfaceC3371i
    public final Object d(e descriptor, Object obj) {
        Unit data = (Unit) obj;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(data, "data");
        return new C3002h0(this.f32857a, descriptor);
    }
}
