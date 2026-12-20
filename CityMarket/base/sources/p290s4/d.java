package p290s4;

import W3.b;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.emarsys.NotificationOpenedActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntentUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007¨\u0006\u0010"}, d2 = {"Lcom/emarsys/mobileengage/service/IntentUtils;", "", "<init>", "()V", "createLaunchPendingIntent", "Landroid/app/PendingIntent;", "remoteIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createNotificationHandlerServiceIntent", "notificationData", "Lcom/emarsys/mobileengage/service/NotificationData;", "action", "", "createNotificationHandlerServicePendingIntent", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f35762a = new d();

    private d() {
    }

    @NotNull
    public static final PendingIntent a(@NotNull Context context, @NotNull h notificationData, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        b.a();
        Intent intent = new Intent(context, (Class<?>) NotificationOpenedActivity.class);
        if (str != null) {
            intent.setAction(str);
        }
        intent.putExtra("payload", notificationData);
        PendingIntent activity = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() % ((long) Integer.MAX_VALUE)), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }
}
