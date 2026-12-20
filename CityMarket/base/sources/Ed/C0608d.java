package Ed;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0608d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0608d f1771a = new C0608d();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
        Intrinsics.checkNotNullParameter(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }
}
