package Ed;

import java.lang.reflect.Method;
import java.util.Arrays;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f1787a;

    public o(u uVar) {
        this.f1787a = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEquals;
        Method method = (Method) obj;
        boolean z10 = false;
        if (!method.isSynthetic()) {
            if (this.f1787a.f1793a.isEnum()) {
                String name = method.getName();
                if (Intrinsics.a(name, "values")) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (parameterTypes.length == 0) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (Intrinsics.a(name, "valueOf")) {
                    zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                } else {
                    zEquals = false;
                }
                if (!zEquals) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
