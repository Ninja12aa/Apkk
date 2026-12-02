package com.easytrip.user.core.models.billingInvoices;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountInvoice.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006#"}, d2 = {"Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "Ljava/io/Serializable;", "invoiceID", "", "invoiceTime", "", BaseSheetViewModel.SAVE_AMOUNT, "", "status", "fileName", "docType", "(JLjava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()D", "getDocType", "()Ljava/lang/String;", "getFileName", "getInvoiceID", "()J", "getInvoiceTime", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountInvoice implements Serializable {

    @SerializedName("Amount")
    private final double amount;

    @SerializedName("DocType")
    private final String docType;

    @SerializedName("FileName")
    private final String fileName;

    @SerializedName("InvoiceId")
    private final long invoiceID;

    @SerializedName("InvoiceTime")
    private final String invoiceTime;

    @SerializedName("Status")
    private final String status;

    /* renamed from: component1, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInvoiceTime() {
        return this.invoiceTime;
    }

    /* renamed from: component3, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDocType() {
        return this.docType;
    }

    public final AccountInvoice copy(long invoiceID, String invoiceTime, double amount, String status, String fileName, String docType) {
        Intrinsics.checkNotNullParameter(invoiceTime, "invoiceTime");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new AccountInvoice(invoiceID, invoiceTime, amount, status, fileName, docType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountInvoice)) {
            return false;
        }
        AccountInvoice accountInvoice = (AccountInvoice) other;
        return this.invoiceID == accountInvoice.invoiceID && Intrinsics.areEqual(this.invoiceTime, accountInvoice.invoiceTime) && Double.compare(this.amount, accountInvoice.amount) == 0 && Intrinsics.areEqual(this.status, accountInvoice.status) && Intrinsics.areEqual(this.fileName, accountInvoice.fileName) && Intrinsics.areEqual(this.docType, accountInvoice.docType);
    }

    public int hashCode() {
        int m = ((((Balance$$ExternalSyntheticBackport0.m(this.invoiceID) * 31) + this.invoiceTime.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.amount)) * 31;
        String str = this.status;
        int hashCode = (((m + (str == null ? 0 : str.hashCode())) * 31) + this.fileName.hashCode()) * 31;
        String str2 = this.docType;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AccountInvoice(invoiceID=" + this.invoiceID + ", invoiceTime=" + this.invoiceTime + ", amount=" + this.amount + ", status=" + this.status + ", fileName=" + this.fileName + ", docType=" + this.docType + ")";
    }

    public AccountInvoice(long j, String invoiceTime, double d, String str, String fileName, String str2) {
        Intrinsics.checkNotNullParameter(invoiceTime, "invoiceTime");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.invoiceID = j;
        this.invoiceTime = invoiceTime;
        this.amount = d;
        this.status = str;
        this.fileName = fileName;
        this.docType = str2;
    }

    public /* synthetic */ AccountInvoice(long j, String str, double d, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, d, (i & 8) != 0 ? null : str2, str3, (i & 32) != 0 ? null : str4);
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final String getInvoiceTime() {
        return this.invoiceTime;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getDocType() {
        return this.docType;
    }
}
