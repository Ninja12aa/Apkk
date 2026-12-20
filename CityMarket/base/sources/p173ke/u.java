package p173ke;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;

/* JADX INFO: loaded from: classes3.dex */
public class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f31163a = new u();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j jVar = (j) obj;
        v.a aVar = v.a.f31166c;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        jVar.getClass();
        Y yT = jVar.t(PrimitiveType.BOOLEAN);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getBooleanType(...)");
            return yT;
        }
        j.a(64);
        throw null;
    }
}
