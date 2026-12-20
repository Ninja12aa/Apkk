package p004a4;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/emarsys/mobileengage/geofence/model/GeofenceGroup;", "", "id", "", "waitInterval", "", "geofences", "", "Lcom/emarsys/mobileengage/api/geofence/Geofence;", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getWaitInterval", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGeofences", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)Lcom/emarsys/mobileengage/geofence/model/GeofenceGroup;", "equals", "", "other", "hashCode", "", "toString", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f10502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Double f10503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<Q3.a> f10504c;

    public a(@NotNull String id2, @Nullable Double d10, @NotNull List<Q3.a> geofences) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(geofences, "geofences");
        this.f10502a = id2;
        this.f10503b = d10;
        this.f10504c = geofences;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return Intrinsics.a(this.f10502a, aVar.f10502a) && Intrinsics.a(this.f10503b, aVar.f10503b) && Intrinsics.a(this.f10504c, aVar.f10504c);
    }

    public final int hashCode() {
        int iHashCode = this.f10502a.hashCode() * 31;
        Double d10 = this.f10503b;
        return this.f10504c.hashCode() + ((iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "GeofenceGroup(id=" + this.f10502a + ", waitInterval=" + this.f10503b + ", geofences=" + this.f10504c + ")";
    }
}
