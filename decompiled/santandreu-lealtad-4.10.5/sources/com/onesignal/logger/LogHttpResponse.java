package com.onesignal.logger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ILogHttpSender.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/onesignal/logger/LogHttpResponse;", "", "success", "", "statusCode", "", "message", "", "(ZILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getStatusCode", "()I", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LogHttpResponse {
    private final String message;
    private final int statusCode;
    private final boolean success;

    public static /* synthetic */ LogHttpResponse copy$default(LogHttpResponse logHttpResponse, boolean z, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = logHttpResponse.success;
        }
        if ((i2 & 2) != 0) {
            i = logHttpResponse.statusCode;
        }
        if ((i2 & 4) != 0) {
            str = logHttpResponse.message;
        }
        return logHttpResponse.copy(z, i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final LogHttpResponse copy(boolean success, int statusCode, String message) {
        return new LogHttpResponse(success, statusCode, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogHttpResponse)) {
            return false;
        }
        LogHttpResponse logHttpResponse = (LogHttpResponse) other;
        return this.success == logHttpResponse.success && this.statusCode == logHttpResponse.statusCode && Intrinsics.areEqual(this.message, logHttpResponse.message);
    }

    public int hashCode() {
        int hashCode = ((Boolean.hashCode(this.success) * 31) + Integer.hashCode(this.statusCode)) * 31;
        String str = this.message;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LogHttpResponse(success=" + this.success + ", statusCode=" + this.statusCode + ", message=" + this.message + ')';
    }

    public LogHttpResponse(boolean z, int i, String str) {
        this.success = z;
        this.statusCode = i;
        this.message = str;
    }

    public /* synthetic */ LogHttpResponse(boolean z, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i, (i2 & 4) != 0 ? null : str);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getMessage() {
        return this.message;
    }
}
