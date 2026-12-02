package s5;

import kotlin.jvm.internal.FunctionBase;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
