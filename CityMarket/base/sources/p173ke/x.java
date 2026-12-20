package p173ke;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;

/* JADX INFO: loaded from: classes3.dex */
public class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f31170a = new x();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j jVar = (j) obj;
        v.c cVar = v.c.f31168c;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Y yX = jVar.x();
        Intrinsics.checkNotNullExpressionValue(yX, "getUnitType(...)");
        return yX;
    }
}
