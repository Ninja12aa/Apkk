package com.easytrip.user.core.models.loginsocialfacebook;

import androidx.autofill.HintConstants;
import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import com.facebook.appevents.AppEventsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Profile.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\bX\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010$\u001a\u00020\u0005¢\u0006\u0002\u0010%J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0012HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\tHÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\tHÆ\u0003J\t\u0010c\u001a\u00020\tHÆ\u0003J\t\u0010d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010f\u001a\u00020\u0005HÆ\u0003JÓ\u0002\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010$\u001a\u00020\u0005HÆ\u0001J\u0013\u0010h\u001a\u00020\t2\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020kHÖ\u0001J\t\u0010l\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0016\u0010\u001d\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0018\u0010!\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0018\u0010 \u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0016\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0016\u0010\u001e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0016\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0016\u0010\u0014\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010<R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010<R\u0016\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010*R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0018\u0010#\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u0016\u0010\u0017\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010*R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010*R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010*R\u0016\u0010$\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010*R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010*¨\u0006m"}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/Profile;", "", "id", "", "dataEmail", "", "bosID", "bosStatus", "isIndividual", "", "isConfigured", "initTag", "profilePhotoPath", "emailVerifiedAt", "termsAcceptedAt", "createdAt", "updatedAt", "registerData", "Lcom/easytrip/user/core/models/loginsocialfacebook/RegisterData;", "getAccountDataStatus", "individual", "email", "phone", "status", "docType", "docNumber", "avatar", "forename", "surname", "birthDate", HintConstants.AUTOFILL_HINT_GENDER, "designation", "contact", "businessType", "billingAddress", "remoteStatus", "token", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/loginsocialfacebook/RegisterData;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/Object;", "getBillingAddress", "getBirthDate", "()Ljava/lang/String;", "getBosID", "getBosStatus", "getBusinessType", "getContact", "getCreatedAt", "getDataEmail", "getDesignation", "getDocNumber", "getDocType", "getEmail", "getEmailVerifiedAt", "getForename", "getGender", "getGetAccountDataStatus", "getId", "()J", "getIndividual", "()Z", "getInitTag", "getPhone", "getProfilePhotoPath", "getRegisterData", "()Lcom/easytrip/user/core/models/loginsocialfacebook/RegisterData;", "getRemoteStatus", "getStatus", "getSurname", "getTermsAcceptedAt", "getToken", "getUpdatedAt", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Profile {

    @SerializedName("Avatar")
    private final Object avatar;

    @SerializedName("BillingAddress")
    private final Object billingAddress;

    @SerializedName("BirthDate")
    private final String birthDate;

    @SerializedName("bos_id")
    private final String bosID;

    @SerializedName("bos_status")
    private final String bosStatus;

    @SerializedName("BusinessType")
    private final Object businessType;

    @SerializedName(AppEventsConstants.EVENT_NAME_CONTACT)
    private final Object contact;

    @SerializedName("created_at")
    private final String createdAt;

    @SerializedName("email")
    private final String dataEmail;

    @SerializedName("Designation")
    private final String designation;

    @SerializedName("DocNumber")
    private final Object docNumber;

    @SerializedName("DocType")
    private final String docType;

    @SerializedName("Email")
    private final String email;

    @SerializedName("email_verified_at")
    private final String emailVerifiedAt;

    @SerializedName("Forename")
    private final String forename;

    @SerializedName("Gender")
    private final String gender;

    @SerializedName("GetAccountDataStatus")
    private final String getAccountDataStatus;

    @SerializedName("id")
    private final long id;

    @SerializedName("Individual")
    private final boolean individual;

    @SerializedName("init_tag")
    private final String initTag;

    @SerializedName("is_configured")
    private final boolean isConfigured;

    @SerializedName("is_individual")
    private final boolean isIndividual;

    @SerializedName("Phone")
    private final String phone;

    @SerializedName("profile_photo_path")
    private final Object profilePhotoPath;

    @SerializedName("register_data")
    private final RegisterData registerData;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("Status")
    private final String status;

    @SerializedName("Surname")
    private final String surname;

    @SerializedName("terms_accepted_at")
    private final String termsAcceptedAt;

    @SerializedName("token")
    private final String token;

    @SerializedName("updated_at")
    private final String updatedAt;

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTermsAcceptedAt() {
        return this.termsAcceptedAt;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component12, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component13, reason: from getter */
    public final RegisterData getRegisterData() {
        return this.registerData;
    }

    /* renamed from: component14, reason: from getter */
    public final String getGetAccountDataStatus() {
        return this.getAccountDataStatus;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getIndividual() {
        return this.individual;
    }

    /* renamed from: component16, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component17, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* renamed from: component18, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component19, reason: from getter */
    public final String getDocType() {
        return this.docType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDataEmail() {
        return this.dataEmail;
    }

    /* renamed from: component20, reason: from getter */
    public final Object getDocNumber() {
        return this.docNumber;
    }

    /* renamed from: component21, reason: from getter */
    public final Object getAvatar() {
        return this.avatar;
    }

    /* renamed from: component22, reason: from getter */
    public final String getForename() {
        return this.forename;
    }

    /* renamed from: component23, reason: from getter */
    public final String getSurname() {
        return this.surname;
    }

    /* renamed from: component24, reason: from getter */
    public final String getBirthDate() {
        return this.birthDate;
    }

    /* renamed from: component25, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component26, reason: from getter */
    public final String getDesignation() {
        return this.designation;
    }

    /* renamed from: component27, reason: from getter */
    public final Object getContact() {
        return this.contact;
    }

    /* renamed from: component28, reason: from getter */
    public final Object getBusinessType() {
        return this.businessType;
    }

    /* renamed from: component29, reason: from getter */
    public final Object getBillingAddress() {
        return this.billingAddress;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBosID() {
        return this.bosID;
    }

    /* renamed from: component30, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component31, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBosStatus() {
        return this.bosStatus;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsConfigured() {
        return this.isConfigured;
    }

    /* renamed from: component7, reason: from getter */
    public final String getInitTag() {
        return this.initTag;
    }

    /* renamed from: component8, reason: from getter */
    public final Object getProfilePhotoPath() {
        return this.profilePhotoPath;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEmailVerifiedAt() {
        return this.emailVerifiedAt;
    }

    public final Profile copy(long id, String dataEmail, String bosID, String bosStatus, boolean isIndividual, boolean isConfigured, String initTag, Object profilePhotoPath, String emailVerifiedAt, String termsAcceptedAt, String createdAt, String updatedAt, RegisterData registerData, String getAccountDataStatus, boolean individual, String email, String phone, String status, String docType, Object docNumber, Object avatar, String forename, String surname, String birthDate, String gender, String designation, Object contact, Object businessType, Object billingAddress, Object remoteStatus, String token) {
        Intrinsics.checkNotNullParameter(dataEmail, "dataEmail");
        Intrinsics.checkNotNullParameter(bosID, "bosID");
        Intrinsics.checkNotNullParameter(bosStatus, "bosStatus");
        Intrinsics.checkNotNullParameter(initTag, "initTag");
        Intrinsics.checkNotNullParameter(emailVerifiedAt, "emailVerifiedAt");
        Intrinsics.checkNotNullParameter(termsAcceptedAt, "termsAcceptedAt");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(registerData, "registerData");
        Intrinsics.checkNotNullParameter(getAccountDataStatus, "getAccountDataStatus");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(docType, "docType");
        Intrinsics.checkNotNullParameter(birthDate, "birthDate");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(token, "token");
        return new Profile(id, dataEmail, bosID, bosStatus, isIndividual, isConfigured, initTag, profilePhotoPath, emailVerifiedAt, termsAcceptedAt, createdAt, updatedAt, registerData, getAccountDataStatus, individual, email, phone, status, docType, docNumber, avatar, forename, surname, birthDate, gender, designation, contact, businessType, billingAddress, remoteStatus, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) other;
        return this.id == profile.id && Intrinsics.areEqual(this.dataEmail, profile.dataEmail) && Intrinsics.areEqual(this.bosID, profile.bosID) && Intrinsics.areEqual(this.bosStatus, profile.bosStatus) && this.isIndividual == profile.isIndividual && this.isConfigured == profile.isConfigured && Intrinsics.areEqual(this.initTag, profile.initTag) && Intrinsics.areEqual(this.profilePhotoPath, profile.profilePhotoPath) && Intrinsics.areEqual(this.emailVerifiedAt, profile.emailVerifiedAt) && Intrinsics.areEqual(this.termsAcceptedAt, profile.termsAcceptedAt) && Intrinsics.areEqual(this.createdAt, profile.createdAt) && Intrinsics.areEqual(this.updatedAt, profile.updatedAt) && Intrinsics.areEqual(this.registerData, profile.registerData) && Intrinsics.areEqual(this.getAccountDataStatus, profile.getAccountDataStatus) && this.individual == profile.individual && Intrinsics.areEqual(this.email, profile.email) && Intrinsics.areEqual(this.phone, profile.phone) && Intrinsics.areEqual(this.status, profile.status) && Intrinsics.areEqual(this.docType, profile.docType) && Intrinsics.areEqual(this.docNumber, profile.docNumber) && Intrinsics.areEqual(this.avatar, profile.avatar) && Intrinsics.areEqual(this.forename, profile.forename) && Intrinsics.areEqual(this.surname, profile.surname) && Intrinsics.areEqual(this.birthDate, profile.birthDate) && Intrinsics.areEqual(this.gender, profile.gender) && Intrinsics.areEqual(this.designation, profile.designation) && Intrinsics.areEqual(this.contact, profile.contact) && Intrinsics.areEqual(this.businessType, profile.businessType) && Intrinsics.areEqual(this.billingAddress, profile.billingAddress) && Intrinsics.areEqual(this.remoteStatus, profile.remoteStatus) && Intrinsics.areEqual(this.token, profile.token);
    }

    public int hashCode() {
        int m = ((((((((((((Balance$$ExternalSyntheticBackport0.m(this.id) * 31) + this.dataEmail.hashCode()) * 31) + this.bosID.hashCode()) * 31) + this.bosStatus.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isIndividual)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isConfigured)) * 31) + this.initTag.hashCode()) * 31;
        Object obj = this.profilePhotoPath;
        int hashCode = (((((((((((((((((((((((m + (obj == null ? 0 : obj.hashCode())) * 31) + this.emailVerifiedAt.hashCode()) * 31) + this.termsAcceptedAt.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + this.registerData.hashCode()) * 31) + this.getAccountDataStatus.hashCode()) * 31) + Balance$$ExternalSyntheticBackport0.m(this.individual)) * 31) + this.email.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.status.hashCode()) * 31) + this.docType.hashCode()) * 31;
        Object obj2 = this.docNumber;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.avatar;
        int hashCode3 = (hashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str = this.forename;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.surname;
        int hashCode5 = (((((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.birthDate.hashCode()) * 31) + this.gender.hashCode()) * 31;
        String str3 = this.designation;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj4 = this.contact;
        int hashCode7 = (hashCode6 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.businessType;
        int hashCode8 = (hashCode7 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.billingAddress;
        int hashCode9 = (hashCode8 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
        Object obj7 = this.remoteStatus;
        return ((hashCode9 + (obj7 != null ? obj7.hashCode() : 0)) * 31) + this.token.hashCode();
    }

    public String toString() {
        return "Profile(id=" + this.id + ", dataEmail=" + this.dataEmail + ", bosID=" + this.bosID + ", bosStatus=" + this.bosStatus + ", isIndividual=" + this.isIndividual + ", isConfigured=" + this.isConfigured + ", initTag=" + this.initTag + ", profilePhotoPath=" + this.profilePhotoPath + ", emailVerifiedAt=" + this.emailVerifiedAt + ", termsAcceptedAt=" + this.termsAcceptedAt + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", registerData=" + this.registerData + ", getAccountDataStatus=" + this.getAccountDataStatus + ", individual=" + this.individual + ", email=" + this.email + ", phone=" + this.phone + ", status=" + this.status + ", docType=" + this.docType + ", docNumber=" + this.docNumber + ", avatar=" + this.avatar + ", forename=" + this.forename + ", surname=" + this.surname + ", birthDate=" + this.birthDate + ", gender=" + this.gender + ", designation=" + this.designation + ", contact=" + this.contact + ", businessType=" + this.businessType + ", billingAddress=" + this.billingAddress + ", remoteStatus=" + this.remoteStatus + ", token=" + this.token + ")";
    }

    public Profile(long j, String dataEmail, String bosID, String bosStatus, boolean z, boolean z2, String initTag, Object obj, String emailVerifiedAt, String termsAcceptedAt, String createdAt, String updatedAt, RegisterData registerData, String getAccountDataStatus, boolean z3, String email, String phone, String status, String docType, Object obj2, Object obj3, String str, String str2, String birthDate, String gender, String str3, Object obj4, Object obj5, Object obj6, Object obj7, String token) {
        Intrinsics.checkNotNullParameter(dataEmail, "dataEmail");
        Intrinsics.checkNotNullParameter(bosID, "bosID");
        Intrinsics.checkNotNullParameter(bosStatus, "bosStatus");
        Intrinsics.checkNotNullParameter(initTag, "initTag");
        Intrinsics.checkNotNullParameter(emailVerifiedAt, "emailVerifiedAt");
        Intrinsics.checkNotNullParameter(termsAcceptedAt, "termsAcceptedAt");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(registerData, "registerData");
        Intrinsics.checkNotNullParameter(getAccountDataStatus, "getAccountDataStatus");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(docType, "docType");
        Intrinsics.checkNotNullParameter(birthDate, "birthDate");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(token, "token");
        this.id = j;
        this.dataEmail = dataEmail;
        this.bosID = bosID;
        this.bosStatus = bosStatus;
        this.isIndividual = z;
        this.isConfigured = z2;
        this.initTag = initTag;
        this.profilePhotoPath = obj;
        this.emailVerifiedAt = emailVerifiedAt;
        this.termsAcceptedAt = termsAcceptedAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.registerData = registerData;
        this.getAccountDataStatus = getAccountDataStatus;
        this.individual = z3;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.docType = docType;
        this.docNumber = obj2;
        this.avatar = obj3;
        this.forename = str;
        this.surname = str2;
        this.birthDate = birthDate;
        this.gender = gender;
        this.designation = str3;
        this.contact = obj4;
        this.businessType = obj5;
        this.billingAddress = obj6;
        this.remoteStatus = obj7;
        this.token = token;
    }

    public /* synthetic */ Profile(long j, String str, String str2, String str3, boolean z, boolean z2, String str4, Object obj, String str5, String str6, String str7, String str8, RegisterData registerData, String str9, boolean z3, String str10, String str11, String str12, String str13, Object obj2, Object obj3, String str14, String str15, String str16, String str17, String str18, Object obj4, Object obj5, Object obj6, Object obj7, String str19, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, z, z2, str4, (i & 128) != 0 ? null : obj, str5, str6, str7, str8, registerData, str9, z3, str10, str11, str12, str13, (524288 & i) != 0 ? null : obj2, (1048576 & i) != 0 ? null : obj3, (2097152 & i) != 0 ? null : str14, (4194304 & i) != 0 ? null : str15, str16, str17, (33554432 & i) != 0 ? null : str18, (67108864 & i) != 0 ? null : obj4, (134217728 & i) != 0 ? null : obj5, (268435456 & i) != 0 ? null : obj6, (i & 536870912) != 0 ? null : obj7, str19);
    }

    public final long getId() {
        return this.id;
    }

    public final String getDataEmail() {
        return this.dataEmail;
    }

    public final String getBosID() {
        return this.bosID;
    }

    public final String getBosStatus() {
        return this.bosStatus;
    }

    public final boolean isIndividual() {
        return this.isIndividual;
    }

    public final boolean isConfigured() {
        return this.isConfigured;
    }

    public final String getInitTag() {
        return this.initTag;
    }

    public final Object getProfilePhotoPath() {
        return this.profilePhotoPath;
    }

    public final String getEmailVerifiedAt() {
        return this.emailVerifiedAt;
    }

    public final String getTermsAcceptedAt() {
        return this.termsAcceptedAt;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final RegisterData getRegisterData() {
        return this.registerData;
    }

    public final String getGetAccountDataStatus() {
        return this.getAccountDataStatus;
    }

    public final boolean getIndividual() {
        return this.individual;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getDocType() {
        return this.docType;
    }

    public final Object getDocNumber() {
        return this.docNumber;
    }

    public final Object getAvatar() {
        return this.avatar;
    }

    public final String getForename() {
        return this.forename;
    }

    public final String getSurname() {
        return this.surname;
    }

    public final String getBirthDate() {
        return this.birthDate;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getDesignation() {
        return this.designation;
    }

    public final Object getContact() {
        return this.contact;
    }

    public final Object getBusinessType() {
        return this.businessType;
    }

    public final Object getBillingAddress() {
        return this.billingAddress;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final String getToken() {
        return this.token;
    }
}
