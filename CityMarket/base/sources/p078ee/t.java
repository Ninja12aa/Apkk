package p078ee;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t extends C2986p implements Function1<f, Y> {
    public t(Object obj) {
        super(1, obj, n.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Y invoke(f fVar) {
        f p10 = fVar;
        Intrinsics.checkNotNullParameter(p10, "p0");
        n nVar = (n) this.receiver;
        int i10 = n.f27058z;
        return nVar.L0(p10);
    }
}
