package p174kotlin.reflect.jvm.internal.impl.types.checker;

import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z extends C2986p implements Function2<P, P, Boolean> {
    public z(Object obj) {
        super(2, obj, p.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Boolean invoke(P p10, P p11) {
        P p12 = p10;
        P p13 = p11;
        Intrinsics.checkNotNullParameter(p12, "p0");
        Intrinsics.checkNotNullParameter(p13, "p1");
        return Boolean.valueOf(((p) this.receiver).b(p12, p13));
    }
}
