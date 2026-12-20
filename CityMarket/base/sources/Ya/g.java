package Ya;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OSNotificationOpenAppSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LYa/g;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f10118a = new g();

    private g() {
    }

    public static boolean a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AndroidUtils.f25600a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleC = AndroidUtils.c(context);
        return !"DISABLE".equals(bundleC != null ? bundleC.getString("com.onesignal.NotificationOpened.DEFAULT") : null);
    }
}
