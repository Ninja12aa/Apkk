package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HighlightsObject.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/HighlightsObject;", "", "title", "", "Lcom/easytrip/user/core/models/myroute/searchplace/TitleObject;", "address", "Lcom/easytrip/user/core/models/myroute/searchplace/AddressObjectHighLight;", "(Ljava/util/List;Lcom/easytrip/user/core/models/myroute/searchplace/AddressObjectHighLight;)V", "getAddress", "()Lcom/easytrip/user/core/models/myroute/searchplace/AddressObjectHighLight;", "getTitle", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class HighlightsObject {

    @SerializedName("address")
    private final AddressObjectHighLight address;

    @SerializedName("title")
    private final List<TitleObject> title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HighlightsObject copy$default(HighlightsObject highlightsObject, List list, AddressObjectHighLight addressObjectHighLight, int i, Object obj) {
        if ((i & 1) != 0) {
            list = highlightsObject.title;
        }
        if ((i & 2) != 0) {
            addressObjectHighLight = highlightsObject.address;
        }
        return highlightsObject.copy(list, addressObjectHighLight);
    }

    public final List<TitleObject> component1() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final AddressObjectHighLight getAddress() {
        return this.address;
    }

    public final HighlightsObject copy(List<TitleObject> title, AddressObjectHighLight address) {
        return new HighlightsObject(title, address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HighlightsObject)) {
            return false;
        }
        HighlightsObject highlightsObject = (HighlightsObject) other;
        return Intrinsics.areEqual(this.title, highlightsObject.title) && Intrinsics.areEqual(this.address, highlightsObject.address);
    }

    public int hashCode() {
        List<TitleObject> list = this.title;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        AddressObjectHighLight addressObjectHighLight = this.address;
        return hashCode + (addressObjectHighLight != null ? addressObjectHighLight.hashCode() : 0);
    }

    public String toString() {
        return "HighlightsObject(title=" + this.title + ", address=" + this.address + ")";
    }

    public HighlightsObject(List<TitleObject> list, AddressObjectHighLight addressObjectHighLight) {
        this.title = list;
        this.address = addressObjectHighLight;
    }

    public final List<TitleObject> getTitle() {
        return this.title;
    }

    public final AddressObjectHighLight getAddress() {
        return this.address;
    }
}
