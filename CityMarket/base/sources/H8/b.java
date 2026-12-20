package H8;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashSet f2832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2833d;

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.f2830a);
        jSONObject.put(Constants.NAME, this.f2831b);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f2832c.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObject.put("countries", jSONArray);
        jSONObject.put("description", this.f2833d);
        return jSONObject;
    }
}
