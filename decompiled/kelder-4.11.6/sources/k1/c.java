package k1;

import F4.p;
import X2.R2;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.y;
import p1.C1673b;

/* loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.e f10461a;

    /* renamed from: b, reason: collision with root package name */
    public final C1673b f10462b;

    public c(kotlin.jvm.internal.e eVar, C1673b c1673b) {
        this.f10461a = eVar;
        this.f10462b = c1673b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean isInstance;
        String g2;
        l.f(obj, "obj");
        l.f(method, "method");
        boolean a3 = l.a(method.getName(), "accept");
        C1673b c1673b = this.f10462b;
        r2 = null;
        r2 = null;
        r2 = null;
        String str = null;
        if (!a3 || objArr == null || objArr.length != 1) {
            if ((l.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) == true) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if ((l.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) == true) {
                return Integer.valueOf(c1673b.hashCode());
            }
            if (l.a(method.getName(), InAppPurchaseConstants.METHOD_TO_STRING) && method.getReturnType().equals(String.class) && objArr == null) {
                return c1673b.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
        Object obj2 = objArr[0];
        Class jClass = this.f10461a.f10553S;
        l.f(jClass, "jClass");
        Map map = kotlin.jvm.internal.e.f10552T;
        l.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            isInstance = y.c(num.intValue(), obj2);
        } else {
            isInstance = (jClass.isPrimitive() ? R2.a(v.a(jClass)) : jClass).isInstance(obj2);
        }
        if (isInstance) {
            l.d(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            c1673b.invoke(obj2);
            return p.f1660a;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        if (!jClass.isAnonymousClass() && !jClass.isLocalClass()) {
            if (jClass.isArray()) {
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (g2 = l.g(componentType.getName())) != null) {
                    str = g2.concat("Array");
                }
                if (str == null) {
                    str = "kotlin.Array";
                }
            } else {
                str = l.g(jClass.getName());
                if (str == null) {
                    str = jClass.getCanonicalName();
                }
            }
        }
        sb.append(str);
        throw new ClassCastException(sb.toString());
    }
}
