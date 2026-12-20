package I8;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0648p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0648p f3063c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3065b = new Object();

    private C0648p() {
    }

    public static C0648p a() {
        if (f3063c == null) {
            synchronized (C0648p.class) {
                if (f3063c == null) {
                    f3063c = new C0648p();
                }
            }
        }
        return f3063c;
    }

    public static JSONObject b(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject = new JSONObject();
        if (linkedHashMap != null) {
            try {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                W.b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }
}
