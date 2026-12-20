package Ed;

import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends C implements Md.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Method f1744a;

    public D(@NotNull Method member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f1744a = member;
    }

    @Override // Md.q
    public final boolean F() {
        Object defaultValue = this.f1744a.getDefaultValue();
        AbstractC0612h abstractC0612hA = null;
        if (defaultValue != null) {
            AbstractC0612h.f1778b.getClass();
            abstractC0612hA = AbstractC0612h.a.a(null, defaultValue);
        }
        return abstractC0612hA != null;
    }

    @Override // Ed.C
    public final Member J() {
        return this.f1744a;
    }

    @Override // Md.q
    public final H c() {
        H.a aVar = H.f1749a;
        Type genericReturnType = this.f1744a.getGenericReturnType();
        Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
        aVar.getClass();
        return H.a.a(genericReturnType);
    }

    @Override // Md.y
    @NotNull
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f1744a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new I(typeVariable));
        }
        return arrayList;
    }

    @Override // Md.q
    @NotNull
    public final List<Md.z> h() {
        Method method = this.f1744a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
        return K(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }
}
