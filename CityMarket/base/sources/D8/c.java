package D8;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GrsBaseInfo f1179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f1181c = new HashSet();

    public c(GrsBaseInfo grsBaseInfo, Context context) {
        this.f1179a = grsBaseInfo;
        this.f1180b = context;
    }

    public final String a() {
        HashSet hashSet = this.f1181c;
        if (hashSet.size() != 0) {
            Logger.v("GrsRequestInfo", "getGeoipService enter");
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            try {
                jSONObject.put("services", jSONArray);
                Logger.v("GrsRequestInfo", "post query service list is:%s", jSONObject.toString());
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }
        HashSet hashSet2 = A8.b.a(this.f1180b.getPackageName()).f176a.f173e;
        if (hashSet2.isEmpty()) {
            return "";
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            jSONArray2.put((String) it2.next());
        }
        try {
            jSONObject2.put("services", jSONArray2);
            Logger.d("GrsRequestInfo", "post service list is:%s", jSONObject2.toString());
            return jSONObject2.toString();
        } catch (JSONException unused2) {
            return "";
        }
    }
}
