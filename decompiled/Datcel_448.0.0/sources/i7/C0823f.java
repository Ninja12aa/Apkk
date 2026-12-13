package i7;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: i7.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0823f {

    /* renamed from: b, reason: collision with root package name */
    public static C0823f f12620b;

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f12621a;

    public static C0823f b() {
        if (f12620b == null) {
            f12620b = new C0823f();
        }
        return f12620b;
    }

    public static ArrayList d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            Object obj = jSONArray.get(i9);
            if (obj instanceof JSONArray) {
                obj = d((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = e((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static HashMap e(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = d((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = e((JSONObject) obj);
            }
            hashMap.put(next, obj);
        }
        return hashMap;
    }

    public HashMap a(String str) {
        String string = c().getString(str, null);
        if (string != null) {
            try {
                HashMap hashMap = new HashMap(1);
                HashMap e9 = e(new JSONObject(string));
                e9.put("to", str);
                hashMap.put("message", e9);
                return hashMap;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public SharedPreferences c() {
        if (this.f12621a == null) {
            this.f12621a = E2.e.f2049a.getSharedPreferences("io.flutter.plugins.firebase.messaging", 0);
        }
        return this.f12621a;
    }

    public void f(String str) {
        c().edit().remove(str).apply();
        String string = c().getString("notification_ids", StringUtils.EMPTY);
        if (string.isEmpty()) {
            return;
        }
        c().edit().putString("notification_ids", string.replace(str.concat(","), StringUtils.EMPTY)).apply();
    }
}
