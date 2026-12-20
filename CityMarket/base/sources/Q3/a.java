package Q3;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Geofence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/emarsys/mobileengage/api/geofence/Geofence;", "", "id", "", "lat", "", "lon", "radius", "waitInterval", "triggers", "", "Lcom/emarsys/mobileengage/api/geofence/Trigger;", "<init>", "(Ljava/lang/String;DDDLjava/lang/Double;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLat", "()D", "getLon", "getRadius", "getWaitInterval", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTriggers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;DDDLjava/lang/Double;Ljava/util/List;)Lcom/emarsys/mobileengage/api/geofence/Geofence;", "equals", "", "other", "hashCode", "", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f6112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f6113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f6114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Double f6115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<b> f6116f;

    public a(@NotNull String id2, double d10, double d11, double d12, @Nullable Double d13, @NotNull List<b> triggers) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        this.f6111a = id2;
        this.f6112b = d10;
        this.f6113c = d11;
        this.f6114d = d12;
        this.f6115e = d13;
        this.f6116f = triggers;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return Intrinsics.a(this.f6111a, aVar.f6111a) && Double.compare(this.f6112b, aVar.f6112b) == 0 && Double.compare(this.f6113c, aVar.f6113c) == 0 && Double.compare(this.f6114d, aVar.f6114d) == 0 && Intrinsics.a(this.f6115e, aVar.f6115e) && Intrinsics.a(this.f6116f, aVar.f6116f);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.f6114d) + ((Double.hashCode(this.f6113c) + ((Double.hashCode(this.f6112b) + (this.f6111a.hashCode() * 31)) * 31)) * 31)) * 31;
        Double d10 = this.f6115e;
        return this.f6116f.hashCode() + ((iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "Geofence(id=" + this.f6111a + ", lat=" + this.f6112b + ", lon=" + this.f6113c + ", radius=" + this.f6114d + ", waitInterval=" + this.f6115e + ", triggers=" + this.f6116f + ")";
    }
}
