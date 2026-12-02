package a6;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final String f208a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f209b;

    public f(String str, Map map) {
        String str2;
        s5.h.f(str, "scheme");
        s5.h.f(map, "authParams");
        this.f208a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str3 != null) {
                Locale locale = Locale.US;
                s5.h.e(locale, "US");
                str2 = str3.toLowerCase(locale);
                s5.h.e(str2, "toLowerCase(...)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, str4);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        s5.h.e(unmodifiableMap, "unmodifiableMap(...)");
        this.f209b = unmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f209b.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                s5.h.e(forName, "forName(...)");
                return forName;
            } catch (Exception unused) {
            }
        }
        return kotlin.text.d.f13356g;
    }

    public final String b() {
        return (String) this.f209b.get("realm");
    }

    public final String c() {
        return this.f208a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (s5.h.a(fVar.f208a, this.f208a) && s5.h.a(fVar.f209b, this.f209b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f208a.hashCode()) * 31) + this.f209b.hashCode();
    }

    public String toString() {
        return this.f208a + " authParams=" + this.f209b;
    }
}
