package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaceObject.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/PlaceObject;", "", "type", "", "location", "Lcom/easytrip/user/core/models/myroute/calculateroute/LocationObject;", "originalLocation", "Lcom/easytrip/user/core/models/myroute/calculateroute/OriginalLocationObject;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/LocationObject;Lcom/easytrip/user/core/models/myroute/calculateroute/OriginalLocationObject;)V", "getLocation", "()Lcom/easytrip/user/core/models/myroute/calculateroute/LocationObject;", "getOriginalLocation", "()Lcom/easytrip/user/core/models/myroute/calculateroute/OriginalLocationObject;", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlaceObject {

    @SerializedName("location")
    private final LocationObject location;

    @SerializedName("originalLocation")
    private final OriginalLocationObject originalLocation;

    @SerializedName("type")
    private final String type;

    public static /* synthetic */ PlaceObject copy$default(PlaceObject placeObject, String str, LocationObject locationObject, OriginalLocationObject originalLocationObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = placeObject.type;
        }
        if ((i & 2) != 0) {
            locationObject = placeObject.location;
        }
        if ((i & 4) != 0) {
            originalLocationObject = placeObject.originalLocation;
        }
        return placeObject.copy(str, locationObject, originalLocationObject);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final LocationObject getLocation() {
        return this.location;
    }

    /* renamed from: component3, reason: from getter */
    public final OriginalLocationObject getOriginalLocation() {
        return this.originalLocation;
    }

    public final PlaceObject copy(String type, LocationObject location, OriginalLocationObject originalLocation) {
        return new PlaceObject(type, location, originalLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceObject)) {
            return false;
        }
        PlaceObject placeObject = (PlaceObject) other;
        return Intrinsics.areEqual(this.type, placeObject.type) && Intrinsics.areEqual(this.location, placeObject.location) && Intrinsics.areEqual(this.originalLocation, placeObject.originalLocation);
    }

    public int hashCode() {
        String str = this.type;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocationObject locationObject = this.location;
        int hashCode2 = (hashCode + (locationObject == null ? 0 : locationObject.hashCode())) * 31;
        OriginalLocationObject originalLocationObject = this.originalLocation;
        return hashCode2 + (originalLocationObject != null ? originalLocationObject.hashCode() : 0);
    }

    public String toString() {
        return "PlaceObject(type=" + this.type + ", location=" + this.location + ", originalLocation=" + this.originalLocation + ")";
    }

    public PlaceObject(String str, LocationObject locationObject, OriginalLocationObject originalLocationObject) {
        this.type = str;
        this.location = locationObject;
        this.originalLocation = originalLocationObject;
    }

    public final String getType() {
        return this.type;
    }

    public final LocationObject getLocation() {
        return this.location;
    }

    public final OriginalLocationObject getOriginalLocation() {
        return this.originalLocation;
    }
}
