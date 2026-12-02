package P1;

import O1.e;
import O2.AbstractC0216g1;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t1.D;
import t1.w;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f3400b;

    public /* synthetic */ b(int i6, List list) {
        this.f3399a = i6;
        this.f3400b = list;
    }

    @Override // t1.w
    public final void a(D d6) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f3399a) {
            case 0:
                List list = this.f3400b;
                if (!R1.a.b(c.class)) {
                    try {
                        if (d6.f12895c == null && (jSONObject = d6.f12896d) != null && jSONObject.getBoolean("success")) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC0216g1.a(((e) it.next()).f2288a);
                            }
                            return;
                        }
                        return;
                    } catch (JSONException unused) {
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, c.class);
                        return;
                    }
                }
                return;
            default:
                List list2 = this.f3400b;
                try {
                    if (d6.f12895c == null && (jSONObject2 = d6.f12896d) != null && jSONObject2.getBoolean("success")) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            AbstractC0216g1.a(((e) it2.next()).f2288a);
                        }
                        return;
                    }
                    return;
                } catch (JSONException unused2) {
                    return;
                }
        }
    }
}
