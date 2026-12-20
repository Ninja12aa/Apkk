package Ed;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends C implements Md.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Constructor<?> f1797a;

    public x(@NotNull Constructor<?> member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f1797a = member;
    }

    @Override // Ed.C
    public final Member J() {
        return this.f1797a;
    }

    @Override // Md.y
    @NotNull
    public final ArrayList getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = this.f1797a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new I(typeVariable));
        }
        return arrayList;
    }

    @Override // Md.k
    @NotNull
    public final List<Md.z> h() {
        Constructor<?> constructor = this.f1797a;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        Intrinsics.c(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return EmptyList.f31207a;
        }
        Class<?> declaringClass = constructor.getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) p174kotlin.collections.l.i(1, genericParameterTypes.length, genericParameterTypes);
        }
        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + constructor);
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            parameterAnnotations = (Annotation[][]) p174kotlin.collections.l.i(parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length, parameterAnnotations);
        }
        Intrinsics.c(parameterAnnotations);
        return K(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
    }
}
