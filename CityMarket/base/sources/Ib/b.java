package Ib;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppIdResolution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final a a(@Nullable String str, @NotNull p311t9.a configModel, @NotNull J9.a preferencesService) {
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        Intrinsics.checkNotNullParameter(preferencesService, "preferencesService");
        String str2 = (str == null || p041c9.f.c(str, "initialize: appId")) ? null : str;
        boolean z10 = true;
        if (str2 != null) {
            configModel.getClass();
            Intrinsics.checkNotNullParameter("appId", Constants.NAME);
            if (configModel.data.containsKey("appId") && Intrinsics.a(configModel.getAppId(), str2)) {
                z10 = false;
            }
            return new a(str2, z10, false);
        }
        configModel.getClass();
        Intrinsics.checkNotNullParameter("appId", Constants.NAME);
        if (configModel.data.containsKey("appId")) {
            return new a(configModel.getAppId(), false, false);
        }
        String strB = preferencesService.b("OneSignal", "GT_APP_ID", null);
        if (strB != null) {
            return new a(strB, true, false);
        }
        return str != null ? new a(str, true, false) : new a(null, false, true);
    }
}
