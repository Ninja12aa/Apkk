package Ed;

import Md.InterfaceC0894a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClassifierType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends H implements Md.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Type f1795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final y f1796c;

    public w(@NotNull Type reflectType) {
        y uVar;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f1795b = reflectType;
        if (reflectType instanceof Class) {
            uVar = new u((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            uVar = new I((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            Intrinsics.d(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            uVar = new u((Class) rawType);
        }
        this.f1796c = uVar;
    }

    @Override // Ed.H
    @NotNull
    public final Type J() {
        return this.f1795b;
    }

    @Override // Ed.H, Md.d
    @Nullable
    public final InterfaceC0894a a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // Md.d
    @NotNull
    public final Collection<InterfaceC0894a> getAnnotations() {
        return EmptyList.f31207a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Ed.y, Md.i] */
    @Override // Md.j
    @NotNull
    public final Md.i j() {
        return this.f1796c;
    }

    @Override // Md.j
    @NotNull
    public final String k() {
        return this.f1795b.toString();
    }

    @Override // Md.j
    public final boolean s() {
        Type type = this.f1795b;
        if (!(type instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return !(typeParameters.length == 0);
    }

    @Override // Md.j
    @NotNull
    public final String t() {
        throw new UnsupportedOperationException("Type not found: " + this.f1795b);
    }

    @Override // Md.j
    @NotNull
    public final ArrayList z() {
        List<Type> listC = C0610f.c(this.f1795b);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(listC, 10));
        for (Type type : listC) {
            H.f1749a.getClass();
            arrayList.add(H.a.a(type));
        }
        return arrayList;
    }
}
