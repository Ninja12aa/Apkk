package com.grupopakar.zapateriaspakarapp.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jt\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u0005R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u001e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u001e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u001e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\b¨\u0006&"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/models/UserModel;", "", "<init>", "()V", "value", "", "token", "getToken", "()Ljava/lang/String;", "idUser", "getIdUser", "userName", "getUserName", "userEmail", "getUserEmail", "", "idAddress", "getIdAddress", "()I", "colorFav", "getColorFav", "nameInitial", "getNameInitial", "idCF", "getIdCF", "cp", "getCp", "urlWB", "getUrlWB", "idOrigin", "getIdOrigin", "setUser", "", "idUsuario", "nombreUsuario", "correoUsuario", "idDireccion", "inicial", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserModel {
    private static int idAddress;
    public static final UserModel INSTANCE = new UserModel();
    private static String token = "";
    private static String idUser = "";
    private static String userName = "";
    private static String userEmail = "";
    private static String colorFav = "";
    private static String nameInitial = "";
    private static String idCF = "";
    private static String cp = "";
    private static String urlWB = "";
    private static String idOrigin = "";
    public static final int $stable = 8;

    private UserModel() {
    }

    public final String getToken() {
        return token;
    }

    public final String getIdUser() {
        return idUser;
    }

    public final String getUserName() {
        return userName;
    }

    public final String getUserEmail() {
        return userEmail;
    }

    public final int getIdAddress() {
        return idAddress;
    }

    public final String getColorFav() {
        return colorFav;
    }

    public final String getNameInitial() {
        return nameInitial;
    }

    public final String getIdCF() {
        return idCF;
    }

    public final String getCp() {
        return cp;
    }

    public final String getUrlWB() {
        return urlWB;
    }

    public final String getIdOrigin() {
        return idOrigin;
    }

    public static /* synthetic */ void setUser$default(UserModel userModel, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        if ((i2 & 16) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            str5 = "";
        }
        if ((i2 & 64) != 0) {
            str6 = "";
        }
        if ((i2 & 128) != 0) {
            str7 = "";
        }
        if ((i2 & 256) != 0) {
            str8 = "";
        }
        if ((i2 & 512) != 0) {
            str9 = "";
        }
        if ((i2 & 1024) != 0) {
            str10 = "";
        }
        userModel.setUser(str, str2, str3, str4, i, str5, str6, str7, str8, str9, str10);
    }

    public final void setUser(String token2, String idUsuario, String nombreUsuario, String correoUsuario, int idDireccion, String colorFav2, String inicial, String idCF2, String cp2, String urlWB2, String idOrigin2) {
        Intrinsics.checkNotNullParameter(token2, "token");
        Intrinsics.checkNotNullParameter(idUsuario, "idUsuario");
        Intrinsics.checkNotNullParameter(nombreUsuario, "nombreUsuario");
        Intrinsics.checkNotNullParameter(correoUsuario, "correoUsuario");
        Intrinsics.checkNotNullParameter(colorFav2, "colorFav");
        Intrinsics.checkNotNullParameter(inicial, "inicial");
        Intrinsics.checkNotNullParameter(idCF2, "idCF");
        Intrinsics.checkNotNullParameter(cp2, "cp");
        Intrinsics.checkNotNullParameter(urlWB2, "urlWB");
        Intrinsics.checkNotNullParameter(idOrigin2, "idOrigin");
        token = token2;
        idUser = idUsuario;
        userName = nombreUsuario;
        userEmail = correoUsuario;
        idAddress = idDireccion;
        colorFav = colorFav2;
        nameInitial = inicial;
        idCF = idCF2;
        cp = cp2;
        urlWB = urlWB2;
        idOrigin = idOrigin2;
    }
}
