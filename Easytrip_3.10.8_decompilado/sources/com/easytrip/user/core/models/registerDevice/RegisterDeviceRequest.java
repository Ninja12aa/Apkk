package com.easytrip.user.core.models.registerDevice;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDeviceRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceRequest;", "", "identifier", "", "deviceType", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceType", "()Ljava/lang/String;", "getIdentifier", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RegisterDeviceRequest {

    @SerializedName(PaymentAnalyticsRequestFactory.FIELD_DEVICE_TYPE)
    private final String deviceType;
    private final String identifier;

    public static /* synthetic */ RegisterDeviceRequest copy$default(RegisterDeviceRequest registerDeviceRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerDeviceRequest.identifier;
        }
        if ((i & 2) != 0) {
            str2 = registerDeviceRequest.deviceType;
        }
        return registerDeviceRequest.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final RegisterDeviceRequest copy(String identifier, String deviceType) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        return new RegisterDeviceRequest(identifier, deviceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterDeviceRequest)) {
            return false;
        }
        RegisterDeviceRequest registerDeviceRequest = (RegisterDeviceRequest) other;
        return Intrinsics.areEqual(this.identifier, registerDeviceRequest.identifier) && Intrinsics.areEqual(this.deviceType, registerDeviceRequest.deviceType);
    }

    public int hashCode() {
        return (this.identifier.hashCode() * 31) + this.deviceType.hashCode();
    }

    public String toString() {
        return "RegisterDeviceRequest(identifier=" + this.identifier + ", deviceType=" + this.deviceType + ")";
    }

    public RegisterDeviceRequest(String identifier, String deviceType) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.identifier = identifier;
        this.deviceType = deviceType;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }
}
