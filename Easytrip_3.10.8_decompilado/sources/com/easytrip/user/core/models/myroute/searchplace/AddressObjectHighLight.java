package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressObjectHighLight.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/AddressObjectHighLight;", "", "label", "", "Lcom/easytrip/user/core/models/myroute/searchplace/LabelObject;", "(Ljava/util/List;)V", "getLabel", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddressObjectHighLight {

    @SerializedName("label")
    private final List<LabelObject> label;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressObjectHighLight copy$default(AddressObjectHighLight addressObjectHighLight, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = addressObjectHighLight.label;
        }
        return addressObjectHighLight.copy(list);
    }

    public final List<LabelObject> component1() {
        return this.label;
    }

    public final AddressObjectHighLight copy(List<LabelObject> label) {
        return new AddressObjectHighLight(label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AddressObjectHighLight) && Intrinsics.areEqual(this.label, ((AddressObjectHighLight) other).label);
    }

    public int hashCode() {
        List<LabelObject> list = this.label;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "AddressObjectHighLight(label=" + this.label + ")";
    }

    public AddressObjectHighLight(List<LabelObject> list) {
        this.label = list;
    }

    public final List<LabelObject> getLabel() {
        return this.label;
    }
}
