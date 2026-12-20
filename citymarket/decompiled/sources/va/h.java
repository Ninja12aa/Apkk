package va;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final Map f34977a;

    /* renamed from: b, reason: collision with root package name */
    private final String f34978b;

    public h(String str, Map map) {
        String str2;
        aa.k.f(str, "scheme");
        aa.k.f(map, "authParams");
        this.f34978b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str3 != null) {
                Locale locale = Locale.US;
                aa.k.e(locale, "US");
                str2 = str3.toLowerCase(locale);
                aa.k.e(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, str4);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        aa.k.e(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f34977a = unmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f34977a.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                aa.k.e(forName, "Charset.forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        aa.k.e(charset, "ISO_8859_1");
        return charset;
    }

    public final String b() {
        return (String) this.f34977a.get("realm");
    }

    public final String c() {
        return this.f34978b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (aa.k.a(hVar.f34978b, this.f34978b) && aa.k.a(hVar.f34977a, this.f34977a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f34978b.hashCode()) * 31) + this.f34977a.hashCode();
    }

    public String toString() {
        return this.f34978b + " authParams=" + this.f34977a;
    }
}
