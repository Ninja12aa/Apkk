package Ge;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LGe/c;", "LGe/f;", "original", "Lkotlin/reflect/c;", "kClass", "<init>", "(LGe/f;Lkotlin/reflect/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f2474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.c<?> f2475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f2476c;

    public c(@NotNull f original, @NotNull p174kotlin.reflect.c<?> kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.f2474a = original;
        this.f2475b = kClass;
        this.f2476c = original.getF2476c() + '<' + kClass.q() + '>';
    }

    public final boolean equals(@Nullable Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && Intrinsics.a(this.f2474a, cVar.f2474a) && Intrinsics.a(cVar.f2475b, this.f2475b);
    }

    @Override // Ge.f
    @NotNull
    public final k f() {
        return this.f2474a.f();
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF2476c() {
        return this.f2476c;
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> getAnnotations() {
        return this.f2474a.getAnnotations();
    }

    @Override // Ge.f
    public final boolean h() {
        return this.f2474a.h();
    }

    public final int hashCode() {
        return this.f2476c.hashCode() + (this.f2475b.hashCode() * 31);
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f2474a.i(name);
    }

    @Override // Ge.f
    public final boolean isInline() {
        return this.f2474a.isInline();
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j */
    public final int getF3285c() {
        return this.f2474a.getF3285c();
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        return this.f2474a.k(i10);
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        return this.f2474a.l(i10);
    }

    @Override // Ge.f
    @NotNull
    public final f m(int i10) {
        return this.f2474a.m(i10);
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        return this.f2474a.n(i10);
    }

    @NotNull
    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f2475b + ", original: " + this.f2474a + ')';
    }
}
