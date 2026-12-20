package p192m2;

import android.app.Application;
import android.content.SharedPreferences;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/emarsys/config/ConfigLoader;", "", "<init>", "()V", "loadConfigFromSharedPref", "Lcom/emarsys/config/EmarsysConfig$Builder;", "application", "Landroid/app/Application;", "sharedPreferenceSource", "", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    @NotNull
    public static k.a a(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter("emarsys_setup_cache", "sharedPreferenceSource");
        SharedPreferences sharedPreferences = application.getSharedPreferences("emarsys_setup_cache", 0);
        String string = sharedPreferences.getString("MOBILE_ENGAGE_APPLICATION_CODE", null);
        String string2 = sharedPreferences.getString("PREDICT_MERCHANT_ID", null);
        boolean z10 = sharedPreferences.getBoolean("ANDROID_DISABLE_AUTOMATIC_PUSH_TOKEN_SENDING", false);
        Set<String> stringSet = sharedPreferences.getStringSet("ANDROID_SHARED_PACKAGE_NAMES", new LinkedHashSet());
        String string3 = sharedPreferences.getString("ANDROID_SHARED_SECRET", null);
        boolean z11 = sharedPreferences.getBoolean("ANDROID_VERBOSE_CONSOLE_LOGGING_ENABLED", false);
        k.a aVar = new k.a();
        Intrinsics.checkNotNullParameter(application, "application");
        aVar.f33209a = application;
        aVar.f33210b = string;
        aVar.f33211c = string2;
        if (z10) {
            aVar.f33213e = false;
        }
        if (z11) {
            aVar.f33216h = true;
        }
        if (stringSet != null && !stringSet.isEmpty()) {
            List<String> sharedPackageNames = CollectionsKt.i0(stringSet);
            Intrinsics.checkNotNullParameter(sharedPackageNames, "sharedPackageNames");
            aVar.f33215g = sharedPackageNames;
        }
        if (string3 != null) {
            aVar.b(string3);
        }
        return aVar;
    }
}
