package Ya;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerateNotificationOpenIntentFromPushPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LYa/b;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f10109a = new b();

    private b() {
    }

    @NotNull
    public static a a(@NotNull Activity context, @NotNull JSONObject fcmPayload) {
        Intent intentJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fcmPayload, "fcmPayload");
        h hVar = new h(context, fcmPayload);
        Uri uriA = hVar.a();
        if (uriA == null) {
            intentJ = null;
        } else {
            AndroidUtils.f25600a.getClass();
            intentJ = AndroidUtils.j(uriA);
        }
        g.f10118a.getClass();
        return new a(context, intentJ, g.a(hVar.f10119a) && hVar.a() == null);
    }
}
