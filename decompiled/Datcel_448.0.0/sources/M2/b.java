package M2;

import E2.e;
import L2.d;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C;
import q2.w;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f4365b;

    public /* synthetic */ b(int i9, List list) {
        this.f4364a = i9;
        this.f4365b = list;
    }

    @Override // q2.w
    public final void a(C c3) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f4364a) {
            case 0:
                List list = this.f4365b;
                if (!O2.a.b(c.class)) {
                    try {
                        if (c3.f15445c == null && (jSONObject = c3.f15446d) != null && jSONObject.getBoolean("success")) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                e.j(((d) it.next()).f4319a);
                            }
                            break;
                        }
                    } catch (JSONException unused) {
                        return;
                    } catch (Throwable th) {
                        O2.a.a(th, c.class);
                        return;
                    }
                }
                break;
            default:
                List list2 = this.f4365b;
                try {
                    if (c3.f15445c == null && (jSONObject2 = c3.f15446d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            e.j(((d) it2.next()).f4319a);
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
