package p046ce;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p183l7.i;

/* JADX INFO: renamed from: ce.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1524x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f16844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f16845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f16846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T f16847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f16848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final b f16849f;

    public C1524x(T t10, T t11, T t12, T t13, @NotNull String filePath, @NotNull b classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f16844a = t10;
        this.f16845b = t11;
        this.f16846c = t12;
        this.f16847d = t13;
        this.f16848e = filePath;
        this.f16849f = classId;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524x)) {
            return false;
        }
        C1524x c1524x = (C1524x) obj;
        return Intrinsics.a(this.f16844a, c1524x.f16844a) && Intrinsics.a(this.f16845b, c1524x.f16845b) && Intrinsics.a(this.f16846c, c1524x.f16846c) && Intrinsics.a(this.f16847d, c1524x.f16847d) && Intrinsics.a(this.f16848e, c1524x.f16848e) && Intrinsics.a(this.f16849f, c1524x.f16849f);
    }

    public final int hashCode() {
        T t10 = this.f16844a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f16845b;
        int iHashCode2 = (iHashCode + (t11 == null ? 0 : t11.hashCode())) * 31;
        T t12 = this.f16846c;
        int iHashCode3 = (iHashCode2 + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f16847d;
        return this.f16849f.hashCode() + i.a((iHashCode3 + (t13 != null ? t13.hashCode() : 0)) * 31, 31, this.f16848e);
    }

    @NotNull
    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f16844a + ", compilerVersion=" + this.f16845b + ", languageVersion=" + this.f16846c + ", expectedVersion=" + this.f16847d + ", filePath=" + this.f16848e + ", classId=" + this.f16849f + ')';
    }
}
