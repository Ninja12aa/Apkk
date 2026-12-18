package s5;

import kotlin.jvm.internal.FunctionBase;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class r {
    public KClass a(Class cls) {
        return new d(cls);
    }

    public KDeclarationContainer b(Class cls, String str) {
        return new j(cls, str);
    }

    public String d(FunctionBase functionBase) {
        String obj = functionBase.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }

    public String e(i iVar) {
        return d(iVar);
    }

    public KProperty0 c(k kVar) {
        return kVar;
    }
}
