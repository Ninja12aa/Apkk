package C2;

import J2.C0094v;
import J2.C0097y;
import J2.N;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.s;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1070b;

    /* renamed from: a, reason: collision with root package name */
    public static final g f1069a = new g();

    /* renamed from: c, reason: collision with root package name */
    public static HashMap f1071c = new HashMap();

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
                f1071c = new HashMap();
                JSONArray jSONArray = k2.f3639p;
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
                        if (string != null && (f9 = N.f(jSONArray2)) != null) {
                            f1071c.put(string, f9);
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
