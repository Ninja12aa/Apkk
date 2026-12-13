package H2;

import J2.N;
import android.content.SharedPreferences;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v2.C1389e;
import y7.s;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static SharedPreferences f2824c;

    /* renamed from: a, reason: collision with root package name */
    public static final b f2822a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f2823b = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f2825d = new AtomicBoolean(false);

    public static final void a(String str, String predictedEvent) {
        if (O2.a.b(b.class)) {
            return;
        }
        try {
            k.f(predictedEvent, "predictedEvent");
            if (!f2825d.get()) {
                f2822a.c();
            }
            LinkedHashMap linkedHashMap = f2823b;
            linkedHashMap.put(str, predictedEvent);
            SharedPreferences sharedPreferences = f2824c;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", N.G(s.H(linkedHashMap))).apply();
            } else {
                k.k("shardPreferences");
                throw null;
            }
        } catch (Throwable th) {
            O2.a.a(th, b.class);
        }
    }

    public static final String b(View view, String text) {
        if (O2.a.b(b.class)) {
            return null;
        }
        try {
            k.f(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = C1389e.h(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return N.N(jSONObject.toString());
        } catch (Throwable th) {
            O2.a.a(th, b.class);
            return null;
        }
    }

    public final void c() {
        String str = StringUtils.EMPTY;
        if (O2.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f2825d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            k.e(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            f2824c = sharedPreferences;
            LinkedHashMap linkedHashMap = f2823b;
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", StringUtils.EMPTY);
            if (string != null) {
                str = string;
            }
            linkedHashMap.putAll(N.F(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
