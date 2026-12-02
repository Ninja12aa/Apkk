package com.easytrip.user.core.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateTagResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/UpdateTagResponse;", "", "success", "", "message", "", "data", "Lcom/easytrip/user/core/models/UpdateTagData;", "(ZLjava/lang/String;Lcom/easytrip/user/core/models/UpdateTagData;)V", "getData", "()Lcom/easytrip/user/core/models/UpdateTagData;", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UpdateTagResponse {
    private final UpdateTagData data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ UpdateTagResponse copy$default(UpdateTagResponse updateTagResponse, boolean z, String str, UpdateTagData updateTagData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = updateTagResponse.success;
        }
        if ((i & 2) != 0) {
            str = updateTagResponse.message;
        }
        if ((i & 4) != 0) {
            updateTagData = updateTagResponse.data;
        }
        return updateTagResponse.copy(z, str, updateTagData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final UpdateTagData getData() {
        return this.data;
    }

    public final UpdateTagResponse copy(boolean success, String message, UpdateTagData data) {
        return new UpdateTagResponse(success, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTagResponse)) {
            return false;
        }
        UpdateTagResponse updateTagResponse = (UpdateTagResponse) other;
        return this.success == updateTagResponse.success && Intrinsics.areEqual(this.message, updateTagResponse.message) && Intrinsics.areEqual(this.data, updateTagResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.message;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        UpdateTagData updateTagData = this.data;
        return hashCode + (updateTagData != null ? updateTagData.hashCode() : 0);
    }

    public String toString() {
        return "UpdateTagResponse(success=" + this.success + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public UpdateTagResponse(boolean z, String str, UpdateTagData updateTagData) {
        this.success = z;
        this.message = str;
        this.data = updateTagData;
    }

    public /* synthetic */ UpdateTagResponse(boolean z, String str, UpdateTagData updateTagData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : updateTagData);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final UpdateTagData getData() {
        return this.data;
    }
}
