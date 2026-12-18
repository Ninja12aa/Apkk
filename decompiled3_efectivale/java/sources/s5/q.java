package s5;

import kotlin.jvm.internal.FunctionBase;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final r f14609a;

    /* renamed from: b, reason: collision with root package name */
    private static final KClass[] f14610b;

    static {
        r rVar = null;
        try {
            rVar = (r) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (rVar == null) {
            rVar = new r();
        }
        f14609a = rVar;
        f14610b = new KClass[0];
    }

    public static KClass a(Class cls) {
        return f14609a.a(cls);
    }

    public static KDeclarationContainer b(Class cls) {
        return f14609a.b(cls, "");
    }

    public static KProperty0 c(k kVar) {
        return f14609a.c(kVar);
    }

    public static String d(FunctionBase functionBase) {
        return f14609a.d(functionBase);
    }

    public static String e(i iVar) {
        return f14609a.e(iVar);
    }
}
