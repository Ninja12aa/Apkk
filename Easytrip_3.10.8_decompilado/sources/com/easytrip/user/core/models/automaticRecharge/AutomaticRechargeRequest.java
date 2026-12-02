package com.easytrip.user.core.models.automaticRecharge;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutomaticRechargeRequest.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, d2 = {"Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "Ljava/io/Serializable;", "type", "", TypedValues.CycleType.S_WAVE_PERIOD, "weekDay", "monthDay", "minBalance", "cardID", BaseSheetViewModel.SAVE_AMOUNT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getCardID", "getMinBalance", "getMonthDay", "getPeriod", "getType", "getWeekDay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AutomaticRechargeRequest implements Serializable {
    private final String amount;

    @SerializedName("card_id")
    private final String cardID;

    @SerializedName("min_balance")
    private final String minBalance;

    @SerializedName("month_day")
    private final String monthDay;
    private final String period;
    private final String type;

    @SerializedName("week_day")
    private final String weekDay;

    public static /* synthetic */ AutomaticRechargeRequest copy$default(AutomaticRechargeRequest automaticRechargeRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = automaticRechargeRequest.type;
        }
        if ((i & 2) != 0) {
            str2 = automaticRechargeRequest.period;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = automaticRechargeRequest.weekDay;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = automaticRechargeRequest.monthDay;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = automaticRechargeRequest.minBalance;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = automaticRechargeRequest.cardID;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = automaticRechargeRequest.amount;
        }
        return automaticRechargeRequest.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPeriod() {
        return this.period;
    }

    /* renamed from: component3, reason: from getter */
    public final String getWeekDay() {
        return this.weekDay;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMonthDay() {
        return this.monthDay;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMinBalance() {
        return this.minBalance;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public final AutomaticRechargeRequest copy(String type, String period, String weekDay, String monthDay, String minBalance, String cardID, String amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new AutomaticRechargeRequest(type, period, weekDay, monthDay, minBalance, cardID, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticRechargeRequest)) {
            return false;
        }
        AutomaticRechargeRequest automaticRechargeRequest = (AutomaticRechargeRequest) other;
        return Intrinsics.areEqual(this.type, automaticRechargeRequest.type) && Intrinsics.areEqual(this.period, automaticRechargeRequest.period) && Intrinsics.areEqual(this.weekDay, automaticRechargeRequest.weekDay) && Intrinsics.areEqual(this.monthDay, automaticRechargeRequest.monthDay) && Intrinsics.areEqual(this.minBalance, automaticRechargeRequest.minBalance) && Intrinsics.areEqual(this.cardID, automaticRechargeRequest.cardID) && Intrinsics.areEqual(this.amount, automaticRechargeRequest.amount);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.period;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.weekDay;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monthDay;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.minBalance;
        return ((((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.cardID.hashCode()) * 31) + this.amount.hashCode();
    }

    public String toString() {
        return "AutomaticRechargeRequest(type=" + this.type + ", period=" + this.period + ", weekDay=" + this.weekDay + ", monthDay=" + this.monthDay + ", minBalance=" + this.minBalance + ", cardID=" + this.cardID + ", amount=" + this.amount + ")";
    }

    public AutomaticRechargeRequest(String type, String str, String str2, String str3, String str4, String cardID, String amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.type = type;
        this.period = str;
        this.weekDay = str2;
        this.monthDay = str3;
        this.minBalance = str4;
        this.cardID = cardID;
        this.amount = amount;
    }

    public /* synthetic */ AutomaticRechargeRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, str6, str7);
    }

    public final String getType() {
        return this.type;
    }

    public final String getPeriod() {
        return this.period;
    }

    public final String getWeekDay() {
        return this.weekDay;
    }

    public final String getMonthDay() {
        return this.monthDay;
    }

    public final String getMinBalance() {
        return this.minBalance;
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final String getAmount() {
        return this.amount;
    }
}
