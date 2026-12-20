package p174kotlin.reflect.jvm.internal.impl.types.checker;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.checker.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassicTypeCheckerState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3041a {
    public static TypeCheckerState a(boolean z10, boolean z11, t tVar, f fVar, g gVar, int i10) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i10 & 4) != 0) {
            tVar = t.f32781a;
        }
        t typeSystemContext = tVar;
        if ((i10 & 8) != 0) {
            fVar = f.a.f32755a;
        }
        f kotlinTypePreparator = fVar;
        if ((i10 & 16) != 0) {
            gVar = g.a.f32756a;
        }
        g kotlinTypeRefiner = gVar;
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z10, z12, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
