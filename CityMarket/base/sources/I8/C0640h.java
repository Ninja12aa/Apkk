package I8;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: I8.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0640h {
    public static HashMap a(Context context, String str) {
        HashSet hashSet;
        if (context == null) {
            return null;
        }
        Map<String, ?> all = context.getSharedPreferences(C0642j.f(context, str), 0).getAll();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        Q.a().getClass();
        Set<String> setKeySet = Q.f3000b.keySet();
        if (setKeySet == null || setKeySet.size() == 0) {
            hashSet = new HashSet();
        } else {
            hashSet = new HashSet();
            for (String str2 : setKeySet) {
                if ("_default_config_tag".equals(str2)) {
                    hashSet.add("_default_config_tag");
                } else {
                    String strL = androidx.camera.camera2.pipe.internal.j.l(str2, "-oper");
                    String strL2 = androidx.camera.camera2.pipe.internal.j.l(str2, "-maint");
                    hashSet.add(strL);
                    hashSet.add(strL2);
                    hashSet.add(str2 + "-diffprivacy");
                }
            }
        }
        while (it.hasNext()) {
            if (!hashSet.contains(it.next().getKey())) {
                it.remove();
            }
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                c(key, map, (String) entry.getValue());
            }
        }
        return map;
    }

    public static HashMap b(Context context, String str, String str2) {
        HashMap mapA;
        HashMap mapA2;
        Q.a().f3002a.getClass();
        if (C0639g.a(context, 5242880, "cached_v2_1")) {
            W.f("hmsSdk", "cached event reach max size, delete it");
            C0642j.c(context, "cached_v2_1", new String[0]);
        }
        if (C0639g.a(context, 5242880, "stat_v2_1")) {
            W.f("hmsSdk", "stat event reach max size, delete it");
            C0642j.c(context, "stat_v2_1", new String[0]);
        }
        if ("alltype".equals(str2) || TextUtils.isEmpty(str)) {
            W.a("read all event records");
            mapA = a(context, "stat_v2_1");
            mapA2 = a(context, "cached_v2_1");
        } else {
            String strE = AbstractC0635c.e(str, str2);
            String strB = C0642j.b(context, "stat_v2_1", strE);
            mapA = new HashMap();
            c(strE, mapA, strB);
            String strB2 = C0642j.b(context, "cached_v2_1", strE);
            mapA2 = new HashMap();
            c(strE, mapA2, strB2);
        }
        if (mapA.size() == 0 && mapA2.size() == 0) {
            return new HashMap();
        }
        if (mapA.size() == 0) {
            return mapA2;
        }
        if (mapA2.size() == 0) {
            return mapA;
        }
        HashMap map = new HashMap(mapA);
        map.putAll(mapA2);
        return map;
    }

    public static void c(String str, HashMap map, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() == 0) {
                return;
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                C0637e c0637e = new C0637e();
                try {
                    c0637e.b(jSONArray.getJSONObject(i10));
                    arrayList.add(c0637e);
                } catch (JSONException unused) {
                    W.e("hmsSdk", "JSON Exception happened when create data for report - readDataToRecord");
                }
            }
            map.put(str, arrayList);
        } catch (JSONException unused2) {
            W.e("hmsSdk", "When events turn to JSONArray,JSON Exception has happened");
        }
    }
}
