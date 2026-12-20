package na;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.StatFs;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    static boolean f31803a;

    /* renamed from: b, reason: collision with root package name */
    static String f31804b;

    static JSONObject e(String str, JSONArray jSONArray, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(qa.g.f33031c, str);
        jSONObject.put(str2, jSONArray);
        return jSONObject;
    }

    private JSONObject f(HashMap hashMap) {
        try {
            return new JSONObject("{\"id\":" + ((String) hashMap.get("id")) + ",\"created_at\":" + ((String) hashMap.get("created_at")) + "}");
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean h(int i10, String str, String str2) {
        if (str == null || str.equalsIgnoreCase("")) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        int abs = Math.abs(i10);
        int abs2 = Math.abs(lowerCase.hashCode());
        if (abs2 <= 0) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "s":
                break;
            case "hw":
                abs2 /= 100;
                break;
            case "td":
                abs2 /= 1000000;
                break;
            case "ts":
                abs2 /= ModuleDescriptor.MODULE_VERSION;
                break;
            default:
                return false;
        }
        int i11 = abs2 % 100;
        if (i11 < abs) {
            f31803a = true;
        }
        return i11 < abs;
    }

    public static boolean j(String str) {
        return n(d.h().b(), str);
    }

    public static boolean n(qa.n nVar, String str) {
        JSONObject optJSONObject = nVar.j().optJSONObject(str);
        return optJSONObject != null && optJSONObject.optInt("r", 0) < 0;
    }

    static JSONObject p(String str, JSONArray jSONArray, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(qa.g.f33033e, str2);
        jSONObject.put(qa.g.f33034f, jSONArray);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(qa.g.f33031c, str);
        jSONObject2.put(qa.g.f33032d, g.q(jSONObject));
        return jSONObject2;
    }

    long a(int i10) {
        String str;
        long blockSize;
        int blockCount;
        File file = new File("/storage");
        if (file.exists()) {
            File[] listFiles = file.listFiles();
            int length = listFiles.length;
            for (int i11 = 0; i11 < length; i11++) {
                File file2 = listFiles[i11];
                if (file2.exists()) {
                    try {
                        if (Environment.isExternalStorageRemovable(file2)) {
                            str = file2.getAbsolutePath();
                            break;
                        }
                        continue;
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
        }
        str = "";
        if (!str.isEmpty()) {
            File file3 = new File(str);
            if (file3.exists()) {
                StatFs statFs = new StatFs(file3.getPath());
                if (i10 == 600) {
                    blockSize = statFs.getBlockSize();
                    blockCount = statFs.getAvailableBlocks();
                } else if (i10 == 601) {
                    blockSize = statFs.getBlockSize();
                    blockCount = statFs.getBlockCount();
                }
                return blockSize * blockCount;
            }
        }
        return 12345L;
    }

    Object b(Object obj) {
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == 12345) {
                return -400;
            }
            return obj;
        }
        if (obj instanceof Double) {
            if (((Double) obj).doubleValue() == 12345.0d) {
                return -400;
            }
            return obj;
        }
        if (obj instanceof Long) {
            if (((Long) obj).longValue() == 12345) {
                return -400;
            }
            return obj;
        }
        if (obj instanceof Float) {
            if (((Float) obj).floatValue() == 12345.0f) {
                return -400;
            }
            return obj;
        }
        if (obj instanceof String) {
            return obj.equals("default") ? "-400" : obj;
        }
        return -400;
    }

    String c(Context context) {
        return context.getPackageName();
    }

    abstract JSONObject d();

    JSONObject g(JSONObject jSONObject) {
        JSONObject d10 = d();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                Object opt = d10.opt(next);
                if (opt == null) {
                    opt = jSONObject.get(next);
                } else if (opt instanceof JSONObject) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Iterator<String> keys2 = jSONObject2.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        ((JSONObject) opt).put(next2, jSONObject2.get(next2));
                    }
                } else {
                    opt = jSONObject.get(next);
                }
                d10.put(next, opt);
            } catch (JSONException e10) {
                pa.a.b(getClass(), 3, e10);
            }
        }
        return d10;
    }

    boolean i(Context context, String str) {
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
            return false;
        }
    }

    boolean k(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int i10 = 0;
        while (true) {
            if (i10 >= split.length && i10 >= split2.length) {
                return false;
            }
            if (i10 >= split.length || i10 >= split2.length) {
                if (i10 < split.length) {
                    if (Integer.parseInt(split[i10]) != 0) {
                        return true;
                    }
                } else if (i10 < split2.length && Integer.parseInt(split2[i10]) != 0) {
                    return false;
                }
            } else {
                if (Integer.parseInt(split[i10]) < Integer.parseInt(split2[i10])) {
                    return false;
                }
                if (Integer.parseInt(split[i10]) > Integer.parseInt(split2[i10])) {
                    return true;
                }
            }
            i10++;
        }
    }

    boolean l(JSONObject jSONObject, int i10, Context context) {
        try {
            String c10 = c(context);
            String n10 = g.n("5.0.0.release");
            List f10 = g.f(jSONObject.getJSONArray("e"));
            if (f10 == null) {
                return false;
            }
            if (!g.m(f10, n10)) {
                return true;
            }
            List f11 = g.f(jSONObject.getJSONArray("ai"));
            List o10 = g.o(jSONObject.getJSONArray("as"));
            if (o10 != null && o10.contains(Integer.valueOf(i10))) {
                return false;
            }
            if (f11 != null) {
                return !g.m(f11, c10);
            }
            return true;
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
            return false;
        }
    }

    boolean m(qa.n nVar, int i10, String str, String str2, Context context) {
        try {
            JSONObject optJSONObject = nVar.j().optJSONObject(str2);
            if (optJSONObject != null && !str.equalsIgnoreCase("")) {
                String string = optJSONObject.getString("m");
                String n10 = g.n("5.0.0.release");
                if (!string.equalsIgnoreCase("") && k(n10, string)) {
                    if (optJSONObject.getBoolean("o")) {
                        return l(optJSONObject, i10, context);
                    }
                    if (i10 == f.PAYPAL.a()) {
                        return h(optJSONObject.optInt("r", 0), str, str2);
                    }
                }
            }
            return false;
        } catch (Exception e10) {
            pa.a.b(getClass(), 3, e10);
            return false;
        }
    }

    JSONObject o(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerMG", 0);
        f31804b = sharedPreferences.getString("RiskManagerMG", "");
        long j10 = sharedPreferences.getLong("RiskManagerMGTIMESTAMP", 0L);
        if (f31804b.equals("") && j10 == 0) {
            f31804b = g.d(true);
            j10 = System.currentTimeMillis();
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("RiskManagerMG", f31804b);
            edit.putLong("RiskManagerMGTIMESTAMP", j10);
            edit.apply();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", f31804b);
        hashMap.put("created_at", j10 + "");
        return f(hashMap);
    }
}
