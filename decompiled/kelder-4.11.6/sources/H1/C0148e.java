package H1;

import X2.M2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: H1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0148e implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1914b;

    public /* synthetic */ C0148e(int i5, Object obj) {
        this.f1913a = i5;
        this.f1914b = obj;
    }

    @Override // H1.A
    public final void a(I i5) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f1913a) {
            case 0:
                C0151h c0151h = (C0151h) this.f1914b;
                JSONObject jSONObject3 = i5.f1857d;
                if (jSONObject3 != null) {
                    c0151h.f1920a = jSONObject3.optString("access_token");
                    c0151h.f1921b = jSONObject3.optInt("expires_at");
                    c0151h.f1922c = jSONObject3.optInt("expires_in");
                    c0151h.f1923d = Long.valueOf(jSONObject3.optLong("data_access_expiration_time"));
                    c0151h.f1924e = jSONObject3.optString("graph_domain", null);
                    break;
                }
                break;
            case 1:
                P1.c cVar = (P1.c) this.f1914b;
                try {
                    if (i5.f1856c == null && (jSONObject = i5.f1857d) != null && jSONObject.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                        M2.a(cVar.f2848a);
                        break;
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f1914b;
                try {
                    if (i5.f1856c == null && (jSONObject2 = i5.f1857d) != null && jSONObject2.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            M2.a(((T1.a) it.next()).f3075a);
                        }
                        break;
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
