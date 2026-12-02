package com.easytrip.user.core.models;

import androidx.autofill.HintConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalAccountUpdateRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/PersonalAccountUpdateRequest;", "", "firstName", "", "lastName", "phone", HintConstants.AUTOFILL_HINT_GENDER, "birthday", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBirthday", "()Ljava/lang/String;", "getFirstName", "getGender", "getLastName", "getPhone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PersonalAccountUpdateRequest {
    private final String birthday;

    @SerializedName("first_name")
    private final String firstName;
    private final String gender;

    @SerializedName("last_name")
    private final String lastName;
    private final String phone;

    public static /* synthetic */ PersonalAccountUpdateRequest copy$default(PersonalAccountUpdateRequest personalAccountUpdateRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalAccountUpdateRequest.firstName;
        }
        if ((i & 2) != 0) {
            str2 = personalAccountUpdateRequest.lastName;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = personalAccountUpdateRequest.phone;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = personalAccountUpdateRequest.gender;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = personalAccountUpdateRequest.birthday;
        }
        return personalAccountUpdateRequest.copy(str, str6, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component4, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    public final PersonalAccountUpdateRequest copy(String firstName, String lastName, String phone, String gender, String birthday) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        return new PersonalAccountUpdateRequest(firstName, lastName, phone, gender, birthday);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalAccountUpdateRequest)) {
            return false;
        }
        PersonalAccountUpdateRequest personalAccountUpdateRequest = (PersonalAccountUpdateRequest) other;
        return Intrinsics.areEqual(this.firstName, personalAccountUpdateRequest.firstName) && Intrinsics.areEqual(this.lastName, personalAccountUpdateRequest.lastName) && Intrinsics.areEqual(this.phone, personalAccountUpdateRequest.phone) && Intrinsics.areEqual(this.gender, personalAccountUpdateRequest.gender) && Intrinsics.areEqual(this.birthday, personalAccountUpdateRequest.birthday);
    }

    public int hashCode() {
        int hashCode = ((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.phone.hashCode()) * 31;
        String str = this.gender;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.birthday.hashCode();
    }

    public String toString() {
        return "PersonalAccountUpdateRequest(firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ", gender=" + this.gender + ", birthday=" + this.birthday + ")";
    }

    public PersonalAccountUpdateRequest(String firstName, String lastName, String phone, String str, String birthday) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.gender = str;
        this.birthday = birthday;
    }

    public /* synthetic */ PersonalAccountUpdateRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, str5);
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getBirthday() {
        return this.birthday;
    }
}
