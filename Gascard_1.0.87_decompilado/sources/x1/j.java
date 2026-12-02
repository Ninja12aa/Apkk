package x1;

import M1.H;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.sentry.C1162k;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;
import t1.D;
import t1.F;
import t1.s;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final String f14036e;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f14038b;

    /* renamed from: c, reason: collision with root package name */
    public Timer f14039c;

    /* renamed from: d, reason: collision with root package name */
    public String f14040d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f14037a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = j.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f14036e = canonicalName;
    }

    public j(Activity activity) {
        this.f14038b = new WeakReference(activity);
    }

    public static final /* synthetic */ String a() {
        if (R1.a.b(j.class)) {
            return null;
        }
        try {
            return f14036e;
        } catch (Throwable th) {
            R1.a.a(th, j.class);
            return null;
        }
    }

    public final void b(C1693A c1693a, String str) {
        String str2 = f14036e;
        if (!R1.a.b(this) && c1693a != null) {
            try {
                D c6 = c1693a.c();
                try {
                    JSONObject jSONObject = c6.f12894b;
                    if (jSONObject != null) {
                        if ("true".equals(jSONObject.optString("success"))) {
                            C1501b c1501b = H.f1999d;
                            C1501b.s(F.APP_EVENTS, str2, "Successfully send UI component tree to server");
                            this.f14040d = str;
                        }
                        if (jSONObject.has("is_app_indexing_enabled")) {
                            boolean z3 = jSONObject.getBoolean("is_app_indexing_enabled");
                            if (!R1.a.b(d.class)) {
                                try {
                                    d.f14016g.set(z3);
                                    return;
                                } catch (Throwable th) {
                                    R1.a.a(th, d.class);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    Log.e(str2, "Error sending UI component tree to Facebook: " + c6.f12895c);
                } catch (JSONException e5) {
                    Log.e(str2, "Error decoding server response.", e5);
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final void c() {
        if (!R1.a.b(this)) {
            try {
                try {
                    s.c().execute(new RunnableC1758s(this, 11, new C1162k(1, this)));
                } catch (RejectedExecutionException e5) {
                    Log.e(f14036e, "Error scheduling indexing job", e5);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
