package K1;

import G5.i;
import M1.T;
import android.content.SharedPreferences;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t5.s;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static SharedPreferences f1634c;

    /* renamed from: a, reason: collision with root package name */
    public static final b f1632a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f1633b = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f1635d = new AtomicBoolean(false);

    public static final void a(String str, String str2) {
        if (R1.a.b(b.class)) {
            return;
        }
        try {
            i.f("predictedEvent", str2);
            if (!f1635d.get()) {
                f1632a.c();
            }
            LinkedHashMap linkedHashMap = f1633b;
            linkedHashMap.put(str, str2);
            SharedPreferences sharedPreferences = f1634c;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", T.C(s.h(linkedHashMap))).apply();
            } else {
                i.i("shardPreferences");
                throw null;
            }
        } catch (Throwable th) {
            R1.a.a(th, b.class);
        }
    }

    public static final String b(View view, String str) {
        if (R1.a.b(b.class)) {
            return null;
        }
        try {
            i.f("text", str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", str);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = h.h(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return T.J(jSONObject.toString());
        } catch (Throwable th) {
            R1.a.a(th, b.class);
            return null;
        }
    }

    public final void c() {
        String str = "";
        if (!R1.a.b(this)) {
            try {
                AtomicBoolean atomicBoolean = f1635d;
                if (atomicBoolean.get()) {
                    return;
                }
                SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
                i.e("getApplicationContext()\n…RE, Context.MODE_PRIVATE)", sharedPreferences);
                f1634c = sharedPreferences;
                LinkedHashMap linkedHashMap = f1633b;
                String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
                if (string != null) {
                    str = string;
                }
                linkedHashMap.putAll(T.B(str));
                atomicBoolean.set(true);
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
