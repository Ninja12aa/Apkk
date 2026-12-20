package i2;

import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class c implements b2.b {

    /* renamed from: a, reason: collision with root package name */
    private Map f28977a = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    @Override // b2.b
    public void a(String str) {
        this.f28977a.remove(str);
    }

    @Override // b2.b
    public String b(String str) {
        Object obj = this.f28977a.get(str);
        return obj == null ? "" : obj.toString();
    }

    @Override // b2.b
    public void c(String str, String str2) {
        this.f28977a.put(str, str2);
    }

    @Override // b2.b
    public Object getObject(String str) {
        return this.f28977a.get(str);
    }

    @Override // b2.b
    public void setObject(String str, Object obj) {
        this.f28977a.put(str, obj);
    }
}
