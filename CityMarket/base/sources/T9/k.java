package T9;

import android.content.Context;
import android.content.SharedPreferences;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoggerIdResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LT9/k;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f7996a;

    /* JADX INFO: compiled from: LoggerIdResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"LT9/k$a;", "", "<init>", "()V", "", "ERROR_APP_ID_PREFIX_NO_APPID_IN_CONFIG", "Ljava/lang/String;", "ERROR_APP_ID_PREFIX_NO_APPID_IN_CONFIG_STORE", "ERROR_APP_ID_PREFIX_NO_CONFIG_STORE", "ERROR_APP_ID_PREFIX_NO_CONTEXT", "ERROR_APP_ID_PREFIX_UNKNOWN", "ERROR_APP_ID_RESOLVE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public k(@Nullable Context context) {
        this.f7996a = context;
    }

    public final SharedPreferences a() {
        Context context = this.f7996a;
        if (context != null) {
            return context.getSharedPreferences("OneSignal", 0);
        }
        return null;
    }

    public final JSONObject b() {
        try {
            SharedPreferences sharedPreferencesA = a();
            String string = sharedPreferencesA != null ? sharedPreferencesA.getString("MODEL_STORE_config", null) : null;
            if (string == null || string.length() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 0) {
                return jSONArray.getJSONObject(0);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String c(JSONObject jSONObject) {
        String string;
        try {
            SharedPreferences sharedPreferencesA = a();
            if (sharedPreferencesA == null || (string = sharedPreferencesA.getString("GT_APP_ID", null)) == null || string.length() <= 0) {
                string = null;
            }
        } catch (Exception unused) {
        }
        if (string != null) {
            return string;
        }
        if (this.f7996a == null) {
            return "e1100000-0000-4000-a000-000000000004";
        }
        try {
            SharedPreferences sharedPreferencesA2 = a();
            String string2 = sharedPreferencesA2 != null ? sharedPreferencesA2.getString("MODEL_STORE_config", null) : null;
            if (string2 != null && string2.length() > 0 && new JSONArray(string2).length() == 0) {
                return "e1100000-0000-4000-a000-000000000003";
            }
        } catch (Exception unused2) {
        }
        if (jSONObject == null) {
            return "e1100000-0000-4000-a000-000000000002";
        }
        return !jSONObject.has("appId") ? "e1100000-0000-4000-a000-000000000001" : "e1100000-0000-4000-a000-000000000000";
    }
}
