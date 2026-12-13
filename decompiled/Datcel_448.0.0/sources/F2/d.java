package F2;

import J2.C0094v;
import J2.C0097y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import r2.C1191e;
import w2.C1414b;
import y7.g;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2242a = new d();

    public static final Bundle a(int i9, String str, List list) {
        String str2;
        if (!O2.a.b(d.class)) {
            try {
                h.e.m(i9, "eventType");
                Bundle bundle = new Bundle();
                if (i9 == 1) {
                    str2 = "MOBILE_APP_INSTALL";
                } else {
                    if (i9 != 2) {
                        throw null;
                    }
                    str2 = "CUSTOM_APP_EVENTS";
                }
                bundle.putString("event", str2);
                bundle.putString("app_id", str);
                if (2 != i9) {
                    return bundle;
                }
                JSONArray b9 = f2242a.b(str, list);
                if (b9.length() != 0) {
                    bundle.putString("custom_events", b9.toString());
                    return bundle;
                }
            } catch (Throwable th) {
                O2.a.a(th, d.class);
                return null;
            }
        }
        return null;
    }

    public final JSONArray b(String str, List list) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList e02 = g.e0(list);
            C1414b.b(e02);
            boolean z8 = false;
            if (!O2.a.b(this)) {
                try {
                    C0094v k2 = C0097y.k(str, false);
                    if (k2 != null) {
                        z8 = k2.f3626a;
                    }
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
            }
            Iterator it = e02.iterator();
            while (it.hasNext()) {
                C1191e c1191e = (C1191e) it.next();
                boolean z9 = c1191e.f15682c;
                if (!z9 || (z9 && z8)) {
                    jSONArray.put(c1191e.f15680a);
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            O2.a.a(th2, this);
            return null;
        }
    }
}
