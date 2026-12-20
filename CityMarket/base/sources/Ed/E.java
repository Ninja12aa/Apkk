package Ed;

import Md.InterfaceC0894a;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E extends y implements Md.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f1745a;

    public E(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f1745a = fqName;
    }

    @Override // Md.d
    @Nullable
    public final InterfaceC0894a a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // Md.t
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        return this.f1745a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof E) {
            if (Intrinsics.a(this.f1745a, ((E) obj).f1745a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Md.d
    public final Collection getAnnotations() {
        return EmptyList.f31207a;
    }

    public final int hashCode() {
        return this.f1745a.hashCode();
    }

    @Override // Md.t
    @NotNull
    public final EmptyList i(@NotNull Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return EmptyList.f31207a;
    }

    @NotNull
    public final String toString() {
        return E.class.getName() + ": " + this.f1745a;
    }

    @Override // Md.t
    @NotNull
    public final EmptyList u() {
        return EmptyList.f31207a;
    }
}
