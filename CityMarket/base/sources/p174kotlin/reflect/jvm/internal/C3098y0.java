package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p315td.b;
import p331ud.a;
import p347vd.i;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3098y0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3100z0 f32921a;

    public C3098y0(C3100z0 c3100z0) {
        this.f32921a = c3100z0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws b {
        int i10 = C3100z0.f32928p;
        C3100z0 c3100z0 = this.f32921a;
        Object objA = c3100z0.A();
        try {
            Object obj = I0.f31304m;
            if (obj == null && c3100z0.w().l0() == null) {
                throw new RuntimeException("'" + c3100z0 + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objA2 = c3100z0.z() ? i.a(c3100z0.f31308j, c3100z0.w()) : null;
            if (objA2 == obj) {
                objA2 = null;
            }
            c3100z0.z();
            AccessibleObject accessibleObject = objA instanceof AccessibleObject ? (AccessibleObject) objA : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(a.a(c3100z0));
            }
            if (objA == null) {
                return null;
            }
            if (objA instanceof Field) {
                return ((Field) objA).get(objA2);
            }
            if (!(objA instanceof Method)) {
                throw new AssertionError("delegate field/method " + objA + " neither field nor method");
            }
            int length = ((Method) objA).getParameterTypes().length;
            if (length == 0) {
                return ((Method) objA).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) objA;
                if (objA2 == null) {
                    Class<?> cls = ((Method) objA).getParameterTypes()[0];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    objA2 = f1.e(cls);
                }
                return method.invoke(null, objA2);
            }
            if (length == 2) {
                Method method2 = (Method) objA;
                Class<?> cls2 = ((Method) objA).getParameterTypes()[1];
                Intrinsics.checkNotNullExpressionValue(cls2, "get(...)");
                return method2.invoke(null, objA2, f1.e(cls2));
            }
            throw new AssertionError("delegate method " + objA + " should take 0, 1, or 2 parameters");
        } catch (IllegalAccessException e10) {
            throw new b(e10);
        }
    }
}
