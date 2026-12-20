package Ed;

import p174kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1786a = new n();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!p174kotlin.reflect.jvm.internal.impl.name.f.k(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return p174kotlin.reflect.jvm.internal.impl.name.f.j(simpleName);
        }
        return null;
    }
}
