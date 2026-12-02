package com.easytrip.user.core.models.bill;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillRequest.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/bill/BillRequest;", "", "rfc", "", "operations", "", "(Ljava/lang/String;Ljava/util/List;)V", "getOperations", "()Ljava/util/List;", "getRfc", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillRequest {
    private final List<String> operations;
    private final String rfc;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillRequest copy$default(BillRequest billRequest, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = billRequest.rfc;
        }
        if ((i & 2) != 0) {
            list = billRequest.operations;
        }
        return billRequest.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRfc() {
        return this.rfc;
    }

    public final List<String> component2() {
        return this.operations;
    }

    public final BillRequest copy(String rfc, List<String> operations) {
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(operations, "operations");
        return new BillRequest(rfc, operations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillRequest)) {
            return false;
        }
        BillRequest billRequest = (BillRequest) other;
        return Intrinsics.areEqual(this.rfc, billRequest.rfc) && Intrinsics.areEqual(this.operations, billRequest.operations);
    }

    public int hashCode() {
        return (this.rfc.hashCode() * 31) + this.operations.hashCode();
    }

    public String toString() {
        return "BillRequest(rfc=" + this.rfc + ", operations=" + this.operations + ")";
    }

    public BillRequest(String rfc, List<String> operations) {
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.rfc = rfc;
        this.operations = operations;
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final List<String> getOperations() {
        return this.operations;
    }
}
