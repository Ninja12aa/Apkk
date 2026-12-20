package p173ke;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;

/* JADX INFO: loaded from: classes3.dex */
public class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f31169a = new w();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j jVar = (j) obj;
        v.b bVar = v.b.f31167c;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        jVar.getClass();
        Y yT = jVar.t(PrimitiveType.INT);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getIntType(...)");
            return yT;
        }
        j.a(59);
        throw null;
    }
}
