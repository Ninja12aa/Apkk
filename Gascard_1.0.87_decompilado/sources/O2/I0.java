package O2;

import B.C0036y;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class I0 {
    public static H1.e a(JSONObject jSONObject) {
        float[] fArr;
        float[] fArr2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("use_case");
            String string2 = jSONObject.getString("asset_uri");
            String optString = jSONObject.optString("rules_uri", null);
            int i6 = jSONObject.getInt("version_id");
            H1.g gVar = H1.g.f1409a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            if (!R1.a.b(H1.g.class)) {
                try {
                } catch (Throwable th) {
                    R1.a.a(th, H1.g.class);
                }
                if (!R1.a.b(gVar) && jSONArray != null) {
                    try {
                        fArr = new float[jSONArray.length()];
                        int length = jSONArray.length();
                        for (int i7 = 0; i7 < length; i7++) {
                            try {
                                String string3 = jSONArray.getString(i7);
                                G5.i.e("jsonArray.getString(i)", string3);
                                fArr[i7] = Float.parseFloat(string3);
                            } catch (JSONException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, gVar);
                    }
                    fArr2 = fArr;
                    G5.i.e("useCase", string);
                    G5.i.e("assetUri", string2);
                    return new H1.e(string, string2, optString, i6, fArr2);
                }
                fArr = null;
                fArr2 = fArr;
                G5.i.e("useCase", string);
                G5.i.e("assetUri", string2);
                return new H1.e(string, string2, optString, i6, fArr2);
            }
            fArr2 = null;
            G5.i.e("useCase", string);
            G5.i.e("assetUri", string2);
            return new H1.e(string, string2, optString, i6, fArr2);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void b(H1.e eVar, ArrayList arrayList) {
        File[] listFiles;
        String str = eVar.f1400a;
        int i6 = eVar.f1403d;
        File b6 = H1.i.b();
        if (b6 != null && (listFiles = b6.listFiles()) != null && listFiles.length != 0) {
            String str2 = str + '_' + i6;
            for (File file : listFiles) {
                String name = file.getName();
                G5.i.e("name", name);
                if (O5.p.g(name, str) && !O5.p.g(name, str2)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i6;
        String str4 = eVar.f1401b;
        C0036y c0036y = new C0036y(5, arrayList);
        File file2 = new File(H1.i.b(), str3);
        if (file2.exists()) {
            c0036y.f(file2);
        } else {
            new G1.m(str4, file2, c0036y).execute(new String[0]);
        }
    }
}
