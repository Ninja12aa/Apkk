package T9;

import android.content.Context;
import com.huawei.hms.android.SystemUtils;
import com.onesignal.common.AndroidUtils;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggerPlatformProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    @NotNull
    public static final o a(@NotNull Function0 featureManagerProvider, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        String strB = b(context);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        AndroidUtils.f25600a.getClass();
        String strA = AndroidUtils.a(context);
        if (strA == null) {
            strA = SystemUtils.UNKNOWN;
        }
        return new o(new p(strB, packageName, strA, context, null, 16, null), featureManagerProvider);
    }

    @NotNull
    public static final String b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String path = new File(new File(new File(context.getCacheDir(), "onesignal"), "otel"), "crashes").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
}
