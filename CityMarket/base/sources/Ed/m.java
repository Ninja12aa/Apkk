package Ed;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f1785a = new m();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return Boolean.valueOf(simpleName.length() == 0);
    }
}
