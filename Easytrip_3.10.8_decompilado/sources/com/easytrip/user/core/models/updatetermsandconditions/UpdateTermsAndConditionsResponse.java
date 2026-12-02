package com.easytrip.user.core.models.updatetermsandconditions;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateTermsAndConditionsResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsResponse;", "", "success", "", "data", "", "(ZLjava/lang/String;)V", "getData", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateTermsAndConditionsResponse {
    private final String data;
    private final boolean success;

    public static /* synthetic */ UpdateTermsAndConditionsResponse copy$default(UpdateTermsAndConditionsResponse updateTermsAndConditionsResponse, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = updateTermsAndConditionsResponse.success;
        }
        if ((i & 2) != 0) {
            str = updateTermsAndConditionsResponse.data;
        }
        return updateTermsAndConditionsResponse.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getData() {
        return this.data;
    }

    public final UpdateTermsAndConditionsResponse copy(boolean success, String data) {
        return new UpdateTermsAndConditionsResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTermsAndConditionsResponse)) {
            return false;
        }
        UpdateTermsAndConditionsResponse updateTermsAndConditionsResponse = (UpdateTermsAndConditionsResponse) other;
        return this.success == updateTermsAndConditionsResponse.success && Intrinsics.areEqual(this.data, updateTermsAndConditionsResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.data;
        return m + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UpdateTermsAndConditionsResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public UpdateTermsAndConditionsResponse(boolean z, String str) {
        this.success = z;
        this.data = str;
    }

    public /* synthetic */ UpdateTermsAndConditionsResponse(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getData() {
        return this.data;
    }
}
