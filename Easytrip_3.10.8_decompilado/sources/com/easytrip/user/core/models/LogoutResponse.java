package com.easytrip.user.core.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogoutResponse.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/models/LogoutResponse;", "", "success", "", "data", "(ZLjava/lang/Boolean;)V", "getData", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSuccess", "()Z", "component1", "component2", "copy", "(ZLjava/lang/Boolean;)Lcom/easytrip/user/core/models/LogoutResponse;", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LogoutResponse {
    private final Boolean data;
    private final boolean success;

    public static /* synthetic */ LogoutResponse copy$default(LogoutResponse logoutResponse, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = logoutResponse.success;
        }
        if ((i & 2) != 0) {
            bool = logoutResponse.data;
        }
        return logoutResponse.copy(z, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getData() {
        return this.data;
    }

    public final LogoutResponse copy(boolean success, Boolean data) {
        return new LogoutResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogoutResponse)) {
            return false;
        }
        LogoutResponse logoutResponse = (LogoutResponse) other;
        return this.success == logoutResponse.success && Intrinsics.areEqual(this.data, logoutResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        Boolean bool = this.data;
        return m + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "LogoutResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public LogoutResponse(boolean z, Boolean bool) {
        this.success = z;
        this.data = bool;
    }

    public /* synthetic */ LogoutResponse(boolean z, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : bool);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final Boolean getData() {
        return this.data;
    }
}
