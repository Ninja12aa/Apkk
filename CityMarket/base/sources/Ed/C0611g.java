package Ed;

import Md.InterfaceC0894a;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0611g extends y implements InterfaceC0894a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Annotation f1777a;

    public C0611g(@NotNull Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f1777a = annotation;
    }

    @Override // Md.InterfaceC0894a
    @NotNull
    public final ArrayList e() throws IllegalAccessException, InvocationTargetException {
        Annotation annotation = this.f1777a;
        Method[] declaredMethods = p188ld.a.b(p188ld.a.a(annotation)).getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            AbstractC0612h.a aVar = AbstractC0612h.f1778b;
            Object objInvoke = method.invoke(annotation, null);
            Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
            p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(method.getName());
            aVar.getClass();
            arrayList.add(AbstractC0612h.a.a(fVarJ, objInvoke));
        }
        return arrayList;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C0611g) {
            if (this.f1777a == ((C0611g) obj).f1777a) {
                return true;
            }
        }
        return false;
    }

    @Override // Md.InterfaceC0894a
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.b f() {
        return C0610f.a(p188ld.a.b(p188ld.a.a(this.f1777a)));
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1777a);
    }

    @NotNull
    public final String toString() {
        return C0611g.class.getName() + ": " + this.f1777a;
    }

    @Override // Md.InterfaceC0894a
    public final u w() {
        return new u(p188ld.a.b(p188ld.a.a(this.f1777a)));
    }
}
