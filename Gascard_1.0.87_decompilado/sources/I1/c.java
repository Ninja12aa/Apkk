package I1;

import G5.i;
import M1.A;
import M1.D;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import t5.AbstractC1729h;
import u1.C1770e;
import z1.C1940b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f1464a = new Object();

    public static final Bundle a(d dVar, String str, List list) {
        if (!R1.a.b(c.class)) {
            try {
                i.f("eventType", dVar);
                Bundle bundle = new Bundle();
                bundle.putString("event", dVar.toString());
                bundle.putString("app_id", str);
                if (d.CUSTOM_APP_EVENTS == dVar) {
                    JSONArray b6 = f1464a.b(str, list);
                    if (b6.length() != 0) {
                        bundle.putString("custom_events", b6.toString());
                        return bundle;
                    }
                } else {
                    return bundle;
                }
            } catch (Throwable th) {
                R1.a.a(th, c.class);
                return null;
            }
        }
        return null;
    }

    public final JSONArray b(String str, List list) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList y2 = AbstractC1729h.y(list);
            C1940b.b(y2);
            boolean z3 = false;
            if (!R1.a.b(this)) {
                try {
                    A k6 = D.k(str, false);
                    if (k6 != null) {
                        z3 = k6.f1965a;
                    }
                } catch (Throwable th) {
                    R1.a.a(th, this);
                }
            }
            Iterator it = y2.iterator();
            while (it.hasNext()) {
                C1770e c1770e = (C1770e) it.next();
                boolean z4 = c1770e.f13445M;
                if (!z4 || (z4 && z3)) {
                    jSONArray.put(c1770e.f13443H);
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return null;
        }
    }
}
