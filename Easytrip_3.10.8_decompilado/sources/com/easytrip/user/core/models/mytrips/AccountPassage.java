package com.easytrip.user.core.models.mytrips;

import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountPassage.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0093\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u00108\u001a\u00020\u000bHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u0006:"}, d2 = {"Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "Ljava/io/Serializable;", "passageId", "", "passageTime", "tollCompany", "plaza", "via", "tagPan", "finalClass", BaseSheetViewModel.SAVE_AMOUNT, "", "tagItem", "Lcom/easytrip/user/core/models/mytrips/TagItemObject;", "finalClassDesc", "freshdeskTicketId", "remoteStatus", "", "formatted", "Lcom/easytrip/user/core/models/mytrips/FormatedData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/easytrip/user/core/models/mytrips/TagItemObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/easytrip/user/core/models/mytrips/FormatedData;)V", "getAmount", "()I", "getFinalClass", "()Ljava/lang/String;", "getFinalClassDesc", "getFormatted", "()Lcom/easytrip/user/core/models/mytrips/FormatedData;", "getFreshdeskTicketId", "getPassageId", "getPassageTime", "getPlaza", "getRemoteStatus", "()Ljava/lang/Object;", "getTagItem", "()Lcom/easytrip/user/core/models/mytrips/TagItemObject;", "getTagPan", "getTollCompany", "getVia", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountPassage implements Serializable {

    @SerializedName("Amount")
    private final int amount;

    @SerializedName("FinalClass")
    private final String finalClass;

    @SerializedName("FinalClassDesc")
    private final String finalClassDesc;

    @SerializedName("formatted")
    private final FormatedData formatted;

    @SerializedName("FreshdeskTicketId")
    private final String freshdeskTicketId;

    @SerializedName("PassageId")
    private final String passageId;

    @SerializedName("PassageTime")
    private final String passageTime;

    @SerializedName("Plaza")
    private final String plaza;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("TagItem")
    private final TagItemObject tagItem;

    @SerializedName("TagPan")
    private final String tagPan;

    @SerializedName("TollCompany")
    private final String tollCompany;

    @SerializedName(HttpHeaders.VIA)
    private final String via;

    /* renamed from: component1, reason: from getter */
    public final String getPassageId() {
        return this.passageId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getFinalClassDesc() {
        return this.finalClassDesc;
    }

    /* renamed from: component11, reason: from getter */
    public final String getFreshdeskTicketId() {
        return this.freshdeskTicketId;
    }

    /* renamed from: component12, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    /* renamed from: component13, reason: from getter */
    public final FormatedData getFormatted() {
        return this.formatted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassageTime() {
        return this.passageTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTollCompany() {
        return this.tollCompany;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPlaza() {
        return this.plaza;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVia() {
        return this.via;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTagPan() {
        return this.tagPan;
    }

    /* renamed from: component7, reason: from getter */
    public final String getFinalClass() {
        return this.finalClass;
    }

    /* renamed from: component8, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* renamed from: component9, reason: from getter */
    public final TagItemObject getTagItem() {
        return this.tagItem;
    }

    public final AccountPassage copy(String passageId, String passageTime, String tollCompany, String plaza, String via, String tagPan, String finalClass, int amount, TagItemObject tagItem, String finalClassDesc, String freshdeskTicketId, Object remoteStatus, FormatedData formatted) {
        Intrinsics.checkNotNullParameter(passageId, "passageId");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(finalClass, "finalClass");
        Intrinsics.checkNotNullParameter(finalClassDesc, "finalClassDesc");
        return new AccountPassage(passageId, passageTime, tollCompany, plaza, via, tagPan, finalClass, amount, tagItem, finalClassDesc, freshdeskTicketId, remoteStatus, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountPassage)) {
            return false;
        }
        AccountPassage accountPassage = (AccountPassage) other;
        return Intrinsics.areEqual(this.passageId, accountPassage.passageId) && Intrinsics.areEqual(this.passageTime, accountPassage.passageTime) && Intrinsics.areEqual(this.tollCompany, accountPassage.tollCompany) && Intrinsics.areEqual(this.plaza, accountPassage.plaza) && Intrinsics.areEqual(this.via, accountPassage.via) && Intrinsics.areEqual(this.tagPan, accountPassage.tagPan) && Intrinsics.areEqual(this.finalClass, accountPassage.finalClass) && this.amount == accountPassage.amount && Intrinsics.areEqual(this.tagItem, accountPassage.tagItem) && Intrinsics.areEqual(this.finalClassDesc, accountPassage.finalClassDesc) && Intrinsics.areEqual(this.freshdeskTicketId, accountPassage.freshdeskTicketId) && Intrinsics.areEqual(this.remoteStatus, accountPassage.remoteStatus) && Intrinsics.areEqual(this.formatted, accountPassage.formatted);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.passageId.hashCode() * 31) + this.passageTime.hashCode()) * 31) + this.tollCompany.hashCode()) * 31) + this.plaza.hashCode()) * 31) + this.via.hashCode()) * 31) + this.tagPan.hashCode()) * 31) + this.finalClass.hashCode()) * 31) + this.amount) * 31;
        TagItemObject tagItemObject = this.tagItem;
        int hashCode2 = (((hashCode + (tagItemObject == null ? 0 : tagItemObject.hashCode())) * 31) + this.finalClassDesc.hashCode()) * 31;
        String str = this.freshdeskTicketId;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.remoteStatus;
        int hashCode4 = (hashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        FormatedData formatedData = this.formatted;
        return hashCode4 + (formatedData != null ? formatedData.hashCode() : 0);
    }

    public String toString() {
        return "AccountPassage(passageId=" + this.passageId + ", passageTime=" + this.passageTime + ", tollCompany=" + this.tollCompany + ", plaza=" + this.plaza + ", via=" + this.via + ", tagPan=" + this.tagPan + ", finalClass=" + this.finalClass + ", amount=" + this.amount + ", tagItem=" + this.tagItem + ", finalClassDesc=" + this.finalClassDesc + ", freshdeskTicketId=" + this.freshdeskTicketId + ", remoteStatus=" + this.remoteStatus + ", formatted=" + this.formatted + ")";
    }

    public AccountPassage(String passageId, String passageTime, String tollCompany, String plaza, String via, String tagPan, String finalClass, int i, TagItemObject tagItemObject, String finalClassDesc, String str, Object obj, FormatedData formatedData) {
        Intrinsics.checkNotNullParameter(passageId, "passageId");
        Intrinsics.checkNotNullParameter(passageTime, "passageTime");
        Intrinsics.checkNotNullParameter(tollCompany, "tollCompany");
        Intrinsics.checkNotNullParameter(plaza, "plaza");
        Intrinsics.checkNotNullParameter(via, "via");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Intrinsics.checkNotNullParameter(finalClass, "finalClass");
        Intrinsics.checkNotNullParameter(finalClassDesc, "finalClassDesc");
        this.passageId = passageId;
        this.passageTime = passageTime;
        this.tollCompany = tollCompany;
        this.plaza = plaza;
        this.via = via;
        this.tagPan = tagPan;
        this.finalClass = finalClass;
        this.amount = i;
        this.tagItem = tagItemObject;
        this.finalClassDesc = finalClassDesc;
        this.freshdeskTicketId = str;
        this.remoteStatus = obj;
        this.formatted = formatedData;
    }

    public /* synthetic */ AccountPassage(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, TagItemObject tagItemObject, String str8, String str9, Object obj, FormatedData formatedData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, i, (i2 & 256) != 0 ? null : tagItemObject, str8, (i2 & 1024) != 0 ? null : str9, (i2 & 2048) != 0 ? null : obj, formatedData);
    }

    public final String getPassageId() {
        return this.passageId;
    }

    public final String getPassageTime() {
        return this.passageTime;
    }

    public final String getTollCompany() {
        return this.tollCompany;
    }

    public final String getPlaza() {
        return this.plaza;
    }

    public final String getVia() {
        return this.via;
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final String getFinalClass() {
        return this.finalClass;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final TagItemObject getTagItem() {
        return this.tagItem;
    }

    public final String getFinalClassDesc() {
        return this.finalClassDesc;
    }

    public final String getFreshdeskTicketId() {
        return this.freshdeskTicketId;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final FormatedData getFormatted() {
        return this.formatted;
    }
}
