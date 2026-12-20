package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
class f0 implements d0 {

    /* renamed from: c, reason: collision with root package name */
    private ae.l f5424c;

    /* renamed from: d, reason: collision with root package name */
    private ae.k f5425d;

    /* renamed from: e, reason: collision with root package name */
    private Annotation[] f5426e;

    /* renamed from: f, reason: collision with root package name */
    private ae.c f5427f;

    /* renamed from: g, reason: collision with root package name */
    private ae.c f5428g;

    /* renamed from: h, reason: collision with root package name */
    private ae.m f5429h;

    /* renamed from: i, reason: collision with root package name */
    private ae.n f5430i;

    /* renamed from: j, reason: collision with root package name */
    private Class f5431j;

    /* renamed from: k, reason: collision with root package name */
    private String f5432k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f5433l;

    /* renamed from: a, reason: collision with root package name */
    private List f5422a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    private List f5423b = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    private boolean f5434m = true;

    public f0(Class cls, ae.c cVar) {
        this.f5426e = cls.getDeclaredAnnotations();
        this.f5427f = cVar;
        this.f5431j = cls;
        v(cls);
    }

    private void a(Annotation annotation) {
        if (annotation != null) {
            ae.b bVar = (ae.b) annotation;
            this.f5433l = bVar.required();
            this.f5428g = bVar.value();
        }
    }

    private void c(Class cls) {
        for (Annotation annotation : this.f5426e) {
            if (annotation instanceof ae.k) {
                s(annotation);
            }
            if (annotation instanceof ae.l) {
                w(annotation);
            }
            if (annotation instanceof ae.n) {
                u(annotation);
            }
            if (annotation instanceof ae.m) {
                t(annotation);
            }
            if (annotation instanceof ae.b) {
                a(annotation);
            }
        }
    }

    private void d(Class cls) {
        for (Field field : cls.getDeclaredFields()) {
            this.f5423b.add(new z0(field));
        }
    }

    private boolean f(String str) {
        return str.length() == 0;
    }

    private void r(Class cls) {
        for (Method method : cls.getDeclaredMethods()) {
            this.f5422a.add(new o1(method));
        }
    }

    private void s(Annotation annotation) {
        if (annotation != null) {
            this.f5425d = (ae.k) annotation;
        }
    }

    private void t(Annotation annotation) {
        if (annotation != null) {
            this.f5429h = (ae.m) annotation;
        }
    }

    private void u(Annotation annotation) {
        if (annotation != null) {
            ae.n nVar = (ae.n) annotation;
            String simpleName = this.f5431j.getSimpleName();
            String name = nVar.name();
            if (f(name)) {
                name = r2.g(simpleName);
            }
            this.f5434m = nVar.strict();
            this.f5430i = nVar;
            this.f5432k = name;
        }
    }

    private void v(Class cls) {
        r(cls);
        d(cls);
        c(cls);
    }

    private void w(Annotation annotation) {
        if (annotation != null) {
            this.f5424c = (ae.l) annotation;
        }
    }

    @Override // be.d0
    public boolean b() {
        return this.f5434m;
    }

    @Override // be.d0
    public boolean e() {
        return this.f5433l;
    }

    @Override // be.d0
    public boolean g() {
        return this.f5431j.isPrimitive();
    }

    @Override // be.d0
    public String getName() {
        return this.f5432k;
    }

    @Override // be.d0
    public ae.m getOrder() {
        return this.f5429h;
    }

    @Override // be.d0
    public Class getType() {
        return this.f5431j;
    }

    @Override // be.d0
    public ae.c h() {
        return this.f5427f;
    }

    @Override // be.d0
    public ae.k i() {
        return this.f5425d;
    }

    @Override // be.d0
    public Constructor[] j() {
        return this.f5431j.getDeclaredConstructors();
    }

    @Override // be.d0
    public ae.n k() {
        return this.f5430i;
    }

    @Override // be.d0
    public boolean l() {
        if (Modifier.isStatic(this.f5431j.getModifiers())) {
            return true;
        }
        return !this.f5431j.isMemberClass();
    }

    @Override // be.d0
    public ae.l m() {
        return this.f5424c;
    }

    @Override // be.d0
    public List n() {
        return this.f5423b;
    }

    @Override // be.d0
    public ae.c o() {
        ae.c cVar = this.f5427f;
        return cVar != null ? cVar : this.f5428g;
    }

    @Override // be.d0
    public Class p() {
        Class superclass = this.f5431j.getSuperclass();
        if (superclass == Object.class) {
            return null;
        }
        return superclass;
    }

    @Override // be.d0
    public List q() {
        return this.f5422a;
    }

    public String toString() {
        return this.f5431j.toString();
    }
}
