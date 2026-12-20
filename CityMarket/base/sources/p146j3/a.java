package p146j3;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonObjectValidator.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f30530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f30531b = new ArrayList();

    private a(JSONObject jSONObject) {
        this.f30530a = jSONObject;
    }

    public static a a(JSONObject jSONObject) {
        return new a(jSONObject);
    }

    public final void b(String str) {
        if (this.f30530a.has(str)) {
            return;
        }
        this.f30531b.add("Missing field: '" + str + "'");
    }

    public final void c(String str) {
        JSONObject jSONObject = this.f30530a;
        boolean zHas = jSONObject.has(str);
        ArrayList arrayList = this.f30531b;
        if (!zHas) {
            arrayList.add("Missing field: '" + str + "' with type: " + String.class);
            return;
        }
        try {
            Object obj = jSONObject.get(str);
            if (String.class != obj.getClass()) {
                arrayList.add("Type mismatch for key: '" + str + "', expected type: " + String.class + ", but was: " + obj.getClass());
            }
        } catch (JSONException unused) {
        }
    }
}
