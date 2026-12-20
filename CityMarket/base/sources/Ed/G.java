package Ed;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends C implements Md.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f1748a;

    public G(@NotNull Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.f1748a = recordComponent;
    }

    @Override // Ed.C
    @NotNull
    public final Member J() throws IllegalAccessException, InvocationTargetException {
        C0605a.f1757a.getClass();
        Object recordComponent = this.f1748a;
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method method = null;
        Method method2 = C0605a.a(recordComponent).f1760b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // Md.v
    @NotNull
    public final Md.w getType() throws IllegalAccessException, InvocationTargetException {
        C0605a.f1757a.getClass();
        Object recordComponent = this.f1748a;
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Class cls = null;
        Method method = C0605a.a(recordComponent).f1759a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new w(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
