package be;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
class l3 implements ce.b {

    /* renamed from: e, reason: collision with root package name */
    private final j1 f5561e;

    /* renamed from: f, reason: collision with root package name */
    private final fe.i0 f5562f;

    /* renamed from: g, reason: collision with root package name */
    private final fe.z f5563g;

    /* renamed from: h, reason: collision with root package name */
    private final ce.b f5564h;

    /* renamed from: i, reason: collision with root package name */
    private final ee.i f5565i;

    /* renamed from: c, reason: collision with root package name */
    private final e0 f5559c = new e0(this, ae.c.FIELD);

    /* renamed from: b, reason: collision with root package name */
    private final y2 f5558b = new y2(this);

    /* renamed from: d, reason: collision with root package name */
    private final e0 f5560d = new e0(this);

    /* renamed from: a, reason: collision with root package name */
    private final e1 f5557a = new e1();

    public l3(ce.b bVar, fe.z zVar, ee.i iVar) {
        this.f5562f = new fe.i0(zVar);
        this.f5561e = new j1(iVar);
        this.f5563g = zVar;
        this.f5564h = bVar;
        this.f5565i = iVar;
    }

    private String b(Class cls) {
        if (cls.isArray()) {
            cls = cls.getComponentType();
        }
        String simpleName = cls.getSimpleName();
        return cls.isPrimitive() ? simpleName : r2.g(simpleName);
    }

    public static Class l(Class cls) {
        return cls == Double.TYPE ? Double.class : cls == Float.TYPE ? Float.class : cls == Integer.TYPE ? Integer.class : cls == Long.TYPE ? Long.class : cls == Boolean.TYPE ? Boolean.class : cls == Character.TYPE ? Character.class : cls == Short.TYPE ? Short.class : cls == Byte.TYPE ? Byte.class : cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o(Class cls, Class cls2) {
        if (cls.isPrimitive()) {
            cls = l(cls);
        }
        boolean isPrimitive = cls2.isPrimitive();
        Class cls3 = cls2;
        if (isPrimitive) {
            cls3 = l(cls2);
        }
        return cls3.isAssignableFrom(cls);
    }

    @Override // ce.b
    public String a(String str) {
        return this.f5564h.a(str);
    }

    public d0 c(Class cls) {
        return d(cls, null);
    }

    public d0 d(Class cls, ae.c cVar) {
        return (cVar != null ? this.f5559c : this.f5560d).a(cls);
    }

    public u e(Class cls, ae.c cVar) {
        return (cVar != null ? this.f5559c : this.f5560d).b(cls);
    }

    public ee.i f() {
        return this.f5565i;
    }

    public d1 g(Class cls) {
        return this.f5557a.a(cls);
    }

    public i1 h(t tVar, Annotation annotation) {
        return this.f5561e.f(tVar, annotation);
    }

    public List i(t tVar, Annotation annotation) {
        return this.f5561e.i(tVar, annotation);
    }

    public u j(Class cls, ae.c cVar) {
        return (cVar != null ? this.f5559c : this.f5560d).d(cls);
    }

    public String k(Class cls) {
        String name = m(cls).getName();
        return name != null ? name : b(cls);
    }

    public x2 m(Class cls) {
        return this.f5558b.a(cls);
    }

    public ee.e0 n() {
        return this.f5565i.a();
    }

    public boolean p(Class cls) {
        if (Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) {
            return true;
        }
        return cls.isArray();
    }

    public boolean q(Class cls) {
        if (cls == String.class || cls == Float.class || cls == Double.class || cls == Long.class || cls == Integer.class || cls == Boolean.class || cls.isEnum() || cls.isPrimitive()) {
            return true;
        }
        return this.f5562f.d(cls);
    }

    public Object r(String str, Class cls) {
        return this.f5562f.c(str, cls);
    }
}
