package Va;

import Ya.c;
import Ya.f;
import android.content.Context;
import android.os.Bundle;
import com.onesignal.notifications.internal.common.NotificationRestoreReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.i;
import p059db.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationBundleProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LVa/a;", "LUa/a;", "Ldb/b;", "_workManager", "LN9/a;", "_time", "<init>", "(Ldb/b;LN9/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f8605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f8606b;

    /* JADX INFO: renamed from: Va.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationBundleProcessor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"LVa/a$a;", "", "<init>", "()V", "", "ANDROID_NOTIFICATION_ID", "Ljava/lang/String;", "DEFAULT_ACTION", "PUSH_ADDITIONAL_DATA_KEY", "PUSH_MINIFIED_BUTTONS_LIST", "PUSH_MINIFIED_BUTTON_ICON", "PUSH_MINIFIED_BUTTON_ID", "PUSH_MINIFIED_BUTTON_TEXT", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0116a {
        private C0116a() {
        }

        public /* synthetic */ C0116a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0116a(null);
    }

    public a(@NotNull b _workManager, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_workManager, "_workManager");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f8605a = _workManager;
        this.f8606b = _time;
    }

    @Override // Ua.a
    @Nullable
    public final Ua.a.C0112a a(@NotNull Context context, @NotNull Bundle bundle) {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Ua.a.C0112a c0112a = new Ua.a.C0112a();
        c.f10110a.getClass();
        if (!c.c(bundle)) {
            return c0112a;
        }
        String str2 = "n";
        if (bundle.containsKey("o")) {
            try {
                JSONObject jSONObject2 = new JSONObject(bundle.getString("custom"));
                if (jSONObject2.has("a")) {
                    jSONObject = jSONObject2.getJSONObject("a");
                    Intrinsics.c(jSONObject);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONArray jSONArray = new JSONArray(bundle.getString("o"));
                bundle.remove("o");
                int length = jSONArray.length();
                int i10 = 0;
                while (i10 < length) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    String string = jSONObject3.getString(str2);
                    jSONObject3.remove(str2);
                    if (jSONObject3.has("i")) {
                        String string2 = jSONObject3.getString("i");
                        jSONObject3.remove("i");
                        str = string2;
                    } else {
                        str = string;
                    }
                    jSONObject3.put("id", str);
                    jSONObject3.put("text", string);
                    if (jSONObject3.has("p")) {
                        jSONObject3.put("icon", jSONObject3.getString("p"));
                        jSONObject3.remove("p");
                    }
                    i10++;
                    str2 = str2;
                }
                jSONObject.put("actionButtons", jSONArray);
                jSONObject.put("actionId", "__DEFAULT__");
                if (!jSONObject2.has("a")) {
                    jSONObject2.put("a", jSONObject);
                }
                bundle.putString("custom", jSONObject2.toString());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        i.f16544a.getClass();
        JSONObject jSONObjectA = i.a(bundle);
        long jB = this.f8606b.b() / 1000;
        NotificationRestoreReason notificationRestoreReason = bundle.getBoolean("is_restoring", false) ? NotificationRestoreReason.SHADE_RESTORE : null;
        f fVar = f.f10117a;
        String string3 = bundle.getString("pri", "0");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Integer.parseInt(string3);
        fVar.getClass();
        c.f10110a.getClass();
        String strA = c.a(jSONObjectA);
        int i11 = bundle.containsKey("android_notif_id") ? bundle.getInt("android_notif_id") : 0;
        Intrinsics.c(strA);
        this.f8605a.a(context, strA, i11, jSONObjectA, jB, notificationRestoreReason);
        return c0112a;
    }
}
