package com.grupopakar.zapateriaspakarapp.utils;

import kotlin.Metadata;

/* compiled from: TokeniOS.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/TokenObject;", "", "<init>", "()V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TokenObject {
    public static final TokenObject INSTANCE = new TokenObject();
    private static String token = "";
    public static final int $stable = 8;

    private TokenObject() {
    }

    public final String getToken() {
        return token;
    }

    public final void setToken(String str) {
        token = str;
    }
}
