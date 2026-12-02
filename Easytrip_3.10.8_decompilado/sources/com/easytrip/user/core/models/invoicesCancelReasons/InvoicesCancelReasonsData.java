package com.easytrip.user.core.models.invoicesCancelReasons;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvoicesCancelReasonsData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/core/models/invoicesCancelReasons/InvoicesCancelReasonsData;", "", "wrong", "", "improper", "unrecognized", "other", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImproper", "()Ljava/lang/String;", "getOther", "getUnrecognized", "getWrong", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class InvoicesCancelReasonsData {

    @SerializedName("Improper")
    private final String improper;

    @SerializedName("Other")
    private final String other;

    @SerializedName("Unrecognized")
    private final String unrecognized;

    @SerializedName("Wrong")
    private final String wrong;

    public static /* synthetic */ InvoicesCancelReasonsData copy$default(InvoicesCancelReasonsData invoicesCancelReasonsData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invoicesCancelReasonsData.wrong;
        }
        if ((i & 2) != 0) {
            str2 = invoicesCancelReasonsData.improper;
        }
        if ((i & 4) != 0) {
            str3 = invoicesCancelReasonsData.unrecognized;
        }
        if ((i & 8) != 0) {
            str4 = invoicesCancelReasonsData.other;
        }
        return invoicesCancelReasonsData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getWrong() {
        return this.wrong;
    }

    /* renamed from: component2, reason: from getter */
    public final String getImproper() {
        return this.improper;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUnrecognized() {
        return this.unrecognized;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOther() {
        return this.other;
    }

    public final InvoicesCancelReasonsData copy(String wrong, String improper, String unrecognized, String other) {
        Intrinsics.checkNotNullParameter(wrong, "wrong");
        Intrinsics.checkNotNullParameter(improper, "improper");
        Intrinsics.checkNotNullParameter(unrecognized, "unrecognized");
        Intrinsics.checkNotNullParameter(other, "other");
        return new InvoicesCancelReasonsData(wrong, improper, unrecognized, other);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicesCancelReasonsData)) {
            return false;
        }
        InvoicesCancelReasonsData invoicesCancelReasonsData = (InvoicesCancelReasonsData) other;
        return Intrinsics.areEqual(this.wrong, invoicesCancelReasonsData.wrong) && Intrinsics.areEqual(this.improper, invoicesCancelReasonsData.improper) && Intrinsics.areEqual(this.unrecognized, invoicesCancelReasonsData.unrecognized) && Intrinsics.areEqual(this.other, invoicesCancelReasonsData.other);
    }

    public int hashCode() {
        return (((((this.wrong.hashCode() * 31) + this.improper.hashCode()) * 31) + this.unrecognized.hashCode()) * 31) + this.other.hashCode();
    }

    public String toString() {
        return "InvoicesCancelReasonsData(wrong=" + this.wrong + ", improper=" + this.improper + ", unrecognized=" + this.unrecognized + ", other=" + this.other + ")";
    }

    public InvoicesCancelReasonsData(String wrong, String improper, String unrecognized, String other) {
        Intrinsics.checkNotNullParameter(wrong, "wrong");
        Intrinsics.checkNotNullParameter(improper, "improper");
        Intrinsics.checkNotNullParameter(unrecognized, "unrecognized");
        Intrinsics.checkNotNullParameter(other, "other");
        this.wrong = wrong;
        this.improper = improper;
        this.unrecognized = unrecognized;
        this.other = other;
    }

    public final String getWrong() {
        return this.wrong;
    }

    public final String getImproper() {
        return this.improper;
    }

    public final String getUnrecognized() {
        return this.unrecognized;
    }

    public final String getOther() {
        return this.other;
    }
}
