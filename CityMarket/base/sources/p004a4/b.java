package p004a4;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/emarsys/mobileengage/geofence/model/GeofenceResponse;", "", "geofenceGroups", "", "Lcom/emarsys/mobileengage/geofence/model/GeofenceGroup;", "refreshRadiusRatio", "", "<init>", "(Ljava/util/List;D)V", "getGeofenceGroups", "()Ljava/util/List;", "getRefreshRadiusRatio", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<p004a4.a> f10505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f10506b;

    /* JADX INFO: compiled from: GeofenceResponse.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/mobileengage/geofence/model/GeofenceResponse$Companion;", "", "<init>", "()V", "DEFAULT_REFRESH_RADIUS_RATIO", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull List<p004a4.a> geofenceGroups, double d10) {
        Intrinsics.checkNotNullParameter(geofenceGroups, "geofenceGroups");
        this.f10505a = geofenceGroups;
        this.f10506b = d10;
    }

    public /* synthetic */ b(List list, double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? 0.5d : d10);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.a(this.f10505a, bVar.f10505a) && Double.compare(this.f10506b, bVar.f10506b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f10506b) + (this.f10505a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "GeofenceResponse(geofenceGroups=" + this.f10505a + ", refreshRadiusRatio=" + this.f10506b + ")";
    }
}
