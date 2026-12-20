package p157je;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f30806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f30807b;

    public a(T t10, T t11) {
        this.f30806a = t10;
        this.f30807b = t11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f30806a, aVar.f30806a) && Intrinsics.a(this.f30807b, aVar.f30807b);
    }

    public final int hashCode() {
        T t10 = this.f30806a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f30807b;
        return iHashCode + (t11 != null ? t11.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "ApproximationBounds(lower=" + this.f30806a + ", upper=" + this.f30807b + ')';
    }
}
