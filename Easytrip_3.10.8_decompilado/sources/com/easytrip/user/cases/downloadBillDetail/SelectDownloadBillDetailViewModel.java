package com.easytrip.user.cases.downloadBillDetail;

import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectDownloadBillDetailViewModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/cases/downloadBillDetail/SelectDownloadBillDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "billID", "", "selectedDoc2Download", "", "getBillID", "getSelectedDoc2Download", "getUrlDownloadPDF", "getUrlDownloadXML", "setBillID", "", "value", "setSelectedDoc2Download", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SelectDownloadBillDetailViewModel extends ViewModel {
    private String billID = "";
    private int selectedDoc2Download;

    public final String getBillID() {
        return this.billID;
    }

    public final void setBillID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.billID = value;
    }

    public final int getSelectedDoc2Download() {
        return this.selectedDoc2Download;
    }

    public final void setSelectedDoc2Download(int value) {
        this.selectedDoc2Download = value;
    }

    public final String getUrlDownloadXML() {
        return "https://easytrip.com.mx/api/v1/billing/invoices/" + this.billID + "/xml";
    }

    public final String getUrlDownloadPDF() {
        return "https://easytrip.com.mx/api/v1/billing/invoices/" + this.billID + "/pdf";
    }
}
