package Ed;

import Md.InterfaceC0894a;
import java.lang.annotation.Annotation;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaValueParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends y implements Md.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final H f1751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Annotation[] f1752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f1753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1754d;

    public J(@NotNull H type, @NotNull Annotation[] reflectAnnotations, @Nullable String str, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reflectAnnotations, "reflectAnnotations");
        this.f1751a = type;
        this.f1752b = reflectAnnotations;
        this.f1753c = str;
        this.f1754d = z10;
    }

    @Override // Md.d
    public final InterfaceC0894a a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return C0614j.a(this.f1752b, fqName);
    }

    @Override // Md.z
    public final boolean b() {
        return this.f1754d;
    }

    @Override // Md.d
    public final Collection getAnnotations() {
        return C0614j.b(this.f1752b);
    }

    @Override // Md.z
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        String str = this.f1753c;
        if (str != null) {
            return p174kotlin.reflect.jvm.internal.impl.name.f.f(str);
        }
        return null;
    }

    @Override // Md.z
    public final Md.w getType() {
        return this.f1751a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(J.class.getName());
        sb2.append(": ");
        sb2.append(this.f1754d ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(this.f1751a);
        return sb2.toString();
    }
}
