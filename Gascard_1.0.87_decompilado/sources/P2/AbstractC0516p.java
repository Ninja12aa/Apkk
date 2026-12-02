package P2;

import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import y1.C1921c;
import y1.C1922d;
import y1.C1924f;
import y1.EnumC1919a;
import y1.EnumC1920b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0516p {
    public static C1921c a(JSONObject jSONObject) {
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString("method");
        G5.i.e("mapping.getString(\"method\")", string2);
        Locale locale = Locale.ENGLISH;
        G5.i.e("ENGLISH", locale);
        String upperCase = string2.toUpperCase(locale);
        G5.i.e("this as java.lang.String).toUpperCase(locale)", upperCase);
        EnumC1920b valueOf = EnumC1920b.valueOf(upperCase);
        String string3 = jSONObject.getString("event_type");
        G5.i.e("mapping.getString(\"event_type\")", string3);
        String upperCase2 = string3.toUpperCase(locale);
        G5.i.e("this as java.lang.String).toUpperCase(locale)", upperCase2);
        EnumC1919a valueOf2 = EnumC1919a.valueOf(upperCase2);
        String string4 = jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
            G5.i.e("jsonPath", jSONObject2);
            arrayList.add(new C1924f(jSONObject2));
        }
        String optString = jSONObject.optString("path_type", "absolute");
        JSONArray optJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray != null) {
            int length2 = optJSONArray.length();
            for (int i7 = 0; i7 < length2; i7++) {
                JSONObject jSONObject3 = optJSONArray.getJSONObject(i7);
                G5.i.e("jsonParameter", jSONObject3);
                arrayList2.add(new C1922d(jSONObject3));
            }
        }
        String optString2 = jSONObject.optString("component_id");
        String optString3 = jSONObject.optString("activity_name");
        G5.i.e("eventName", string);
        G5.i.e("appVersion", string4);
        G5.i.e("componentId", optString2);
        G5.i.e("pathType", optString);
        G5.i.e("activityName", optString3);
        return new C1921c(string, valueOf, valueOf2, string4, arrayList, arrayList2, optString2, optString, optString3);
    }
}
