package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ItemsDataObject.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000bHÆ\u0003J\u0098\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u000eHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!¨\u00068"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/ItemsDataObject;", "", "title", "", "id", "resultType", "address", "Lcom/easytrip/user/core/models/myroute/searchplace/AddressObject;", "position", "Lcom/easytrip/user/core/models/myroute/searchplace/PositionObject;", "access", "", "Lcom/easytrip/user/core/models/myroute/searchplace/AccessObject;", "distance", "", "categories", "Lcom/easytrip/user/core/models/myroute/searchplace/CategoriesObject;", "references", "Lcom/easytrip/user/core/models/myroute/searchplace/ReferencesObject;", "highlights", "Lcom/easytrip/user/core/models/myroute/searchplace/HighlightsObject;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/searchplace/AddressObject;Lcom/easytrip/user/core/models/myroute/searchplace/PositionObject;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/easytrip/user/core/models/myroute/searchplace/HighlightsObject;)V", "getAccess", "()Ljava/util/List;", "getAddress", "()Lcom/easytrip/user/core/models/myroute/searchplace/AddressObject;", "getCategories", "getDistance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHighlights", "()Lcom/easytrip/user/core/models/myroute/searchplace/HighlightsObject;", "getId", "()Ljava/lang/String;", "getPosition", "()Lcom/easytrip/user/core/models/myroute/searchplace/PositionObject;", "getReferences", "getResultType", "getTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/myroute/searchplace/AddressObject;Lcom/easytrip/user/core/models/myroute/searchplace/PositionObject;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/easytrip/user/core/models/myroute/searchplace/HighlightsObject;)Lcom/easytrip/user/core/models/myroute/searchplace/ItemsDataObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ItemsDataObject {

    @SerializedName("access")
    private final List<AccessObject> access;

    @SerializedName("address")
    private final AddressObject address;

    @SerializedName("categories")
    private final List<CategoriesObject> categories;

    @SerializedName("distance")
    private final Integer distance;

    @SerializedName("highlights")
    private final HighlightsObject highlights;

    @SerializedName("id")
    private final String id;

    @SerializedName("position")
    private final PositionObject position;

    @SerializedName("references")
    private final List<ReferencesObject> references;

    @SerializedName("resultType")
    private final String resultType;

    @SerializedName("title")
    private final String title;

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final HighlightsObject getHighlights() {
        return this.highlights;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getResultType() {
        return this.resultType;
    }

    /* renamed from: component4, reason: from getter */
    public final AddressObject getAddress() {
        return this.address;
    }

    /* renamed from: component5, reason: from getter */
    public final PositionObject getPosition() {
        return this.position;
    }

    public final List<AccessObject> component6() {
        return this.access;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getDistance() {
        return this.distance;
    }

    public final List<CategoriesObject> component8() {
        return this.categories;
    }

    public final List<ReferencesObject> component9() {
        return this.references;
    }

    public final ItemsDataObject copy(String title, String id, String resultType, AddressObject address, PositionObject position, List<AccessObject> access, Integer distance, List<CategoriesObject> categories, List<ReferencesObject> references, HighlightsObject highlights) {
        return new ItemsDataObject(title, id, resultType, address, position, access, distance, categories, references, highlights);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemsDataObject)) {
            return false;
        }
        ItemsDataObject itemsDataObject = (ItemsDataObject) other;
        return Intrinsics.areEqual(this.title, itemsDataObject.title) && Intrinsics.areEqual(this.id, itemsDataObject.id) && Intrinsics.areEqual(this.resultType, itemsDataObject.resultType) && Intrinsics.areEqual(this.address, itemsDataObject.address) && Intrinsics.areEqual(this.position, itemsDataObject.position) && Intrinsics.areEqual(this.access, itemsDataObject.access) && Intrinsics.areEqual(this.distance, itemsDataObject.distance) && Intrinsics.areEqual(this.categories, itemsDataObject.categories) && Intrinsics.areEqual(this.references, itemsDataObject.references) && Intrinsics.areEqual(this.highlights, itemsDataObject.highlights);
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resultType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AddressObject addressObject = this.address;
        int hashCode4 = (hashCode3 + (addressObject == null ? 0 : addressObject.hashCode())) * 31;
        PositionObject positionObject = this.position;
        int hashCode5 = (hashCode4 + (positionObject == null ? 0 : positionObject.hashCode())) * 31;
        List<AccessObject> list = this.access;
        int hashCode6 = (hashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.distance;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        List<CategoriesObject> list2 = this.categories;
        int hashCode8 = (hashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ReferencesObject> list3 = this.references;
        int hashCode9 = (hashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        HighlightsObject highlightsObject = this.highlights;
        return hashCode9 + (highlightsObject != null ? highlightsObject.hashCode() : 0);
    }

    public String toString() {
        return "ItemsDataObject(title=" + this.title + ", id=" + this.id + ", resultType=" + this.resultType + ", address=" + this.address + ", position=" + this.position + ", access=" + this.access + ", distance=" + this.distance + ", categories=" + this.categories + ", references=" + this.references + ", highlights=" + this.highlights + ")";
    }

    public ItemsDataObject(String str, String str2, String str3, AddressObject addressObject, PositionObject positionObject, List<AccessObject> list, Integer num, List<CategoriesObject> list2, List<ReferencesObject> list3, HighlightsObject highlightsObject) {
        this.title = str;
        this.id = str2;
        this.resultType = str3;
        this.address = addressObject;
        this.position = positionObject;
        this.access = list;
        this.distance = num;
        this.categories = list2;
        this.references = list3;
        this.highlights = highlightsObject;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getId() {
        return this.id;
    }

    public final String getResultType() {
        return this.resultType;
    }

    public final AddressObject getAddress() {
        return this.address;
    }

    public final PositionObject getPosition() {
        return this.position;
    }

    public final List<AccessObject> getAccess() {
        return this.access;
    }

    public final Integer getDistance() {
        return this.distance;
    }

    public final List<CategoriesObject> getCategories() {
        return this.categories;
    }

    public final List<ReferencesObject> getReferences() {
        return this.references;
    }

    public final HighlightsObject getHighlights() {
        return this.highlights;
    }
}
