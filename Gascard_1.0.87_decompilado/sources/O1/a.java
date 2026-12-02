package O1;

import O2.AbstractC0216g1;
import O3.s;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import t1.D;
import t1.w;
import t1.x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2284a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2285b;

    public /* synthetic */ a(int i6, Object obj) {
        this.f2284a = i6;
        this.f2285b = obj;
    }

    @Override // t1.w
    public final void a(D d6) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f2284a) {
            case 0:
                e eVar = (e) this.f2285b;
                try {
                    if (d6.f12895c == null && (jSONObject = d6.f12896d) != null && jSONObject.getBoolean("success")) {
                        AbstractC0216g1.a(eVar.f2288a);
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            case 1:
                ArrayList arrayList = (ArrayList) this.f2285b;
                try {
                    if (d6.f12895c == null && (jSONObject2 = d6.f12896d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            AbstractC0216g1.a(((S1.a) it.next()).f4052a);
                        }
                        return;
                    }
                    return;
                } catch (JSONException unused2) {
                    return;
                }
            case 2:
                s sVar = (s) this.f2285b;
                JSONObject jSONObject3 = d6.f12896d;
                if (jSONObject3 != null) {
                    sVar.f3260d = jSONObject3.optString("access_token");
                    sVar.f3257a = jSONObject3.optInt("expires_at");
                    sVar.f3258b = jSONObject3.optInt("expires_in");
                    sVar.f3259c = Long.valueOf(jSONObject3.optLong("data_access_expiration_time"));
                    sVar.f3261e = jSONObject3.optString("graph_domain", null);
                    return;
                }
                return;
            default:
                x xVar = (x) this.f2285b;
                if (xVar != null) {
                    JSONObject jSONObject4 = d6.f12894b;
                    io.flutter.plugin.common.a aVar = ((c1.b) xVar).f6412a;
                    try {
                        aVar.a(jSONObject4.toString());
                        return;
                    } catch (Exception e5) {
                        aVar.c("FAILED", e5.getMessage(), null);
                        return;
                    }
                }
                return;
        }
    }
}
