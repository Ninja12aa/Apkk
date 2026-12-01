package com.grupopakar.zapateriaspakarapp.utils;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;

/* compiled from: Navigation.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/NavigationEventHandler;", "", "<init>", "()V", "navigateTo", "", "getNavigateTo", "()Ljava/lang/String;", "setNavigateTo", "(Ljava/lang/String;)V", ImagesContract.URL, "getUrl", "setUrl", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NavigationEventHandler {
    private static String navigateTo;
    private static String url;
    public static final NavigationEventHandler INSTANCE = new NavigationEventHandler();
    public static final int $stable = 8;

    private NavigationEventHandler() {
    }

    public final String getNavigateTo() {
        return navigateTo;
    }

    public final void setNavigateTo(String str) {
        navigateTo = str;
    }

    public final String getUrl() {
        return url;
    }

    public final void setUrl(String str) {
        url = str;
    }
}
