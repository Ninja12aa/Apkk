package com.easytrip.user.core.models.rechargeStatus;

import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormattedRechargeStatus.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/core/models/rechargeStatus/FormattedRechargeStatus;", "Ljava/io/Serializable;", "minBalance", "", BaseSheetViewModel.SAVE_AMOUNT, "(Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getMinBalance", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FormattedRechargeStatus implements Serializable {

    @SerializedName("Amount")
    private final String amount;

    @SerializedName("MinBalance")
    private final String minBalance;

    /* JADX WARN: Multi-variable type inference failed */
    public FormattedRechargeStatus() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FormattedRechargeStatus copy$default(FormattedRechargeStatus formattedRechargeStatus, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formattedRechargeStatus.minBalance;
        }
        if ((i & 2) != 0) {
            str2 = formattedRechargeStatus.amount;
        }
        return formattedRechargeStatus.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMinBalance() {
        return this.minBalance;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public final FormattedRechargeStatus copy(String minBalance, String amount) {
        return new FormattedRechargeStatus(minBalance, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormattedRechargeStatus)) {
            return false;
        }
        FormattedRechargeStatus formattedRechargeStatus = (FormattedRechargeStatus) other;
        return Intrinsics.areEqual(this.minBalance, formattedRechargeStatus.minBalance) && Intrinsics.areEqual(this.amount, formattedRechargeStatus.amount);
    }

    public int hashCode() {
        String str = this.minBalance;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.amount;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FormattedRechargeStatus(minBalance=" + this.minBalance + ", amount=" + this.amount + ")";
    }

    public FormattedRechargeStatus(String str, String str2) {
        this.minBalance = str;
        this.amount = str2;
    }

    public /* synthetic */ FormattedRechargeStatus(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getMinBalance() {
        return this.minBalance;
    }

    public final String getAmount() {
        return this.amount;
    }
}
