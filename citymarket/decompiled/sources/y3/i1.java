package y3;

import com.genexus.android.layout.a0;
import com.genexus.android.websockets.WebSocketClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class i1 {
    public static k3.l a(k3.v vVar, k3.w wVar, List list) {
        k3.l lVar = new k3.l(vVar, wVar);
        lVar.K1("OneContent");
        p5.b c10 = c("{ \"@content\": \"Section:" + ((a0.a) list.get(0)).f().W0() + "\",\"@display\": \"Platform Default\", \"@showSectionTitle\": \"False\", \"@visible\": \"True\" } ");
        if (c10 != null) {
            lVar.D1(c10);
        }
        return lVar;
    }

    public static List b(e3.t tVar, short s10) {
        List<a0.a> a10 = a0.a.a(tVar.T0());
        k3.v d02 = tVar.d0(s10);
        if (d02 != null) {
            com.genexus.android.layout.a0 a0Var = new com.genexus.android.layout.a0();
            d02.r().L(a0Var);
            if (a0Var.f()) {
                a10 = a0Var.d();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (a0.a aVar : a10) {
            if (aVar.f().P0("") != null && (s10 == 0 || aVar.f().P0("Edit") != null)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private static p5.b c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            return new p5.b(jSONObject);
        }
        return null;
    }

    public static k3.w d(k3.v vVar, k3.w wVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k3.w a10;
        p5.b c10 = c("{ \"@rowHeight\": \"" + str2 + "\", \"cell\": { \"@rowSpan\": \"1\", \"@colSpan\": \"1\", \"@hAlign\": \"Default\", \"@vAlign\": \"Default\", " + str + ",  \"CellBounds\": { \"@x\": \"" + str3 + "\", \"@y\": \"" + str4 + "\", \"@xRelative\": \"" + str5 + "\", \"@yRelative\": \"" + str6 + "\", \"@width\": \"" + str7 + "\",  \"@height\": \"" + str8 + "\", \"@widthRelative\": \"" + str9 + "\", \"@heightRelative\": \"" + str10 + "\"  } } } ");
        if (c10 == null || (a10 = k3.x.a(vVar, wVar, "row")) == null) {
            return null;
        }
        a10.K1("row");
        a10.D1(c10);
        k3.v.z(c10, vVar, a10);
        return a10;
    }

    public static k3.e0 e(k3.v vVar, k3.w wVar, List list) {
        k3.e0 e0Var = new k3.e0(vVar, wVar);
        e0Var.K1("Tab");
        p5.b c10 = c("{ \"@class\": \"Tab\", \"@visible\": \"True\" } ");
        if (c10 != null) {
            e0Var.D1(c10);
        }
        Iterator it = list.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            a0.a aVar = (a0.a) it.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("@itemControlName", "Tab" + i10);
                jSONObject.put("@visible", true);
                jSONObject.put("@caption", aVar.b());
                jSONObject.put("@image", aVar.d());
                jSONObject.put("@unselectedImage", aVar.e());
                jSONObject.put("@class", "TabPage.UnselectedTabPage");
                jSONObject.put("@selClass", "TabPage.SelectedTabPage");
            } catch (JSONException e10) {
                u3.g0.f34465j.e("Error creating tab item JSON", e10);
            }
            k3.f0 f0Var = new k3.f0(vVar, e0Var);
            f0Var.K1("Item");
            f0Var.D1(new p5.b(jSONObject));
            f0Var.V0().add(f(vVar, f0Var, aVar, i10));
            e0Var.V0().add(f0Var);
            i10++;
        }
        return e0Var;
    }

    private static k3.g0 f(k3.v vVar, k3.w wVar, a0.a aVar, int i10) {
        k3.g0 g0Var = new k3.g0(vVar, wVar);
        g0Var.K1("Table");
        p5.b c10 = c(" { \"@controlName\": \"Tab" + i10 + "Table1\",  \"@width\": \"100%\", \"@height\": \"100%\", \"@AutoGrow\": \"True\",  \"@class\": \"Table\", \"@visible\": \"True\", \"@FixedHeightSum\": \"0\", \"@FixedWidthSum\": \"0\" } ");
        if (c10 != null) {
            g0Var.D1(c10);
        }
        k3.w d10 = d(vVar, g0Var, "\"oneContent\": { \"@controlName\": \"Section" + i10 + "\", \"@content\": \"Section:" + aVar.f().W0() + "\", \"@display\": \"Inline\",   \"@visible\": \"True\", \"@showSectionTitle\": \"False\", \"@AutoGrow\":\"True\" }", "100%", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, "100", "100");
        if (d10 != null) {
            g0Var.V0().add(d10);
        }
        return g0Var;
    }
}
