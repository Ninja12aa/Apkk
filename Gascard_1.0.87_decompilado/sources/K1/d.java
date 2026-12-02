package K1;

import G5.i;
import H1.g;
import M1.A;
import M1.D;
import O2.Q0;
import android.app.Activity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f1638a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f1639b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f1640c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f1641d = new LinkedHashSet();

    public static final synchronized void a() {
        synchronized (d.class) {
            if (R1.a.b(d.class)) {
                return;
            }
            try {
                s.c().execute(new E1.c(7));
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
        }
    }

    public static final void d(Activity activity) {
        if (!R1.a.b(d.class)) {
            try {
                if (f1639b.get()) {
                    boolean z3 = false;
                    if (!R1.a.b(a.class)) {
                        try {
                            z3 = a.f1631f;
                        } catch (Throwable th) {
                            R1.a.a(th, a.class);
                        }
                    }
                    if (z3) {
                        if (f1640c.isEmpty()) {
                            if (!f1641d.isEmpty()) {
                            }
                        }
                        HashMap hashMap = e.f1642Q;
                        Q0.a(activity);
                        return;
                    }
                }
                HashMap hashMap2 = e.f1642Q;
                Q0.b(activity);
            } catch (Exception unused) {
            } catch (Throwable th2) {
                R1.a.a(th2, d.class);
            }
        }
    }

    public final void b() {
        String str;
        Activity activity;
        if (!R1.a.b(this)) {
            try {
                A k6 = D.k(s.b(), false);
                if (k6 != null && (str = k6.f1974k) != null) {
                    c(str);
                    if (f1640c.isEmpty() && f1641d.isEmpty()) {
                        return;
                    }
                    File d6 = g.d(H1.d.MTML_APP_EVENT_PREDICTION);
                    if (d6 != null) {
                        a.f(d6);
                        WeakReference weakReference = G1.d.f1064l;
                        if (weakReference != null) {
                            activity = (Activity) weakReference.get();
                        } else {
                            activity = null;
                        }
                        if (activity != null) {
                            d(activity);
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void c(String str) {
        if (!R1.a.b(this)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("production_events")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                    int length = jSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        LinkedHashSet linkedHashSet = f1640c;
                        String string = jSONArray.getString(i6);
                        i.e("jsonArray.getString(i)", string);
                        linkedHashSet.add(string);
                    }
                }
                if (jSONObject.has("eligible_for_prediction_events")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                    int length2 = jSONArray2.length();
                    for (int i7 = 0; i7 < length2; i7++) {
                        LinkedHashSet linkedHashSet2 = f1641d;
                        String string2 = jSONArray2.getString(i7);
                        i.e("jsonArray.getString(i)", string2);
                        linkedHashSet2.add(string2);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
