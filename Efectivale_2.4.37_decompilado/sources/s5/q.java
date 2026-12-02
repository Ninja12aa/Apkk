package s5;

import kotlin.jvm.internal.FunctionBase;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final r f14611a;

    /* renamed from: b, reason: collision with root package name */
    private static final KClass[] f14612b;

    static {
        r rVar = null;
        try {
            rVar = (r) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (rVar == null) {
            rVar = new r();
        }
        f14611a = rVar;
        f14612b = new KClass[0];
    }

    public static KClass a(Class cls) {
        return f14611a.a(cls);
    }

    public static KDeclarationContainer b(Class cls) {
        return f14611a.b(cls, "");
    }

    public static KProperty0 c(k kVar) {
        return f14611a.c(kVar);
    }

    public static String d(FunctionBase functionBase) {
        return f14611a.d(functionBase);
    }

    public static String e(i iVar) {
        return f14611a.e(iVar);
    }
}
