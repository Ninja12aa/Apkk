package Ya;

import android.os.Bundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationFormatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LYa/c;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f10110a = new c();

    private c() {
    }

    @Nullable
    public static String a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return b(jSONObject.optString("custom", null));
    }

    public static String b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("i")) {
                return jSONObject.optString("i", null);
            }
            S9.a.b("Not a OneSignal formatted JSON string. No 'i' field in custom.");
            return null;
        } catch (JSONException unused) {
            S9.a.b("Not a OneSignal formatted JSON String, error parsing string as JSON.");
        }
    }

    public static boolean c(@Nullable Bundle bundle) {
        String strB = null;
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("custom", null);
            if (string != null) {
                strB = b(string);
            } else {
                S9.a.b("Not a OneSignal formatted Bundle. No 'custom' field in the bundle.");
            }
        }
        return strB != null;
    }
}
