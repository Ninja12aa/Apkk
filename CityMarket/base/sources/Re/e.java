package Re;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6645b;

    public e() {
        HashMap map = new HashMap();
        this.f6644a = map;
        this.f6645b = new HashMap();
        map.put("default", new HashMap());
    }

    public final String a(String str, String str2) {
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        HashMap map = this.f6644a;
        if (map.containsKey(lowerCase)) {
            return (String) ((Map) map.get(lowerCase)).get(lowerCase2);
        }
        return null;
    }
}
