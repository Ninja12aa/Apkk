package com.onesignal.features;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IFeatureFlagsHttp.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/onesignal/features/FeatureFlagsHttpResponse;", "", "statusCode", "", "body", "", "(ILjava/lang/String;)V", "getBody", "()Ljava/lang/String;", "isClientError", "", "()Z", "isSuccess", "getStatusCode", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FeatureFlagsHttpResponse {
    private final String body;
    private final int statusCode;

    public static /* synthetic */ FeatureFlagsHttpResponse copy$default(FeatureFlagsHttpResponse featureFlagsHttpResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = featureFlagsHttpResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = featureFlagsHttpResponse.body;
        }
        return featureFlagsHttpResponse.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final FeatureFlagsHttpResponse copy(int statusCode, String body) {
        return new FeatureFlagsHttpResponse(statusCode, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlagsHttpResponse)) {
            return false;
        }
        FeatureFlagsHttpResponse featureFlagsHttpResponse = (FeatureFlagsHttpResponse) other;
        return this.statusCode == featureFlagsHttpResponse.statusCode && Intrinsics.areEqual(this.body, featureFlagsHttpResponse.body);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.statusCode) * 31;
        String str = this.body;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeatureFlagsHttpResponse(statusCode=" + this.statusCode + ", body=" + this.body + ')';
    }

    public FeatureFlagsHttpResponse(int i, String str) {
        this.statusCode = i;
        this.body = str;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getBody() {
        return this.body;
    }

    public final boolean isSuccess() {
        int i = this.statusCode;
        return i == 200 || i == 201 || i == 202 || i == 304;
    }

    public final boolean isClientError() {
        return IFeatureFlagsHttpKt.isHttpClientErrorStatus(this.statusCode);
    }
}
