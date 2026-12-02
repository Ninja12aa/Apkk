package com.easytrip.user.core.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagDetailResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/core/models/TagDetailResponse;", "", "success", "", "message", "", "data", "Lcom/easytrip/user/core/models/TagDetailData;", "(ZLjava/lang/String;Lcom/easytrip/user/core/models/TagDetailData;)V", "getData", "()Lcom/easytrip/user/core/models/TagDetailData;", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TagDetailResponse {
    private final TagDetailData data;
    private final String message;
    private final boolean success;

    public static /* synthetic */ TagDetailResponse copy$default(TagDetailResponse tagDetailResponse, boolean z, String str, TagDetailData tagDetailData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = tagDetailResponse.success;
        }
        if ((i & 2) != 0) {
            str = tagDetailResponse.message;
        }
        if ((i & 4) != 0) {
            tagDetailData = tagDetailResponse.data;
        }
        return tagDetailResponse.copy(z, str, tagDetailData);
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
    public final TagDetailData getData() {
        return this.data;
    }

    public final TagDetailResponse copy(boolean success, String message, TagDetailData data) {
        return new TagDetailResponse(success, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagDetailResponse)) {
            return false;
        }
        TagDetailResponse tagDetailResponse = (TagDetailResponse) other;
        return this.success == tagDetailResponse.success && Intrinsics.areEqual(this.message, tagDetailResponse.message) && Intrinsics.areEqual(this.data, tagDetailResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        String str = this.message;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        TagDetailData tagDetailData = this.data;
        return hashCode + (tagDetailData != null ? tagDetailData.hashCode() : 0);
    }

    public String toString() {
        return "TagDetailResponse(success=" + this.success + ", message=" + this.message + ", data=" + this.data + ")";
    }

    public TagDetailResponse(boolean z, String str, TagDetailData tagDetailData) {
        this.success = z;
        this.message = str;
        this.data = tagDetailData;
    }

    public /* synthetic */ TagDetailResponse(boolean z, String str, TagDetailData tagDetailData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : tagDetailData);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final TagDetailData getData() {
        return this.data;
    }
}
