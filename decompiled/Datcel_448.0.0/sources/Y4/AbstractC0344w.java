package Y4;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import com.google.android.gms.internal.p002firebaseauthapi.zzv;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import x.C1427e;
import x3.C1439a;

/* renamed from: Y4.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0344w {

    /* renamed from: a, reason: collision with root package name */
    public static final C1439a f8019a = new C1439a("JSONParser", new String[0]);

    public static ArrayList a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            Object obj = jSONArray.get(i9);
            if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = c((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static Map b(String str) {
        com.google.android.gms.common.internal.D.d(str);
        List<String> zza = zzv.zza('.').zza((CharSequence) str);
        int size = zza.size();
        C1439a c1439a = f8019a;
        if (size < 2) {
            c1439a.c(U4.e.h("Invalid idToken ", str), new Object[0]);
            return new HashMap();
        }
        String str2 = zza.get(1);
        try {
            C1427e d4 = d(new String(str2 == null ? null : Base64.decode(str2, 11), "UTF-8"));
            return d4 == null ? new HashMap() : d4;
        } catch (UnsupportedEncodingException e9) {
            c1439a.b("Unable to decode token", e9, new Object[0]);
            return new HashMap();
        }
    }

    public static C1427e c(JSONObject jSONObject) {
        C1427e c1427e = new C1427e(0);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = c((JSONObject) obj);
            }
            c1427e.put(next, obj);
        }
        return c1427e;
    }

    public static C1427e d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return c(jSONObject);
            }
            return null;
        } catch (Exception e9) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new zzaag(e9);
        }
    }
}
