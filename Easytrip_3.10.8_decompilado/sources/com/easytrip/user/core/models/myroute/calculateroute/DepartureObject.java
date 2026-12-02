package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DepartureObject.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/DepartureObject;", "", "time", "", "place", "Lcom/easytrip/user/core/models/myroute/calculateroute/PlaceObject;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/PlaceObject;)V", "getPlace", "()Lcom/easytrip/user/core/models/myroute/calculateroute/PlaceObject;", "getTime", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DepartureObject {

    @SerializedName("place")
    private final PlaceObject place;

    @SerializedName("time")
    private final String time;

    public static /* synthetic */ DepartureObject copy$default(DepartureObject departureObject, String str, PlaceObject placeObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = departureObject.time;
        }
        if ((i & 2) != 0) {
            placeObject = departureObject.place;
        }
        return departureObject.copy(str, placeObject);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* renamed from: component2, reason: from getter */
    public final PlaceObject getPlace() {
        return this.place;
    }

    public final DepartureObject copy(String time, PlaceObject place) {
        return new DepartureObject(time, place);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepartureObject)) {
            return false;
        }
        DepartureObject departureObject = (DepartureObject) other;
        return Intrinsics.areEqual(this.time, departureObject.time) && Intrinsics.areEqual(this.place, departureObject.place);
    }

    public int hashCode() {
        String str = this.time;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlaceObject placeObject = this.place;
        return hashCode + (placeObject != null ? placeObject.hashCode() : 0);
    }

    public String toString() {
        return "DepartureObject(time=" + this.time + ", place=" + this.place + ")";
    }

    public DepartureObject(String str, PlaceObject placeObject) {
        this.time = str;
        this.place = placeObject;
    }

    public final String getTime() {
        return this.time;
    }

    public final PlaceObject getPlace() {
        return this.place;
    }
}
