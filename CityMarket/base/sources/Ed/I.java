package Ed;

import Md.InterfaceC0894a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends y implements Md.d, Md.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TypeVariable<?> f1750a;

    public I(@NotNull TypeVariable<?> typeVariable) {
        Intrinsics.checkNotNullParameter(typeVariable, "typeVariable");
        this.f1750a = typeVariable;
    }

    @Override // Md.d
    public final InterfaceC0894a a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        TypeVariable<?> typeVariable = this.f1750a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C0614j.a(declaredAnnotations, fqName);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof I) {
            if (Intrinsics.a(this.f1750a, ((I) obj).f1750a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Md.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable<?> typeVariable = this.f1750a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? EmptyList.f31207a : C0614j.b(declaredAnnotations);
    }

    @Override // Md.s
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(this.f1750a.getName());
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return fVarJ;
    }

    @Override // Md.x
    public final Collection getUpperBounds() {
        Type[] bounds = this.f1750a.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new w(type));
        }
        w wVar = (w) CollectionsKt.b0(arrayList);
        Collection collection = arrayList;
        if (Intrinsics.a(wVar != null ? wVar.f1795b : null, Object.class)) {
            collection = EmptyList.f31207a;
        }
        return collection;
    }

    public final int hashCode() {
        return this.f1750a.hashCode();
    }

    @NotNull
    public final String toString() {
        return I.class.getName() + ": " + this.f1750a;
    }
}
