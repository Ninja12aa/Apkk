package Td;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends TypeCheckerState {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f8225i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z10, boolean z11, u uVar, p174kotlin.reflect.jvm.internal.impl.types.checker.f fVar, p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        super(z10, z11, true, uVar, fVar, gVar);
        this.f8225i = uVar;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState
    public final boolean b(p125he.e subType, p125he.e superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        if (!(subType instanceof P)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (superType instanceof P) {
            return this.f8225i.f8230e.invoke(subType, superType).booleanValue();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
