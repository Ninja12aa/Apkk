package com.easytrip.user.core.models.myroute.calculateroute;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionsObject.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001c¨\u00066"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/SectionsObject;", "", "id", "", "type", "actions", "", "Lcom/easytrip/user/core/models/myroute/calculateroute/ActionsObject;", "turnByTurnActions", "Lcom/easytrip/user/core/models/myroute/calculateroute/TurnByTurnActionsObject;", "departure", "Lcom/easytrip/user/core/models/myroute/calculateroute/DepartureObject;", "arrival", "Lcom/easytrip/user/core/models/myroute/calculateroute/ArrivalObject;", "travelSummary", "Lcom/easytrip/user/core/models/myroute/calculateroute/TravelSummaryObject;", "polyline", "language", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/easytrip/user/core/models/myroute/calculateroute/TransportObject;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/easytrip/user/core/models/myroute/calculateroute/DepartureObject;Lcom/easytrip/user/core/models/myroute/calculateroute/ArrivalObject;Lcom/easytrip/user/core/models/myroute/calculateroute/TravelSummaryObject;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/calculateroute/TransportObject;)V", "getActions", "()Ljava/util/List;", "getArrival", "()Lcom/easytrip/user/core/models/myroute/calculateroute/ArrivalObject;", "getDeparture", "()Lcom/easytrip/user/core/models/myroute/calculateroute/DepartureObject;", "getId", "()Ljava/lang/String;", "getLanguage", "getPolyline", "getTransport", "()Lcom/easytrip/user/core/models/myroute/calculateroute/TransportObject;", "getTravelSummary", "()Lcom/easytrip/user/core/models/myroute/calculateroute/TravelSummaryObject;", "getTurnByTurnActions", "getType", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SectionsObject {

    @SerializedName("actions")
    private final List<ActionsObject> actions;

    @SerializedName("arrival")
    private final ArrivalObject arrival;

    @SerializedName("departure")
    private final DepartureObject departure;

    @SerializedName("id")
    private final String id;

    @SerializedName("language")
    private final String language;

    @SerializedName("polyline")
    private final String polyline;

    @SerializedName(NotificationCompat.CATEGORY_TRANSPORT)
    private final TransportObject transport;

    @SerializedName("travelSummary")
    private final TravelSummaryObject travelSummary;

    @SerializedName("turnByTurnActions")
    private final List<TurnByTurnActionsObject> turnByTurnActions;

    @SerializedName("type")
    private final String type;

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final TransportObject getTransport() {
        return this.transport;
    }

    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<ActionsObject> component3() {
        return this.actions;
    }

    public final List<TurnByTurnActionsObject> component4() {
        return this.turnByTurnActions;
    }

    /* renamed from: component5, reason: from getter */
    public final DepartureObject getDeparture() {
        return this.departure;
    }

    /* renamed from: component6, reason: from getter */
    public final ArrivalObject getArrival() {
        return this.arrival;
    }

    /* renamed from: component7, reason: from getter */
    public final TravelSummaryObject getTravelSummary() {
        return this.travelSummary;
    }

    /* renamed from: component8, reason: from getter */
    public final String getPolyline() {
        return this.polyline;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final SectionsObject copy(String id, String type, List<ActionsObject> actions, List<TurnByTurnActionsObject> turnByTurnActions, DepartureObject departure, ArrivalObject arrival, TravelSummaryObject travelSummary, String polyline, String language, TransportObject transport) {
        return new SectionsObject(id, type, actions, turnByTurnActions, departure, arrival, travelSummary, polyline, language, transport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionsObject)) {
            return false;
        }
        SectionsObject sectionsObject = (SectionsObject) other;
        return Intrinsics.areEqual(this.id, sectionsObject.id) && Intrinsics.areEqual(this.type, sectionsObject.type) && Intrinsics.areEqual(this.actions, sectionsObject.actions) && Intrinsics.areEqual(this.turnByTurnActions, sectionsObject.turnByTurnActions) && Intrinsics.areEqual(this.departure, sectionsObject.departure) && Intrinsics.areEqual(this.arrival, sectionsObject.arrival) && Intrinsics.areEqual(this.travelSummary, sectionsObject.travelSummary) && Intrinsics.areEqual(this.polyline, sectionsObject.polyline) && Intrinsics.areEqual(this.language, sectionsObject.language) && Intrinsics.areEqual(this.transport, sectionsObject.transport);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ActionsObject> list = this.actions;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<TurnByTurnActionsObject> list2 = this.turnByTurnActions;
        int hashCode4 = (hashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DepartureObject departureObject = this.departure;
        int hashCode5 = (hashCode4 + (departureObject == null ? 0 : departureObject.hashCode())) * 31;
        ArrivalObject arrivalObject = this.arrival;
        int hashCode6 = (hashCode5 + (arrivalObject == null ? 0 : arrivalObject.hashCode())) * 31;
        TravelSummaryObject travelSummaryObject = this.travelSummary;
        int hashCode7 = (hashCode6 + (travelSummaryObject == null ? 0 : travelSummaryObject.hashCode())) * 31;
        String str3 = this.polyline;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.language;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TransportObject transportObject = this.transport;
        return hashCode9 + (transportObject != null ? transportObject.hashCode() : 0);
    }

    public String toString() {
        return "SectionsObject(id=" + this.id + ", type=" + this.type + ", actions=" + this.actions + ", turnByTurnActions=" + this.turnByTurnActions + ", departure=" + this.departure + ", arrival=" + this.arrival + ", travelSummary=" + this.travelSummary + ", polyline=" + this.polyline + ", language=" + this.language + ", transport=" + this.transport + ")";
    }

    public SectionsObject(String str, String str2, List<ActionsObject> list, List<TurnByTurnActionsObject> list2, DepartureObject departureObject, ArrivalObject arrivalObject, TravelSummaryObject travelSummaryObject, String str3, String str4, TransportObject transportObject) {
        this.id = str;
        this.type = str2;
        this.actions = list;
        this.turnByTurnActions = list2;
        this.departure = departureObject;
        this.arrival = arrivalObject;
        this.travelSummary = travelSummaryObject;
        this.polyline = str3;
        this.language = str4;
        this.transport = transportObject;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final List<ActionsObject> getActions() {
        return this.actions;
    }

    public final List<TurnByTurnActionsObject> getTurnByTurnActions() {
        return this.turnByTurnActions;
    }

    public final DepartureObject getDeparture() {
        return this.departure;
    }

    public final ArrivalObject getArrival() {
        return this.arrival;
    }

    public final TravelSummaryObject getTravelSummary() {
        return this.travelSummary;
    }

    public final String getPolyline() {
        return this.polyline;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final TransportObject getTransport() {
        return this.transport;
    }
}
