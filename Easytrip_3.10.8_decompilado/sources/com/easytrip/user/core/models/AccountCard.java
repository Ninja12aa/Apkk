package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountCard.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/easytrip/user/core/models/AccountCard;", "Ljava/io/Serializable;", "cardID", "", "cardType", "cardExpirationDate", "cardLast4Digit", "cardAddress", "remoteStatus", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getCardAddress", "()Ljava/lang/String;", "getCardExpirationDate", "getCardID", "getCardLast4Digit", "getCardType", "getRemoteStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountCard implements Serializable {

    @SerializedName("CardAddress")
    private final String cardAddress;

    @SerializedName("CardExpirationDate")
    private final String cardExpirationDate;

    @SerializedName("CardId")
    private final String cardID;

    @SerializedName("CardLast4Digit")
    private final String cardLast4Digit;

    @SerializedName("CardType")
    private final String cardType;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    public static /* synthetic */ AccountCard copy$default(AccountCard accountCard, String str, String str2, String str3, String str4, String str5, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = accountCard.cardID;
        }
        if ((i & 2) != 0) {
            str2 = accountCard.cardType;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = accountCard.cardExpirationDate;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = accountCard.cardLast4Digit;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = accountCard.cardAddress;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            obj = accountCard.remoteStatus;
        }
        return accountCard.copy(str, str6, str7, str8, str9, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCardExpirationDate() {
        return this.cardExpirationDate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCardLast4Digit() {
        return this.cardLast4Digit;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCardAddress() {
        return this.cardAddress;
    }

    /* renamed from: component6, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final AccountCard copy(String cardID, String cardType, String cardExpirationDate, String cardLast4Digit, String cardAddress, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardExpirationDate, "cardExpirationDate");
        Intrinsics.checkNotNullParameter(cardLast4Digit, "cardLast4Digit");
        Intrinsics.checkNotNullParameter(cardAddress, "cardAddress");
        return new AccountCard(cardID, cardType, cardExpirationDate, cardLast4Digit, cardAddress, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountCard)) {
            return false;
        }
        AccountCard accountCard = (AccountCard) other;
        return Intrinsics.areEqual(this.cardID, accountCard.cardID) && Intrinsics.areEqual(this.cardType, accountCard.cardType) && Intrinsics.areEqual(this.cardExpirationDate, accountCard.cardExpirationDate) && Intrinsics.areEqual(this.cardLast4Digit, accountCard.cardLast4Digit) && Intrinsics.areEqual(this.cardAddress, accountCard.cardAddress) && Intrinsics.areEqual(this.remoteStatus, accountCard.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((((((((this.cardID.hashCode() * 31) + this.cardType.hashCode()) * 31) + this.cardExpirationDate.hashCode()) * 31) + this.cardLast4Digit.hashCode()) * 31) + this.cardAddress.hashCode()) * 31;
        Object obj = this.remoteStatus;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "AccountCard(cardID=" + this.cardID + ", cardType=" + this.cardType + ", cardExpirationDate=" + this.cardExpirationDate + ", cardLast4Digit=" + this.cardLast4Digit + ", cardAddress=" + this.cardAddress + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AccountCard(String cardID, String cardType, String cardExpirationDate, String cardLast4Digit, String cardAddress, Object obj) {
        Intrinsics.checkNotNullParameter(cardID, "cardID");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardExpirationDate, "cardExpirationDate");
        Intrinsics.checkNotNullParameter(cardLast4Digit, "cardLast4Digit");
        Intrinsics.checkNotNullParameter(cardAddress, "cardAddress");
        this.cardID = cardID;
        this.cardType = cardType;
        this.cardExpirationDate = cardExpirationDate;
        this.cardLast4Digit = cardLast4Digit;
        this.cardAddress = cardAddress;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AccountCard(String str, String str2, String str3, String str4, String str5, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : obj);
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCardExpirationDate() {
        return this.cardExpirationDate;
    }

    public final String getCardLast4Digit() {
        return this.cardLast4Digit;
    }

    public final String getCardAddress() {
        return this.cardAddress;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
