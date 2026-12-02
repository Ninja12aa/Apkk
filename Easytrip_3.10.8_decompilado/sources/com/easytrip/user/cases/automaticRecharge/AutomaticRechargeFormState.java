package com.easytrip.user.cases.automaticRecharge;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutomaticRechargeFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003Jl\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeFormState;", "", "typeError", "", "periodError", "weekDay", "monthDayError", "minBalanceError", "cardIDError", "amountError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getAmountError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCardIDError", "()Z", "getMinBalanceError", "getMonthDayError", "getPeriodError", "getTypeError", "getWeekDay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AutomaticRechargeFormState {
    private final Integer amountError;
    private final Integer cardIDError;
    private final boolean isDataValid;
    private final Integer minBalanceError;
    private final Integer monthDayError;
    private final Integer periodError;
    private final Integer typeError;
    private final Integer weekDay;

    public AutomaticRechargeFormState() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getTypeError() {
        return this.typeError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPeriodError() {
        return this.periodError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getWeekDay() {
        return this.weekDay;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getMonthDayError() {
        return this.monthDayError;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getMinBalanceError() {
        return this.minBalanceError;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getCardIDError() {
        return this.cardIDError;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getAmountError() {
        return this.amountError;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final AutomaticRechargeFormState copy(Integer typeError, Integer periodError, Integer weekDay, Integer monthDayError, Integer minBalanceError, Integer cardIDError, Integer amountError, boolean isDataValid) {
        return new AutomaticRechargeFormState(typeError, periodError, weekDay, monthDayError, minBalanceError, cardIDError, amountError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticRechargeFormState)) {
            return false;
        }
        AutomaticRechargeFormState automaticRechargeFormState = (AutomaticRechargeFormState) other;
        return Intrinsics.areEqual(this.typeError, automaticRechargeFormState.typeError) && Intrinsics.areEqual(this.periodError, automaticRechargeFormState.periodError) && Intrinsics.areEqual(this.weekDay, automaticRechargeFormState.weekDay) && Intrinsics.areEqual(this.monthDayError, automaticRechargeFormState.monthDayError) && Intrinsics.areEqual(this.minBalanceError, automaticRechargeFormState.minBalanceError) && Intrinsics.areEqual(this.cardIDError, automaticRechargeFormState.cardIDError) && Intrinsics.areEqual(this.amountError, automaticRechargeFormState.amountError) && this.isDataValid == automaticRechargeFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.typeError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.periodError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.weekDay;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.monthDayError;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.minBalanceError;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.cardIDError;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.amountError;
        return ((hashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "AutomaticRechargeFormState(typeError=" + this.typeError + ", periodError=" + this.periodError + ", weekDay=" + this.weekDay + ", monthDayError=" + this.monthDayError + ", minBalanceError=" + this.minBalanceError + ", cardIDError=" + this.cardIDError + ", amountError=" + this.amountError + ", isDataValid=" + this.isDataValid + ")";
    }

    public AutomaticRechargeFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z) {
        this.typeError = num;
        this.periodError = num2;
        this.weekDay = num3;
        this.monthDayError = num4;
        this.minBalanceError = num5;
        this.cardIDError = num6;
        this.amountError = num7;
        this.isDataValid = z;
    }

    public /* synthetic */ AutomaticRechargeFormState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) == 0 ? num7 : null, (i & 128) != 0 ? false : z);
    }

    public final Integer getTypeError() {
        return this.typeError;
    }

    public final Integer getPeriodError() {
        return this.periodError;
    }

    public final Integer getWeekDay() {
        return this.weekDay;
    }

    public final Integer getMonthDayError() {
        return this.monthDayError;
    }

    public final Integer getMinBalanceError() {
        return this.minBalanceError;
    }

    public final Integer getCardIDError() {
        return this.cardIDError;
    }

    public final Integer getAmountError() {
        return this.amountError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
