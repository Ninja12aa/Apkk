package H2;

import J2.C0094v;
import J2.C0097y;
import P7.i;
import android.app.Activity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.s;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2828a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f2829b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f2830c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f2831d = new LinkedHashSet();

    public static final synchronized void a() {
        synchronized (d.class) {
            if (O2.a.b(d.class)) {
                return;
            }
            try {
                s.c().execute(new B2.c(7));
            } catch (Throwable th) {
                O2.a.a(th, d.class);
            }
        }
    }

    public static final void d(Activity activity) {
        if (O2.a.b(d.class)) {
            return;
        }
        try {
            if (f2829b.get()) {
                boolean z8 = false;
                if (!O2.a.b(a.class)) {
                    try {
                        z8 = a.f2821f;
                    } catch (Throwable th) {
                        O2.a.a(th, a.class);
                    }
                }
                if (z8) {
                    if (f2830c.isEmpty()) {
                        if (!f2831d.isEmpty()) {
                        }
                    }
                    HashMap hashMap = e.f2832d;
                    i.w(activity);
                    return;
                }
            }
            HashMap hashMap2 = e.f2832d;
            i.x(activity);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            O2.a.a(th2, d.class);
        }
    }

    public final void b() {
        String str;
        if (O2.a.b(this)) {
            return;
        }
        try {
            C0094v k2 = C0097y.k(s.b(), false);
            if (k2 != null && (str = k2.f3636k) != null) {
                c(str);
                if (f2830c.isEmpty() && f2831d.isEmpty()) {
                    return;
                }
                File d4 = E2.d.d();
                if (d4 == null) {
                    return;
                }
                a.f(d4);
                WeakReference weakReference = D2.d.l;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void c(String str) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    LinkedHashSet linkedHashSet = f2830c;
                    String string = jSONArray.getString(i9);
                    k.e(string, "jsonArray.getString(i)");
                    linkedHashSet.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    LinkedHashSet linkedHashSet2 = f2831d;
                    String string2 = jSONArray2.getString(i10);
                    k.e(string2, "jsonArray.getString(i)");
                    linkedHashSet2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
