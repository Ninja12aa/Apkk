package L2;

import E2.e;
import J5.v;
import Y6.f;
import Y6.i;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C;
import q2.w;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4309a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4310b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f4309a = i9;
        this.f4310b = obj;
    }

    @Override // q2.w
    public final void a(C c3) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f4309a) {
            case 0:
                d dVar = (d) this.f4310b;
                try {
                    if (c3.f15445c == null && (jSONObject = c3.f15446d) != null && jSONObject.getBoolean("success")) {
                        e.j(dVar.f4319a);
                        break;
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f4310b;
                try {
                    if (c3.f15445c == null && (jSONObject2 = c3.f15446d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            e.j(((P2.a) it.next()).f5302a);
                        }
                        break;
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
            case 2:
                v vVar = (v) this.f4310b;
                JSONObject jSONObject3 = c3.f15446d;
                if (jSONObject3 != null) {
                    vVar.f3957d = jSONObject3.optString("access_token");
                    vVar.f3954a = jSONObject3.optInt("expires_at");
                    vVar.f3955b = jSONObject3.optInt("expires_in");
                    vVar.f3956c = Long.valueOf(jSONObject3.optLong("data_access_expiration_time"));
                    vVar.f3958e = jSONObject3.optString("graph_domain", null);
                    break;
                }
                break;
            default:
                f fVar = (f) this.f4310b;
                if (fVar != null) {
                    JSONObject jSONObject4 = c3.f15444b;
                    i iVar = (i) fVar.f8065b;
                    try {
                        iVar.c(jSONObject4.toString());
                        break;
                    } catch (Exception e9) {
                        iVar.a(null, "FAILED", e9.getMessage());
                    }
                }
                break;
        }
    }
}
