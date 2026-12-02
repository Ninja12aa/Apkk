package com.easytrip.user.core.models.mytrips;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyTripsResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/MyTripsResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/mytrips/MyTripsData;", "(ZLcom/easytrip/user/core/models/mytrips/MyTripsData;)V", "getData", "()Lcom/easytrip/user/core/models/mytrips/MyTripsData;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MyTripsResponse {
    private final MyTripsData data;
    private final boolean success;

    public static /* synthetic */ MyTripsResponse copy$default(MyTripsResponse myTripsResponse, boolean z, MyTripsData myTripsData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = myTripsResponse.success;
        }
        if ((i & 2) != 0) {
            myTripsData = myTripsResponse.data;
        }
        return myTripsResponse.copy(z, myTripsData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final MyTripsData getData() {
        return this.data;
    }

    public final MyTripsResponse copy(boolean success, MyTripsData data) {
        return new MyTripsResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyTripsResponse)) {
            return false;
        }
        MyTripsResponse myTripsResponse = (MyTripsResponse) other;
        return this.success == myTripsResponse.success && Intrinsics.areEqual(this.data, myTripsResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        MyTripsData myTripsData = this.data;
        return m + (myTripsData == null ? 0 : myTripsData.hashCode());
    }

    public String toString() {
        return "MyTripsResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public MyTripsResponse(boolean z, MyTripsData myTripsData) {
        this.success = z;
        this.data = myTripsData;
    }

    public /* synthetic */ MyTripsResponse(boolean z, MyTripsData myTripsData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : myTripsData);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final MyTripsData getData() {
        return this.data;
    }
}
