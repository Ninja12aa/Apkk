package Ie;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/c0;", "LGe/f;", "LIe/l;", "original", "<init>", "(LGe/f;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c0 implements Ge.f, InterfaceC0669l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ge.f f3299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f3300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<String> f3301c;

    public c0(@NotNull Ge.f original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.f3299a = original;
        this.f3300b = original.getF3300b() + '?';
        this.f3301c = C.b(original);
    }

    @Override // Ie.InterfaceC0669l
    @NotNull
    public final Set<String> a() {
        return this.f3301c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            return Intrinsics.a(this.f3299a, ((c0) obj).f3299a);
        }
        return false;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: f */
    public final Ge.k getF2488b() {
        return this.f3299a.getF2488b();
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF3300b() {
        return this.f3300b;
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> getAnnotations() {
        return this.f3299a.getAnnotations();
    }

    @Override // Ge.f
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return this.f3299a.hashCode() * 31;
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f3299a.i(name);
    }

    @Override // Ge.f
    public final boolean isInline() {
        return this.f3299a.isInline();
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j */
    public final int getF2489c() {
        return this.f3299a.getF2489c();
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        return this.f3299a.k(i10);
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        return this.f3299a.l(i10);
    }

    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        return this.f3299a.m(i10);
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        return this.f3299a.n(i10);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3299a);
        sb2.append('?');
        return sb2.toString();
    }
}
