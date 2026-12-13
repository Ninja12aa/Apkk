package C2;

import J2.C0094v;
import J2.C0097y;
import J2.N;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.s;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1073b;

    /* renamed from: a, reason: collision with root package name */
    public static final h f1072a = new h();

    /* renamed from: c, reason: collision with root package name */
    public static HashSet f1074c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public static HashMap f1075d = new HashMap();

    public static final void b(String eventName, Bundle bundle) {
        if (O2.a.b(h.class)) {
            return;
        }
        try {
            k.f(eventName, "eventName");
            if (f1073b && bundle != null) {
                if (!f1074c.isEmpty() || f1075d.containsKey(eventName)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        HashSet hashSet = (HashSet) f1075d.get(eventName);
                        Iterator it = new ArrayList(bundle.keySet()).iterator();
                        while (it.hasNext()) {
                            String key = (String) it.next();
                            h hVar = f1072a;
                            k.e(key, "key");
                            if (!O2.a.b(hVar)) {
                                try {
                                    if (f1074c.contains(key) || (hashSet != null && !hashSet.isEmpty() && hashSet.contains(key))) {
                                        bundle.remove(key);
                                        jSONArray.put(key);
                                    }
                                } catch (Throwable th) {
                                    O2.a.a(th, hVar);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (jSONArray.length() > 0) {
                        bundle.putString("_filteredKey", jSONArray.toString());
                    }
                }
            }
        } catch (Throwable th2) {
            O2.a.a(th2, h.class);
        }
    }

    public final void a() {
        HashSet f9;
        if (O2.a.b(this)) {
            return;
        }
        try {
            C0094v k2 = C0097y.k(s.b(), false);
            if (k2 == null) {
                return;
            }
            try {
                f1074c = new HashSet();
                f1075d = new HashMap();
                JSONArray jSONArray = k2.f3640q;
                if (jSONArray == null || jSONArray.length() == 0) {
                    return;
                }
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i9);
                    boolean has = jSONObject.has(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                    boolean has2 = jSONObject.has(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                    if (has && has2) {
                        String string = jSONObject.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                        JSONArray jSONArray2 = jSONObject.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                        if (jSONArray2 != null && (f9 = N.f(jSONArray2)) != null) {
                            if (string.equals("_MTSDK_Default_")) {
                                f1074c = f9;
                            } else {
                                f1075d.put(string, f9);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
