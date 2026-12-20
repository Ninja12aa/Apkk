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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"LIe/M;", "LGe/f;", "", "serialName", "keyDescriptor", "valueDescriptor", "<init>", "(Ljava/lang/String;LGe/f;LGe/f;)V", "LIe/G;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class M implements Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f3264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ge.f f3265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Ge.f f3266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3267d;

    private M(String str, Ge.f fVar, Ge.f fVar2) {
        this.f3264a = str;
        this.f3265b = fVar;
        this.f3266c = fVar2;
        this.f3267d = 2;
    }

    public /* synthetic */ M(String str, Ge.f fVar, Ge.f fVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fVar, fVar2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m10 = (M) obj;
        return Intrinsics.a(this.f3264a, m10.f3264a) && Intrinsics.a(this.f3265b, m10.f3265b) && Intrinsics.a(this.f3266c, m10.f3266c);
    }

    @Override // Ge.f
    @NotNull
    public final Ge.k f() {
        return Ge.l.c.f2506a;
    }

    @Override // Ge.f
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF3264a() {
        return this.f3264a;
    }

    public final int hashCode() {
        return this.f3266c.hashCode() + ((this.f3265b.hashCode() + (this.f3264a.hashCode() * 31)) * 31);
    }

    @Override // Ge.f
    public final int i(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = StringsKt.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.l(name, " is not a valid map index"));
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getF3267d() {
        return this.f3267d;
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
        throw new IllegalArgumentException(p246p8.a.h(this.f3264a, " expects only non-negative indices", E.z.k(i10, "Illegal index ", ", ")).toString());
    }

    @Override // Ge.f
    @NotNull
    public final Ge.f m(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(p246p8.a.h(this.f3264a, " expects only non-negative indices", E.z.k(i10, "Illegal index ", ", ")).toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f3265b;
        }
        if (i11 == 1) {
            return this.f3266c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(p246p8.a.h(this.f3264a, " expects only non-negative indices", E.z.k(i10, "Illegal index ", ", ")).toString());
    }

    @NotNull
    public final String toString() {
        return this.f3264a + '(' + this.f3265b + ", " + this.f3266c + ')';
    }
}
