package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.GeneralCPDTO;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserValidateMember;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000e\u0012\b\b\u0002\u0010 \u001a\u00020\u0016¢\u0006\u0004\b!\u0010\"J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010H\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010P\u001a\u00020\u0016HÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0007HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010S\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u001dHÆ\u0003J\t\u0010U\u001a\u00020\u0016HÆ\u0003J\t\u0010V\u001a\u00020\u000eHÆ\u0003J\t\u0010W\u001a\u00020\u0016HÆ\u0003J\u0085\u0002\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u00162\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u0016HÆ\u0001J\u0013\u0010Y\u001a\u00020\u00162\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010[\u001a\u00020\u001dHÖ\u0001J\t\u0010\\\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00107\"\u0004\b@\u0010AR\u0011\u0010\u001f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010/R\u0011\u0010 \u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\bC\u00107¨\u0006]"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "", "loyaltyStatus", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "userGeneral", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "userAddresses", "", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "validateMember", "Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;", "favorites", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "successRevocery", "", "responseChat", "success", "successDeleteUser", "successChangePass", "successColorAdd", "errorScreen", "progressBar", "", "historyPoints", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "successRegisterLoyalty", "colony", "Lcom/grupopakar/zapateriaspakarapp/dto/GeneralCPDTO;", "countHistory", "", "noMoreResults", "basesPromo", "showBases", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;Ljava/util/List;Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/util/List;IZLjava/lang/String;Z)V", "getLoyaltyStatus", "()Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "getUserGeneral", "()Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "setUserGeneral", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;)V", "getUserAddresses", "()Ljava/util/List;", "getValidateMember", "()Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;", "getFavorites", "getSuccessRevocery", "()Ljava/lang/String;", "getResponseChat", "getSuccess", "getSuccessDeleteUser", "getSuccessChangePass", "getSuccessColorAdd", "getErrorScreen", "getProgressBar", "()Z", "getHistoryPoints", "getSuccessRegisterLoyalty", "getColony", "getCountHistory", "()I", "setCountHistory", "(I)V", "getNoMoreResults", "setNoMoreResults", "(Z)V", "getBasesPromo", "getShowBases", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "hashCode", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UserState {
    public static final int $stable = 8;
    private final String basesPromo;
    private final List<GeneralCPDTO> colony;
    private int countHistory;
    private final String errorScreen;
    private final List<ProductDTO> favorites;
    private final List<PointsHistoryDTO> historyPoints;
    private final LoyaltyStatus loyaltyStatus;
    private boolean noMoreResults;
    private final boolean progressBar;
    private final String responseChat;
    private final boolean showBases;
    private final String success;
    private final String successChangePass;
    private final String successColorAdd;
    private final String successDeleteUser;
    private final String successRegisterLoyalty;
    private final String successRevocery;
    private final List<UserAddressDTO> userAddresses;
    private UserGeneralDTO userGeneral;
    private final UserValidateMember validateMember;

    public UserState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, false, 1048575, null);
    }

    /* renamed from: component1, reason: from getter */
    public final LoyaltyStatus getLoyaltyStatus() {
        return this.loyaltyStatus;
    }

    /* renamed from: component10, reason: from getter */
    public final String getSuccessChangePass() {
        return this.successChangePass;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSuccessColorAdd() {
        return this.successColorAdd;
    }

    /* renamed from: component12, reason: from getter */
    public final String getErrorScreen() {
        return this.errorScreen;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final List<PointsHistoryDTO> component14() {
        return this.historyPoints;
    }

    /* renamed from: component15, reason: from getter */
    public final String getSuccessRegisterLoyalty() {
        return this.successRegisterLoyalty;
    }

    public final List<GeneralCPDTO> component16() {
        return this.colony;
    }

    /* renamed from: component17, reason: from getter */
    public final int getCountHistory() {
        return this.countHistory;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    /* renamed from: component19, reason: from getter */
    public final String getBasesPromo() {
        return this.basesPromo;
    }

    /* renamed from: component2, reason: from getter */
    public final UserGeneralDTO getUserGeneral() {
        return this.userGeneral;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getShowBases() {
        return this.showBases;
    }

    public final List<UserAddressDTO> component3() {
        return this.userAddresses;
    }

    /* renamed from: component4, reason: from getter */
    public final UserValidateMember getValidateMember() {
        return this.validateMember;
    }

    public final List<ProductDTO> component5() {
        return this.favorites;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSuccessRevocery() {
        return this.successRevocery;
    }

    /* renamed from: component7, reason: from getter */
    public final String getResponseChat() {
        return this.responseChat;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSuccess() {
        return this.success;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSuccessDeleteUser() {
        return this.successDeleteUser;
    }

    public final UserState copy(LoyaltyStatus loyaltyStatus, UserGeneralDTO userGeneral, List<UserAddressDTO> userAddresses, UserValidateMember validateMember, List<ProductDTO> favorites, String successRevocery, String responseChat, String success, String successDeleteUser, String successChangePass, String successColorAdd, String errorScreen, boolean progressBar, List<PointsHistoryDTO> historyPoints, String successRegisterLoyalty, List<GeneralCPDTO> colony, int countHistory, boolean noMoreResults, String basesPromo, boolean showBases) {
        Intrinsics.checkNotNullParameter(loyaltyStatus, "loyaltyStatus");
        Intrinsics.checkNotNullParameter(basesPromo, "basesPromo");
        return new UserState(loyaltyStatus, userGeneral, userAddresses, validateMember, favorites, successRevocery, responseChat, success, successDeleteUser, successChangePass, successColorAdd, errorScreen, progressBar, historyPoints, successRegisterLoyalty, colony, countHistory, noMoreResults, basesPromo, showBases);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserState)) {
            return false;
        }
        UserState userState = (UserState) other;
        return Intrinsics.areEqual(this.loyaltyStatus, userState.loyaltyStatus) && Intrinsics.areEqual(this.userGeneral, userState.userGeneral) && Intrinsics.areEqual(this.userAddresses, userState.userAddresses) && Intrinsics.areEqual(this.validateMember, userState.validateMember) && Intrinsics.areEqual(this.favorites, userState.favorites) && Intrinsics.areEqual(this.successRevocery, userState.successRevocery) && Intrinsics.areEqual(this.responseChat, userState.responseChat) && Intrinsics.areEqual(this.success, userState.success) && Intrinsics.areEqual(this.successDeleteUser, userState.successDeleteUser) && Intrinsics.areEqual(this.successChangePass, userState.successChangePass) && Intrinsics.areEqual(this.successColorAdd, userState.successColorAdd) && Intrinsics.areEqual(this.errorScreen, userState.errorScreen) && this.progressBar == userState.progressBar && Intrinsics.areEqual(this.historyPoints, userState.historyPoints) && Intrinsics.areEqual(this.successRegisterLoyalty, userState.successRegisterLoyalty) && Intrinsics.areEqual(this.colony, userState.colony) && this.countHistory == userState.countHistory && this.noMoreResults == userState.noMoreResults && Intrinsics.areEqual(this.basesPromo, userState.basesPromo) && this.showBases == userState.showBases;
    }

    public int hashCode() {
        int hashCode = this.loyaltyStatus.hashCode() * 31;
        UserGeneralDTO userGeneralDTO = this.userGeneral;
        int hashCode2 = (hashCode + (userGeneralDTO == null ? 0 : userGeneralDTO.hashCode())) * 31;
        List<UserAddressDTO> list = this.userAddresses;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        UserValidateMember userValidateMember = this.validateMember;
        int hashCode4 = (hashCode3 + (userValidateMember == null ? 0 : userValidateMember.hashCode())) * 31;
        List<ProductDTO> list2 = this.favorites;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.successRevocery;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.responseChat;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.success;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.successDeleteUser;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.successChangePass;
        int hashCode10 = (hashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.successColorAdd;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorScreen;
        int hashCode12 = (((hashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.progressBar)) * 31;
        List<PointsHistoryDTO> list3 = this.historyPoints;
        int hashCode13 = (hashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str8 = this.successRegisterLoyalty;
        int hashCode14 = (hashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<GeneralCPDTO> list4 = this.colony;
        return ((((((((hashCode14 + (list4 != null ? list4.hashCode() : 0)) * 31) + Integer.hashCode(this.countHistory)) * 31) + Boolean.hashCode(this.noMoreResults)) * 31) + this.basesPromo.hashCode()) * 31) + Boolean.hashCode(this.showBases);
    }

    public String toString() {
        return "UserState(loyaltyStatus=" + this.loyaltyStatus + ", userGeneral=" + this.userGeneral + ", userAddresses=" + this.userAddresses + ", validateMember=" + this.validateMember + ", favorites=" + this.favorites + ", successRevocery=" + this.successRevocery + ", responseChat=" + this.responseChat + ", success=" + this.success + ", successDeleteUser=" + this.successDeleteUser + ", successChangePass=" + this.successChangePass + ", successColorAdd=" + this.successColorAdd + ", errorScreen=" + this.errorScreen + ", progressBar=" + this.progressBar + ", historyPoints=" + this.historyPoints + ", successRegisterLoyalty=" + this.successRegisterLoyalty + ", colony=" + this.colony + ", countHistory=" + this.countHistory + ", noMoreResults=" + this.noMoreResults + ", basesPromo=" + this.basesPromo + ", showBases=" + this.showBases + ")";
    }

    public UserState(LoyaltyStatus loyaltyStatus, UserGeneralDTO userGeneralDTO, List<UserAddressDTO> list, UserValidateMember userValidateMember, List<ProductDTO> list2, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, List<PointsHistoryDTO> list3, String str8, List<GeneralCPDTO> list4, int i, boolean z2, String basesPromo, boolean z3) {
        Intrinsics.checkNotNullParameter(loyaltyStatus, "loyaltyStatus");
        Intrinsics.checkNotNullParameter(basesPromo, "basesPromo");
        this.loyaltyStatus = loyaltyStatus;
        this.userGeneral = userGeneralDTO;
        this.userAddresses = list;
        this.validateMember = userValidateMember;
        this.favorites = list2;
        this.successRevocery = str;
        this.responseChat = str2;
        this.success = str3;
        this.successDeleteUser = str4;
        this.successChangePass = str5;
        this.successColorAdd = str6;
        this.errorScreen = str7;
        this.progressBar = z;
        this.historyPoints = list3;
        this.successRegisterLoyalty = str8;
        this.colony = list4;
        this.countHistory = i;
        this.noMoreResults = z2;
        this.basesPromo = basesPromo;
        this.showBases = z3;
    }

    public /* synthetic */ UserState(LoyaltyStatus loyaltyStatus, UserGeneralDTO userGeneralDTO, List list, UserValidateMember userValidateMember, List list2, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, List list3, String str8, List list4, int i, boolean z2, String str9, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? LoyaltyStatus.Loading.INSTANCE : loyaltyStatus, (i2 & 2) != 0 ? null : userGeneralDTO, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : userValidateMember, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6, (i2 & 2048) != 0 ? null : str7, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? null : list3, (i2 & 16384) != 0 ? null : str8, (i2 & 32768) != 0 ? null : list4, (i2 & 65536) != 0 ? 1 : i, (i2 & 131072) != 0 ? false : z2, (i2 & 262144) != 0 ? "" : str9, (i2 & 524288) != 0 ? false : z3);
    }

    public final LoyaltyStatus getLoyaltyStatus() {
        return this.loyaltyStatus;
    }

    public final UserGeneralDTO getUserGeneral() {
        return this.userGeneral;
    }

    public final void setUserGeneral(UserGeneralDTO userGeneralDTO) {
        this.userGeneral = userGeneralDTO;
    }

    public final List<UserAddressDTO> getUserAddresses() {
        return this.userAddresses;
    }

    public final UserValidateMember getValidateMember() {
        return this.validateMember;
    }

    public final List<ProductDTO> getFavorites() {
        return this.favorites;
    }

    public final String getSuccessRevocery() {
        return this.successRevocery;
    }

    public final String getResponseChat() {
        return this.responseChat;
    }

    public final String getSuccess() {
        return this.success;
    }

    public final String getSuccessDeleteUser() {
        return this.successDeleteUser;
    }

    public final String getSuccessChangePass() {
        return this.successChangePass;
    }

    public final String getSuccessColorAdd() {
        return this.successColorAdd;
    }

    public final String getErrorScreen() {
        return this.errorScreen;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final List<PointsHistoryDTO> getHistoryPoints() {
        return this.historyPoints;
    }

    public final String getSuccessRegisterLoyalty() {
        return this.successRegisterLoyalty;
    }

    public final List<GeneralCPDTO> getColony() {
        return this.colony;
    }

    public final int getCountHistory() {
        return this.countHistory;
    }

    public final void setCountHistory(int i) {
        this.countHistory = i;
    }

    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    public final void setNoMoreResults(boolean z) {
        this.noMoreResults = z;
    }

    public final String getBasesPromo() {
        return this.basesPromo;
    }

    public final boolean getShowBases() {
        return this.showBases;
    }
}
