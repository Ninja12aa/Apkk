package Ya;

import android.content.Context;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OSNotificationOpenBehaviorFromPushPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LYa/h;", "", "Landroid/content/Context;", "context", "Lorg/json/JSONObject;", "fcmPayload", "<init>", "(Landroid/content/Context;Lorg/json/JSONObject;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f10119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSONObject f10120b;

    public h(@NotNull Context context, @NotNull JSONObject fcmPayload) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fcmPayload, "fcmPayload");
        this.f10119a = context;
        this.f10120b = fcmPayload;
    }

    @Nullable
    public final Uri a() {
        g.f10118a.getClass();
        Context context = this.f10119a;
        if (!g.a(context)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        AndroidUtils.f25600a.getClass();
        if (AndroidUtils.b(context, "com.onesignal.suppressLaunchURLs")) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f10120b.optString("custom"));
        if (jSONObject.has("u")) {
            String strOptString = jSONObject.optString("u");
            if (!Intrinsics.a(strOptString, "")) {
                Intrinsics.c(strOptString);
                int length = strOptString.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.f(strOptString.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                return Uri.parse(strOptString.subSequence(i10, length + 1).toString());
            }
        }
        return null;
    }
}
