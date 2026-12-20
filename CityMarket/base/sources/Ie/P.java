package Ie;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NothingSerialDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LIe/P;", "LGe/f;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P implements Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final P f3270a = new P();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Ge.l.d f3271b = Ge.l.d.f2507a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f3272c = "kotlin.Nothing";

    private P() {
    }

    public final boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    @Override // Ge.f
    @NotNull
    public final Ge.k f() {
        return f3271b;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g */
    public final String getF3264a() {
        return f3272c;
    }

    public final int hashCode() {
        return (f3271b.hashCode() * 31) + f3272c.hashCode();
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j */
    public final int getF3267d() {
        return 0;
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @NotNull
    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
