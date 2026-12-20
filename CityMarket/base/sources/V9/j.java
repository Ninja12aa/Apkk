package V9;

import X9.C1278b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneSignalSerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static HashMap<String, Object> a(C1278b c1278b) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message", b(c1278b.f9637a));
        X9.c cVar = c1278b.f9638b;
        HashMap map2 = new HashMap();
        map2.put("action_id", cVar.f9640b);
        map2.put("url", cVar.f9642d);
        map2.put("closing_message", Boolean.valueOf(cVar.f9647i));
        map.put("result", map2);
        return map;
    }

    public static HashMap<String, Object> b(W9.a aVar) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("message_id", aVar.getF9625a());
        return map;
    }

    public static ArrayList c(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object objD = jSONArray.get(i10);
            if (objD instanceof JSONArray) {
                objD = c((JSONArray) objD);
            } else if (objD instanceof JSONObject) {
                objD = d((JSONObject) objD);
            }
            arrayList.add(objD);
        }
        return arrayList;
    }

    public static HashMap<String, Object> d(JSONObject jSONObject) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.isNull(next)) {
                    Object objD = jSONObject.get(next);
                    if (objD instanceof JSONArray) {
                        objD = c((JSONArray) objD);
                    } else if (objD instanceof JSONObject) {
                        objD = d((JSONObject) objD);
                    }
                    map.put(next, objD);
                }
            }
        }
        return map;
    }

    public static HashMap<String, Object> e(Ka.d dVar) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("notification", f(dVar.f4328a));
        Ka.e eVar = dVar.f4329b;
        HashMap map2 = new HashMap();
        map2.put("action_id", eVar.f4330a);
        map2.put("url", eVar.f4331b);
        map.put("result", map2);
        return map;
    }

    public static HashMap<String, Object> f(Ha.c cVar) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("androidNotificationId", Integer.valueOf(cVar.getF4301c()));
        if (cVar.o() != null) {
            map.put("groupKey", cVar.getF4316r());
            map.put("groupMessage", cVar.getF4317s());
            ArrayList arrayList = new ArrayList();
            Iterator<Ha.c> it = cVar.o().iterator();
            while (it.hasNext()) {
                arrayList.add(f(it.next()));
            }
            map.put("groupedNotifications", arrayList);
        }
        map.put("notificationId", cVar.getF4302d());
        map.put("title", cVar.getF4305g());
        if (cVar.getF4306h() != null) {
            map.put("body", cVar.getF4306h());
        }
        if (cVar.getF4308j() != null) {
            map.put("smallIcon", cVar.getF4308j());
        }
        if (cVar.getF4309k() != null) {
            map.put("largeIcon", cVar.getF4309k());
        }
        if (cVar.getF4310l() != null) {
            map.put("bigPicture", cVar.getF4310l());
        }
        if (cVar.getF4311m() != null) {
            map.put("smallIconAccentColor", cVar.getF4311m());
        }
        if (cVar.getF4312n() != null) {
            map.put("launchUrl", cVar.getF4312n());
        }
        if (cVar.getF4313o() != null) {
            map.put("sound", cVar.getF4313o());
        }
        if (cVar.getF4314p() != null) {
            map.put("ledColor", cVar.getF4314p());
        }
        map.put("lockScreenVisibility", Integer.valueOf(cVar.getF4315q()));
        if (cVar.getF4316r() != null) {
            map.put("groupKey", cVar.getF4316r());
        }
        if (cVar.getF4317s() != null) {
            map.put("groupMessage", cVar.getF4317s());
        }
        if (cVar.getF4319u() != null) {
            map.put("fromProjectNumber", cVar.getF4319u());
        }
        if (cVar.getF4321w() != null) {
            map.put("collapseId", cVar.getF4321w());
        }
        map.put("priority", Integer.valueOf(cVar.getF4322x()));
        if (cVar.getF4307i() != null && cVar.getF4307i().length() > 0) {
            map.put("additionalData", d(cVar.getF4307i()));
        }
        if (cVar.p() != null) {
            List<Ha.b> listP = cVar.p();
            ArrayList arrayList2 = new ArrayList();
            for (Ha.b bVar : listP) {
                HashMap map2 = new HashMap();
                map2.put("id", bVar.getF4325a());
                map2.put("text", bVar.getF4326b());
                map2.put("icon", bVar.getF4327c());
                arrayList2.add(map2);
            }
            map.put("buttons", arrayList2);
        }
        map.put("rawPayload", cVar.getF4298A());
        return map;
    }

    public static HashMap<String, Object> g(p012ac.b bVar) {
        HashMap<String, Object> map = new HashMap<>();
        HashMap map2 = new HashMap();
        p012ac.c cVar = bVar.f10756a;
        String str = cVar.f10757a;
        if (str.isEmpty()) {
            str = null;
        }
        String str2 = cVar.f10758b;
        String str3 = str2.isEmpty() ? null : str2;
        map2.put("onesignalId", str);
        map2.put("externalId", str3);
        map.put("current", map2);
        return map;
    }

    public static HashMap<String, Object> h(p028bc.g gVar) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("token", gVar.f16389b);
        map.put("id", gVar.f16388a);
        map.put("optedIn", Boolean.valueOf(gVar.f16390c));
        return map;
    }
}
