package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReferencesObject.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/ReferencesObject;", "", "supplier", "Lcom/easytrip/user/core/models/myroute/searchplace/SupplierObject;", "id", "", "(Lcom/easytrip/user/core/models/myroute/searchplace/SupplierObject;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSupplier", "()Lcom/easytrip/user/core/models/myroute/searchplace/SupplierObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ReferencesObject {

    @SerializedName("id")
    private final String id;

    @SerializedName("supplier")
    private final SupplierObject supplier;

    public static /* synthetic */ ReferencesObject copy$default(ReferencesObject referencesObject, SupplierObject supplierObject, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            supplierObject = referencesObject.supplier;
        }
        if ((i & 2) != 0) {
            str = referencesObject.id;
        }
        return referencesObject.copy(supplierObject, str);
    }

    /* renamed from: component1, reason: from getter */
    public final SupplierObject getSupplier() {
        return this.supplier;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final ReferencesObject copy(SupplierObject supplier, String id) {
        return new ReferencesObject(supplier, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferencesObject)) {
            return false;
        }
        ReferencesObject referencesObject = (ReferencesObject) other;
        return Intrinsics.areEqual(this.supplier, referencesObject.supplier) && Intrinsics.areEqual(this.id, referencesObject.id);
    }

    public int hashCode() {
        SupplierObject supplierObject = this.supplier;
        int hashCode = (supplierObject == null ? 0 : supplierObject.hashCode()) * 31;
        String str = this.id;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ReferencesObject(supplier=" + this.supplier + ", id=" + this.id + ")";
    }

    public ReferencesObject(SupplierObject supplierObject, String str) {
        this.supplier = supplierObject;
        this.id = str;
    }

    public final SupplierObject getSupplier() {
        return this.supplier;
    }

    public final String getId() {
        return this.id;
    }
}
