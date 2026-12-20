package s4;

import java.util.HashMap;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private HashMap f33790a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private HashMap f33791b = new HashMap();

    public boolean a(String str, boolean z10) {
        Boolean bool = (Boolean) b(Boolean.class, str);
        return bool != null ? bool.booleanValue() : z10;
    }

    public Object b(Class cls, String str) {
        return n5.d.a(cls, this.f33791b.get(str));
    }

    public Object c(String str) {
        return this.f33791b.get(str);
    }

    public t d(String str) {
        return (t) this.f33790a.get(str);
    }

    public void e(String str) {
        this.f33791b.remove(str);
    }

    public void f(a aVar) {
        t tVar = new t(aVar.y(), aVar.m());
        aVar.C(tVar);
        this.f33790a.put(tVar.c(), tVar);
    }

    public void g(String str, Object obj) {
        this.f33791b.put(str, obj);
    }
}
