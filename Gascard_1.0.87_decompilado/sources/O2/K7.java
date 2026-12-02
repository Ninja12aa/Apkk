package O2;

import java.util.ArrayList;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.C1696b;
import t1.C1699e;
import t1.EnumC1700f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K7 {
    public static C1696b a(JSONObject jSONObject) {
        ArrayList A6;
        if (jSONObject.getInt("version") <= 1) {
            String string = jSONObject.getString("token");
            Date date = new Date(jSONObject.getLong("expires_at"));
            JSONArray jSONArray = jSONObject.getJSONArray("permissions");
            JSONArray jSONArray2 = jSONObject.getJSONArray("declined_permissions");
            JSONArray optJSONArray = jSONObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jSONObject.getLong("last_refresh"));
            String string2 = jSONObject.getString("source");
            G5.i.e("jsonObject.getString(SOURCE_KEY)", string2);
            EnumC1700f valueOf = EnumC1700f.valueOf(string2);
            String string3 = jSONObject.getString("application_id");
            String string4 = jSONObject.getString("user_id");
            Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
            String optString = jSONObject.optString("graph_domain", null);
            G5.i.e("token", string);
            G5.i.e("applicationId", string3);
            G5.i.e("userId", string4);
            G5.i.e("permissionsArray", jSONArray);
            ArrayList A7 = M1.T.A(jSONArray);
            G5.i.e("declinedPermissionsArray", jSONArray2);
            ArrayList A8 = M1.T.A(jSONArray2);
            if (optJSONArray == null) {
                A6 = new ArrayList();
            } else {
                A6 = M1.T.A(optJSONArray);
            }
            return new C1696b(string, string3, string4, A7, A8, A6, valueOf, date, date2, date3, optString);
        }
        throw new t1.n("Unknown AccessToken serialization format.");
    }

    public static C1696b b() {
        return C1699e.f12940f.d().f12944c;
    }

    public static boolean c() {
        C1696b c1696b = C1699e.f12940f.d().f12944c;
        if (c1696b != null && !c1696b.a()) {
            return true;
        }
        return false;
    }
}
