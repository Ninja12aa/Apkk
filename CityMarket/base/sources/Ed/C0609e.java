package Ed;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0609e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0609e f1772a = new C0609e();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
        Intrinsics.checkNotNullParameter(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return C2978n.l(actualTypeArguments);
    }
}
