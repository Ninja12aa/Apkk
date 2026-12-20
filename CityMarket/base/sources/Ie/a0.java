package Ie;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/a0;", "LGe/f;", "", "serialName", "LGe/e;", "kind", "<init>", "(Ljava/lang/String;LGe/e;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a0 implements Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f3296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ge.e f3297b;

    public a0(@NotNull String serialName, @NotNull Ge.e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f3296a = serialName;
        this.f3297b = kind;
    }

    public final void a() {
        throw new IllegalStateException(p246p8.a.h(this.f3296a, " does not have elements", new StringBuilder("Primitive descriptor ")));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (Intrinsics.a(this.f3296a, a0Var.f3296a)) {
            if (Intrinsics.a(this.f3297b, a0Var.f3297b)) {
                return true;
            }
        }
        return false;
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: f */
    public final Ge.k getF2488b() {
        return this.f3297b;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF3296a() {
        return this.f3296a;
    }

    public final int hashCode() {
        return (this.f3297b.hashCode() * 31) + this.f3296a.hashCode();
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a();
        throw null;
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j */
    public final int getF2489c() {
        return 0;
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        a();
        throw null;
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        a();
        throw null;
    }

    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        a();
        throw null;
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        a();
        throw null;
    }

    @NotNull
    public final String toString() {
        return p183l7.h.h(new StringBuilder("PrimitiveDescriptor("), this.f3296a, ')');
    }
}
