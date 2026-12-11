package X2;

import H1.C0144a;
import H1.C0153j;
import H1.EnumC0154k;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class H {
    public static C0144a a(JSONObject jSONObject) {
        if (jSONObject.getInt("version") > 1) {
            throw new H1.q("Unknown AccessToken serialization format.");
        }
        String token = jSONObject.getString("token");
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray permissionsArray = jSONObject.getJSONArray("permissions");
        JSONArray declinedPermissionsArray = jSONObject.getJSONArray("declined_permissions");
        JSONArray optJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string = jSONObject.getString("source");
        kotlin.jvm.internal.l.e(string, "jsonObject.getString(SOURCE_KEY)");
        EnumC0154k valueOf = EnumC0154k.valueOf(string);
        String applicationId = jSONObject.getString("application_id");
        String userId = jSONObject.getString("user_id");
        Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
        String optString = jSONObject.optString("graph_domain", null);
        kotlin.jvm.internal.l.e(token, "token");
        kotlin.jvm.internal.l.e(applicationId, "applicationId");
        kotlin.jvm.internal.l.e(userId, "userId");
        kotlin.jvm.internal.l.e(permissionsArray, "permissionsArray");
        ArrayList A6 = N1.K.A(permissionsArray);
        kotlin.jvm.internal.l.e(declinedPermissionsArray, "declinedPermissionsArray");
        return new C0144a(token, applicationId, userId, A6, N1.K.A(declinedPermissionsArray), optJSONArray == null ? new ArrayList() : N1.K.A(optJSONArray), valueOf, date, date2, date3, optString);
    }

    public static C0144a b() {
        return C0153j.f1925f.b().f1929c;
    }

    public static boolean c() {
        C0144a c0144a = C0153j.f1925f.b().f1929c;
        return (c0144a == null || new Date().after(c0144a.f1895S)) ? false : true;
    }
}
