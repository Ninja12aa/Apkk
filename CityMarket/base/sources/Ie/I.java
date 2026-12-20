package Ie;

import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"LIe/I;", "LGe/f;", "elementDescriptor", "<init>", "(LGe/f;)V", "LIe/d;", "LIe/Y;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class I implements Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ge.f f3257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3258b;

    private I(Ge.f fVar) {
        this.f3257a = fVar;
        this.f3258b = 1;
    }

    public /* synthetic */ I(Ge.f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return Intrinsics.a(this.f3257a, i10.f3257a) && Intrinsics.a(getF2476c(), i10.getF2476c());
    }

    @Override // Ge.f
    @NotNull
    public final Ge.k f() {
        return Ge.l.b.f2505a;
    }

    public final int hashCode() {
        return getF2476c().hashCode() + (this.f3257a.hashCode() * 31);
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = StringsKt.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.l(name, " is not a valid list index"));
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getF3258b() {
        return this.f3258b;
    }

    @Override // Ge.f
    @NotNull
    public final String k(int i10) {
        return String.valueOf(i10);
    }

    @Override // Ge.f
    @NotNull
    public final List<Annotation> l(int i10) {
        if (i10 >= 0) {
            return EmptyList.f31207a;
        }
        StringBuilder sbK = E.z.k(i10, "Illegal index ", ", ");
        sbK.append(getF2476c());
        sbK.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbK.toString().toString());
    }

    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        if (i10 >= 0) {
            return this.f3257a;
        }
        StringBuilder sbK = E.z.k(i10, "Illegal index ", ", ");
        sbK.append(getF2476c());
        sbK.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbK.toString().toString());
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        if (i10 >= 0) {
            return false;
        }
        StringBuilder sbK = E.z.k(i10, "Illegal index ", ", ");
        sbK.append(getF2476c());
        sbK.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbK.toString().toString());
    }

    @NotNull
    public final String toString() {
        return getF2476c() + '(' + this.f3257a + ')';
    }
}
