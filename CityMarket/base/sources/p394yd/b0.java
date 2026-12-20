package p394yd;

import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;

/* JADX INFO: loaded from: classes3.dex */
public class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f38026a = new b0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3369g it = (InterfaceC3369g) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Y> typeParameters = ((a) it).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return CollectionsKt.A(typeParameters);
    }
}
