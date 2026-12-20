package p135i8;

import com.google.android.gms.maps.model.LatLng;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p151j8.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeightedLatLng.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/google/maps/android/heatmaps/WeightedLatLng;", "Lcom/google/maps/android/quadtree/PointQuadTree$Item;", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "point", "Lcom/google/maps/android/geometry/Point;", "intensity", "", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/maps/android/geometry/Point;D)V", "(Lcom/google/android/gms/maps/model/LatLng;D)V", "getLatLng", "()Lcom/google/android/gms/maps/model/LatLng;", "getPoint", "()Lcom/google/maps/android/geometry/Point;", "getIntensity", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class c implements k8.a.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f28805d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LatLng f28806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p119h8.b f28807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f28808c;

    /* JADX INFO: compiled from: WeightedLatLng.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/google/maps/android/heatmaps/WeightedLatLng$Companion;", "", "<init>", "()V", "DEFAULT_INTENSITY", "", "sProjection", "Lcom/google/maps/android/projection/SphericalMercatorProjection;", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f28805d = new b(1.0d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull LatLng latLng) {
        this(latLng, 0.0d, 2, null);
        Intrinsics.checkNotNullParameter(latLng, "latLng");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull LatLng latLng, double d10) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        p151j8.a aVarB = f28805d.b(latLng);
        Intrinsics.checkNotNullExpressionValue(aVarB, "toPoint(...)");
        this(latLng, aVarB, d10 < 0.0d ? 1.0d : d10);
    }

    public /* synthetic */ c(LatLng latLng, double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(latLng, (i10 & 2) != 0 ? 1.0d : d10);
    }

    public c(@NotNull LatLng latLng, @NotNull p119h8.b point, double d10) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(point, "point");
        this.f28806a = latLng;
        this.f28807b = point;
        this.f28808c = d10;
    }

    @Override // k8.a.b
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final p119h8.b getF28807b() {
        return this.f28807b;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f28806a, cVar.f28806a) && Intrinsics.a(this.f28807b, cVar.f28807b) && Double.compare(this.f28808c, cVar.f28808c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28808c) + ((this.f28807b.hashCode() + (this.f28806a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "WeightedLatLng(latLng=" + this.f28806a + ", point=" + this.f28807b + ", intensity=" + this.f28808c + ")";
    }
}
