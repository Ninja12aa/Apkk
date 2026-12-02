package com.easytrip.user.cases.personalAccountUpdate;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalAccountUpdateFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\bHÆ\u0003JH\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateFormState;", "", "firstNameError", "", "lastNameError", "phoneError", "birthdayError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getBirthdayError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFirstNameError", "()Z", "getLastNameError", "getPhoneError", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PersonalAccountUpdateFormState {
    private final Integer birthdayError;
    private final Integer firstNameError;
    private final boolean isDataValid;
    private final Integer lastNameError;
    private final Integer phoneError;

    public PersonalAccountUpdateFormState() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ PersonalAccountUpdateFormState copy$default(PersonalAccountUpdateFormState personalAccountUpdateFormState, Integer num, Integer num2, Integer num3, Integer num4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = personalAccountUpdateFormState.firstNameError;
        }
        if ((i & 2) != 0) {
            num2 = personalAccountUpdateFormState.lastNameError;
        }
        Integer num5 = num2;
        if ((i & 4) != 0) {
            num3 = personalAccountUpdateFormState.phoneError;
        }
        Integer num6 = num3;
        if ((i & 8) != 0) {
            num4 = personalAccountUpdateFormState.birthdayError;
        }
        Integer num7 = num4;
        if ((i & 16) != 0) {
            z = personalAccountUpdateFormState.isDataValid;
        }
        return personalAccountUpdateFormState.copy(num, num5, num6, num7, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getFirstNameError() {
        return this.firstNameError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getLastNameError() {
        return this.lastNameError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getPhoneError() {
        return this.phoneError;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getBirthdayError() {
        return this.birthdayError;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final PersonalAccountUpdateFormState copy(Integer firstNameError, Integer lastNameError, Integer phoneError, Integer birthdayError, boolean isDataValid) {
        return new PersonalAccountUpdateFormState(firstNameError, lastNameError, phoneError, birthdayError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalAccountUpdateFormState)) {
            return false;
        }
        PersonalAccountUpdateFormState personalAccountUpdateFormState = (PersonalAccountUpdateFormState) other;
        return Intrinsics.areEqual(this.firstNameError, personalAccountUpdateFormState.firstNameError) && Intrinsics.areEqual(this.lastNameError, personalAccountUpdateFormState.lastNameError) && Intrinsics.areEqual(this.phoneError, personalAccountUpdateFormState.phoneError) && Intrinsics.areEqual(this.birthdayError, personalAccountUpdateFormState.birthdayError) && this.isDataValid == personalAccountUpdateFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.firstNameError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.lastNameError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.phoneError;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.birthdayError;
        return ((hashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "PersonalAccountUpdateFormState(firstNameError=" + this.firstNameError + ", lastNameError=" + this.lastNameError + ", phoneError=" + this.phoneError + ", birthdayError=" + this.birthdayError + ", isDataValid=" + this.isDataValid + ")";
    }

    public PersonalAccountUpdateFormState(Integer num, Integer num2, Integer num3, Integer num4, boolean z) {
        this.firstNameError = num;
        this.lastNameError = num2;
        this.phoneError = num3;
        this.birthdayError = num4;
        this.isDataValid = z;
    }

    public /* synthetic */ PersonalAccountUpdateFormState(Integer num, Integer num2, Integer num3, Integer num4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) == 0 ? num4 : null, (i & 16) != 0 ? false : z);
    }

    public final Integer getFirstNameError() {
        return this.firstNameError;
    }

    public final Integer getLastNameError() {
        return this.lastNameError;
    }

    public final Integer getPhoneError() {
        return this.phoneError;
    }

    public final Integer getBirthdayError() {
        return this.birthdayError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
