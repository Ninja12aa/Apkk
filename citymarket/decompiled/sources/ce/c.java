package ce;

import java.util.Map;

/* loaded from: classes3.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private b f6031a;

    /* renamed from: b, reason: collision with root package name */
    private Map f6032b;

    public c(Map map) {
        this(map, null);
    }

    @Override // ce.b
    public String a(String str) {
        Map map = this.f6032b;
        Object obj = map != null ? map.get(str) : null;
        if (obj != null) {
            return obj.toString();
        }
        b bVar = this.f6031a;
        if (bVar != null) {
            return bVar.a(str);
        }
        return null;
    }

    public c(Map map, b bVar) {
        this.f6031a = bVar;
        this.f6032b = map;
    }
}
