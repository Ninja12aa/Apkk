package p364x;

import android.annotation.SuppressLint;
import android.util.Range;
import android.util.Rational;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: EvCompValue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx/v;", "", "", "supported", "", "index", "Landroid/util/Range;", "range", "Landroid/util/Rational;", "step", "<init>", "(ZILandroid/util/Range;Landroid/util/Rational;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
public final /* data */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Range<Integer> f37287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Rational f37288d;

    public v(boolean z10, int i10, @NotNull Range<Integer> range, @NotNull Rational step) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(step, "step");
        this.f37285a = z10;
        this.f37286b = i10;
        this.f37287c = range;
        this.f37288d = step;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f37285a == vVar.f37285a && this.f37286b == vVar.f37286b && Intrinsics.a(this.f37287c, vVar.f37287c) && Intrinsics.a(this.f37288d, vVar.f37288d);
    }

    public final int hashCode() {
        return this.f37288d.hashCode() + ((this.f37287c.hashCode() + h.e(this.f37286b, Boolean.hashCode(this.f37285a) * 31, 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "EvCompValue(supported=" + this.f37285a + ", index=" + this.f37286b + ", range=" + this.f37287c + ", step=" + this.f37288d + ')';
    }
}
