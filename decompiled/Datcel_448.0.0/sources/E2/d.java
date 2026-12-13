package E2;

import B.j;
import B2.v;
import J2.C0091s;
import J2.EnumC0090q;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.s;
import q2.z;
import r2.AbstractC1192f;
import r2.AbstractC1195i;
import y7.h;
import y7.i;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f2045a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f2046b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final List f2047c = h.K("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* renamed from: d, reason: collision with root package name */
    public static final List f2048d = h.K("none", "address", "health");

    public static final File d() {
        if (!O2.a.b(d.class)) {
            try {
                h.e.m(2, "task");
                c cVar = (c) f2046b.get(v.e(2));
                if (cVar != null) {
                    return cVar.f2042f;
                }
            } catch (Throwable th) {
                O2.a.a(th, d.class);
                return null;
            }
        }
        return null;
    }

    public static final String[] f(int i9, float[][] fArr, String[] strArr) {
        b bVar;
        if (!O2.a.b(d.class)) {
            try {
                h.e.m(i9, "task");
                c cVar = (c) f2046b.get(v.e(i9));
                if (cVar != null && (bVar = cVar.f2043g) != null) {
                    float[] fArr2 = cVar.f2041e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    a aVar = new a(new int[]{length, length2});
                    for (int i10 = 0; i10 < length; i10++) {
                        System.arraycopy(fArr[i10], 0, aVar.f2025c, i10 * length2, length2);
                    }
                    a a2 = bVar.a(aVar, strArr, v.c(i9));
                    if (a2 != null && fArr2 != null && a2.f2025c.length != 0 && fArr2.length != 0) {
                        int d4 = j.d(i9);
                        d dVar = f2045a;
                        if (d4 == 0) {
                            return dVar.g(a2, fArr2);
                        }
                        if (d4 == 1) {
                            return dVar.h(a2, fArr2);
                        }
                        throw new B6.b();
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, d.class);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    c e9 = AbstractC1195i.e(jSONObject.getJSONObject(keys.next()));
                    if (e9 != null) {
                        f2046b.put(e9.f2037a, e9);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
    
        if (P7.h.E(r0, "en") != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Locale locale;
        if (O2.a.b(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int i9 = 0;
            String str = null;
            for (Map.Entry entry : f2046b.entrySet()) {
                String str2 = (String) entry.getKey();
                c cVar = (c) entry.getValue();
                if (k.a(str2, v.e(2))) {
                    str = cVar.f2038b;
                    int max = Math.max(i9, cVar.f2040d);
                    if (C0091s.b(EnumC0090q.SuggestedEvents) && !O2.a.b(this)) {
                        try {
                            try {
                                locale = s.a().getResources().getConfiguration().locale;
                            } catch (Throwable th) {
                                O2.a.a(th, this);
                            }
                        } catch (Exception unused) {
                            locale = null;
                        }
                        if (locale != null) {
                            String language = locale.getLanguage();
                            k.e(language, "locale.language");
                        }
                        cVar.f2044h = new B2.c(5);
                        arrayList.add(cVar);
                    }
                    i9 = max;
                }
                if (k.a(str2, v.e(1))) {
                    str = cVar.f2038b;
                    i9 = Math.max(i9, cVar.f2040d);
                    if (C0091s.b(EnumC0090q.IntelligentIntegrity)) {
                        cVar.f2044h = new B2.c(6);
                        arrayList.add(cVar);
                    }
                }
            }
            if (str == null || i9 <= 0 || arrayList.isEmpty()) {
                return;
            }
            AbstractC1195i.j(new c("MTML", str, null, i9, null), arrayList);
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final JSONObject c() {
        if (!O2.a.b(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = z.f15587j;
                z u6 = C1073K.u(null, "app/model_asset", null);
                u6.f15592d = bundle;
                JSONObject jSONObject = u6.c().f15444b;
                if (jSONObject != null) {
                    return e(jSONObject);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final JSONObject e(JSONObject jSONObject) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i9);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final String[] g(a aVar, float[] fArr) {
        if (!O2.a.b(this)) {
            try {
                int[] iArr = aVar.f2023a;
                int i9 = iArr[0];
                int i10 = iArr[1];
                float[] fArr2 = aVar.f2025c;
                if (i10 == fArr.length) {
                    M7.f u6 = AbstractC1192f.u(0, i9);
                    ArrayList arrayList = new ArrayList(i.L(u6));
                    Iterator it = u6.iterator();
                    while (((M7.e) it).f4416c) {
                        int a2 = ((M7.e) it).a();
                        Object obj = "none";
                        int length = fArr.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length) {
                            int i13 = i12 + 1;
                            if (fArr2[(a2 * i10) + i12] >= fArr[i11]) {
                                obj = f2048d.get(i12);
                            }
                            i11++;
                            i12 = i13;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final String[] h(a aVar, float[] fArr) {
        if (!O2.a.b(this)) {
            try {
                int[] iArr = aVar.f2023a;
                int i9 = iArr[0];
                int i10 = iArr[1];
                float[] fArr2 = aVar.f2025c;
                if (i10 == fArr.length) {
                    M7.f u6 = AbstractC1192f.u(0, i9);
                    ArrayList arrayList = new ArrayList(i.L(u6));
                    Iterator it = u6.iterator();
                    while (((M7.e) it).f4416c) {
                        int a2 = ((M7.e) it).a();
                        Object obj = "other";
                        int length = fArr.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length) {
                            int i13 = i12 + 1;
                            if (fArr2[(a2 * i10) + i12] >= fArr[i11]) {
                                obj = f2047c.get(i12);
                            }
                            i11++;
                            i12 = i13;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
