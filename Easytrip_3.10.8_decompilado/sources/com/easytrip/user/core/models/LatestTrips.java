package com.easytrip.user.core.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.java.util.jar.Pack200;

/* compiled from: LatestTrips.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/models/LatestTrips;", "", "total", "", Pack200.Packer.LATEST, "", "Lcom/easytrip/user/core/models/Latest;", "(ILjava/util/List;)V", "getLatest", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LatestTrips {
    private final List<Latest> latest;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LatestTrips copy$default(LatestTrips latestTrips, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = latestTrips.total;
        }
        if ((i2 & 2) != 0) {
            list = latestTrips.latest;
        }
        return latestTrips.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final List<Latest> component2() {
        return this.latest;
    }

    public final LatestTrips copy(int total, List<Latest> latest) {
        Intrinsics.checkNotNullParameter(latest, "latest");
        return new LatestTrips(total, latest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestTrips)) {
            return false;
        }
        LatestTrips latestTrips = (LatestTrips) other;
        return this.total == latestTrips.total && Intrinsics.areEqual(this.latest, latestTrips.latest);
    }

    public int hashCode() {
        return (this.total * 31) + this.latest.hashCode();
    }

    public String toString() {
        return "LatestTrips(total=" + this.total + ", latest=" + this.latest + ")";
    }

    public LatestTrips(int i, List<Latest> latest) {
        Intrinsics.checkNotNullParameter(latest, "latest");
        this.total = i;
        this.latest = latest;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<Latest> getLatest() {
        return this.latest;
    }
}
