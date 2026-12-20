package p174kotlin.reflect.jvm.internal.impl.types.checker;

import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y extends C2986p implements Function2<P, P, Boolean> {
    public y(Object obj) {
        super(2, obj, TypeIntersector.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Boolean invoke(P p10, P p11) {
        P p12 = p10;
        P p13 = p11;
        Intrinsics.checkNotNullParameter(p12, "p0");
        Intrinsics.checkNotNullParameter(p13, "p1");
        TypeIntersector typeIntersector = (TypeIntersector) this.receiver;
        TypeIntersector typeIntersector2 = TypeIntersector.f32751a;
        typeIntersector.getClass();
        o.f32774b.getClass();
        p pVar = o.a.f32776b;
        return Boolean.valueOf(pVar.d(p12, p13) && !pVar.d(p13, p12));
    }
}
