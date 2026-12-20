package p357w7;

import java.util.HashMap;
import java.util.Map;
import p293s7.f;

/* JADX INFO: compiled from: KeysMap.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36822a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36824c;

    public e(int i10, int i11) {
        this.f36823b = i10;
        this.f36824c = i11;
    }

    public static String a(int i10, String str) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i10 ? strTrim.substring(0, i10) : strTrim;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strA = a(this.f36824c, str);
            if (this.f36822a.size() >= this.f36823b && !this.f36822a.containsKey(strA)) {
                f.f35828b.g("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f36823b, null);
                return false;
            }
            String strA2 = a(this.f36824c, str2);
            String str3 = (String) this.f36822a.get(strA);
            if (str3 == null) {
                zEquals = strA2 == null;
            } else {
                zEquals = str3.equals(strA2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f36822a;
            if (str2 == null) {
                strA2 = "";
            }
            map.put(strA, strA2);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Map<String, String> map) {
        try {
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strA = a(this.f36824c, key);
                if (this.f36822a.size() < this.f36823b || this.f36822a.containsKey(strA)) {
                    String value = entry.getValue();
                    this.f36822a.put(strA, value == null ? "" : a(this.f36824c, value));
                } else {
                    i10++;
                }
            }
            if (i10 > 0) {
                f.f35828b.g("Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.f36823b, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
