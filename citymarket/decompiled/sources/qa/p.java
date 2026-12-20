package qa;

import android.content.Context;
import android.os.Handler;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private BitSet f33063a;

    /* renamed from: b, reason: collision with root package name */
    private Context f33064b;

    /* renamed from: d, reason: collision with root package name */
    private Handler f33066d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f33067e;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f33069g;

    /* renamed from: f, reason: collision with root package name */
    private boolean f33068f = false;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f33065c = o();

    public p(na.e eVar, Handler handler) {
        this.f33067e = false;
        this.f33064b = eVar.b();
        this.f33066d = handler;
        this.f33067e = eVar.h();
        u();
        try {
            pa.a.a(getClass(), 0, this.f33065c.toString(2));
        } catch (JSONException unused) {
        }
    }

    private boolean f(String str, String str2) {
        pa.a.a(getClass(), 0, "entering shouldUseCachedConfiguration");
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        pa.a.a(getClass(), 0, "Comparing Cached version is " + str + " default version is " + str2);
        int i10 = 0;
        while (i10 < split.length && i10 < split2.length && split[i10].equals(split2[i10])) {
            i10++;
        }
        return Integer.valueOf(Integer.signum((i10 >= split.length || i10 >= split2.length) ? split.length - split2.length : Integer.valueOf(split[i10]).compareTo(Integer.valueOf(split2[i10])))).intValue() >= 0;
    }

    private boolean h(JSONObject jSONObject) {
        return System.currentTimeMillis() > Long.parseLong(t()) + (jSONObject.optLong("conf_refresh_time_interval", 0L) * 1000);
    }

    private JSONObject o() {
        try {
            JSONObject p10 = p();
            if (p10 == null) {
                pa.a.a(getClass(), 0, "submit async remoteConfig request. no cached configuration found.");
                new q(this.f33064b, this.f33066d, this).a();
            } else {
                if (f(p10.optString("conf_version", ""), "5.0")) {
                    boolean h10 = h(p10);
                    if (!this.f33067e && h10) {
                        Class<?> cls = getClass();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("submit async remoteConfig request: !isRemoteConfigDisabled: ");
                        sb2.append(!this.f33067e);
                        sb2.append(" isConfigExpired: ");
                        sb2.append(h10);
                        pa.a.a(cls, 0, sb2.toString());
                        new q(this.f33064b, this.f33066d, this).a();
                    }
                    pa.a.a(getClass(), 0, "Using cached config due to isRemoteConfigDisabled : " + this.f33067e + " or isConfigExpired : " + h10);
                    return p10;
                }
                s();
            }
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
        }
        return q();
    }

    private JSONObject p() {
        pa.a.a(getClass(), 0, "entering getCachedConfiguration");
        try {
            String r10 = r();
            if (!r10.isEmpty()) {
                pa.a.a(getClass(), 0, "leaving getCachedConfiguration,cached config load successfully");
                return new JSONObject(r10);
            }
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
        }
        pa.a.a(getClass(), 0, "leaving getCachedConfiguration,cached config load failed");
        return null;
    }

    private JSONObject q() {
        pa.a.a(getClass(), 0, "entering getDefaultRemoteConfig");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("conf_version", "5.0");
            jSONObject.put("conf_refresh_time_interval", 86400);
            jSONObject.put("endpoint_url", "https://c.paypal.com/r/v1/device/client-metadata");
        } catch (JSONException e10) {
            pa.a.b(getClass(), 3, e10);
        }
        return jSONObject;
    }

    private String r() {
        pa.a.a(getClass(), 0, "Loading loadCachedConfigDataFromDisk");
        return oa.b.a(new File(this.f33064b.getFilesDir(), "CONFIG_DATA"));
    }

    private boolean s() {
        pa.a.a(getClass(), 0, "entering deleteCachedConfigDataFromDisk");
        return oa.b.d(new File(this.f33064b.getFilesDir(), "CONFIG_DATA")) && oa.b.d(new File(this.f33064b.getFilesDir(), "CONFIG_TIME"));
    }

    private String t() {
        return oa.b.a(new File(this.f33064b.getFilesDir(), "CONFIG_TIME"));
    }

    private void u() {
        JSONArray optJSONArray = this.f33065c.optJSONArray("nc");
        if (optJSONArray != null) {
            this.f33069g = optJSONArray;
        }
        BitSet bitSet = new BitSet(128);
        this.f33063a = bitSet;
        bitSet.set(0, 128, true);
        for (int i10 = 0; optJSONArray != null && i10 < optJSONArray.length(); i10++) {
            try {
                this.f33063a.set(optJSONArray.getInt(i10), false);
            } catch (JSONException unused) {
            }
        }
    }

    String a() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        InputStream inputStream = null;
        try {
            InputStream openStream = new URL("https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rec.json").openStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(openStream, "UTF-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            na.g.j(getClass(), openStream);
                            na.g.j(getClass(), bufferedReader);
                            pa.a.a(getClass(), 0, "leaving getRemoteConfig successfully");
                            return sb2.toString();
                        }
                        sb2.append(readLine);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = openStream;
                        na.g.j(getClass(), inputStream);
                        na.g.j(getClass(), bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    void b(String str) {
        pa.a.a(getClass(), 0, "entering saveConfigData");
        File file = new File(this.f33064b.getFilesDir(), "CONFIG_DATA");
        File file2 = new File(this.f33064b.getFilesDir(), "CONFIG_TIME");
        oa.b.b(file, str);
        oa.b.b(file2, String.valueOf(System.currentTimeMillis()));
    }

    void c(JSONObject jSONObject) {
        this.f33065c = jSONObject;
        u();
    }

    public void d(boolean z10) {
        this.f33068f = z10;
    }

    public boolean e(int i10) {
        return this.f33063a.get(i10);
    }

    public String g() {
        return this.f33065c.optString("conf_version");
    }

    public List i() {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = this.f33065c.optJSONArray("android_apps_to_check");
        for (int i10 = 0; optJSONArray != null && i10 < optJSONArray.length(); i10++) {
            arrayList.add(optJSONArray.getString(i10));
        }
        return arrayList;
    }

    public String j() {
        return this.f33065c.optString("m", "QW5kcm9pZE1hZ25lcw==");
    }

    public int k() {
        return this.f33065c.optInt("s", 5);
    }

    String l() {
        return this.f33065c.optString("endpoint_url", "https://c.paypal.com/r/v1/device/client-metadata");
    }

    public boolean m() {
        return this.f33068f;
    }

    public JSONArray n() {
        return this.f33069g;
    }
}
