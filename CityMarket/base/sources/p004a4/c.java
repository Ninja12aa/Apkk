package p004a4;

import com.emarsys.mobileengage.api.geofence.TriggerType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriggeringEmarsysGeofence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/emarsys/mobileengage/geofence/model/TriggeringEmarsysGeofence;", "", "geofenceId", "", "triggerType", "Lcom/emarsys/mobileengage/api/geofence/TriggerType;", "triggerTimestamp", "", "<init>", "(Ljava/lang/String;Lcom/emarsys/mobileengage/api/geofence/TriggerType;J)V", "getGeofenceId", "()Ljava/lang/String;", "getTriggerType", "()Lcom/emarsys/mobileengage/api/geofence/TriggerType;", "getTriggerTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f10507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TriggerType f10508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10509c;

    public c(@NotNull String geofenceId, @NotNull TriggerType triggerType, long j10) {
        Intrinsics.checkNotNullParameter(geofenceId, "geofenceId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.f10507a = geofenceId;
        this.f10508b = triggerType;
        this.f10509c = j10;
    }

    public /* synthetic */ c(String str, TriggerType triggerType, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, triggerType, (i10 & 4) != 0 ? 0L : j10);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f10507a, cVar.f10507a) && this.f10508b == cVar.f10508b && this.f10509c == cVar.f10509c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10509c) + ((this.f10508b.hashCode() + (this.f10507a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TriggeringEmarsysGeofence(geofenceId=");
        sb2.append(this.f10507a);
        sb2.append(", triggerType=");
        sb2.append(this.f10508b);
        sb2.append(", triggerTimestamp=");
        return android.support.v4.media.session.c.l(sb2, this.f10509c, ")");
    }
}
