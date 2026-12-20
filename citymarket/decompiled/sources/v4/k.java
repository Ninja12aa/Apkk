package v4;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.sqldroid.SQLDroidDriver;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public abstract class k {
    public static void a() {
        try {
            if (SQLDroidDriver.getCurrentConnection() == null || SQLDroidDriver.getCurrentConnection().getAutoCommit()) {
                return;
            }
            SQLDroidDriver.getCurrentConnection().onlyBeginTransaction();
        } catch (SQLException e10) {
            g0.f34465j.c("Sqlexception " + e10.getErrorCode() + " " + e10.getMessage() + " " + e10.toString());
        }
    }

    public static void b() {
        h2.b.i(h2.e.c(), g0.f34456a.m().x(), "DEFAULT");
    }

    public static void c() {
        u3.q qVar;
        StringBuilder sb2;
        Throwable th;
        try {
            if (SQLDroidDriver.getCurrentConnection() == null || SQLDroidDriver.getCurrentConnection().getAutoCommit()) {
                return;
            }
            SQLDroidDriver.getCurrentConnection().onlyEndTransaction();
        } catch (IllegalStateException e10) {
            qVar = g0.f34465j;
            sb2 = new StringBuilder();
            sb2.append("IllegalStateException ");
            th = e10;
            sb2.append(th.getMessage());
            sb2.append(" ");
            sb2.append(th.toString());
            qVar.c(sb2.toString());
        } catch (SQLException e11) {
            qVar = g0.f34465j;
            sb2 = new StringBuilder();
            sb2.append("Sqlexception ");
            sb2.append(e11.getErrorCode());
            sb2.append(" ");
            th = e11;
            sb2.append(th.getMessage());
            sb2.append(" ");
            sb2.append(th.toString());
            qVar.c(sb2.toString());
        }
    }

    public static String d(String str) {
        return String.format("An implementation for object '%s' was not found in package.", str);
    }

    public static c3.g e(String str) {
        return c3.g.a(d(str));
    }

    public static r3.f f(String str) {
        String string = g0.f34470o.c("BCMessages_").getString("BCMessages_" + e3.i.c(str));
        if (!v.d(string)) {
            return null;
        }
        r3.f fVar = new r3.f();
        try {
            JSONArray optJSONArray = new JSONObject(string).optJSONArray("Messages");
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i10);
                r3.b k10 = r3.d.k("GeneXus.Common.Messages", "Message");
                k10.b("Type", Integer.valueOf(jSONObject.optInt("Type")));
                k10.b("Description", jSONObject.optString("Description"));
                fVar.add(k10);
            }
        } catch (JSONException e10) {
            g0.f34465j.w(e10);
        }
        return fVar;
    }

    public static void g(List list, String str) {
        String c10 = e3.i.c(str);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c3.e eVar = (c3.e) it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("Type", eVar.a().b());
                jSONObject2.put("Description", eVar.b());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("Messages", jSONArray);
            g0.f34470o.c("BCMessages_").setString("BCMessages_" + c10, jSONObject.toString());
        } catch (JSONException e10) {
            g0.f34465j.w(e10);
        }
    }

    public static Object h(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof r3.b ? obj : obj instanceof r3.f ? new ArrayList((r3.f) obj) : obj.toString();
    }

    public static c3.g i(boolean z10, s6.l lVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= lVar.size(); i10++) {
            if (!z10 || i10 != 1) {
                arrayList.add(new c3.e(b.d(lVar.y(i10)), lVar.x(i10)));
            }
        }
        if (!z10 && arrayList.size() == 0) {
            arrayList.add(new c3.e(c3.d.ERROR, "Unknown error"));
        }
        return new c3.g(arrayList);
    }
}
