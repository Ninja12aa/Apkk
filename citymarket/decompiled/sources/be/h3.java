package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class h3 {

    /* renamed from: a, reason: collision with root package name */
    private final f3 f5471a;

    /* renamed from: b, reason: collision with root package name */
    private final g2 f5472b;

    /* renamed from: c, reason: collision with root package name */
    private final h2 f5473c;

    /* renamed from: d, reason: collision with root package name */
    private final Constructor f5474d;

    /* renamed from: e, reason: collision with root package name */
    private final Class f5475e;

    public h3(Constructor constructor, h2 h2Var, l3 l3Var) {
        this.f5471a = new f3(constructor);
        this.f5472b = new g2(l3Var);
        Class declaringClass = constructor.getDeclaringClass();
        this.f5475e = declaringClass;
        this.f5474d = constructor;
        this.f5473c = h2Var;
        g(declaringClass);
    }

    private List a(Annotation annotation, int i10) {
        f2 c10 = this.f5472b.c(this.f5474d, annotation, i10);
        if (c10 != null) {
            f(c10);
        }
        return Collections.singletonList(c10);
    }

    private Annotation[] b(Annotation annotation) {
        Method[] declaredMethods = annotation.annotationType().getDeclaredMethods();
        if (declaredMethods.length == 1) {
            return (Annotation[]) declaredMethods[0].invoke(annotation, new Object[0]);
        }
        throw new w3("Annotation '%s' is not a valid union for %s", annotation, this.f5475e);
    }

    private List e(Annotation annotation, int i10) {
        if (!(annotation instanceof ae.a) && !(annotation instanceof ae.d) && !(annotation instanceof ae.f) && !(annotation instanceof ae.e) && !(annotation instanceof ae.h)) {
            if (!(annotation instanceof ae.g) && !(annotation instanceof ae.i) && !(annotation instanceof ae.j)) {
                return annotation instanceof ae.p ? a(annotation, i10) : Collections.emptyList();
            }
            return i(annotation, i10);
        }
        return a(annotation, i10);
    }

    private void f(f2 f2Var) {
        String path = f2Var.getPath();
        Object key = f2Var.getKey();
        if (this.f5473c.containsKey(key)) {
            j(f2Var, key);
        }
        if (this.f5473c.containsKey(path)) {
            j(f2Var, path);
        }
        this.f5473c.put(path, f2Var);
        this.f5473c.put(key, f2Var);
    }

    private void g(Class cls) {
        Class<?>[] parameterTypes = this.f5474d.getParameterTypes();
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            h(parameterTypes[i10], i10);
        }
    }

    private void h(Class cls, int i10) {
        Annotation[][] parameterAnnotations = this.f5474d.getParameterAnnotations();
        int i11 = 0;
        while (true) {
            Annotation[] annotationArr = parameterAnnotations[i10];
            if (i11 >= annotationArr.length) {
                return;
            }
            Iterator it = e(annotationArr[i11], i10).iterator();
            while (it.hasNext()) {
                this.f5471a.g((f2) it.next(), i10);
            }
            i11++;
        }
    }

    private List i(Annotation annotation, int i10) {
        e3 e3Var = new e3(this.f5474d);
        for (Annotation annotation2 : b(annotation)) {
            f2 d10 = this.f5472b.d(this.f5474d, annotation, annotation2, i10);
            String path = d10.getPath();
            if (e3Var.contains(path)) {
                throw new w3("Annotation name '%s' used more than once in %s for %s", path, annotation, this.f5475e);
            }
            e3Var.u(path, d10);
            f(d10);
        }
        return e3Var.s();
    }

    private void j(f2 f2Var, Object obj) {
        f2 f2Var2 = (f2) this.f5473c.get(obj);
        if (f2Var.j() != f2Var2.j()) {
            Annotation a10 = f2Var.a();
            Annotation a11 = f2Var2.a();
            String path = f2Var.getPath();
            if (!a10.equals(a11)) {
                throw new r("Annotations do not match for '%s' in %s", path, this.f5475e);
            }
            if (f2Var2.getType() != f2Var.getType()) {
                throw new r("Parameter types do not match for '%s' in %s", path, this.f5475e);
            }
        }
    }

    public List c() {
        return this.f5471a.a();
    }

    public boolean d() {
        return this.f5471a.h();
    }
}
