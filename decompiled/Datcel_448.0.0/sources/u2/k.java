package u2;

import J2.B;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C;
import q2.E;
import q2.s;
import q2.z;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final String f16522e;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f16524b;

    /* renamed from: c, reason: collision with root package name */
    public Timer f16525c;

    /* renamed from: d, reason: collision with root package name */
    public String f16526d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f16523a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = k.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = StringUtils.EMPTY;
        }
        f16522e = canonicalName;
    }

    public k(Activity activity) {
        this.f16524b = new WeakReference(activity);
    }

    public static final /* synthetic */ String a() {
        if (O2.a.b(k.class)) {
            return null;
        }
        try {
            return f16522e;
        } catch (Throwable th) {
            O2.a.a(th, k.class);
            return null;
        }
    }

    public final void b(z zVar, String str) {
        String str2 = f16522e;
        if (O2.a.b(this) || zVar == null) {
            return;
        }
        try {
            C c3 = zVar.c();
            try {
                JSONObject jSONObject = c3.f15444b;
                if (jSONObject == null) {
                    Log.e(str2, "Error sending UI component tree to Facebook: " + c3.f15445c);
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    i4.e eVar = B.f3472c;
                    i4.e.l(E.f15452c, str2, "Successfully send UI component tree to server");
                    this.f16526d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z8 = jSONObject.getBoolean("is_app_indexing_enabled");
                    if (O2.a.b(d.class)) {
                        return;
                    }
                    try {
                        d.f16500g.set(z8);
                    } catch (Throwable th) {
                        O2.a.a(th, d.class);
                    }
                }
            } catch (JSONException e9) {
                Log.e(str2, "Error decoding server response.", e9);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final void c() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            try {
                s.c().execute(new s2.d(3, this, new j(this)));
            } catch (RejectedExecutionException e9) {
                Log.e(f16522e, "Error scheduling indexing job", e9);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
