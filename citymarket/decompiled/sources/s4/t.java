package s4;

import java.util.HashMap;

/* loaded from: classes.dex */
class t {

    /* renamed from: a, reason: collision with root package name */
    private final String f33821a;

    /* renamed from: b, reason: collision with root package name */
    private r3.b f33822b;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f33823c = new HashMap();

    public t(String str, r3.b bVar) {
        this.f33821a = str;
        this.f33822b = bVar;
    }

    public r3.b a() {
        return this.f33822b;
    }

    public Object b(String str) {
        return this.f33823c.get(str);
    }

    public String c() {
        return this.f33821a;
    }

    public void d(r3.b bVar) {
        this.f33822b = bVar;
    }

    public void e(String str, Object obj) {
        this.f33823c.put(str, obj);
    }
}
