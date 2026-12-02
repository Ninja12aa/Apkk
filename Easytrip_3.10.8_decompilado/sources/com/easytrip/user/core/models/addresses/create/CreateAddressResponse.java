package com.easytrip.user.core.models.addresses.create;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateAddressResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/addresses/create/CreateAddressResponse;", "", "success", "", "data", "Lcom/easytrip/user/core/models/addresses/create/CreateAddressData;", "(ZLcom/easytrip/user/core/models/addresses/create/CreateAddressData;)V", "getData", "()Lcom/easytrip/user/core/models/addresses/create/CreateAddressData;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateAddressResponse {
    private final CreateAddressData data;
    private final boolean success;

    public static /* synthetic */ CreateAddressResponse copy$default(CreateAddressResponse createAddressResponse, boolean z, CreateAddressData createAddressData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = createAddressResponse.success;
        }
        if ((i & 2) != 0) {
            createAddressData = createAddressResponse.data;
        }
        return createAddressResponse.copy(z, createAddressData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final CreateAddressData getData() {
        return this.data;
    }

    public final CreateAddressResponse copy(boolean success, CreateAddressData data) {
        return new CreateAddressResponse(success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateAddressResponse)) {
            return false;
        }
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) other;
        return this.success == createAddressResponse.success && Intrinsics.areEqual(this.data, createAddressResponse.data);
    }

    public int hashCode() {
        int m = Balance$$ExternalSyntheticBackport0.m(this.success) * 31;
        CreateAddressData createAddressData = this.data;
        return m + (createAddressData == null ? 0 : createAddressData.hashCode());
    }

    public String toString() {
        return "CreateAddressResponse(success=" + this.success + ", data=" + this.data + ")";
    }

    public CreateAddressResponse(boolean z, CreateAddressData createAddressData) {
        this.success = z;
        this.data = createAddressData;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final CreateAddressData getData() {
        return this.data;
    }
}
