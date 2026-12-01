package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.google.firebase.messaging.Constants;
import com.grupopakar.zapateriaspakarapp.dto.UserDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003Jw\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0013\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u0006."}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoginState;", "", "sesion", "Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;", "userRegister", "successRegister", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "warning", "progressBar", "", "dd", "mm", "aaaa", "showDatePicker", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSesion", "()Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;", "getUserRegister", "getSuccessRegister", "()Ljava/lang/String;", "getError", "getWarning", "getProgressBar", "()Z", "getDd", "getMm", "getAaaa", "getShowDatePicker", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LoginState {
    public static final int $stable = 8;
    private final String aaaa;
    private final String dd;
    private final String error;
    private final String mm;
    private final boolean progressBar;
    private final UserDTO sesion;
    private final boolean showDatePicker;
    private final String successRegister;
    private final UserDTO userRegister;
    private final String warning;

    public LoginState() {
        this(null, null, null, null, null, false, null, null, null, false, 1023, null);
    }

    /* renamed from: component1, reason: from getter */
    public final UserDTO getSesion() {
        return this.sesion;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getShowDatePicker() {
        return this.showDatePicker;
    }

    /* renamed from: component2, reason: from getter */
    public final UserDTO getUserRegister() {
        return this.userRegister;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSuccessRegister() {
        return this.successRegister;
    }

    /* renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: component5, reason: from getter */
    public final String getWarning() {
        return this.warning;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDd() {
        return this.dd;
    }

    /* renamed from: component8, reason: from getter */
    public final String getMm() {
        return this.mm;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAaaa() {
        return this.aaaa;
    }

    public final LoginState copy(UserDTO sesion, UserDTO userRegister, String successRegister, String error, String warning, boolean progressBar, String dd, String mm, String aaaa, boolean showDatePicker) {
        Intrinsics.checkNotNullParameter(dd, "dd");
        Intrinsics.checkNotNullParameter(mm, "mm");
        Intrinsics.checkNotNullParameter(aaaa, "aaaa");
        return new LoginState(sesion, userRegister, successRegister, error, warning, progressBar, dd, mm, aaaa, showDatePicker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginState)) {
            return false;
        }
        LoginState loginState = (LoginState) other;
        return Intrinsics.areEqual(this.sesion, loginState.sesion) && Intrinsics.areEqual(this.userRegister, loginState.userRegister) && Intrinsics.areEqual(this.successRegister, loginState.successRegister) && Intrinsics.areEqual(this.error, loginState.error) && Intrinsics.areEqual(this.warning, loginState.warning) && this.progressBar == loginState.progressBar && Intrinsics.areEqual(this.dd, loginState.dd) && Intrinsics.areEqual(this.mm, loginState.mm) && Intrinsics.areEqual(this.aaaa, loginState.aaaa) && this.showDatePicker == loginState.showDatePicker;
    }

    public int hashCode() {
        UserDTO userDTO = this.sesion;
        int hashCode = (userDTO == null ? 0 : userDTO.hashCode()) * 31;
        UserDTO userDTO2 = this.userRegister;
        int hashCode2 = (hashCode + (userDTO2 == null ? 0 : userDTO2.hashCode())) * 31;
        String str = this.successRegister;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.error;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.warning;
        return ((((((((((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.progressBar)) * 31) + this.dd.hashCode()) * 31) + this.mm.hashCode()) * 31) + this.aaaa.hashCode()) * 31) + Boolean.hashCode(this.showDatePicker);
    }

    public String toString() {
        return "LoginState(sesion=" + this.sesion + ", userRegister=" + this.userRegister + ", successRegister=" + this.successRegister + ", error=" + this.error + ", warning=" + this.warning + ", progressBar=" + this.progressBar + ", dd=" + this.dd + ", mm=" + this.mm + ", aaaa=" + this.aaaa + ", showDatePicker=" + this.showDatePicker + ")";
    }

    public LoginState(UserDTO userDTO, UserDTO userDTO2, String str, String str2, String str3, boolean z, String dd, String mm, String aaaa, boolean z2) {
        Intrinsics.checkNotNullParameter(dd, "dd");
        Intrinsics.checkNotNullParameter(mm, "mm");
        Intrinsics.checkNotNullParameter(aaaa, "aaaa");
        this.sesion = userDTO;
        this.userRegister = userDTO2;
        this.successRegister = str;
        this.error = str2;
        this.warning = str3;
        this.progressBar = z;
        this.dd = dd;
        this.mm = mm;
        this.aaaa = aaaa;
        this.showDatePicker = z2;
    }

    public final UserDTO getSesion() {
        return this.sesion;
    }

    public final UserDTO getUserRegister() {
        return this.userRegister;
    }

    public final String getSuccessRegister() {
        return this.successRegister;
    }

    public final String getError() {
        return this.error;
    }

    public final String getWarning() {
        return this.warning;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public /* synthetic */ LoginState(UserDTO userDTO, UserDTO userDTO2, String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : userDTO, (i & 2) != 0 ? null : userDTO2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) == 0 ? str3 : null, (i & 32) != 0 ? false : z, (i & 64) != 0 ? "dd" : str4, (i & 128) != 0 ? "mm" : str5, (i & 256) != 0 ? "aaaa" : str6, (i & 512) == 0 ? z2 : false);
    }

    public final String getDd() {
        return this.dd;
    }

    public final String getMm() {
        return this.mm;
    }

    public final String getAaaa() {
        return this.aaaa;
    }

    public final boolean getShowDatePicker() {
        return this.showDatePicker;
    }
}
