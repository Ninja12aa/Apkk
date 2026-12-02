package com.easytrip.user.core.models;

import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeleteCardResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/core/models/DeleteCardResponse;", "", "success", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "", "message", "data", "Lcom/easytrip/user/core/models/DeleteCardData;", "status", "(ZLjava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/DeleteCardData;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/easytrip/user/core/models/DeleteCardData;", "getMessage", "getStatus", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeleteCardResponse {
    private final String code;
    private final DeleteCardData data;
    private final String message;
    private final String status;
    private final boolean success;

    public static /* synthetic */ DeleteCardResponse copy$default(DeleteCardResponse deleteCardResponse, boolean z, String str, String str2, DeleteCardData deleteCardData, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deleteCardResponse.success;
        }
        if ((i & 2) != 0) {
            str = deleteCardResponse.code;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = deleteCardResponse.message;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            deleteCardData = deleteCardResponse.data;
        }
        DeleteCardData deleteCardData2 = deleteCardData;
        if ((i & 16) != 0) {
            str3 = deleteCardResponse.status;
        }
        return deleteCardResponse.copy(z, str4, str5, deleteCardData2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component4, reason: from getter */
    public final DeleteCardData getData() {
        return this.data;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final DeleteCardResponse copy(boolean success, String code, String message, DeleteCardData data, String status) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        return new DeleteCardResponse(success, code, message, data, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteCardResponse)) {
            return false;
        }
        DeleteCardResponse deleteCardResponse = (DeleteCardResponse) other;
        return this.success == deleteCardResponse.success && Intrinsics.areEqual(this.code, deleteCardResponse.code) && Intrinsics.areEqual(this.message, deleteCardResponse.message) && Intrinsics.areEqual(this.data, deleteCardResponse.data) && Intrinsics.areEqual(this.status, deleteCardResponse.status);
    }

    public int hashCode() {
        return (((((((Balance$$ExternalSyntheticBackport0.m(this.success) * 31) + this.code.hashCode()) * 31) + this.message.hashCode()) * 31) + this.data.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "DeleteCardResponse(success=" + this.success + ", code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", status=" + this.status + ")";
    }

    public DeleteCardResponse(boolean z, String code, String message, DeleteCardData data, String status) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(status, "status");
        this.success = z;
        this.code = code;
        this.message = message;
        this.data = data;
        this.status = status;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final DeleteCardData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }
}
