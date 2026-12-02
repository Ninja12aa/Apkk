package H1;

import M1.C0150w;
import M1.EnumC0147t;
import O2.I0;
import O2.X0;
import android.os.Bundle;
import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1677e;
import t1.C1693A;
import t1.s;
import t5.AbstractC1728g;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f1409a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f1410b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final List f1411c = AbstractC1728g.a(new String[]{"other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});

    /* renamed from: d, reason: collision with root package name */
    public static final List f1412d = AbstractC1728g.a(new String[]{"none", "address", "health"});

    public static final File d(d dVar) {
        if (!R1.a.b(g.class)) {
            try {
                G5.i.f("task", dVar);
                e eVar = (e) f1410b.get(dVar.b());
                if (eVar != null) {
                    return eVar.f1405f;
                }
            } catch (Throwable th) {
                R1.a.a(th, g.class);
                return null;
            }
        }
        return null;
    }

    public static final String[] f(d dVar, float[][] fArr, String[] strArr) {
        b bVar;
        if (!R1.a.b(g.class)) {
            try {
                G5.i.f("task", dVar);
                e eVar = (e) f1410b.get(dVar.b());
                if (eVar != null && (bVar = eVar.f1406g) != null) {
                    float[] fArr2 = eVar.f1404e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    a aVar = new a(new int[]{length, length2});
                    for (int i6 = 0; i6 < length; i6++) {
                        System.arraycopy(fArr[i6], 0, aVar.f1386c, i6 * length2, length2);
                    }
                    a a6 = bVar.a(aVar, strArr, dVar.a());
                    if (a6 != null && fArr2 != null && a6.f1386c.length != 0 && fArr2.length != 0) {
                        int i7 = f.f1408a[dVar.ordinal()];
                        g gVar = f1409a;
                        if (i7 != 1) {
                            if (i7 == 2) {
                                return gVar.g(a6, fArr2);
                            }
                            throw new C1677e();
                        }
                        return gVar.h(a6, fArr2);
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, g.class);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (!R1.a.b(this)) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    try {
                        e a6 = I0.a(jSONObject.getJSONObject(keys.next()));
                        if (a6 != null) {
                            f1410b.put(a6.f1400a, a6);
                        }
                    } catch (JSONException unused) {
                        return;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (O5.h.h(r0, "en", false) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Locale locale;
        if (!R1.a.b(this)) {
            try {
                ArrayList arrayList = new ArrayList();
                int i6 = 0;
                String str = null;
                for (Map.Entry entry : f1410b.entrySet()) {
                    String str2 = (String) entry.getKey();
                    e eVar = (e) entry.getValue();
                    if (G5.i.a(str2, d.MTML_APP_EVENT_PREDICTION.b())) {
                        str = eVar.f1401b;
                        i6 = Math.max(i6, eVar.f1403d);
                        if (C0150w.b(EnumC0147t.SuggestedEvents) && !R1.a.b(this)) {
                            try {
                                try {
                                    locale = s.a().getResources().getConfiguration().locale;
                                } catch (Exception unused) {
                                    locale = null;
                                }
                                if (locale != null) {
                                    String language = locale.getLanguage();
                                    G5.i.e("locale.language", language);
                                }
                                eVar.f1407h = new E1.c(5);
                                arrayList.add(eVar);
                            } catch (Throwable th) {
                                R1.a.a(th, this);
                            }
                        }
                    }
                    if (G5.i.a(str2, d.MTML_INTEGRITY_DETECT.b())) {
                        str = eVar.f1401b;
                        i6 = Math.max(i6, eVar.f1403d);
                        if (C0150w.b(EnumC0147t.IntelligentIntegrity)) {
                            eVar.f1407h = new E1.c(6);
                            arrayList.add(eVar);
                        }
                    }
                }
                if (str != null && i6 > 0 && !arrayList.isEmpty()) {
                    I0.b(new e("MTML", str, null, i6, null), arrayList);
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final JSONObject c() {
        if (!R1.a.b(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = C1693A.j;
                C1693A v6 = C1501b.v(null, "app/model_asset", null);
                v6.f12879d = bundle;
                JSONObject jSONObject = v6.c().f12894b;
                if (jSONObject != null) {
                    return e(jSONObject);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final JSONObject e(JSONObject jSONObject) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i6);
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
            R1.a.a(th, this);
            return null;
        }
    }

    public final String[] g(a aVar, float[] fArr) {
        if (!R1.a.b(this)) {
            try {
                int[] iArr = aVar.f1384a;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float[] fArr2 = aVar.f1386c;
                if (i7 == fArr.length) {
                    L5.e a6 = X0.a(0, i6);
                    ArrayList arrayList = new ArrayList(AbstractC1731j.f(a6));
                    Iterator it = a6.iterator();
                    while (((L5.b) it).f1941Q) {
                        int nextInt = ((L5.b) it).nextInt();
                        Object obj = "none";
                        int length = fArr.length;
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < length) {
                            int i10 = i9 + 1;
                            if (fArr2[(nextInt * i7) + i9] >= fArr[i8]) {
                                obj = f1412d.get(i9);
                            }
                            i8++;
                            i9 = i10;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final String[] h(a aVar, float[] fArr) {
        if (!R1.a.b(this)) {
            try {
                int[] iArr = aVar.f1384a;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float[] fArr2 = aVar.f1386c;
                if (i7 == fArr.length) {
                    L5.e a6 = X0.a(0, i6);
                    ArrayList arrayList = new ArrayList(AbstractC1731j.f(a6));
                    Iterator it = a6.iterator();
                    while (((L5.b) it).f1941Q) {
                        int nextInt = ((L5.b) it).nextInt();
                        Object obj = "other";
                        int length = fArr.length;
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < length) {
                            int i10 = i9 + 1;
                            if (fArr2[(nextInt * i7) + i9] >= fArr[i8]) {
                                obj = f1411c.get(i9);
                            }
                            i8++;
                            i9 = i10;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
