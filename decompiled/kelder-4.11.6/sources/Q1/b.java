package Q1;

import H1.A;
import H1.I;
import X2.M2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2940a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2941b;

    public /* synthetic */ b(List list, int i5) {
        this.f2940a = i5;
        this.f2941b = list;
    }

    @Override // H1.A
    public final void a(I i5) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f2940a) {
            case 0:
                List list = this.f2941b;
                if (!S1.a.b(c.class)) {
                    try {
                        if (i5.f1856c == null && (jSONObject = i5.f1857d) != null && jSONObject.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                M2.a(((P1.c) it.next()).f2848a);
                            }
                            break;
                        }
                    } catch (JSONException unused) {
                        return;
                    } catch (Throwable th) {
                        S1.a.a(c.class, th);
                        return;
                    }
                }
                break;
            default:
                List list2 = this.f2941b;
                try {
                    if (i5.f1856c == null && (jSONObject2 = i5.f1857d) != null && jSONObject2.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            M2.a(((P1.c) it2.next()).f2848a);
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
