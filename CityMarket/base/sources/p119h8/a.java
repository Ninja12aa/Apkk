package p119h8;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bounds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J&\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0000J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/google/maps/android/geometry/Bounds;", "", "minX", "", "maxX", "minY", "maxY", "<init>", "(DDDD)V", "midX", "midY", "contains", "", "x", "y", "point", "Lcom/google/maps/android/geometry/Point;", "intersects", "bounds", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f28697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f28698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f28699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f28700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f28701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f28702f;

    public a(double d10, double d11, double d12, double d13) {
        this.f28697a = d10;
        this.f28698b = d11;
        this.f28699c = d12;
        this.f28700d = d13;
        double d14 = d10 + d11;
        double d15 = 2;
        this.f28701e = d14 / d15;
        this.f28702f = (d12 + d13) / d15;
    }

    public final boolean a(double d10, double d11) {
        return this.f28697a <= d10 && d10 <= this.f28698b && this.f28699c <= d11 && d11 <= this.f28700d;
    }

    public final boolean b(@NotNull a bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (bounds.f28697a < this.f28698b && this.f28697a < bounds.f28698b) {
            if (bounds.f28699c < this.f28700d && this.f28699c < bounds.f28700d) {
                return true;
            }
        }
        return false;
    }
}
